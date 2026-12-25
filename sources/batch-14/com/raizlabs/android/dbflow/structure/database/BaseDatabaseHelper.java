package com.raizlabs.android.dbflow.structure.database;

import android.database.sqlite.SQLiteException;
import com.raizlabs.android.dbflow.config.DatabaseDefinition;
import com.raizlabs.android.dbflow.config.FlowLog;
import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.config.NaturalOrderComparator;
import com.raizlabs.android.dbflow.sql.QueryBuilder;
import com.raizlabs.android.dbflow.sql.language.Operator;
import com.raizlabs.android.dbflow.sql.migration.Migration;
import com.raizlabs.android.dbflow.structure.ModelAdapter;
import com.raizlabs.android.dbflow.structure.ModelViewAdapter;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BaseDatabaseHelper {
    public static final String MIGRATION_PATH = "migrations";
    private final DatabaseDefinition databaseDefinition;

    protected void checkForeignKeySupport(DatabaseWrapper databaseWrapper) {
        if (this.databaseDefinition.isForeignKeysSupported()) {
            databaseWrapper.execSQL("PRAGMA foreign_keys=ON;");
            FlowLog.log(FlowLog.Level.I, "Foreign Keys supported. Enabling foreign key features.");
        }
    }

    public DatabaseDefinition getDatabaseDefinition() {
        return this.databaseDefinition;
    }

    public BaseDatabaseHelper(DatabaseDefinition databaseDefinition) {
        this.databaseDefinition = databaseDefinition;
    }

    private void executeSqlScript(DatabaseWrapper databaseWrapper, String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(FlowManager.getContext().getAssets().open("migrations/" + getDatabaseDefinition().getDatabaseName() + Operator.Operation.DIVISION + str)));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String strTrim = line.trim();
                boolean zEndsWith = strTrim.endsWith(";");
                if (!strTrim.startsWith("--")) {
                    if (zEndsWith) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1);
                    }
                    stringBuffer.append(" ");
                    stringBuffer.append(strTrim);
                    if (zEndsWith) {
                        databaseWrapper.execSQL(stringBuffer.toString());
                        stringBuffer = new StringBuffer();
                    }
                }
            }
            String string = stringBuffer.toString();
            if (string.trim().length() > 0) {
                databaseWrapper.execSQL(string);
            }
        } catch (IOException e) {
            FlowLog.log(FlowLog.Level.E, "Failed to execute " + str, e);
        }
    }

    protected void executeMigrations(DatabaseWrapper databaseWrapper, int i, int i2) {
        try {
            List<String> listAsList = Arrays.asList(FlowManager.getContext().getAssets().list("migrations/" + this.databaseDefinition.getDatabaseName()));
            Collections.sort(listAsList, new NaturalOrderComparator());
            HashMap map = new HashMap();
            for (String str : listAsList) {
                try {
                    Integer numValueOf = Integer.valueOf(str.replace(".sql", ""));
                    List arrayList = (List) map.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(numValueOf, arrayList);
                    }
                    arrayList.add(str);
                } catch (NumberFormatException e) {
                    FlowLog.log(FlowLog.Level.W, "Skipping invalidly named file: " + str, e);
                }
            }
            Map migrations = this.databaseDefinition.getMigrations();
            try {
                databaseWrapper.beginTransaction();
                for (int i3 = i + 1; i3 <= i2; i3++) {
                    List<String> list = (List) map.get(Integer.valueOf(i3));
                    if (list != null) {
                        for (String str2 : list) {
                            executeSqlScript(databaseWrapper, str2);
                            FlowLog.log(FlowLog.Level.I, str2 + " executed successfully.");
                        }
                    }
                    List<Migration> list2 = (List) migrations.get(Integer.valueOf(i3));
                    if (list2 != null) {
                        for (Migration migration : list2) {
                            migration.onPreMigrate();
                            migration.migrate(databaseWrapper);
                            migration.onPostMigrate();
                            FlowLog.log(FlowLog.Level.I, migration.getClass() + " executed successfully.");
                        }
                    }
                }
                databaseWrapper.setTransactionSuccessful();
            } finally {
                databaseWrapper.endTransaction();
            }
        } catch (IOException e2) {
            FlowLog.log(FlowLog.Level.E, "Failed to execute migrations.", e2);
        }
    }

    protected void executeTableCreations(DatabaseWrapper databaseWrapper) {
        try {
            databaseWrapper.beginTransaction();
            for (ModelAdapter modelAdapter : this.databaseDefinition.getModelAdapters()) {
                if (modelAdapter.createWithDatabase()) {
                    try {
                        databaseWrapper.execSQL(modelAdapter.getCreationQuery());
                    } catch (SQLiteException e) {
                        FlowLog.logError(e);
                    }
                }
            }
            databaseWrapper.setTransactionSuccessful();
            databaseWrapper.endTransaction();
        } catch (Throwable th) {
            databaseWrapper.endTransaction();
            throw th;
        }
    }

    protected void executeViewCreations(DatabaseWrapper databaseWrapper) {
        try {
            databaseWrapper.beginTransaction();
            for (ModelViewAdapter modelViewAdapter : this.databaseDefinition.getModelViewAdapters()) {
                try {
                    databaseWrapper.execSQL(new QueryBuilder().append("CREATE VIEW IF NOT EXISTS").appendSpaceSeparated(modelViewAdapter.getViewName()).append("AS ").append(modelViewAdapter.getCreationQuery()).getQuery());
                } catch (SQLiteException e) {
                    FlowLog.logError(e);
                }
            }
            databaseWrapper.setTransactionSuccessful();
            databaseWrapper.endTransaction();
        } catch (Throwable th) {
            databaseWrapper.endTransaction();
            throw th;
        }
    }

    public void onCreate(DatabaseWrapper databaseWrapper) {
        checkForeignKeySupport(databaseWrapper);
        executeTableCreations(databaseWrapper);
        executeMigrations(databaseWrapper, -1, databaseWrapper.getVersion());
        executeViewCreations(databaseWrapper);
    }

    public void onDowngrade(DatabaseWrapper databaseWrapper, int i, int i2) {
        checkForeignKeySupport(databaseWrapper);
    }

    public void onOpen(DatabaseWrapper databaseWrapper) {
        checkForeignKeySupport(databaseWrapper);
    }

    public void onUpgrade(DatabaseWrapper databaseWrapper, int i, int i2) {
        checkForeignKeySupport(databaseWrapper);
        executeTableCreations(databaseWrapper);
        executeMigrations(databaseWrapper, i, i2);
        executeViewCreations(databaseWrapper);
    }
}
