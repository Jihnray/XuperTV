package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Kd implements NativeCrashHandler {
    public final ee.l a;
    public final IHandlerExecutor b = oa.k().w().d();
    public final Nd c;

    public static final void a(Kd kd, NativeCrash nativeCrash, File file) {
        kd.a.invoke(nativeCrash.getUuid());
    }

    @Override // io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler
    public final void newCrash(NativeCrash nativeCrash) {
        G0 g0;
        aa aaVar;
        try {
            NativeCrashSource source = nativeCrash.getSource();
            String handlerVersion = nativeCrash.getHandlerVersion();
            String uuid = nativeCrash.getUuid();
            String dumpFile = nativeCrash.getDumpFile();
            long creationTime = nativeCrash.getCreationTime();
            H0 h0A = I0.a(nativeCrash.getMetadata());
            kotlin.jvm.internal.k.c(h0A);
            g0 = new G0(source, handlerVersion, uuid, dumpFile, creationTime, h0A);
        } catch (Throwable unused) {
            g0 = null;
        }
        if (g0 == null) {
            this.a.invoke(nativeCrash.getUuid());
            return;
        }
        LoggerStorage.getOrCreatePublicLogger(g0.f.a).info("Detected native crash with uuid = " + g0.c, new Object[0]);
        IHandlerExecutor iHandlerExecutor = this.b;
        Nd nd = this.c;
        mp mpVar = new mp(this, nativeCrash);
        nd.getClass();
        Gd gd2 = new Gd(new Id(g0.a, g0.b), nd.f);
        Dd dd2 = new Dd(nd.b, g0.f, new Md(g0, nd.d));
        ba baVar = nd.e;
        String str = g0.d;
        baVar.getClass();
        File file = new File(str);
        Context context = nd.a;
        if (aa.c == null) {
            synchronized (kotlin.jvm.internal.x.b(aa.class)) {
                if (aa.c == null) {
                    aa.c = new aa(context);
                }
                td.t tVar = td.t.a;
            }
        }
        aa aaVar2 = aa.c;
        if (aaVar2 == null) {
            kotlin.jvm.internal.k.u("INSTANCE");
            aaVar = null;
        } else {
            aaVar = aaVar2;
        }
        iHandlerExecutor.execute(new Uf(file, gd2, mpVar, dd2, aaVar, nd.c.a(g0)));
    }

    public Kd(Context context, Tg tg, ee.l<? super String, td.t> lVar, Sd sd, cb cbVar, String str) {
        this.a = lVar;
        this.c = new Nd(context, tg, sd, cbVar);
    }
}
