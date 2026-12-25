package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FirebaseMessaging {
    private static final long o = TimeUnit.HOURS.toSeconds(8L);
    private static u0 p;

    @SuppressLint({"FirebaseUnknownNullness"})
    static e3.g q;
    static ScheduledExecutorService r;
    private final x4.d a;
    private final w5.a b;
    private final y5.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p0 f270f;
    private final a g;
    private final Executor h;
    private final Executor i;
    private final Executor j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Task<z0> f271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final e0 f272l;
    private boolean m;
    private final Application.ActivityLifecycleCallbacks n;

    /* JADX INFO: Access modifiers changed from: private */
    class a {
        private final u5.d a;
        private boolean b;
        private u5.b<x4.a> c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f273d;

        synchronized void b() {
            if (this.b) {
                return;
            }
            Boolean boolE = e();
            this.f273d = boolE;
            if (boolE == null) {
                u5.b<x4.a> bVar = new u5.b() { // from class: com.google.firebase.messaging.w
                    @Override // u5.b
                    public final void a(u5.a aVar) {
                        this.a.d(aVar);
                    }
                };
                this.c = bVar;
                this.a.b(x4.a.class, bVar);
            }
            this.b = true;
        }

        synchronized boolean c() {
            Boolean bool;
            b();
            bool = this.f273d;
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.a.s();
        }

        a(u5.d dVar) {
            this.a = dVar;
        }

        private Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextJ = FirebaseMessaging.this.a.j();
            SharedPreferences sharedPreferences = contextJ.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextJ.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextJ.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(u5.a aVar) {
            if (c()) {
                FirebaseMessaging.this.A();
            }
        }
    }

    FirebaseMessaging(x4.d dVar, w5.a aVar, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar2, e3.g gVar, u5.d dVar3) {
        this(dVar, aVar, bVar, bVar2, dVar2, gVar, dVar3, new e0(dVar.j()));
    }

    private synchronized void z() {
        if (!this.m) {
            B(0L);
        }
    }

    synchronized void B(long j) {
        j(new v0(this, Math.min(Math.max(30L, 2 * j), o)), j);
        this.m = true;
    }

    synchronized void y(boolean z) {
        this.m = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        w5.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        } else if (C(n())) {
            z();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(x4.d dVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) dVar.i(FirebaseMessaging.class);
        a4.n.j(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    private static synchronized u0 l(Context context) {
        if (p == null) {
            p = new u0(context);
        }
        return p;
    }

    private String m() {
        return "[DEFAULT]".equals(this.a.l()) ? "" : this.a.n();
    }

    public static e3.g o() {
        return q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void u(String str) {
        if ("[DEFAULT]".equals(this.a.l())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.a.l());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new m(this.f268d).i(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task s(final String str, final u0.a aVar) {
        return this.f269e.e().p(this.j, new v4.h() { // from class: com.google.firebase.messaging.v
            @Override // v4.h
            public final Task a(Object obj) {
                return this.a.t(str, aVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task t(String str, u0.a aVar, String str2) {
        l(this.f268d).f(m(), str, str2, this.f272l.a());
        if (aVar == null || !str2.equals(aVar.a)) {
            u(str2);
        }
        return v4.k.e(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        k0.c(this.f268d);
    }

    boolean C(u0.a aVar) {
        return aVar == null || aVar.b(this.f272l.a());
    }

    String i() throws IOException {
        w5.a aVar = this.b;
        if (aVar != null) {
            try {
                return (String) v4.k.a(aVar.b());
            } catch (InterruptedException | ExecutionException e8) {
                throw new IOException(e8);
            }
        }
        final u0.a aVarN = n();
        if (!C(aVarN)) {
            return aVarN.a;
        }
        final String strC = e0.c(this.a);
        try {
            return (String) v4.k.a(this.f270f.b(strC, new p0.a() { // from class: com.google.firebase.messaging.u
                @Override // com.google.firebase.messaging.p0.a
                public final Task start() {
                    return this.a.s(strC, aVarN);
                }
            }));
        } catch (InterruptedException | ExecutionException e9) {
            throw new IOException(e9);
        }
    }

    void j(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            if (r == null) {
                r = new ScheduledThreadPoolExecutor(1, new f4.a("TAG"));
            }
            r.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    Context k() {
        return this.f268d;
    }

    u0.a n() {
        return l(this.f268d).d(m(), e0.c(this.a));
    }

    public boolean q() {
        return this.g.c();
    }

    boolean r() {
        return this.f272l.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        if (q()) {
            A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(z0 z0Var) {
        if (q()) {
            z0Var.o();
        }
    }

    FirebaseMessaging(x4.d dVar, w5.a aVar, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar2, e3.g gVar, u5.d dVar3, e0 e0Var) {
        this(dVar, aVar, dVar2, gVar, dVar3, e0Var, new z(dVar, e0Var, bVar, bVar2, dVar2), n.f(), n.c(), n.b());
    }

    FirebaseMessaging(x4.d dVar, w5.a aVar, y5.d dVar2, e3.g gVar, u5.d dVar3, e0 e0Var, z zVar, Executor executor, Executor executor2, Executor executor3) {
        this.m = false;
        q = gVar;
        this.a = dVar;
        this.b = aVar;
        this.c = dVar2;
        this.g = new a(dVar3);
        Context contextJ = dVar.j();
        this.f268d = contextJ;
        p pVar = new p();
        this.n = pVar;
        this.f272l = e0Var;
        this.i = executor;
        this.f269e = zVar;
        this.f270f = new p0(executor);
        this.h = executor2;
        this.j = executor3;
        Context contextJ2 = dVar.j();
        if (contextJ2 instanceof Application) {
            ((Application) contextJ2).registerActivityLifecycleCallbacks(pVar);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextJ2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.c(new w5.a.InterfaceC0019a() { // from class: com.google.firebase.messaging.q
                @Override // w5.a.InterfaceC0019a
                public final void a(String str) {
                    this.a.u(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.r
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v();
            }
        });
        Task<z0> taskE = z0.e(this, e0Var, zVar, contextJ, n.g());
        this.f271k = taskE;
        taskE.e(executor2, new v4.f() { // from class: com.google.firebase.messaging.s
            @Override // v4.f
            public final void onSuccess(Object obj) {
                this.a.w((z0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.t
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x();
            }
        });
    }
}
