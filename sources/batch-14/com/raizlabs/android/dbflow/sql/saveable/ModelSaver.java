package com.raizlabs.android.dbflow.sql.saveable;

import android.content.ContentValues;
import com.raizlabs.android.dbflow.annotation.ConflictAction;
import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.runtime.NotifyDistributor;
import com.raizlabs.android.dbflow.structure.BaseModel;
import com.raizlabs.android.dbflow.structure.ModelAdapter;
import com.raizlabs.android.dbflow.structure.database.DatabaseStatement;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ModelSaver<TModel> {
    public static final int INSERT_FAILED = -1;
    private ModelAdapter<TModel> modelAdapter;

    public synchronized boolean delete(TModel tmodel) {
        return delete(tmodel, this.modelAdapter.getDeleteStatement(), getWritableDatabase());
    }

    public synchronized long insert(TModel tmodel) {
        return insert(tmodel, this.modelAdapter.getInsertStatement(), getWritableDatabase());
    }

    public synchronized boolean save(TModel tmodel) {
        return save(tmodel, getWritableDatabase(), this.modelAdapter.getInsertStatement(), this.modelAdapter.getUpdateStatement());
    }

    public synchronized boolean update(TModel tmodel) {
        return update(tmodel, getWritableDatabase(), this.modelAdapter.getUpdateStatement());
    }

    public synchronized boolean delete(TModel tmodel, DatabaseWrapper databaseWrapper) {
        boolean zDelete;
        DatabaseStatement deleteStatement = this.modelAdapter.getDeleteStatement(databaseWrapper);
        try {
            zDelete = delete(tmodel, deleteStatement, databaseWrapper);
            deleteStatement.close();
        } catch (Throwable th) {
            deleteStatement.close();
            throw th;
        }
        return zDelete;
    }

    public ModelAdapter<TModel> getModelAdapter() {
        return this.modelAdapter;
    }

    protected DatabaseWrapper getWritableDatabase() {
        return FlowManager.getDatabaseForTable(this.modelAdapter.getModelClass()).getWritableDatabase();
    }

    public synchronized long insert(TModel tmodel, DatabaseWrapper databaseWrapper) {
        long jInsert;
        DatabaseStatement insertStatement = this.modelAdapter.getInsertStatement(databaseWrapper);
        try {
            jInsert = insert(tmodel, insertStatement, databaseWrapper);
            insertStatement.close();
        } catch (Throwable th) {
            insertStatement.close();
            throw th;
        }
        return jInsert;
    }

    public void setModelAdapter(ModelAdapter<TModel> modelAdapter) {
        this.modelAdapter = modelAdapter;
    }

    public synchronized boolean update(TModel tmodel, DatabaseWrapper databaseWrapper) {
        boolean zUpdate;
        DatabaseStatement updateStatement = this.modelAdapter.getUpdateStatement(databaseWrapper);
        try {
            zUpdate = update(tmodel, databaseWrapper, updateStatement);
            updateStatement.close();
        } catch (Throwable th) {
            updateStatement.close();
            throw th;
        }
        return zUpdate;
    }

    public synchronized boolean save(TModel tmodel, DatabaseWrapper databaseWrapper) {
        boolean zExists;
        zExists = getModelAdapter().exists(tmodel, databaseWrapper);
        if (zExists) {
            zExists = update(tmodel, databaseWrapper);
        }
        if (!zExists) {
            zExists = insert(tmodel, databaseWrapper) > -1;
        }
        if (zExists) {
            NotifyDistributor.get().notifyModelChanged(tmodel, getModelAdapter(), BaseModel.Action.SAVE);
        }
        return zExists;
    }

    public synchronized boolean delete(TModel tmodel, DatabaseStatement databaseStatement, DatabaseWrapper databaseWrapper) {
        boolean z;
        this.modelAdapter.deleteForeignKeys(tmodel, databaseWrapper);
        this.modelAdapter.bindToDeleteStatement(databaseStatement, tmodel);
        z = databaseStatement.executeUpdateDelete() != 0;
        if (z) {
            NotifyDistributor.get().notifyModelChanged(tmodel, this.modelAdapter, BaseModel.Action.DELETE);
        }
        this.modelAdapter.updateAutoIncrement(tmodel, 0);
        return z;
    }

    public synchronized long insert(TModel tmodel, DatabaseStatement databaseStatement, DatabaseWrapper databaseWrapper) {
        long jExecuteInsert;
        this.modelAdapter.saveForeignKeys(tmodel, databaseWrapper);
        this.modelAdapter.bindToInsertStatement(databaseStatement, tmodel);
        jExecuteInsert = databaseStatement.executeInsert();
        if (jExecuteInsert > -1) {
            this.modelAdapter.updateAutoIncrement(tmodel, Long.valueOf(jExecuteInsert));
            NotifyDistributor.get().notifyModelChanged(tmodel, this.modelAdapter, BaseModel.Action.INSERT);
        }
        return jExecuteInsert;
    }

    public synchronized boolean update(TModel tmodel, DatabaseWrapper databaseWrapper, DatabaseStatement databaseStatement) {
        boolean z;
        this.modelAdapter.saveForeignKeys(tmodel, databaseWrapper);
        this.modelAdapter.bindToUpdateStatement(databaseStatement, tmodel);
        z = databaseStatement.executeUpdateDelete() != 0;
        if (z) {
            NotifyDistributor.get().notifyModelChanged(tmodel, this.modelAdapter, BaseModel.Action.UPDATE);
        }
        return z;
    }

    public synchronized boolean save(TModel tmodel, DatabaseWrapper databaseWrapper, DatabaseStatement databaseStatement, DatabaseStatement databaseStatement2) {
        boolean zExists;
        zExists = this.modelAdapter.exists(tmodel, databaseWrapper);
        if (zExists) {
            zExists = update(tmodel, databaseWrapper, databaseStatement2);
        }
        if (!zExists) {
            zExists = insert(tmodel, databaseStatement, databaseWrapper) > -1;
        }
        if (zExists) {
            NotifyDistributor.get().notifyModelChanged(tmodel, this.modelAdapter, BaseModel.Action.SAVE);
        }
        return zExists;
    }

    @Deprecated
    public synchronized boolean update(TModel tmodel, DatabaseWrapper databaseWrapper, ContentValues contentValues) {
        boolean z;
        this.modelAdapter.saveForeignKeys(tmodel, databaseWrapper);
        this.modelAdapter.bindToContentValues(contentValues, tmodel);
        z = databaseWrapper.updateWithOnConflict(this.modelAdapter.getTableName(), contentValues, this.modelAdapter.getPrimaryConditionClause(tmodel).getQuery(), null, ConflictAction.getSQLiteDatabaseAlgorithmInt(this.modelAdapter.getUpdateOnConflictAction())) != 0;
        if (z) {
            NotifyDistributor.get().notifyModelChanged(tmodel, this.modelAdapter, BaseModel.Action.UPDATE);
        }
        return z;
    }

    @Deprecated
    public synchronized boolean save(TModel tmodel, DatabaseWrapper databaseWrapper, DatabaseStatement databaseStatement, ContentValues contentValues) {
        boolean zExists;
        zExists = this.modelAdapter.exists(tmodel, databaseWrapper);
        if (zExists) {
            zExists = update(tmodel, databaseWrapper, contentValues);
        }
        if (!zExists) {
            zExists = insert(tmodel, databaseStatement, databaseWrapper) > -1;
        }
        if (zExists) {
            NotifyDistributor.get().notifyModelChanged(tmodel, this.modelAdapter, BaseModel.Action.SAVE);
        }
        return zExists;
    }
}
