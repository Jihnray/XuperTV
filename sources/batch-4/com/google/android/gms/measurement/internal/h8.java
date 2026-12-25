package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h8 {
    private final Context a;

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new i5(g9.f0(this.a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    private final m3 k() {
        return q4.H(this.a, null, null).b();
    }

    public final int a(final Intent intent, int i, final int i2) {
        q4 q4VarH = q4.H(this.a, null, null);
        final m3 m3VarB = q4VarH.b();
        if (intent == null) {
            m3VarB.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        q4VarH.d();
        m3VarB.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.f8
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(i2, m3VarB, intent);
                }
            });
        }
        return 2;
    }

    final /* synthetic */ void c(int i, m3 m3Var, Intent intent) {
        if (((r4.z) this.a).a(i)) {
            m3Var.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            k().v().a("Completed wakeful intent.");
            ((r4.z) this.a).b(intent);
        }
    }

    public final void e() {
        q4 q4VarH = q4.H(this.a, null, null);
        m3 m3VarB = q4VarH.b();
        q4VarH.d();
        m3VarB.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        q4 q4VarH = q4.H(this.a, null, null);
        m3 m3VarB = q4VarH.b();
        q4VarH.d();
        m3VarB.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        g9 g9VarF0 = g9.f0(this.a);
        g9VarF0.a().z(new g8(this, g9VarF0, runnable));
    }

    @TargetApi(24)
    public final boolean i(final JobParameters jobParameters) {
        q4 q4VarH = q4.H(this.a, null, null);
        final m3 m3VarB = q4VarH.b();
        String strA = o3.r.a(o3.q.a(jobParameters), "action");
        q4VarH.d();
        m3VarB.v().b("Local AppMeasurementJobService called. action", strA);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(strA)) {
            return true;
        }
        h(new Runnable() { // from class: com.google.android.gms.measurement.internal.e8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(m3VarB, jobParameters);
            }
        });
        return true;
    }

    public h8(Context context) {
        a4.n.i(context);
        this.a = context;
    }

    final /* synthetic */ void d(m3 m3Var, JobParameters jobParameters) {
        m3Var.v().a("AppMeasurementJobService processed last upload request.");
        ((r4.z) this.a).c(jobParameters, false);
    }
}
