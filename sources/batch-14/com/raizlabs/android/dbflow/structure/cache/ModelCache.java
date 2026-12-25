package com.raizlabs.android.dbflow.structure.cache;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ModelCache<TModel, CacheClass> {
    private CacheClass cache;

    public abstract void addModel(Object obj, TModel tmodel);

    public abstract void clear();

    public abstract TModel get(Object obj);

    public abstract TModel removeModel(Object obj);

    public abstract void setCacheSize(int i);

    public CacheClass getCache() {
        return this.cache;
    }

    public ModelCache(CacheClass cacheclass) {
        this.cache = cacheclass;
    }
}
