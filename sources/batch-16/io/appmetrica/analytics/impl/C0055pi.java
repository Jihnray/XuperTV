package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0055pi {
    public final HashMap a = new HashMap();
    public final C0263z0 b;

    public static C0055pi a() {
        return AbstractC0033oi.a;
    }

    public final hi a(Context context, String str) {
        hi hiVar = (hi) this.a.get(str);
        if (hiVar == null) {
            synchronized (this.a) {
                hiVar = (hi) this.a.get(str);
                if (hiVar == null) {
                    IHandlerExecutor iHandlerExecutorA = c4.l().c.a();
                    this.b.getClass();
                    if (C0241y0.e == null) {
                        ((A9) iHandlerExecutorA).b.post(new RunnableC0009ni(this, context));
                    }
                    hiVar = new hi(context.getApplicationContext(), str, new C0263z0());
                    this.a.put(str, hiVar);
                    hiVar.d(str);
                }
            }
        }
        return hiVar;
    }

    public C0055pi(C0263z0 c0263z0) {
        this.b = c0263z0;
    }
}
