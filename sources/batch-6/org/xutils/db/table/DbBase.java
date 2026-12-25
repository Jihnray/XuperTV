package org.xutils.db.table;

import android.database.Cursor;
import java.util.HashMap;
import java.util.Iterator;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.ex.DbException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class DbBase implements DbManager {
    private final HashMap<Class<?>, TableEntity<?>> tableMap = new HashMap<>();

    public void dropDb() {
        Cursor cursorExecQuery = execQuery("SELECT name FROM sqlite_master WHERE type='table' AND name<>'sqlite_sequence'");
        if (cursorExecQuery != null) {
            while (cursorExecQuery.moveToNext()) {
                try {
                    try {
                        execNonQuery("DROP TABLE " + cursorExecQuery.getString(0));
                    } catch (Throwable th) {
                        LogUtil.e(th.getMessage(), th);
                    }
                } catch (Throwable th2) {
                    try {
                        throw new DbException(th2);
                    } catch (Throwable th3) {
                        IOUtil.closeQuietly(cursorExecQuery);
                        throw th3;
                    }
                }
            }
            synchronized (this.tableMap) {
                try {
                    Iterator<TableEntity<?>> it = this.tableMap.values().iterator();
                    while (it.hasNext()) {
                        it.next().setTableCheckedStatus(false);
                    }
                    this.tableMap.clear();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            IOUtil.closeQuietly(cursorExecQuery);
        }
    }

    public <T> TableEntity<T> getTable(Class<T> cls) {
        TableEntity<T> tableEntity;
        synchronized (this.tableMap) {
            tableEntity = (TableEntity) this.tableMap.get(cls);
            if (tableEntity == null) {
                try {
                    tableEntity = new TableEntity<>(this, cls);
                    this.tableMap.put(cls, tableEntity);
                } catch (DbException e) {
                    throw e;
                } catch (Throwable th) {
                    throw new DbException(th);
                }
            }
        }
        return tableEntity;
    }

    protected void removeTable(Class<?> cls) {
        synchronized (this.tableMap) {
            this.tableMap.remove(cls);
        }
    }

    public void addColumn(Class<?> cls, String str) throws DbException {
        TableEntity table = getTable(cls);
        ColumnEntity columnEntity = table.getColumnMap().get(str);
        if (columnEntity != null) {
            if (!table.tableIsExists()) {
                return;
            }
            execNonQuery("ALTER TABLE \"" + table.getName() + "\" ADD COLUMN \"" + columnEntity.getName() + "\" " + columnEntity.getColumnDbType() + " " + columnEntity.getProperty());
            return;
        }
        throw new DbException("the column(" + str + ") is not defined in table: " + table.getName());
    }

    public void dropTable(Class<?> cls) {
        TableEntity table = getTable(cls);
        if (!table.tableIsExists()) {
            return;
        }
        execNonQuery("DROP TABLE \"" + table.getName() + "\"");
        table.setTableCheckedStatus(false);
        removeTable(cls);
    }
}
