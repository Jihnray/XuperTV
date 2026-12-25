package com.raizlabs.android.dbflow.sql.queriable;

import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;
import com.raizlabs.android.dbflow.structure.database.FlowCursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ListModelLoader<TModel> extends ModelLoader<TModel, List<TModel>> {
    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> convertToData(FlowCursor flowCursor, List<TModel> list) {
        if (list == null) {
            list = new ArrayList<>();
        } else {
            list.clear();
        }
        if (flowCursor.moveToFirst()) {
            do {
                TModel tmodelNewInstance = getInstanceAdapter().newInstance();
                getInstanceAdapter().loadFromCursor(flowCursor, tmodelNewInstance);
                list.add(tmodelNewInstance);
            } while (flowCursor.moveToNext());
        }
        return list;
    }

    public ListModelLoader(Class<TModel> cls) {
        super(cls);
    }

    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> load(String str) {
        return (List) super.load(str);
    }

    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> load(String str, List<TModel> list) {
        return (List) super.load(str, list);
    }

    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> load(DatabaseWrapper databaseWrapper, String str) {
        return (List) super.load(databaseWrapper, str);
    }

    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> load(DatabaseWrapper databaseWrapper, String str, List<TModel> list) {
        return (List) super.load(databaseWrapper, str, list);
    }

    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> load(FlowCursor flowCursor) {
        return (List) super.load(flowCursor);
    }

    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public List<TModel> load(FlowCursor flowCursor, List<TModel> list) {
        if (list == null) {
            list = new ArrayList<>();
        } else {
            list.clear();
        }
        return (List) super.load(flowCursor, list);
    }
}
