package io.appmetrica.analytics.impl;

import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ig implements InstallReferrerStateListener {
    public final /* synthetic */ jg a;
    public final /* synthetic */ InterfaceC0138tg b;

    public final void onInstallReferrerServiceDisconnected() {
    }

    public ig(jg jgVar, InterfaceC0138tg interfaceC0138tg) {
        this.a = jgVar;
        this.b = interfaceC0138tg;
    }

    public static final void a(jg jgVar, InterfaceC0138tg interfaceC0138tg) {
        InstallReferrerClient installReferrerClient;
        try {
            try {
                ReferrerDetails installReferrer = jgVar.b.getInstallReferrer();
                interfaceC0138tg.a(new C0031og(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds(), EnumC0007ng.c));
                installReferrerClient = jgVar.b;
            } catch (Throwable th) {
                try {
                    interfaceC0138tg.a(th);
                    installReferrerClient = jgVar.b;
                } catch (Throwable th2) {
                    try {
                        jgVar.b.endConnection();
                    } catch (Throwable unused) {
                    }
                    throw th2;
                }
            }
            installReferrerClient.endConnection();
        } catch (Throwable unused2) {
        }
    }

    public final void onInstallReferrerSetupFinished(int i) {
        if (i == 0) {
            final jg jgVar = this.a;
            ICommonExecutor iCommonExecutor = jgVar.a;
            final InterfaceC0138tg interfaceC0138tg = this.b;
            iCommonExecutor.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.mq
                @Override // java.lang.Runnable
                public final void run() {
                    ig.a(jgVar, interfaceC0138tg);
                }
            });
            return;
        }
        this.a.a(this.b, new IllegalStateException("Referrer check failed with error " + i));
    }
}
