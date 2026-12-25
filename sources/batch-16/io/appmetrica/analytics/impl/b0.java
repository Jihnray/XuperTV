package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b0 {
    public final C0263z0 a;
    public final Xk b;
    public final S3 c;
    public final long d = TimeUnit.SECONDS.toMillis(10L);

    public final synchronized void a(final Context context, final AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        this.a.getClass();
        if (C0263z0.a()) {
            return;
        }
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Session autotracking enabled", new Object[0]);
        this.b.a();
        this.a.getClass();
        C0241y0 c0241y0A = C0241y0.a(context);
        c0241y0A.d.a(null, c0241y0A);
        IHandlerExecutor iHandlerExecutorA = this.c.a();
        ((A9) iHandlerExecutorA).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.dq
            @Override // java.lang.Runnable
            public final void run() {
                b0.a(this.a, context, appMetricaLibraryAdapterConfig);
            }
        });
        this.a.getClass();
        C0263z0.b();
    }

    public b0(C0263z0 c0263z0, Xk xk, S3 s3) {
        this.a = c0263z0;
        this.b = xk;
        this.c = s3;
    }

    public static final void a(b0 b0Var, Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        b0Var.a.getClass();
        C0241y0 c0241y0A = C0241y0.a(context);
        c0241y0A.f().a(appMetricaLibraryAdapterConfig);
        c4.l().c.a().execute(new RunnableC0218x1(c0241y0A.a));
    }
}
