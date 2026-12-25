package com.raizlabs.android.dbflow.sql.queriable;

import com.raizlabs.android.dbflow.structure.database.FlowCursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SingleKeyCacheableListModelLoader<TModel> extends CacheableListModelLoader<TModel> {
    @Override // com.raizlabs.android.dbflow.sql.queriable.CacheableListModelLoader, com.raizlabs.android.dbflow.sql.queriable.ListModelLoader, com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> convertToData(FlowCursor flowCursor, List<TModel> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (flowCursor.moveToFirst()) {
            do {
                Object cachingColumnValueFromCursor = getModelAdapter().getCachingColumnValueFromCursor(flowCursor);
                TModel tmodel = getModelCache().get(cachingColumnValueFromCursor);
                if (tmodel != null) {
                    getModelAdapter().reloadRelationships(tmodel, flowCursor);
                    list.add(tmodel);
                } else {
                    TModel tmodelNewInstance = getModelAdapter().newInstance();
                    getModelAdapter().loadFromCursor(flowCursor, tmodelNewInstance);
                    getModelCache().addModel(cachingColumnValueFromCursor, tmodelNewInstance);
                    list.add(tmodelNewInstance);
                }
            } while (flowCursor.moveToNext());
        }
        return list;
    }

    public SingleKeyCacheableListModelLoader(Class<TModel> cls) {
        super(cls);
    }
}
