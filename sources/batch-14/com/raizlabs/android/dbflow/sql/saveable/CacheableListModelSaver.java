package com.raizlabs.android.dbflow.sql.saveable;

import com.raizlabs.android.dbflow.structure.ModelAdapter;
import com.raizlabs.android.dbflow.structure.database.DatabaseStatement;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;
import java.util.Collection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class CacheableListModelSaver<TModel> extends ListModelSaver<TModel> {
    @Override // com.raizlabs.android.dbflow.sql.saveable.ListModelSaver
    public synchronized void deleteAll(Collection<TModel> collection, DatabaseWrapper databaseWrapper) {
        if (collection.isEmpty()) {
            return;
        }
        ModelSaver<TModel> modelSaver = getModelSaver();
        for (TModel tmodel : collection) {
            if (modelSaver.delete(tmodel, databaseWrapper)) {
                getModelSaver().getModelAdapter().removeModelFromCache(tmodel);
            }
        }
    }

    @Override // com.raizlabs.android.dbflow.sql.saveable.ListModelSaver
    public synchronized void insertAll(Collection<TModel> collection, DatabaseWrapper databaseWrapper) {
        if (collection.isEmpty()) {
            return;
        }
        ModelSaver<TModel> modelSaver = getModelSaver();
        ModelAdapter<TModel> modelAdapter = modelSaver.getModelAdapter();
        DatabaseStatement insertStatement = modelAdapter.getInsertStatement(databaseWrapper);
        try {
            for (TModel tmodel : collection) {
                if (modelSaver.insert(tmodel, insertStatement, databaseWrapper) > 0) {
                    modelAdapter.storeModelInCache(tmodel);
                }
            }
            insertStatement.close();
        } catch (Throwable th) {
            insertStatement.close();
            throw th;
        }
    }

    @Override // com.raizlabs.android.dbflow.sql.saveable.ListModelSaver
    public synchronized void saveAll(Collection<TModel> collection, DatabaseWrapper databaseWrapper) {
        if (collection.isEmpty()) {
            return;
        }
        ModelSaver<TModel> modelSaver = getModelSaver();
        ModelAdapter<TModel> modelAdapter = modelSaver.getModelAdapter();
        DatabaseStatement insertStatement = modelAdapter.getInsertStatement(databaseWrapper);
        DatabaseStatement updateStatement = modelAdapter.getUpdateStatement(databaseWrapper);
        try {
            for (TModel tmodel : collection) {
                if (modelSaver.save(tmodel, databaseWrapper, insertStatement, updateStatement)) {
                    modelAdapter.storeModelInCache(tmodel);
                }
            }
            updateStatement.close();
            insertStatement.close();
        } catch (Throwable th) {
            updateStatement.close();
            insertStatement.close();
            throw th;
        }
    }

    @Override // com.raizlabs.android.dbflow.sql.saveable.ListModelSaver
    public synchronized void updateAll(Collection<TModel> collection, DatabaseWrapper databaseWrapper) {
        if (collection.isEmpty()) {
            return;
        }
        ModelSaver<TModel> modelSaver = getModelSaver();
        ModelAdapter<TModel> modelAdapter = modelSaver.getModelAdapter();
        DatabaseStatement updateStatement = modelAdapter.getUpdateStatement(databaseWrapper);
        try {
            for (TModel tmodel : collection) {
                if (modelSaver.update(tmodel, databaseWrapper, updateStatement)) {
                    modelAdapter.storeModelInCache(tmodel);
                }
            }
            updateStatement.close();
        } catch (Throwable th) {
            updateStatement.close();
            throw th;
        }
    }

    public CacheableListModelSaver(ModelSaver<TModel> modelSaver) {
        super(modelSaver);
    }
}
