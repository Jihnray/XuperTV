package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ServiceInfo;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.internal.AppMetricaService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d6 extends Qg {
    public final Context f;
    public final C0209wh g;
    public final C0109s6 h;
    public final L1 i;
    public final C0022o6 j;

    public final synchronized void a() {
        if (((yh) this).c) {
            return;
        }
        ((yh) this).c = true;
        String strA = this.h.a.a();
        L1 l1 = this.i;
        Context context = this.f;
        l1.getClass();
        ServiceInfo serviceInfo = PackageManagerUtils.getServiceInfo(context, AppMetricaService.class);
        if (kotlin.jvm.internal.k.a(strA, serviceInfo != null ? serviceInfo.processName : null)) {
            this.j.a(this.g);
        } else {
            ((yh) this).a.c();
            ((yh) this).c = false;
            super.a();
        }
    }

    public final boolean c() {
        this.j.a(this.g);
        return false;
    }

    public d6(Context context, C0040p0 c0040p0, al alVar, C0209wh c0209wh) {
        super(c0040p0, alVar, c0209wh);
        this.f = context;
        this.g = c0209wh;
        this.h = c4.l().i();
        this.i = c4.l().f();
        this.j = new C0022o6(context);
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        a();
        return td.t.a;
    }
}
