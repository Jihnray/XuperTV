package com.raizlabs.android.dbflow.structure.database;

import android.content.Context;
import com.raizlabs.android.dbflow.config.DatabaseDefinition;
import com.raizlabs.android.dbflow.config.FlowLog;
import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.structure.database.transaction.ITransaction;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DatabaseHelperDelegate extends BaseDatabaseHelper {
    public static final String TEMP_DB_NAME = "temp-";
    private final OpenHelper backupHelper;
    private DatabaseHelperListener databaseHelperListener;

    public static String getTempDbFileName(DatabaseDefinition databaseDefinition) {
        return TEMP_DB_NAME + databaseDefinition.getDatabaseName() + ".db";
    }

    public boolean isDatabaseIntegrityOk() {
        return isDatabaseIntegrityOk(getWritableDatabase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTempDbFileName() {
        return getTempDbFileName(getDatabaseDefinition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeDB(File file, InputStream inputStream) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                fileOutputStream.flush();
                fileOutputStream.close();
                inputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    public boolean isDatabaseIntegrityOk(DatabaseWrapper databaseWrapper) {
        boolean zRestoreBackUp;
        DatabaseStatement databaseStatementCompileStatement = null;
        try {
            databaseStatementCompileStatement = databaseWrapper.compileStatement("PRAGMA quick_check(1)");
            String strSimpleQueryForString = databaseStatementCompileStatement.simpleQueryForString();
            if (strSimpleQueryForString.equalsIgnoreCase("ok")) {
                zRestoreBackUp = true;
            } else {
                FlowLog.log(FlowLog.Level.E, "PRAGMA integrity_check on " + getDatabaseDefinition().getDatabaseName() + " returned: " + strSimpleQueryForString);
                zRestoreBackUp = getDatabaseDefinition().backupEnabled() ? restoreBackUp() : false;
            }
            databaseStatementCompileStatement.close();
            return zRestoreBackUp;
        } catch (Throwable th) {
            if (databaseStatementCompileStatement != null) {
                databaseStatementCompileStatement.close();
            }
            throw th;
        }
    }

    @Override // com.raizlabs.android.dbflow.structure.database.BaseDatabaseHelper
    public void onCreate(DatabaseWrapper databaseWrapper) {
        DatabaseHelperListener databaseHelperListener = this.databaseHelperListener;
        if (databaseHelperListener != null) {
            databaseHelperListener.onCreate(databaseWrapper);
        }
        super.onCreate(databaseWrapper);
    }

    @Override // com.raizlabs.android.dbflow.structure.database.BaseDatabaseHelper
    public void onDowngrade(DatabaseWrapper databaseWrapper, int i, int i2) {
        DatabaseHelperListener databaseHelperListener = this.databaseHelperListener;
        if (databaseHelperListener != null) {
            databaseHelperListener.onDowngrade(databaseWrapper, i, i2);
        }
        super.onDowngrade(databaseWrapper, i, i2);
    }

    @Override // com.raizlabs.android.dbflow.structure.database.BaseDatabaseHelper
    public void onOpen(DatabaseWrapper databaseWrapper) {
        DatabaseHelperListener databaseHelperListener = this.databaseHelperListener;
        if (databaseHelperListener != null) {
            databaseHelperListener.onOpen(databaseWrapper);
        }
        super.onOpen(databaseWrapper);
    }

    @Override // com.raizlabs.android.dbflow.structure.database.BaseDatabaseHelper
    public void onUpgrade(DatabaseWrapper databaseWrapper, int i, int i2) {
        DatabaseHelperListener databaseHelperListener = this.databaseHelperListener;
        if (databaseHelperListener != null) {
            databaseHelperListener.onUpgrade(databaseWrapper, i, i2);
        }
        super.onUpgrade(databaseWrapper, i, i2);
    }

    public void setDatabaseHelperListener(DatabaseHelperListener databaseHelperListener) {
        this.databaseHelperListener = databaseHelperListener;
    }

    public DatabaseHelperDelegate(DatabaseHelperListener databaseHelperListener, DatabaseDefinition databaseDefinition, OpenHelper openHelper) {
        super(databaseDefinition);
        this.databaseHelperListener = databaseHelperListener;
        this.backupHelper = openHelper;
    }

    public void backupDB() {
        if (getDatabaseDefinition().backupEnabled() && getDatabaseDefinition().areConsistencyChecksEnabled()) {
            getDatabaseDefinition().beginTransactionAsync(new ITransaction() { // from class: com.raizlabs.android.dbflow.structure.database.DatabaseHelperDelegate.1
                public void execute(DatabaseWrapper databaseWrapper) {
                    Context context = FlowManager.getContext();
                    File databasePath = context.getDatabasePath(DatabaseHelperDelegate.this.getTempDbFileName());
                    File databasePath2 = context.getDatabasePath("temp--2-" + DatabaseHelperDelegate.this.getDatabaseDefinition().getDatabaseFileName());
                    if (databasePath2.exists()) {
                        databasePath2.delete();
                    }
                    databasePath.renameTo(databasePath2);
                    if (databasePath.exists()) {
                        databasePath.delete();
                    }
                    File databasePath3 = context.getDatabasePath(DatabaseHelperDelegate.this.getDatabaseDefinition().getDatabaseFileName());
                    try {
                        databasePath.getParentFile().mkdirs();
                        DatabaseHelperDelegate.this.writeDB(databasePath, new FileInputStream(databasePath3));
                        databasePath2.delete();
                    } catch (Exception e) {
                        FlowLog.logError(e);
                    }
                }
            }).build().execute();
            return;
        }
        throw new IllegalStateException("Backups are not enabled for : " + getDatabaseDefinition().getDatabaseName() + ". Please consider adding both backupEnabled and consistency checks enabled to the Database annotation");
    }

    public DatabaseWrapper getWritableDatabase() {
        return getDatabaseDefinition().getWritableDatabase();
    }

    public void movePrepackagedDB(String str, String str2) {
        InputStream inputStreamOpen;
        OpenHelper openHelper;
        File databasePath = FlowManager.getContext().getDatabasePath(str);
        if (databasePath.exists()) {
            if (getDatabaseDefinition().areConsistencyChecksEnabled()) {
                if (getDatabaseDefinition().areConsistencyChecksEnabled() && isDatabaseIntegrityOk(getWritableDatabase())) {
                    return;
                }
            } else {
                return;
            }
        }
        databasePath.getParentFile().mkdirs();
        try {
            File databasePath2 = FlowManager.getContext().getDatabasePath(getTempDbFileName());
            if (databasePath2.exists() && (!getDatabaseDefinition().backupEnabled() || (getDatabaseDefinition().backupEnabled() && (openHelper = this.backupHelper) != null && isDatabaseIntegrityOk(openHelper.getDatabase())))) {
                inputStreamOpen = new FileInputStream(databasePath2);
            } else {
                inputStreamOpen = FlowManager.getContext().getAssets().open(str2);
            }
            writeDB(databasePath, inputStreamOpen);
        } catch (IOException e) {
            FlowLog.log(FlowLog.Level.W, "Failed to open file", e);
        }
    }

    public void performRestoreFromBackup() {
        movePrepackagedDB(getDatabaseDefinition().getDatabaseFileName(), getDatabaseDefinition().getDatabaseFileName());
        if (getDatabaseDefinition().backupEnabled()) {
            if (this.backupHelper != null) {
                restoreDatabase(getTempDbFileName(), getDatabaseDefinition().getDatabaseFileName());
                this.backupHelper.getDatabase();
                return;
            }
            throw new IllegalStateException("the passed backup helper was null, even though backup is enabled. Ensure that its passed in.");
        }
    }

    public boolean restoreBackUp() {
        File databasePath = FlowManager.getContext().getDatabasePath(TEMP_DB_NAME + getDatabaseDefinition().getDatabaseName());
        File databasePath2 = FlowManager.getContext().getDatabasePath(getDatabaseDefinition().getDatabaseName());
        if (databasePath2.delete()) {
            try {
                writeDB(databasePath2, new FileInputStream(databasePath));
            } catch (IOException e) {
                FlowLog.logError(e);
                return false;
            }
        } else {
            FlowLog.log(FlowLog.Level.E, "Failed to delete DB");
        }
        return true;
    }

    public void restoreDatabase(String str, String str2) {
        InputStream inputStreamOpen;
        OpenHelper openHelper;
        File databasePath = FlowManager.getContext().getDatabasePath(str);
        if (databasePath.exists()) {
            return;
        }
        databasePath.getParentFile().mkdirs();
        try {
            File databasePath2 = FlowManager.getContext().getDatabasePath(getDatabaseDefinition().getDatabaseFileName());
            if (databasePath2.exists() && getDatabaseDefinition().backupEnabled() && (openHelper = this.backupHelper) != null && isDatabaseIntegrityOk(openHelper.getDatabase())) {
                inputStreamOpen = new FileInputStream(databasePath2);
            } else {
                inputStreamOpen = FlowManager.getContext().getAssets().open(str2);
            }
            writeDB(databasePath, inputStreamOpen);
        } catch (IOException e) {
            FlowLog.logError(e);
        }
    }
}
