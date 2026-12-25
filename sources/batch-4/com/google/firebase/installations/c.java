package com.google.firebase.installations;

import a4.n;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import v4.Task;
import v4.k;
import v5.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements y5.d {
    private static final Object m = new Object();
    private static final ThreadFactory n = new a();
    private final x4.d a;
    private final b6.c b;
    private final a6.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a6.b f259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y5.f f260f;
    private final Object g;
    private final ExecutorService h;
    private final ExecutorService i;
    private String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set<z5.a> f261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<h> f262l;

    class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
        }

        a() {
        }
    }

    c(x4.d dVar, x5.b<j> bVar) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n), dVar, new b6.c(dVar.j(), bVar), new a6.c(dVar), i.c(), new a6.b(dVar), new y5.f());
    }

    private synchronized void B(String str) {
        this.j = str;
    }

    private synchronized void C(a6.d dVar, a6.d dVar2) {
        if (this.f261k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator<z5.a> it = this.f261k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    private synchronized String m() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        v(false);
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b6.f.b.values().length];
            b = iArr;
            try {
                iArr[b6.f.b.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b6.f.b.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b6.f.b.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b6.d.b.values().length];
            a = iArr2;
            try {
                iArr2[b6.d.b.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b6.d.b.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void A(a6.d dVar) {
        synchronized (this.g) {
            Iterator<h> it = this.f262l.iterator();
            while (it.hasNext()) {
                if (it.next().a(dVar)) {
                    it.remove();
                }
            }
        }
    }

    private Task<g> e() {
        v4.i iVar = new v4.i();
        g(new e(this.f258d, iVar));
        return iVar.a();
    }

    private Task<String> f() {
        v4.i iVar = new v4.i();
        g(new f(iVar));
        return iVar.a();
    }

    private void g(h hVar) {
        synchronized (this.g) {
            this.f262l.add(hVar);
        }
    }

    private a6.d j(a6.d dVar) throws d {
        b6.f fVarE = this.b.e(k(), dVar.d(), r(), dVar.f());
        int i = b.b[fVarE.b().ordinal()];
        if (i == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.f258d.b());
        }
        if (i == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        B(null);
        return dVar.r();
    }

    public static c o(x4.d dVar) {
        n.b(dVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) dVar.i(y5.d.class);
    }

    private a6.d p() {
        a6.d dVarD;
        synchronized (m) {
            com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
            try {
                dVarD = this.c.d();
                if (bVarA != null) {
                    bVarA.b();
                }
            } catch (Throwable th) {
                if (bVarA != null) {
                    bVarA.b();
                }
                throw th;
            }
        }
        return dVarD;
    }

    private a6.d q() {
        a6.d dVarD;
        synchronized (m) {
            com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
            try {
                dVarD = this.c.d();
                if (dVarD.j()) {
                    dVarD = this.c.b(dVarD.t(x(dVarD)));
                }
                if (bVarA != null) {
                    bVarA.b();
                }
            } catch (Throwable th) {
                if (bVarA != null) {
                    bVarA.b();
                }
                throw th;
            }
        }
        return dVarD;
    }

    private void s(a6.d dVar) {
        synchronized (m) {
            com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
            try {
                this.c.b(dVar);
                if (bVarA != null) {
                    bVarA.b();
                }
            } catch (Throwable th) {
                if (bVarA != null) {
                    bVarA.b();
                }
                throw th;
            }
        }
    }

    private String x(a6.d dVar) {
        if ((!this.a.l().equals("CHIME_ANDROID_SDK") && !this.a.t()) || !dVar.m()) {
            return this.f260f.a();
        }
        String strF = this.f259e.f();
        return TextUtils.isEmpty(strF) ? this.f260f.a() : strF;
    }

    private void z(Exception exc) {
        synchronized (this.g) {
            Iterator<h> it = this.f262l.iterator();
            while (it.hasNext()) {
                if (it.next().b(exc)) {
                    it.remove();
                }
            }
        }
    }

    String k() {
        return this.a.m().b();
    }

    String l() {
        return this.a.m().c();
    }

    String r() {
        return this.a.m().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void t(boolean z) {
        a6.d dVarY;
        a6.d dVarP = p();
        try {
            if (!dVarP.i() && !dVarP.l()) {
                if (!z && !this.f258d.f(dVarP)) {
                    return;
                }
                dVarY = j(dVarP);
            } else {
                dVarY = y(dVarP);
            }
            s(dVarY);
            C(dVarP, dVarY);
            if (dVarY.k()) {
                B(dVarY.d());
            }
            if (dVarY.i()) {
                z(new d(d.a.BAD_CONFIG));
            } else if (dVarY.j()) {
                z(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                A(dVarY);
            }
        } catch (d e8) {
            z(e8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void v(boolean z) {
        a6.d dVarQ = q();
        if (z) {
            dVarQ = dVarQ.p();
        }
        A(dVarQ);
        this.i.execute(new y5.b(this, z));
    }

    public static c n() {
        return o(x4.d.k());
    }

    private void w() {
        n.f(l(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        n.f(r(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        n.f(k(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        n.b(i.h(l()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        n.b(i.g(k()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private a6.d y(a6.d dVar) throws d {
        String strI;
        if (dVar.d() != null && dVar.d().length() == 11) {
            strI = this.f259e.i();
        } else {
            strI = null;
        }
        b6.d dVarD = this.b.d(k(), dVar.d(), r(), l(), strI);
        int i = b.a[dVarD.e().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return dVar.q("BAD CONFIG");
            }
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        return dVar.s(dVarD.c(), dVarD.d(), this.f258d.b(), dVarD.b().c(), dVarD.b().d());
    }

    @Override // y5.d
    public Task<g> a(boolean z) {
        w();
        Task<g> taskE = e();
        this.h.execute(new y5.c(this, z));
        return taskE;
    }

    @Override // y5.d
    public Task<String> getId() {
        w();
        String strM = m();
        if (strM != null) {
            return k.e(strM);
        }
        Task<String> taskF = f();
        this.h.execute(new y5.a(this));
        return taskF;
    }

    c(ExecutorService executorService, x4.d dVar, b6.c cVar, a6.c cVar2, i iVar, a6.b bVar, y5.f fVar) {
        this.g = new Object();
        this.f261k = new HashSet();
        this.f262l = new ArrayList();
        this.a = dVar;
        this.b = cVar;
        this.c = cVar2;
        this.f258d = iVar;
        this.f259e = bVar;
        this.f260f = fVar;
        this.h = executorService;
        this.i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n);
    }
}
