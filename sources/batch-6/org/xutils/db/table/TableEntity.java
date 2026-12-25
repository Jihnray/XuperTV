package org.xutils.db.table;

import android.database.Cursor;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.db.annotation.Table;
import org.xutils.db.sqlite.SqlInfoBuilder;
import org.xutils.ex.DbException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TableEntity<T> {
    private final LinkedHashMap<String, ColumnEntity> columnMap;
    private final Constructor<T> constructor;
    private final DbManager db;
    private final Class<T> entityType;
    private ColumnEntity id;
    private final String name;
    private final String onCreated;
    private volatile Boolean tableCheckedStatus;

    public boolean tableIsExists() {
        return tableIsExists(false);
    }

    public T createEntity() {
        return this.constructor.newInstance(new Object[0]);
    }

    public void createTableIfNotExists() {
        if (this.tableCheckedStatus == null || !this.tableCheckedStatus.booleanValue()) {
            synchronized (this.entityType) {
                if (!tableIsExists(true)) {
                    this.db.execNonQuery(SqlInfoBuilder.buildCreateTableSqlInfo(this));
                    this.tableCheckedStatus = Boolean.TRUE;
                    if (!TextUtils.isEmpty(this.onCreated)) {
                        this.db.execNonQuery(this.onCreated);
                    }
                    DbManager.TableCreateListener tableCreateListener = this.db.getDaoConfig().getTableCreateListener();
                    if (tableCreateListener != null) {
                        try {
                            tableCreateListener.onTableCreated(this.db, this);
                        } catch (Throwable th) {
                            LogUtil.e(th.getMessage(), th);
                        }
                    }
                }
            }
        }
    }

    public LinkedHashMap<String, ColumnEntity> getColumnMap() {
        return this.columnMap;
    }

    public DbManager getDb() {
        return this.db;
    }

    public Class<T> getEntityType() {
        return this.entityType;
    }

    public ColumnEntity getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getOnCreated() {
        return this.onCreated;
    }

    public boolean tableIsExists(boolean z) {
        if (this.tableCheckedStatus != null && (this.tableCheckedStatus.booleanValue() || !z)) {
            return this.tableCheckedStatus.booleanValue();
        }
        Cursor cursorExecQuery = this.db.execQuery("SELECT COUNT(*) AS c FROM sqlite_master WHERE type='table' AND name='" + this.name + "'");
        if (cursorExecQuery != null) {
            try {
                if (cursorExecQuery.moveToNext() && cursorExecQuery.getInt(0) > 0) {
                    this.tableCheckedStatus = Boolean.TRUE;
                    boolean zBooleanValue = this.tableCheckedStatus.booleanValue();
                    IOUtil.closeQuietly(cursorExecQuery);
                    return zBooleanValue;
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
        this.tableCheckedStatus = Boolean.FALSE;
        return this.tableCheckedStatus.booleanValue();
    }

    public String toString() {
        return this.name;
    }

    TableEntity(DbManager dbManager, Class<T> cls) throws DbException {
        this.db = dbManager;
        this.entityType = cls;
        Table table = (Table) cls.getAnnotation(Table.class);
        if (table != null) {
            this.name = table.name();
            this.onCreated = table.onCreated();
            try {
                Constructor<T> constructor = cls.getConstructor(new Class[0]);
                this.constructor = constructor;
                constructor.setAccessible(true);
                LinkedHashMap<String, ColumnEntity> linkedHashMapB = a.b(cls);
                this.columnMap = linkedHashMapB;
                for (ColumnEntity columnEntity : linkedHashMapB.values()) {
                    if (columnEntity.isId()) {
                        this.id = columnEntity;
                        return;
                    }
                }
                return;
            } catch (Throwable unused) {
                throw new DbException("missing no-argument constructor for the table: " + this.name);
            }
        }
        throw new DbException("missing @Table on " + cls.getName());
    }

    void setTableCheckedStatus(boolean z) {
        this.tableCheckedStatus = Boolean.valueOf(z);
    }
}
