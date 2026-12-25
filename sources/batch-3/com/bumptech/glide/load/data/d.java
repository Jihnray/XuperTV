package com.bumptech.glide.load.data;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface d<T> {

    public interface a<T> {
        void c(Exception exc);

        void e(T t);
    }

    Class<T> a();

    void b();

    void cancel();

    void d(com.bumptech.glide.h hVar, a<? super T> aVar);

    k1.a getDataSource();
}
