package io.appmetrica.analytics.impl;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jg implements Pa {
    public final ICommonExecutor a;
    public final InstallReferrerClient b;

    public static final void b(InterfaceC0138tg interfaceC0138tg, Throwable th) {
        interfaceC0138tg.a(th);
    }

    public jg(Context context, ICommonExecutor iCommonExecutor) {
        this.a = iCommonExecutor;
        this.b = InstallReferrerClient.newBuilder(context).build();
    }

    @Override // io.appmetrica.analytics.impl.Pa
    public final void a(InterfaceC0138tg interfaceC0138tg) {
        this.b.startConnection(new ig(this, interfaceC0138tg));
    }

    public final void a(final InterfaceC0138tg interfaceC0138tg, final Throwable th) {
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.oq
            @Override // java.lang.Runnable
            public final void run() {
                jg.b(interfaceC0138tg, th);
            }
        });
    }
}
