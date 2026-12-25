package com.raizlabs.android.dbflow.sql.saveable;

import com.raizlabs.android.dbflow.config.FlowLog;
import com.raizlabs.android.dbflow.runtime.NotifyDistributor;
import com.raizlabs.android.dbflow.structure.BaseModel;
import com.raizlabs.android.dbflow.structure.database.DatabaseStatement;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AutoIncrementModelSaver<TModel> extends ModelSaver<TModel> {
    @Override // com.raizlabs.android.dbflow.sql.saveable.ModelSaver
    public synchronized long insert(TModel tmodel) {
        return insert(tmodel, getWritableDatabase());
    }

    @Override // com.raizlabs.android.dbflow.sql.saveable.ModelSaver
    public synchronized long insert(TModel tmodel, DatabaseWrapper databaseWrapper) {
        long jExecuteInsert;
        boolean zHasAutoIncrement = getModelAdapter().hasAutoIncrement(tmodel);
        DatabaseStatement compiledStatement = zHasAutoIncrement ? getModelAdapter().getCompiledStatement(databaseWrapper) : getModelAdapter().getInsertStatement(databaseWrapper);
        try {
            getModelAdapter().saveForeignKeys(tmodel, databaseWrapper);
            if (zHasAutoIncrement) {
                getModelAdapter().bindToStatement(compiledStatement, tmodel);
            } else {
                getModelAdapter().bindToInsertStatement(compiledStatement, tmodel);
            }
            jExecuteInsert = compiledStatement.executeInsert();
            if (jExecuteInsert > -1) {
                getModelAdapter().updateAutoIncrement(tmodel, Long.valueOf(jExecuteInsert));
                NotifyDistributor.get().notifyModelChanged(tmodel, getModelAdapter(), BaseModel.Action.INSERT);
            }
            compiledStatement.close();
        } catch (Throwable th) {
            compiledStatement.close();
            throw th;
        }
        return jExecuteInsert;
    }

    @Override // com.raizlabs.android.dbflow.sql.saveable.ModelSaver
    public synchronized long insert(TModel tmodel, DatabaseStatement databaseStatement, DatabaseWrapper databaseWrapper) {
        if (!getModelAdapter().hasAutoIncrement(tmodel)) {
            return super.insert(tmodel, databaseStatement, databaseWrapper);
        }
        FlowLog.log(FlowLog.Level.W, "Ignoring insert statement " + databaseStatement + " since an autoincrement column specified in the insert.");
        return insert(tmodel, databaseWrapper);
    }
}
