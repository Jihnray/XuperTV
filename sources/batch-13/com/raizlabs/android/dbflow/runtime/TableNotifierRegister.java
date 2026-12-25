package com.raizlabs.android.dbflow.runtime;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface TableNotifierRegister {
    boolean isSubscribed();

    <T> void register(Class<T> cls);

    void setListener(OnTableChangedListener onTableChangedListener);

    <T> void unregister(Class<T> cls);

    void unregisterAll();
}
