package e5;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class k {
    static final FilenameFilter s = new FilenameFilter() { // from class: e5.j
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return k.K(file, str);
        }
    };
    private final Context a;
    private final s b;
    private final n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f5.i f492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e5.h f493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f494f;
    private final j5.f g;
    private final e5.a h;
    private final f5.c i;
    private final b5.a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c5.a f495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o0 f496l;
    private q m;
    private l5.i n = null;
    final v4.i<Boolean> o = new v4.i<>();
    final v4.i<Boolean> p = new v4.i<>();
    final v4.i<Void> q = new v4.i<>();
    final AtomicBoolean r = new AtomicBoolean(false);

    class a implements q.a {
        a() {
        }

        @Override // e5.q.a
        public void a(l5.i iVar, Thread thread, Throwable th) {
            k.this.H(iVar, thread, th);
        }
    }

    class b implements Callable<Task<Void>> {
        final /* synthetic */ long a;
        final /* synthetic */ Throwable b;
        final /* synthetic */ Thread c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l5.i f497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f498e;

        class a implements v4.h<l5.d, Void> {
            final /* synthetic */ Executor a;
            final /* synthetic */ String b;

            @Override // v4.h
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public Task<Void> a(l5.d dVar) {
                if (dVar == null) {
                    b5.f.f().k("Received null app settings, cannot send reports at crash time.");
                    return v4.k.e(null);
                }
                Task[] taskArr = new Task[2];
                taskArr[0] = k.this.N();
                taskArr[1] = k.this.f496l.w(this.a, b.this.f498e ? this.b : null);
                return v4.k.g(taskArr);
            }

            a(Executor executor, String str) {
                this.a = executor;
                this.b = str;
            }
        }

        b(long j, Throwable th, Thread thread, l5.i iVar, boolean z) {
            this.a = j;
            this.b = th;
            this.c = thread;
            this.f497d = iVar;
            this.f498e = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Task<Void> call() {
            long jG = k.G(this.a);
            String strD = k.this.D();
            if (strD == null) {
                b5.f.f().d("Tried to write a fatal exception while no session was open.");
                return v4.k.e(null);
            }
            k.this.c.a();
            k.this.f496l.r(this.b, this.c, strD, jG);
            k.this.y(this.a);
            k.this.v(this.f497d);
            k.this.x(new e5.f(k.this.f494f).toString());
            if (!k.this.b.d()) {
                return v4.k.e(null);
            }
            Executor executorC = k.this.f493e.c();
            return this.f497d.a().p(executorC, new a(executorC, strD));
        }
    }

    class c implements v4.h<Void, Boolean> {
        c() {
        }

        @Override // v4.h
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public Task<Boolean> a(Void r1) {
            return v4.k.e(Boolean.TRUE);
        }
    }

    class d implements v4.h<Boolean, Void> {
        final /* synthetic */ Task a;

        class a implements Callable<Task<Void>> {
            final /* synthetic */ Boolean a;

            /* JADX INFO: renamed from: e5.k$d$a$a, reason: collision with other inner class name */
            class C0007a implements v4.h<l5.d, Void> {
                final /* synthetic */ Executor a;

                @Override // v4.h
                /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
                public Task<Void> a(l5.d dVar) {
                    if (dVar == null) {
                        b5.f.f().k("Received null app settings at app startup. Cannot send cached reports");
                        return v4.k.e(null);
                    }
                    k.this.N();
                    k.this.f496l.v(this.a);
                    k.this.q.e(null);
                    return v4.k.e(null);
                }

                C0007a(Executor executor) {
                    this.a = executor;
                }
            }

            a(Boolean bool) {
                this.a = bool;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public Task<Void> call() {
                if (this.a.booleanValue()) {
                    b5.f.f().b("Sending cached crash reports...");
                    k.this.b.c(this.a.booleanValue());
                    Executor executorC = k.this.f493e.c();
                    return d.this.a.p(executorC, new C0007a(executorC));
                }
                b5.f.f().i("Deleting cached crash reports...");
                k.s(k.this.L());
                k.this.f496l.u();
                k.this.q.e(null);
                return v4.k.e(null);
            }
        }

        d(Task task) {
            this.a = task;
        }

        @Override // v4.h
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public Task<Void> a(Boolean bool) {
            return k.this.f493e.i(new a(bool));
        }
    }

    class e implements Callable<Void> {
        final /* synthetic */ long a;
        final /* synthetic */ String b;

        e(long j, String str) {
            this.a = j;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Void call() {
            if (k.this.J()) {
                return null;
            }
            k.this.i.g(this.a, this.b);
            return null;
        }
    }

    class f implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ Throwable b;
        final /* synthetic */ Thread c;

        f(long j, Throwable th, Thread thread) {
            this.a = j;
            this.b = th;
            this.c = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.J()) {
                return;
            }
            long jG = k.G(this.a);
            String strD = k.this.D();
            if (strD == null) {
                b5.f.f().k("Tried to write a non-fatal exception while no session was open.");
            } else {
                k.this.f496l.s(this.b, this.c, strD, jG);
            }
        }
    }

    class g implements Callable<Void> {
        final /* synthetic */ String a;

        g(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Void call() {
            k.this.x(this.a);
            return null;
        }
    }

    class h implements Callable<Void> {
        final /* synthetic */ long a;

        h(long j) {
            this.a = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.a);
            k.this.f495k.a("_ae", bundle);
            return null;
        }
    }

    void H(l5.i iVar, Thread thread, Throwable th) {
        I(iVar, thread, th, false);
    }

    synchronized void I(l5.i iVar, Thread thread, Throwable th, boolean z) {
        try {
            b5.f.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
            try {
                t0.d(this.f493e.i(new b(System.currentTimeMillis(), th, thread, iVar, z)));
            } catch (TimeoutException unused) {
                b5.f.f().d("Cannot send reports. Timed out while fetching settings.");
            } catch (Exception e8) {
                b5.f.f().e("Error handling uncaught exception", e8);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    void v(l5.i iVar) {
        w(false, iVar);
    }

    private static boolean C() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String D() {
        SortedSet<String> sortedSetN = this.f496l.n();
        if (sortedSetN.isEmpty()) {
            return null;
        }
        return sortedSetN.first();
    }

    static List<z> F(b5.g gVar, String str, j5.f fVar, byte[] bArr) {
        File fileO = fVar.o(str, "user-data");
        File fileO2 = fVar.o(str, "keys");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e5.e("logs_file", "logs", bArr));
        arrayList.add(new v("crash_meta_file", "metadata", gVar.f()));
        arrayList.add(new v("session_meta_file", "session", gVar.e()));
        arrayList.add(new v("app_meta_file", "app", gVar.a()));
        arrayList.add(new v("device_meta_file", "device", gVar.c()));
        arrayList.add(new v("os_meta_file", "os", gVar.b()));
        arrayList.add(new v("minidump_file", "minidump", gVar.d()));
        arrayList.add(new v("user_meta_file", "user", fileO));
        arrayList.add(new v("keys_file", "keys", fileO2));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long G(long j) {
        return j / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean K(File file, String str) {
        return str.startsWith(".ae");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> N() {
        ArrayList arrayList = new ArrayList();
        for (File file : L()) {
            try {
                arrayList.add(M(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                b5.f.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return v4.k.f(arrayList);
    }

    private Task<Boolean> T() {
        if (this.b.d()) {
            b5.f.f().b("Automatic data collection is enabled. Allowing upload.");
            this.o.e(Boolean.FALSE);
            return v4.k.e(Boolean.TRUE);
        }
        b5.f.f().b("Automatic data collection is disabled.");
        b5.f.f().i("Notifying that unsent reports are available.");
        this.o.e(Boolean.TRUE);
        Task taskQ = this.b.i().q(new c());
        b5.f.f().b("Waiting for send/deleteUnsentReports to be called.");
        return t0.j(taskQ, this.p.a());
    }

    private void U(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            b5.f.f().i("ANR feature enabled, but device is API " + i);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f496l.t(str, historicalProcessExitReasons, new f5.c(this.g, str), f5.i.i(str, this.g, this.f493e));
        } else {
            b5.f.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static g5.c0.b q() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return g5.c0.b.c(e5.g.l(), Build.MODEL, Runtime.getRuntime().availableProcessors(), e5.g.s(), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), e5.g.y(), e5.g.m(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static g5.c0.c r() {
        return g5.c0.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, e5.g.z());
    }

    private void w(boolean z, l5.i iVar) {
        ArrayList arrayList = new ArrayList(this.f496l.n());
        if (arrayList.size() <= (z ? 1 : 0)) {
            b5.f.f().i("No open sessions to be closed.");
            return;
        }
        String str = (String) arrayList.get(z ? 1 : 0);
        if (iVar.b().b.b) {
            U(str);
        } else {
            b5.f.f().i("ANR feature disabled.");
        }
        if (this.j.c(str)) {
            A(str);
        }
        this.f496l.i(E(), z ? (String) arrayList.get(0) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(long j) {
        try {
            if (this.g.e(".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e8) {
            b5.f.f().l("Could not create app exception marker file.", e8);
        }
    }

    boolean B(l5.i iVar) {
        this.f493e.b();
        if (J()) {
            b5.f.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        b5.f.f().i("Finalizing previously open sessions.");
        try {
            w(true, iVar);
            b5.f.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e8) {
            b5.f.f().e("Unable to finalize previously open sessions.", e8);
            return false;
        }
    }

    boolean J() {
        q qVar = this.m;
        return qVar != null && qVar.a();
    }

    List<File> L() {
        return this.g.f(s);
    }

    void O(String str) {
        this.f493e.h(new g(str));
    }

    Task<Void> P() {
        this.p.e(Boolean.TRUE);
        return this.q.a();
    }

    void Q(String str, String str2) {
        try {
            this.f492d.l(str, str2);
        } catch (IllegalArgumentException e8) {
            Context context = this.a;
            if (context != null && e5.g.w(context)) {
                throw e8;
            }
            b5.f.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void R(String str) {
        this.f492d.m(str);
    }

    Task<Void> S(Task<l5.d> task) {
        if (this.f496l.l()) {
            b5.f.f().i("Crash reports are available to be sent.");
            return T().q(new d(task));
        }
        b5.f.f().i("No crash reports are available to be sent.");
        this.o.e(Boolean.FALSE);
        return v4.k.e(null);
    }

    void W(long j, String str) {
        this.f493e.h(new e(j, str));
    }

    Task<Boolean> o() {
        if (this.r.compareAndSet(false, true)) {
            return this.o.a();
        }
        b5.f.f().k("checkForUnsentReports should only be called once per execution.");
        return v4.k.e(Boolean.FALSE);
    }

    Task<Void> t() {
        this.p.e(Boolean.FALSE);
        return this.q.a();
    }

    boolean u() {
        if (!this.c.c()) {
            String strD = D();
            return strD != null && this.j.c(strD);
        }
        b5.f.f().i("Found previous crash marker.");
        this.c.d();
        return true;
    }

    void z(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, l5.i iVar) {
        this.n = iVar;
        O(str);
        q qVar = new q(new a(), iVar, uncaughtExceptionHandler, this.j);
        this.m = qVar;
        Thread.setDefaultUncaughtExceptionHandler(qVar);
    }

    k(Context context, e5.h hVar, w wVar, s sVar, j5.f fVar, n nVar, e5.a aVar, f5.i iVar, f5.c cVar, o0 o0Var, b5.a aVar2, c5.a aVar3) {
        this.a = context;
        this.f493e = hVar;
        this.f494f = wVar;
        this.b = sVar;
        this.g = fVar;
        this.c = nVar;
        this.h = aVar;
        this.f492d = iVar;
        this.i = cVar;
        this.j = aVar2;
        this.f495k = aVar3;
        this.f496l = o0Var;
    }

    private void A(String str) {
        b5.f.f().i("Finalizing native report for session " + str);
        b5.g gVarA = this.j.a(str);
        File fileD = gVarA.d();
        if (fileD != null && fileD.exists()) {
            long jLastModified = fileD.lastModified();
            f5.c cVar = new f5.c(this.g, str);
            File fileI = this.g.i(str);
            if (!fileI.isDirectory()) {
                b5.f.f().k("Couldn't create directory to store native session files, aborting.");
                return;
            }
            y(jLastModified);
            List<z> listF = F(gVarA, str, this.g, cVar.b());
            a0.b(fileI, listF);
            b5.f.f().b("CrashlyticsController#finalizePreviousNativeSession");
            this.f496l.h(str, listF);
            cVar.a();
            return;
        }
        b5.f.f().k("No minidump data found for session " + str);
    }

    private static long E() {
        return G(System.currentTimeMillis());
    }

    private Task<Void> M(long j) {
        if (C()) {
            b5.f.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return v4.k.e(null);
        }
        b5.f.f().b("Logging app exception event to Firebase Analytics");
        return v4.k.c(new ScheduledThreadPoolExecutor(1), new h(j));
    }

    private static g5.c0.a p(w wVar, e5.a aVar) {
        return g5.c0.a.b(wVar.f(), aVar.f484e, aVar.f485f, wVar.a(), t.a(aVar.c).e(), aVar.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(String str) {
        long jE = E();
        b5.f.f().b("Opening a new session with ID " + str);
        this.j.d(str, String.format(Locale.US, "Crashlytics Android SDK/%s", m.l()), jE, g5.c0.b(p(this.f494f, this.h), r(), q()));
        this.i.e(str);
        this.f496l.o(str, jE);
    }

    void V(Thread thread, Throwable th) {
        this.f493e.g(new f(System.currentTimeMillis(), th, thread));
    }
}
