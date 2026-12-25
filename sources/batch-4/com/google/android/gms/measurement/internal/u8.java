package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u8 extends w8 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AlarmManager f187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o f188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f189f;

    private final int o() {
        if (this.f189f == null) {
            this.f189f = Integer.valueOf("measurement".concat(String.valueOf(((j5) this).a.f().getPackageName())).hashCode());
        }
        return this.f189f.intValue();
    }

    private final PendingIntent p() {
        Context contextF = ((j5) this).a.f();
        return PendingIntent.getBroadcast(contextF, 0, new Intent().setClassName(contextF, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.u0.a);
    }

    private final o q() {
        if (this.f188e == null) {
            this.f188e = new t8(this, this.b.c0());
        }
        return this.f188e;
    }

    @TargetApi(24)
    private final void r() {
        JobScheduler jobSchedulerA = o3.e.a(((j5) this).a.f().getSystemService("jobscheduler"));
        if (jobSchedulerA != null) {
            r4.b0.a(jobSchedulerA, o());
        }
    }

    @Override // com.google.android.gms.measurement.internal.w8
    protected final boolean l() {
        AlarmManager alarmManager = this.f187d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        r();
        return false;
    }

    protected u8(g9 g9Var) {
        super(g9Var);
        this.f187d = (AlarmManager) ((j5) this).a.f().getSystemService("alarm");
    }

    public final void m() {
        i();
        ((j5) this).a.b().v().a("Unscheduling upload");
        AlarmManager alarmManager = this.f187d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        q().b();
        if (Build.VERSION.SDK_INT >= 24) {
            r();
        }
    }

    public final void n(long j) {
        i();
        ((j5) this).a.d();
        Context contextF = ((j5) this).a.f();
        if (!o9.Y(contextF)) {
            ((j5) this).a.b().q().a("Receiver not registered/enabled");
        }
        if (!o9.Z(contextF, false)) {
            ((j5) this).a.b().q().a("Service not registered/enabled");
        }
        m();
        ((j5) this).a.b().v().b("Scheduling upload, millis", Long.valueOf(j));
        long jElapsedRealtime = ((j5) this).a.c().elapsedRealtime() + j;
        ((j5) this).a.z();
        if (j < Math.max(0L, ((Long) c3.y.a(null)).longValue()) && !q().e()) {
            q().d(j);
        }
        ((j5) this).a.d();
        if (Build.VERSION.SDK_INT >= 24) {
            Context contextF2 = ((j5) this).a.f();
            ComponentName componentName = new ComponentName(contextF2, "com.google.android.gms.measurement.AppMeasurementJobService");
            int iO = o();
            PersistableBundle persistableBundle = new PersistableBundle();
            o3.h.a(persistableBundle, "action", "com.google.android.gms.measurement.UPLOAD");
            com.google.android.gms.internal.measurement.x0.a(contextF2, o3.j.a(o3.i.a(r4.a0.a(o3.v.a(new JobInfo.Builder(iO, componentName), j), j + j), persistableBundle)), "com.google.android.gms", "UploadAlarm");
            return;
        }
        AlarmManager alarmManager = this.f187d;
        if (alarmManager != null) {
            ((j5) this).a.z();
            alarmManager.setInexactRepeating(2, jElapsedRealtime, Math.max(((Long) c3.t.a(null)).longValue(), j), p());
        }
    }
}
