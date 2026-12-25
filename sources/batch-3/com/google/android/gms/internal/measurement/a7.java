package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a7 {

    @Nullable
    private static volatile x6 h;
    public static final /* synthetic */ int l = 0;
    final w6 a;
    final String b;
    private final Object c;
    private volatile int d = -1;
    private volatile Object e;
    private final boolean f;
    private static final Object g = new Object();
    private static final AtomicReference i = new AtomicReference();
    private static final c7 j = new c7(r6.a, null);
    private static final AtomicInteger k = new AtomicInteger();

    abstract Object a(Object obj);

    public static void d() {
        k.incrementAndGet();
    }

    public static void e(final Context context) {
        if (h == null) {
            Object obj = g;
            synchronized (obj) {
                if (h == null) {
                    synchronized (obj) {
                        x6 x6Var = h;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (x6Var == null || x6Var.a() != context) {
                            c6.e();
                            b7.c();
                            k6.e();
                            h = new z5(context, l7.a(new h7() { // from class: com.google.android.gms.internal.measurement.q6
                                @Override // com.google.android.gms.internal.measurement.h7
                                public final Object b() {
                                    Context context2 = context;
                                    int i2 = a7.l;
                                    return m6.a(context2);
                                }
                            }));
                            k.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009e */
    public final Object b() {
        h6 h6VarB;
        Object objA;
        if (!this.f && this.b == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i2 = k.get();
        if (this.d < i2) {
            synchronized (this) {
                if (this.d < i2) {
                    x6 x6Var = h;
                    if (x6Var == null) {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                    w6 w6Var = this.a;
                    boolean z = w6Var.f;
                    if (w6Var.b == null) {
                        Context contextA = x6Var.a();
                        String str = this.a.a;
                        h6VarB = b7.b(contextA, null, new Runnable() { // from class: com.google.android.gms.internal.measurement.p6
                            @Override // java.lang.Runnable
                            public final void run() {
                                a7.d();
                            }
                        });
                    } else if (n6.a(x6Var.a(), this.a.b)) {
                        boolean z2 = this.a.h;
                        h6VarB = c6.b(x6Var.a().getContentResolver(), this.a.b, new Runnable() { // from class: com.google.android.gms.internal.measurement.p6
                            @Override // java.lang.Runnable
                            public final void run() {
                                a7.d();
                            }
                        });
                    } else {
                        h6VarB = null;
                    }
                    Object objA2 = (h6VarB == null || (objA = h6VarB.a(c())) == null) ? null : a(objA);
                    if (objA2 == null) {
                        if (this.a.e) {
                            objA2 = null;
                        } else {
                            String strA = k6.b(x6Var.a()).a(this.a.e ? null : this.b);
                            if (strA != null) {
                                objA2 = a(strA);
                            } else {
                                objA2 = null;
                            }
                        }
                        if (objA2 == null) {
                            objA2 = this.c;
                        }
                    }
                    f7 f7Var = (f7) x6Var.b().b();
                    if (f7Var.b()) {
                        e6 e6Var = (e6) f7Var.a();
                        w6 w6Var2 = this.a;
                        String strA2 = e6Var.a(w6Var2.b, null, w6Var2.d, this.b);
                        objA2 = strA2 == null ? this.c : a(strA2);
                    }
                    this.e = objA2;
                    this.d = i2;
                }
            }
        }
        return this.e;
    }

    public final String c() {
        String str = this.a.d;
        return this.b;
    }

    /* synthetic */ a7(w6 w6Var, String str, Object obj, boolean z, y6 y6Var) {
        if (w6Var.b != null) {
            this.a = w6Var;
            this.b = str;
            this.c = obj;
            this.f = true;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }
}
