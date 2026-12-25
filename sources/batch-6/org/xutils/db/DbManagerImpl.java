package org.xutils.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.KeyValue;
import org.xutils.common.util.LogUtil;
import org.xutils.db.sqlite.SqlInfo;
import org.xutils.db.sqlite.SqlInfoBuilder;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.db.table.ColumnEntity;
import org.xutils.db.table.DbBase;
import org.xutils.db.table.DbModel;
import org.xutils.db.table.TableEntity;
import org.xutils.ex.DbException;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DbManagerImpl extends DbBase {
    private static final HashMap<DbManager.DaoConfig, DbManagerImpl> DAO_MAP = new HashMap<>();
    private boolean allowTransaction;
    private DbManager.DaoConfig daoConfig;
    private SQLiteDatabase database;

    public void delete(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                TableEntity table = getTable(list.get(0).getClass());
                if (!table.tableIsExists()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo((TableEntity<?>) table, it.next()));
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                if (!table2.tableIsExists()) {
                    return;
                } else {
                    execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo((TableEntity<?>) table2, obj));
                }
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public void execNonQuery(SqlInfo sqlInfo) {
        SQLiteStatement sQLiteStatementBuildStatement = null;
        try {
            sQLiteStatementBuildStatement = sqlInfo.buildStatement(this.database);
            sQLiteStatementBuildStatement.execute();
            try {
                sQLiteStatementBuildStatement.releaseReference();
            } catch (Throwable th) {
                LogUtil.e(th.getMessage(), th);
            }
        } catch (Throwable th2) {
            try {
                throw new DbException(th2);
            } catch (Throwable th3) {
                if (sQLiteStatementBuildStatement != null) {
                    try {
                        sQLiteStatementBuildStatement.releaseReference();
                    } catch (Throwable th4) {
                        LogUtil.e(th4.getMessage(), th4);
                    }
                }
                throw th3;
            }
        }
    }

    public Cursor execQuery(SqlInfo sqlInfo) throws DbException {
        try {
            return this.database.rawQuery(sqlInfo.getSql(), sqlInfo.getBindArgsAsStrArray());
        } catch (Throwable th) {
            throw new DbException(th);
        }
    }

    public int executeUpdateDelete(SqlInfo sqlInfo) {
        SQLiteStatement sQLiteStatementBuildStatement = null;
        try {
            sQLiteStatementBuildStatement = sqlInfo.buildStatement(this.database);
            int iExecuteUpdateDelete = sQLiteStatementBuildStatement.executeUpdateDelete();
            try {
                sQLiteStatementBuildStatement.releaseReference();
            } catch (Throwable th) {
                LogUtil.e(th.getMessage(), th);
            }
            return iExecuteUpdateDelete;
        } catch (Throwable th2) {
            try {
                throw new DbException(th2);
            } catch (Throwable th3) {
                if (sQLiteStatementBuildStatement != null) {
                    try {
                        sQLiteStatementBuildStatement.releaseReference();
                    } catch (Throwable th4) {
                        LogUtil.e(th4.getMessage(), th4);
                    }
                }
                throw th3;
            }
        }
    }

    public void update(Object obj, String... strArr) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                TableEntity table = getTable(list.get(0).getClass());
                if (!table.tableIsExists()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo((TableEntity<?>) table, it.next(), strArr));
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                if (!table2.tableIsExists()) {
                    return;
                } else {
                    execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo((TableEntity<?>) table2, obj, strArr));
                }
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    private void beginTransaction() {
        if (this.allowTransaction) {
            if (this.database.isWriteAheadLoggingEnabled()) {
                this.database.beginTransactionNonExclusive();
            } else {
                this.database.beginTransaction();
            }
        }
    }

    private void endTransaction() {
        if (this.allowTransaction) {
            this.database.endTransaction();
        }
    }

    public static synchronized DbManager getInstance(DbManager.DaoConfig daoConfig) {
        DbManagerImpl dbManagerImpl;
        if (daoConfig == null) {
            daoConfig = new DbManager.DaoConfig();
        }
        HashMap<DbManager.DaoConfig, DbManagerImpl> map = DAO_MAP;
        dbManagerImpl = map.get(daoConfig);
        if (dbManagerImpl == null) {
            dbManagerImpl = new DbManagerImpl(daoConfig);
            map.put(daoConfig, dbManagerImpl);
        } else {
            dbManagerImpl.daoConfig = daoConfig;
        }
        SQLiteDatabase sQLiteDatabase = dbManagerImpl.database;
        int version = sQLiteDatabase.getVersion();
        int dbVersion = daoConfig.getDbVersion();
        if (version != dbVersion) {
            if (version != 0) {
                DbManager.DbUpgradeListener dbUpgradeListener = daoConfig.getDbUpgradeListener();
                if (dbUpgradeListener != null) {
                    dbUpgradeListener.onUpgrade(dbManagerImpl, version, dbVersion);
                } else {
                    dbManagerImpl.dropDb();
                }
            }
            sQLiteDatabase.setVersion(dbVersion);
        }
        return dbManagerImpl;
    }

    private long getLastAutoIncrementId(String str) throws DbException {
        Cursor cursorExecQuery = execQuery("SELECT seq FROM sqlite_sequence WHERE name='" + str + "' LIMIT 1");
        long j = -1;
        if (cursorExecQuery != null) {
            try {
                j = cursorExecQuery.moveToNext() ? cursorExecQuery.getLong(0) : -1L;
                IOUtil.closeQuietly(cursorExecQuery);
            } catch (Throwable th) {
                try {
                    throw new DbException(th);
                } catch (Throwable th2) {
                    IOUtil.closeQuietly(cursorExecQuery);
                    throw th2;
                }
            }
        }
        return j;
    }

    private void setTransactionSuccessful() {
        if (this.allowTransaction) {
            this.database.setTransactionSuccessful();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        HashMap<DbManager.DaoConfig, DbManagerImpl> map = DAO_MAP;
        if (map.containsKey(this.daoConfig)) {
            map.remove(this.daoConfig);
            this.database.close();
        }
    }

    public List<DbModel> findDbModelAll(SqlInfo sqlInfo) throws DbException {
        ArrayList arrayList = new ArrayList();
        Cursor cursorExecQuery = execQuery(sqlInfo);
        if (cursorExecQuery != null) {
            while (cursorExecQuery.moveToNext()) {
                try {
                    arrayList.add(a.a(cursorExecQuery));
                } catch (Throwable th) {
                    try {
                        throw new DbException(th);
                    } catch (Throwable th2) {
                        IOUtil.closeQuietly(cursorExecQuery);
                        throw th2;
                    }
                }
            }
            IOUtil.closeQuietly(cursorExecQuery);
        }
        return arrayList;
    }

    public DbManager.DaoConfig getDaoConfig() {
        return this.daoConfig;
    }

    public SQLiteDatabase getDatabase() {
        return this.database;
    }

    private DbManagerImpl(DbManager.DaoConfig daoConfig) throws DbException {
        if (daoConfig != null) {
            this.daoConfig = daoConfig;
            this.allowTransaction = daoConfig.isAllowTransaction();
            try {
                this.database = openOrCreateDatabase(daoConfig);
                DbManager.DbOpenListener dbOpenListener = daoConfig.getDbOpenListener();
                if (dbOpenListener != null) {
                    dbOpenListener.onDbOpened(this);
                    return;
                }
                return;
            } catch (DbException e) {
                IOUtil.closeQuietly(this.database);
                throw e;
            } catch (Throwable th) {
                IOUtil.closeQuietly(this.database);
                throw new DbException(th.getMessage(), th);
            }
        }
        throw new IllegalArgumentException("daoConfig may not be null");
    }

    private SQLiteDatabase openOrCreateDatabase(DbManager.DaoConfig daoConfig) {
        File dbDir = daoConfig.getDbDir();
        if (dbDir != null && (dbDir.exists() || dbDir.mkdirs())) {
            return SQLiteDatabase.openOrCreateDatabase(new File(dbDir, daoConfig.getDbName()), (SQLiteDatabase.CursorFactory) null);
        }
        return x.app().openOrCreateDatabase(daoConfig.getDbName(), 0, null);
    }

    private boolean saveBindingIdWithoutTransaction(TableEntity<?> tableEntity, Object obj) throws DbException {
        ColumnEntity id = tableEntity.getId();
        if (id.isAutoId()) {
            execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(tableEntity, obj));
            long lastAutoIncrementId = getLastAutoIncrementId(tableEntity.getName());
            if (lastAutoIncrementId == -1) {
                return false;
            }
            id.setAutoIdValue(obj, lastAutoIncrementId);
            return true;
        }
        execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(tableEntity, obj));
        return true;
    }

    private void saveOrUpdateWithoutTransaction(TableEntity<?> tableEntity, Object obj) throws DbException {
        ColumnEntity id = tableEntity.getId();
        if (id.isAutoId()) {
            if (id.getColumnValue(obj) != null) {
                execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(tableEntity, obj, new String[0]));
                return;
            } else {
                saveBindingIdWithoutTransaction(tableEntity, obj);
                return;
            }
        }
        execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(tableEntity, obj));
    }

    public void deleteById(Class<?> cls, Object obj) {
        TableEntity table = getTable(cls);
        if (!table.tableIsExists()) {
            return;
        }
        try {
            beginTransaction();
            execNonQuery(SqlInfoBuilder.buildDeleteSqlInfoById(table, obj));
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public Cursor execQuery(String str) throws DbException {
        try {
            return this.database.rawQuery(str, null);
        } catch (Throwable th) {
            throw new DbException(th);
        }
    }

    public <T> List<T> findAll(Class<T> cls) {
        return selector(cls).findAll();
    }

    public <T> T findById(Class<T> cls, Object obj) {
        Cursor cursorExecQuery;
        TableEntity<T> table = getTable(cls);
        if (table.tableIsExists() && (cursorExecQuery = execQuery(Selector.from(table).where(table.getId().getName(), "=", obj).limit(1).toString())) != null) {
            try {
                if (cursorExecQuery.moveToNext()) {
                    T t = (T) a.b(table, cursorExecQuery);
                    IOUtil.closeQuietly(cursorExecQuery);
                    return t;
                }
                IOUtil.closeQuietly(cursorExecQuery);
            } catch (Throwable th) {
                try {
                    throw new DbException(th);
                } catch (Throwable th2) {
                    IOUtil.closeQuietly(cursorExecQuery);
                    throw th2;
                }
            }
        }
        return null;
    }

    public DbModel findDbModelFirst(SqlInfo sqlInfo) throws DbException {
        Cursor cursorExecQuery = execQuery(sqlInfo);
        if (cursorExecQuery != null) {
            try {
                if (cursorExecQuery.moveToNext()) {
                    DbModel dbModelA = a.a(cursorExecQuery);
                    IOUtil.closeQuietly(cursorExecQuery);
                    return dbModelA;
                }
                IOUtil.closeQuietly(cursorExecQuery);
                return null;
            } catch (Throwable th) {
                try {
                    throw new DbException(th);
                } catch (Throwable th2) {
                    IOUtil.closeQuietly(cursorExecQuery);
                    throw th2;
                }
            }
        }
        return null;
    }

    public <T> T findFirst(Class<T> cls) {
        return selector(cls).findFirst();
    }

    public void replace(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                TableEntity table = getTable(list.get(0).getClass());
                table.createTableIfNotExists();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table, it.next()));
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table2, obj));
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public void save(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                TableEntity table = getTable(list.get(0).getClass());
                table.createTableIfNotExists();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table, it.next()));
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table2, obj));
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public boolean saveBindingId(Object obj) {
        boolean zSaveBindingIdWithoutTransaction;
        try {
            beginTransaction();
            if (obj instanceof List) {
                List list = (List) obj;
                zSaveBindingIdWithoutTransaction = false;
                if (list.isEmpty()) {
                    endTransaction();
                    return false;
                }
                TableEntity<?> table = getTable(list.get(0).getClass());
                table.createTableIfNotExists();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!saveBindingIdWithoutTransaction(table, it.next())) {
                        throw new DbException("saveBindingId error, transaction will not commit!");
                    }
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                zSaveBindingIdWithoutTransaction = saveBindingIdWithoutTransaction(table2, obj);
            }
            setTransactionSuccessful();
            endTransaction();
            return zSaveBindingIdWithoutTransaction;
        } catch (Throwable th) {
            endTransaction();
            throw th;
        }
    }

    public void saveOrUpdate(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                TableEntity<?> table = getTable(list.get(0).getClass());
                table.createTableIfNotExists();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    saveOrUpdateWithoutTransaction(table, it.next());
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                saveOrUpdateWithoutTransaction(table2, obj);
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public <T> Selector<T> selector(Class<T> cls) {
        return Selector.from(getTable(cls));
    }

    public void execNonQuery(String str) throws DbException {
        try {
            this.database.execSQL(str);
        } catch (Throwable th) {
            throw new DbException(th);
        }
    }

    public int executeUpdateDelete(String str) {
        SQLiteStatement sQLiteStatementCompileStatement = null;
        try {
            sQLiteStatementCompileStatement = this.database.compileStatement(str);
            int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete();
            try {
                sQLiteStatementCompileStatement.releaseReference();
            } catch (Throwable th) {
                LogUtil.e(th.getMessage(), th);
            }
            return iExecuteUpdateDelete;
        } catch (Throwable th2) {
            try {
                throw new DbException(th2);
            } catch (Throwable th3) {
                if (sQLiteStatementCompileStatement != null) {
                    try {
                        sQLiteStatementCompileStatement.releaseReference();
                    } catch (Throwable th4) {
                        LogUtil.e(th4.getMessage(), th4);
                    }
                }
                throw th3;
            }
        }
    }

    public void delete(Class<?> cls) {
        delete(cls, null);
    }

    public int update(Class<?> cls, WhereBuilder whereBuilder, KeyValue... keyValueArr) {
        TableEntity table = getTable(cls);
        if (!table.tableIsExists()) {
            return 0;
        }
        try {
            beginTransaction();
            int iExecuteUpdateDelete = executeUpdateDelete(SqlInfoBuilder.buildUpdateSqlInfo((TableEntity<?>) table, whereBuilder, keyValueArr));
            setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            endTransaction();
        }
    }

    public int delete(Class<?> cls, WhereBuilder whereBuilder) {
        TableEntity table = getTable(cls);
        if (!table.tableIsExists()) {
            return 0;
        }
        try {
            beginTransaction();
            int iExecuteUpdateDelete = executeUpdateDelete(SqlInfoBuilder.buildDeleteSqlInfo((TableEntity<?>) table, whereBuilder));
            setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            endTransaction();
        }
    }
}
