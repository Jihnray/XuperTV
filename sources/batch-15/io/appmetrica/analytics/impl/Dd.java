package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Dd implements Consumer {
    public final Tg a;
    public final H0 b;
    public final Md c;

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final void consume(String str) {
        Tg tg = this.a;
        H0 h0 = this.b;
        String str2 = h0.a;
        String str3 = h0.b;
        Integer numValueOf = Integer.valueOf(h0.d);
        H0 h1 = this.b;
        Q3 q3 = new Q3(str2, str3, numValueOf, h1.e, h1.c);
        Md md = this.c;
        cb cbVar = md.b;
        G0 g0 = md.a;
        String str4 = g0.c;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(g0.f.a);
        Set set = x9.a;
        Bundle bundle = new Bundle();
        bundle.putString("payload_crash_id", str4);
        N3 n3 = new N3("", "", cbVar.a, orCreatePublicLogger);
        if (str != null) {
            n3.f(str);
        }
        n3.m = bundle;
        n3.c = md.a.f.f;
        tg.a(q3, n3, new q4(new am(), new p4(), null));
    }

    public Dd(Tg tg, H0 h0, Md md) {
        this.a = tg;
        this.b = h0;
        this.c = md;
    }
}
