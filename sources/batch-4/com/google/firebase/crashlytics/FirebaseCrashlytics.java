package com.google.firebase.crashlytics;

import a5.g;
import android.content.Context;
import android.content.pm.PackageManager;
import b5.e;
import e5.m;
import e5.s;
import e5.u;
import e5.w;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import l5.f;
import v4.Task;
import v4.k;
import x4.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FirebaseCrashlytics {
    final m a;

    class b implements Callable<Void> {
        final /* synthetic */ boolean a;
        final /* synthetic */ m b;
        final /* synthetic */ f c;

        b(boolean z, m mVar, f fVar) {
            this.a = z;
            this.b = mVar;
            this.c = fVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Void call() {
            if (!this.a) {
                return null;
            }
            this.b.j(this.c);
            return null;
        }
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.a.t(Boolean.valueOf(z));
    }

    public void setCustomKey(String str, boolean z) {
        this.a.u(str, Boolean.toString(z));
    }

    public void setCustomKeys(g gVar) {
        throw null;
    }

    class a implements v4.a<Void, Object> {
        a() {
        }

        @Override // v4.a
        public Object a(Task<Void> task) {
            if (!task.o()) {
                b5.f.f().e("Error fetching settings.", task.j());
                return null;
            }
            return null;
        }
    }

    public Task<Boolean> checkForUnsentReports() {
        return this.a.e();
    }

    public void deleteUnsentReports() {
        this.a.f();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.a.g();
    }

    public void log(String str) {
        this.a.n(str);
    }

    public void recordException(Throwable th) {
        if (th == null) {
            b5.f.f().k("A null value was passed to recordException. Ignoring.");
        } else {
            this.a.o(th);
        }
    }

    public void sendUnsentReports() {
        this.a.s();
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.a.t(bool);
    }

    public void setCustomKey(String str, double d8) {
        this.a.u(str, Double.toString(d8));
    }

    public void setUserId(String str) {
        this.a.v(str);
    }

    private FirebaseCrashlytics(m mVar) {
        this.a = mVar;
    }

    static FirebaseCrashlytics a(d dVar, y5.d dVar2, x5.a<b5.a> aVar, x5.a<y4.a> aVar2) {
        Context contextJ = dVar.j();
        String packageName = contextJ.getPackageName();
        b5.f.f().g("Initializing Firebase Crashlytics " + m.l() + " for " + packageName);
        j5.f fVar = new j5.f(contextJ);
        s sVar = new s(dVar);
        w wVar = new w(contextJ, packageName, dVar2, sVar);
        b5.d dVar3 = new b5.d(aVar);
        a5.d dVar4 = new a5.d(aVar2);
        m mVar = new m(dVar, wVar, dVar3, sVar, dVar4.e(), dVar4.d(), fVar, u.c("Crashlytics Exception Handler"));
        String strC = dVar.m().c();
        String strN = e5.g.n(contextJ);
        b5.f.f().b("Mapping file ID is: " + strN);
        try {
            e5.a aVarA = e5.a.a(contextJ, wVar, strC, strN, new e(contextJ));
            b5.f.f().i("Installer package name is: " + aVarA.c);
            ExecutorService executorServiceC = u.c("com.google.firebase.crashlytics.startup");
            f fVarL = f.l(contextJ, strC, wVar, new i5.b(), aVarA.f484e, aVarA.f485f, fVar, sVar);
            fVarL.o(executorServiceC).f(executorServiceC, new a());
            k.c(executorServiceC, new b(mVar.r(aVarA, fVarL), mVar, fVarL));
            return new FirebaseCrashlytics(mVar);
        } catch (PackageManager.NameNotFoundException e8) {
            b5.f.f().e("Error retrieving app package info.", e8);
            return null;
        }
    }

    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) d.k().i(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public void setCustomKey(String str, float f4) {
        this.a.u(str, Float.toString(f4));
    }

    public void setCustomKey(String str, int i) {
        this.a.u(str, Integer.toString(i));
    }

    public void setCustomKey(String str, long j) {
        this.a.u(str, Long.toString(j));
    }

    public void setCustomKey(String str, String str2) {
        this.a.u(str, str2);
    }
}
