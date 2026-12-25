package io.appmetrica.analytics.coreapi.internal.control;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Toggle {
    boolean getActualState();

    void registerObserver(ToggleObserver toggleObserver, boolean z);

    void removeObserver(ToggleObserver toggleObserver);
}
