package com.raizlabs.android.dbflow.sql.queriable;

import com.raizlabs.android.dbflow.structure.database.FlowCursor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SingleModelLoader<TModel> extends ModelLoader<TModel, TModel> {
    public TModel convertToData(FlowCursor flowCursor, TModel tmodel, boolean z) {
        if (!z || flowCursor.moveToFirst()) {
            if (tmodel == null) {
                tmodel = getInstanceAdapter().newInstance();
            }
            getInstanceAdapter().loadFromCursor(flowCursor, tmodel);
        }
        return tmodel;
    }

    public SingleModelLoader(Class<TModel> cls) {
        super(cls);
    }

    @Override // com.raizlabs.android.dbflow.sql.queriable.ModelLoader
    public TModel convertToData(FlowCursor flowCursor, TModel tmodel) {
        return convertToData(flowCursor, tmodel, true);
    }
}
