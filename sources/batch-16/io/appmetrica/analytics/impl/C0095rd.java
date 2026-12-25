package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0095rd extends kotlin.jvm.internal.l implements ee.l {
    public final /* synthetic */ gb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0095rd(gb gbVar) {
        super(1);
        this.a = gbVar;
    }

    public final Object invoke(Object obj) {
        Zc zc = (Zc) ((Map.Entry) obj).getValue();
        return zc.b.parse(this.a);
    }
}
