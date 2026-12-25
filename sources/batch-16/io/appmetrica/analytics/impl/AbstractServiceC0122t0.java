package io.appmetrica.analytics.impl;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractServiceC0122t0 extends Service {
    public M1 a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        M1 m1 = this.a;
        if (m1 == null) {
            kotlin.jvm.internal.k.u("serviceDelegate");
            m1 = null;
        }
        return m1.a(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        M1 m1 = this.a;
        if (m1 == null) {
            kotlin.jvm.internal.k.u("serviceDelegate");
            m1 = null;
        }
        return m1.a(intent, i, i2);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        M1 m1 = this.a;
        if (m1 == null) {
            kotlin.jvm.internal.k.u("serviceDelegate");
            m1 = null;
        }
        return m1.c(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        M1 m1 = this.a;
        if (m1 == null) {
            kotlin.jvm.internal.k.u("serviceDelegate");
            m1 = null;
        }
        m1.a(configuration);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (this.a == null) {
            this.a = new M1(this, new C0146u0(this));
        }
        M1 m1 = this.a;
        if (m1 == null) {
            kotlin.jvm.internal.k.u("serviceDelegate");
            m1 = null;
        }
        m1.b();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        M1 m1 = this.a;
        if (m1 == null) {
            kotlin.jvm.internal.k.u("serviceDelegate");
            m1 = null;
        }
        m1.c();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        M1 m1 = this.a;
        if (m1 == null) {
            kotlin.jvm.internal.k.u("serviceDelegate");
            m1 = null;
        }
        m1.b(intent);
    }
}
