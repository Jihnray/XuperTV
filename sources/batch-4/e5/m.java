package e5;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m {
    private final Context a;
    private final x4.d b;
    private final s c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private n f503f;
    private n g;
    private boolean h;
    private k i;
    private final w j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j5.f f504k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d5.b f505l;
    private final c5.a m;
    private final ExecutorService n;
    private final h o;
    private final b5.a p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f502e = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b0 f501d = new b0();

    class a implements Callable<Task<Void>> {
        final /* synthetic */ l5.i a;

        a(l5.i iVar) {
            this.a = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Task<Void> call() {
            return m.this.i(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ l5.i a;

        b(l5.i iVar) {
            this.a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.i(this.a);
        }
    }

    class c implements Callable<Boolean> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Boolean call() {
            try {
                boolean zD = m.this.f503f.d();
                if (!zD) {
                    b5.f.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(zD);
            } catch (Exception e8) {
                b5.f.f().e("Problem encountered deleting Crashlytics initialization marker.", e8);
                return Boolean.FALSE;
            }
        }
    }

    class d implements Callable<Boolean> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Boolean call() {
            return Boolean.valueOf(m.this.i.u());
        }
    }

    public static String l() {
        return "18.2.13";
    }

    static boolean m(String str, boolean z) {
        if (!z) {
            b5.f.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    private void d() {
        try {
            this.h = Boolean.TRUE.equals((Boolean) t0.d(this.o.h(new d())));
        } catch (Exception unused) {
            this.h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> i(l5.i iVar) {
        q();
        try {
            this.f505l.a(new d5.a() { // from class: e5.l
                @Override // d5.a
                public final void a(String str) {
                    this.a.n(str);
                }
            });
            if (!iVar.b().b.a) {
                b5.f.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return v4.k.d(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.i.B(iVar)) {
                b5.f.f().k("Previous sessions could not be finalized.");
            }
            return this.i.S(iVar.a());
        } catch (Exception e8) {
            b5.f.f().e("Crashlytics encountered a problem during asynchronous initialization.", e8);
            return v4.k.d(e8);
        } finally {
            p();
        }
    }

    private void k(l5.i iVar) {
        Future<?> futureSubmit = this.n.submit(new b(iVar));
        b5.f.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e8) {
            b5.f.f().e("Crashlytics was interrupted during initialization.", e8);
        } catch (ExecutionException e9) {
            b5.f.f().e("Crashlytics encountered a problem during initialization.", e9);
        } catch (TimeoutException e10) {
            b5.f.f().e("Crashlytics timed out during initialization.", e10);
        }
    }

    public Task<Boolean> e() {
        return this.i.o();
    }

    public Task<Void> f() {
        return this.i.t();
    }

    public boolean g() {
        return this.h;
    }

    boolean h() {
        return this.f503f.c();
    }

    public Task<Void> j(l5.i iVar) {
        return t0.e(this.n, new a(iVar));
    }

    public void o(Throwable th) {
        this.i.V(Thread.currentThread(), th);
    }

    void p() {
        this.o.h(new c());
    }

    void q() {
        this.o.b();
        this.f503f.a();
        b5.f.f().i("Initialization marker file was created.");
    }

    public boolean r(e5.a aVar, l5.i iVar) {
        if (!m(aVar.b, g.k(this.a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        }
        String string = new f(this.j).toString();
        try {
            this.g = new n("crash_marker", this.f504k);
            this.f503f = new n("initialization_marker", this.f504k);
            f5.i iVar2 = new f5.i(string, this.f504k, this.o);
            f5.c cVar = new f5.c(this.f504k);
            this.i = new k(this.a, this.o, this.j, this.c, this.f504k, this.g, aVar, iVar2, cVar, o0.g(this.a, this.j, this.f504k, aVar, cVar, iVar2, new m5.a(1024, new m5.d[]{new m5.c(10)}), iVar, this.f501d), this.p, this.m);
            boolean zH = h();
            d();
            this.i.z(string, Thread.getDefaultUncaughtExceptionHandler(), iVar);
            if (!zH || !g.c(this.a)) {
                b5.f.f().b("Successfully configured exception handler.");
                return true;
            }
            b5.f.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            k(iVar);
            return false;
        } catch (Exception e8) {
            b5.f.f().e("Crashlytics was not started due to an exception during initialization", e8);
            this.i = null;
            return false;
        }
    }

    public Task<Void> s() {
        return this.i.P();
    }

    public void t(Boolean bool) {
        this.c.g(bool);
    }

    public void u(String str, String str2) {
        this.i.Q(str, str2);
    }

    public void v(String str) {
        this.i.R(str);
    }

    public m(x4.d dVar, w wVar, b5.a aVar, s sVar, d5.b bVar, c5.a aVar2, j5.f fVar, ExecutorService executorService) {
        this.b = dVar;
        this.c = sVar;
        this.a = dVar.j();
        this.j = wVar;
        this.p = aVar;
        this.f505l = bVar;
        this.m = aVar2;
        this.n = executorService;
        this.f504k = fVar;
        this.o = new h(executorService);
    }

    public void n(String str) {
        this.i.W(System.currentTimeMillis() - this.f502e, str);
    }
}
