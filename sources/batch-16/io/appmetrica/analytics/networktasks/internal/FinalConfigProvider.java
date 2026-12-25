package io.appmetrica.analytics.networktasks.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FinalConfigProvider<T> implements ConfigProvider<T> {
    private final Object a;

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    public T getConfig() {
        return (T) this.a;
    }

    public FinalConfigProvider(T t) {
        this.a = t;
    }
}
