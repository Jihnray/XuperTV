package com.google.firebase.iid;

import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.concurrent.GuardedBy;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
public class FirebaseInstanceId {
    private static u j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @GuardedBy("FirebaseInstanceId.class")
    static ScheduledExecutorService f241l;
    final Executor a;
    private final x4.d b;
    private final n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y5.d f244f;

    @GuardedBy("this")
    private boolean g;
    private final List<w5.a.InterfaceC0019a> h;
    private static final long i = TimeUnit.HOURS.toSeconds(8L);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f240k = Pattern.compile("\\AA[\\w-]{38}\\z");

    FirebaseInstanceId(x4.d dVar, n nVar, Executor executor, Executor executor2, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar2) {
        this.g = false;
        this.h = new ArrayList();
        if (n.c(dVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            if (j == null) {
                j = new u(dVar.j());
            }
        }
        this.b = dVar;
        this.c = nVar;
        this.f242d = new k(dVar, nVar, bVar, bVar2, dVar2);
        this.a = executor2;
        this.f243e = new s(executor);
        this.f244f = dVar2;
    }

    synchronized void B() {
        j.d();
    }

    synchronized void C(boolean z) {
        this.g = z;
    }

    synchronized void D() {
        if (this.g) {
            return;
        }
        E(0L);
    }

    synchronized void E(long j2) {
        f(new v(this, Math.min(Math.max(30L, j2 + j2), i)), j2);
        this.g = true;
    }

    x4.d g() {
        return this.b;
    }

    private <T> T b(Task<T> task) throws IOException {
        try {
            return (T) v4.k.b(task, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e8) {
            Throwable cause = e8.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    B();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e8);
        }
    }

    private static <T> T c(Task<T> task) throws InterruptedException {
        a4.n.j(task, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.b(d.a, new v4.d(countDownLatch) { // from class: com.google.firebase.iid.e
            private final CountDownLatch a;

            {
                this.a = countDownLatch;
            }

            public void onComplete(Task task2) {
                this.a.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return (T) l(task);
    }

    private String m() {
        return "[DEFAULT]".equals(this.b.l()) ? "" : this.b.n();
    }

    static boolean r() {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3);
    }

    static boolean t(@Nonnull String str) {
        return f240k.matcher(str).matches();
    }

    static boolean u(@Nonnull String str) {
        return str.contains(":");
    }

    boolean F(u.a aVar) {
        return aVar == null || aVar.c(this.c.a());
    }

    void a(w5.a.InterfaceC0019a interfaceC0019a) {
        this.h.add(interfaceC0019a);
    }

    String d() {
        return o(n.c(this.b), "*");
    }

    void f(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            if (f241l == null) {
                f241l = new ScheduledThreadPoolExecutor(1, new f4.a("FirebaseInstanceId"));
            }
            f241l.schedule(runnable, j2, TimeUnit.SECONDS);
        }
    }

    String h() {
        try {
            j.i(this.b.n());
            return (String) c(this.f244f.getId());
        } catch (InterruptedException e8) {
            throw new IllegalStateException(e8);
        }
    }

    @Deprecated
    public Task<l> j() {
        e(this.b);
        return k(n.c(this.b), "*");
    }

    @Deprecated
    public String n() {
        e(this.b);
        u.a aVarP = p();
        if (F(aVarP)) {
            D();
        }
        return u.a.b(aVarP);
    }

    @Deprecated
    public String o(String str, String str2) throws IOException {
        e(this.b);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((l) b(k(str, str2))).a();
        }
        throw new IOException("MAIN_THREAD");
    }

    u.a p() {
        return q(n.c(this.b), "*");
    }

    u.a q(String str, String str2) {
        return j.f(m(), str, str2);
    }

    public boolean s() {
        return this.c.g();
    }

    final /* synthetic */ Task w(String str, String str2, String str3, String str4) {
        j.h(m(), str, str2, str4, this.c.a());
        return v4.k.e(new m(str3, str4));
    }

    final /* synthetic */ Task y(final String str, final String str2, final String str3, final u.a aVar) {
        return this.f242d.d(str, str2, str3).p(this.a, new v4.h(this, str2, str3, str) { // from class: com.google.firebase.iid.g
            private final FirebaseInstanceId a;
            private final String b;
            private final String c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f247d;

            {
                this.a = this;
                this.b = str2;
                this.c = str3;
                this.f247d = str;
            }

            @Override // v4.h
            public Task a(Object obj) {
                return this.a.w(this.b, this.c, this.f247d, (String) obj);
            }
        }).e(h.a, new v4.f(this, aVar) { // from class: com.google.firebase.iid.i
            private final FirebaseInstanceId a;
            private final u.a b;

            {
                this.a = this;
                this.b = aVar;
            }

            @Override // v4.f
            public void onSuccess(Object obj) {
                this.a.x(this.b, (l) obj);
            }
        });
    }

    private static String A(String str) {
        if (!str.isEmpty() && !str.equalsIgnoreCase("fcm") && !str.equalsIgnoreCase("gcm")) {
            return str;
        }
        return "*";
    }

    private static void e(x4.d dVar) {
        a4.n.f(dVar.m().e(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        a4.n.f(dVar.m().c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        a4.n.f(dVar.m().b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        a4.n.b(u(dVar.m().c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        a4.n.b(t(dVar.m().b()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @Keep
    public static FirebaseInstanceId getInstance(x4.d dVar) {
        e(dVar);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) dVar.i(FirebaseInstanceId.class);
        a4.n.j(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    public static FirebaseInstanceId i() {
        return getInstance(x4.d.k());
    }

    private Task<l> k(final String str, String str2) {
        final String strA = A(str2);
        return v4.k.e(null).h(this.a, new v4.a(this, str, strA) { // from class: com.google.firebase.iid.c
            private final FirebaseInstanceId a;
            private final String b;
            private final String c;

            {
                this.a = this;
                this.b = str;
                this.c = strA;
            }

            @Override // v4.a
            public Object a(Task task) {
                return this.a.z(this.b, this.c, task);
            }
        });
    }

    private static <T> T l(Task<T> task) {
        if (task.o()) {
            return (T) task.k();
        }
        if (!task.m()) {
            if (task.n()) {
                throw new IllegalStateException(task.j());
            }
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
        throw new CancellationException("Task is already canceled");
    }

    final /* synthetic */ void x(u.a aVar, l lVar) {
        String strA = lVar.a();
        if (aVar == null || !strA.equals(aVar.a)) {
            Iterator<w5.a.InterfaceC0019a> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().a(strA);
            }
        }
    }

    final /* synthetic */ Task z(final String str, final String str2, Task task) {
        final String strH = h();
        final u.a aVarQ = q(str, str2);
        if (!F(aVarQ)) {
            return v4.k.e(new m(strH, aVarQ.a));
        }
        return this.f243e.a(str, str2, new s.a(this, strH, str, str2, aVarQ) { // from class: com.google.firebase.iid.f
            private final FirebaseInstanceId a;
            private final String b;
            private final String c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f245d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final u.a f246e;

            {
                this.a = this;
                this.b = strH;
                this.c = str;
                this.f245d = str2;
                this.f246e = aVarQ;
            }

            @Override // com.google.firebase.iid.s.a
            public Task start() {
                return this.a.y(this.b, this.c, this.f245d, this.f246e);
            }
        });
    }

    FirebaseInstanceId(x4.d dVar, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar2) {
        this(dVar, new n(dVar.j()), b.b(), b.b(), bVar, bVar2, dVar2);
    }
}
