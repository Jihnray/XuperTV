package io.appmetrica.analytics.coreapi.internal.data;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Converter<S, P> {
    P fromModel(S s);

    S toModel(P p);
}
