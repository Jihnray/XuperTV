package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<x0> f308d;
    private final SharedPreferences a;
    private t0 b;
    private final Executor c;

    private synchronized void c() {
        this.b = t0.c(this.a, "topic_operation_queue", ",", this.c);
    }

    synchronized w0 b() {
        return w0.a(this.b.e());
    }

    synchronized boolean d(w0 w0Var) {
        return this.b.f(w0Var.e());
    }

    public static synchronized x0 a(Context context, Executor executor) {
        x0 x0Var;
        WeakReference<x0> weakReference = f308d;
        x0Var = weakReference != null ? weakReference.get() : null;
        if (x0Var == null) {
            x0Var = new x0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
            x0Var.c();
            f308d = new WeakReference<>(x0Var);
        }
        return x0Var;
    }

    private x0(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }
}
