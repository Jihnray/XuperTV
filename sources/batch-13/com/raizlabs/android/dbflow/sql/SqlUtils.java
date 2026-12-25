package com.raizlabs.android.dbflow.sql;

import android.content.ContentValues;
import android.database.ContentObserver;
import android.net.Uri;
import com.raizlabs.android.dbflow.StringUtils;
import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.runtime.NotifyDistributor;
import com.raizlabs.android.dbflow.sql.language.NameAlias;
import com.raizlabs.android.dbflow.sql.language.Operator;
import com.raizlabs.android.dbflow.sql.language.OperatorGroup;
import com.raizlabs.android.dbflow.sql.language.SQLOperator;
import com.raizlabs.android.dbflow.structure.BaseModel;
import com.raizlabs.android.dbflow.structure.ModelAdapter;
import com.raizlabs.android.dbflow.structure.database.DatabaseStatement;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SqlUtils {
    public static final String TABLE_QUERY_PARAM = "tableName";
    private static final char[] hexArray = "0123456789ABCDEF".toCharArray();

    public static String byteArrayToHexString(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = hexArray;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    public static void dropIndex(DatabaseWrapper databaseWrapper, String str) {
        databaseWrapper.execSQL(new QueryBuilder("DROP INDEX IF EXISTS ").append(QueryBuilder.quoteIfNeeded(str)).getQuery());
    }

    public static void dropTrigger(Class<?> cls, String str) {
        FlowManager.getDatabaseForTable(cls).getWritableDatabase().execSQL(new QueryBuilder("DROP TRIGGER IF EXISTS ").append(str).getQuery());
    }

    public static Uri getNotificationUri(String str, Class<?> cls, BaseModel.Action action, Iterable<SQLOperator> iterable) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("dbflow").authority(str).appendQueryParameter(TABLE_QUERY_PARAM, FlowManager.getTableName(cls));
        if (action != null) {
            builderAppendQueryParameter.fragment(action.name());
        }
        if (iterable != null) {
            for (SQLOperator sQLOperator : iterable) {
                builderAppendQueryParameter.appendQueryParameter(Uri.encode(sQLOperator.columnName()), Uri.encode(String.valueOf(sQLOperator.value())));
            }
        }
        return builderAppendQueryParameter.build();
    }

    @Deprecated
    public static void notifyModelChanged(String str, Class<?> cls, BaseModel.Action action, Iterable<SQLOperator> iterable) {
        FlowManager.getContext().getContentResolver().notifyChange(getNotificationUri(str, cls, action, iterable), (ContentObserver) null, true);
    }

    public static void addContentValues(ContentValues contentValues, OperatorGroup operatorGroup) {
        Iterator<Map.Entry<String, Object>> it = contentValues.valueSet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            operatorGroup.and(Operator.op(new NameAlias.Builder(key).build()).is(contentValues.get(key)));
        }
    }

    public static double doubleForQuery(DatabaseWrapper databaseWrapper, String str) {
        DatabaseStatement databaseStatementCompileStatement = databaseWrapper.compileStatement(str);
        try {
            return databaseStatementCompileStatement.simpleQueryForLong();
        } finally {
            databaseStatementCompileStatement.close();
        }
    }

    public static String getContentValuesKey(ContentValues contentValues, String str) {
        String strQuoteIfNeeded = QueryBuilder.quoteIfNeeded(str);
        if (contentValues.containsKey(strQuoteIfNeeded)) {
            return strQuoteIfNeeded;
        }
        String strStripQuotes = QueryBuilder.stripQuotes(str);
        if (contentValues.containsKey(strStripQuotes)) {
            return strStripQuotes;
        }
        throw new IllegalArgumentException("Could not find the specified key in the Content Values object.");
    }

    public static long longForQuery(DatabaseWrapper databaseWrapper, String str) {
        DatabaseStatement databaseStatementCompileStatement = databaseWrapper.compileStatement(str);
        try {
            return databaseStatementCompileStatement.simpleQueryForLong();
        } finally {
            databaseStatementCompileStatement.close();
        }
    }

    @Deprecated
    public static <TModel> void notifyTableChanged(Class<TModel> cls, BaseModel.Action action) {
        NotifyDistributor.get().notifyTableChanged(cls, action);
    }

    public static void dropIndex(Class<?> cls, String str) {
        dropIndex(FlowManager.getDatabaseForTable(cls).getWritableDatabase(), str);
    }

    public static void dropTrigger(DatabaseWrapper databaseWrapper, String str) {
        databaseWrapper.execSQL(new QueryBuilder("DROP TRIGGER IF EXISTS ").append(str).getQuery());
    }

    @Deprecated
    public static <TModel> void notifyModelChanged(TModel tmodel, ModelAdapter<TModel> modelAdapter, BaseModel.Action action) {
        NotifyDistributor.get().notifyModelChanged(tmodel, modelAdapter, action);
    }

    public static Uri getNotificationUri(String str, Class<?> cls, BaseModel.Action action, SQLOperator[] sQLOperatorArr) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("dbflow").authority(str).appendQueryParameter(TABLE_QUERY_PARAM, FlowManager.getTableName(cls));
        if (action != null) {
            builderAppendQueryParameter.fragment(action.name());
        }
        if (sQLOperatorArr != null && sQLOperatorArr.length > 0) {
            for (SQLOperator sQLOperator : sQLOperatorArr) {
                if (sQLOperator != null) {
                    builderAppendQueryParameter.appendQueryParameter(Uri.encode(sQLOperator.columnName()), Uri.encode(String.valueOf(sQLOperator.value())));
                }
            }
        }
        return builderAppendQueryParameter.build();
    }

    public static Uri getNotificationUri(String str, Class<?> cls, BaseModel.Action action, String str2, Object obj) {
        return getNotificationUri(str, cls, action, new SQLOperator[]{StringUtils.isNotNullOrEmpty(str2) ? Operator.op(new NameAlias.Builder(str2).build()).value(obj) : null});
    }

    public static Uri getNotificationUri(String str, Class<?> cls, BaseModel.Action action) {
        return getNotificationUri(str, cls, action, "", null);
    }
}
