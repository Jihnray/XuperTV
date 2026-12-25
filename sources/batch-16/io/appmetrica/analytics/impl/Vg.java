package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Vg {
    public final Context a;
    public final bl b;
    public final ob c = new ob();
    public final C0066q4 d = new C0066q4(new am(), new C0044p4(), null);
    public final Consumer e;

    public static final void a(cb cbVar, e6 e6Var, Vg vg, kb kbVar) {
        String str = kbVar.h;
        Q3 q3 = new Q3(str, kbVar.e, kbVar.f, kbVar.g, kbVar.i);
        String str2 = kbVar.b;
        byte[] bArr = kbVar.a;
        int i = kbVar.c;
        HashMap map = kbVar.d;
        String str3 = kbVar.j;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(str);
        Set set = AbstractC0226x9.a;
        N3 n3 = new N3(bArr, str2, cbVar.a, orCreatePublicLogger);
        n3.q = map;
        ((Q5) n3).g = i;
        ((Q5) n3).c = str3;
        ((Tg) e6Var).a(q3, n3, vg.d);
    }

    public Vg(Context context, final e6 e6Var, final cb cbVar, bl blVar) {
        this.a = context;
        this.b = blVar;
        this.e = new Consumer() { // from class: io.appmetrica.analytics.impl.yp
            public final void consume(Object obj) {
                Vg.a(cbVar, e6Var, this, (kb) obj);
            }
        };
    }
}
