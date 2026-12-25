package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mg {
    public final HashSet a = new HashSet();
    public C0031og b;
    public boolean c;
    public final xo d;
    public final Context e;

    public final void a() {
        if (this.c) {
            return;
        }
        Context context = this.e;
        Pa paA = C0208wg.a(context, C0026oa.I.d.a());
        InterfaceC0138tg interfaceC0138tg = (InterfaceC0138tg) new fg(this, new C0208wg(paA), new Aa(context), new C0232xg(context)).f.getValue();
        try {
            paA.a(interfaceC0138tg);
        } catch (Throwable th) {
            interfaceC0138tg.a(th);
        }
    }

    public mg(Context context, xo xoVar) {
        this.e = context;
        this.d = xoVar;
        this.b = xoVar.b();
        this.c = xoVar.c();
    }

    public final synchronized void a(C0075qg c0075qg) {
        this.a.add(c0075qg);
        if (this.c) {
            c0075qg.a(this.b);
        }
    }

    public final synchronized void a(C0031og c0031og) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((C0075qg) it.next()).a(c0031og);
        }
    }
}
