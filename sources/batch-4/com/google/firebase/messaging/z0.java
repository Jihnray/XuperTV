package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class z0 {
    private static final long i = TimeUnit.HOURS.toSeconds(8L);
    private final Context a;
    private final e0 b;
    private final z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f314d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f316f;
    private final x0 h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, ArrayDeque<v4.i<Void>>> f315e = new l.a();
    private boolean g = false;

    synchronized boolean h() {
        return this.g;
    }

    synchronized void m(boolean z) {
        this.g = z;
    }

    boolean p() {
        while (true) {
            synchronized (this) {
                w0 w0VarB = this.h.b();
                if (w0VarB == null) {
                    if (g()) {
                        Log.d("FirebaseMessaging", "topic sync succeeded");
                    }
                    return true;
                }
                if (!k(w0VarB)) {
                    return false;
                }
                this.h.d(w0VarB);
                j(w0VarB);
            }
        }
    }

    private static <T> void b(Task<T> task) throws IOException {
        Throwable e8;
        try {
            v4.k.b(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e9) {
            e8 = e9;
            throw new IOException("SERVICE_NOT_AVAILABLE", e8);
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e10);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e11) {
            e8 = e11;
            throw new IOException("SERVICE_NOT_AVAILABLE", e8);
        }
    }

    private void c(String str) throws IOException {
        b(this.c.k(this.f314d.i(), str));
    }

    private void d(String str) throws IOException {
        b(this.c.l(this.f314d.i(), str));
    }

    static Task<z0> e(final FirebaseMessaging firebaseMessaging, final e0 e0Var, final z zVar, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return v4.k.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.y0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return z0.i(context, scheduledExecutorService, firebaseMessaging, e0Var, zVar);
            }
        });
    }

    static boolean g() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    private void j(w0 w0Var) {
        synchronized (this.f315e) {
            String strE = w0Var.e();
            if (this.f315e.containsKey(strE)) {
                ArrayDeque<v4.i<Void>> arrayDeque = this.f315e.get(strE);
                v4.i<Void> iVarPoll = arrayDeque.poll();
                if (iVarPoll != null) {
                    iVarPoll.c(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.f315e.remove(strE);
                }
            }
        }
    }

    boolean f() {
        return this.h.b() != null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c */
    boolean k(w0 w0Var) throws IOException {
        byte b;
        try {
            String strB = w0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (strB.equals("S")) {
                b = 0;
            } else {
                b = -1;
            }
            if (b == 0) {
                c(w0Var.c());
                if (g()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + w0Var.c() + " succeeded.");
                }
            } else if (b == 1) {
                d(w0Var.c());
                if (g()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + w0Var.c() + " succeeded.");
                }
            } else if (g()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + w0Var + ".");
            }
            return true;
        } catch (IOException e8) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e8.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e8.getMessage())) {
                if (e8.getMessage() != null) {
                    throw e8;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e8.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void l(Runnable runnable, long j) {
        this.f316f.schedule(runnable, j, TimeUnit.SECONDS);
    }

    void q(long j) {
        l(new a1(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), i)), j);
        m(true);
    }

    private z0(FirebaseMessaging firebaseMessaging, e0 e0Var, x0 x0Var, z zVar, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f314d = firebaseMessaging;
        this.b = e0Var;
        this.h = x0Var;
        this.c = zVar;
        this.a = context;
        this.f316f = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ z0 i(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, e0 e0Var, z zVar) {
        return new z0(firebaseMessaging, e0Var, x0.a(context, scheduledExecutorService), zVar, context, scheduledExecutorService);
    }

    private void n() {
        if (!h()) {
            q(0L);
        }
    }

    void o() {
        if (f()) {
            n();
        }
    }
}
