package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dd {
    public final Executor a;
    public final InterfaceC0189vl b;
    public final String c;
    public final SystemTimeProvider d;

    public static final void a(dd ddVar, List list) {
        Rj rj = AbstractC0056pj.a;
        fd fdVar = new fd(ddVar.b, ddVar.c, ddVar.d, list);
        rj.getClass();
        rj.a(new Fj(fdVar));
    }

    public dd(IHandlerExecutor iHandlerExecutor, AbstractC0274zd abstractC0274zd, String str, SystemTimeProvider systemTimeProvider) {
        this.a = iHandlerExecutor;
        this.b = abstractC0274zd;
        this.c = str;
        this.d = systemTimeProvider;
    }

    public final void a(final ArrayList arrayList) {
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.hq
            @Override // java.lang.Runnable
            public final void run() {
                dd.a(this.a, arrayList);
            }
        });
    }
}
