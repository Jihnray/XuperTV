package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.xc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q8 {
    final /* synthetic */ r8 a;

    q8(r8 r8Var) {
        this.a = r8Var;
    }

    final void a() {
        this.a.h();
        if (((j5) this.a).a.F().v(((j5) this.a).a.c().currentTimeMillis())) {
            ((j5) this.a).a.F().l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                ((j5) this.a).a.b().v().a("Detected application was in foreground");
                c(((j5) this.a).a.c().currentTimeMillis(), false);
            }
        }
    }

    final void b(long j, boolean z) {
        this.a.h();
        this.a.s();
        if (((j5) this.a).a.F().v(j)) {
            ((j5) this.a).a.F().l.a(true);
            ce.c();
            if (((j5) this.a).a.z().B(null, c3.u0)) {
                ((j5) this.a).a.B().v();
            }
        }
        ((j5) this.a).a.F().o.b(j);
        if (((j5) this.a).a.F().l.b()) {
            c(j, z);
        }
    }

    final void c(long j, boolean z) {
        this.a.h();
        if (((j5) this.a).a.o()) {
            ((j5) this.a).a.F().o.b(j);
            ((j5) this.a).a.b().v().b("Session started, time", Long.valueOf(((j5) this.a).a.c().elapsedRealtime()));
            Long lValueOf = Long.valueOf(j / 1000);
            ((j5) this.a).a.I().M("auto", "_sid", lValueOf, j);
            ((j5) this.a).a.F().l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            if (((j5) this.a).a.z().B(null, c3.b0) && z) {
                bundle.putLong("_aib", 1L);
            }
            ((j5) this.a).a.I().v("auto", "_s", j, bundle);
            xc.c();
            if (((j5) this.a).a.z().B(null, c3.f36e0)) {
                String strA = ((j5) this.a).a.F().t.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                ((j5) this.a).a.I().v("auto", "_ssr", j, bundle2);
            }
        }
    }
}
