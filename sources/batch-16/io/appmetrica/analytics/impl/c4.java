package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c4 {
    public static volatile c4 w;
    public final C0109s6 a;
    public final E7 b;
    public final S3 c;
    public final G1 d;
    public final C0015o e;
    public final Xk f;
    public final F5 g;
    public final m h;
    public final C0014nn i;
    public C0205wd j;
    public final C0083r0 k;
    public volatile Z3 l;
    public final Tc m;
    public volatile We n;
    public cj o;
    public final C0263z0 p;
    public final L1 q;
    public final da r;
    public volatile b0 s;
    public volatile N9 t;
    public volatile H7 u;
    public volatile d4 v;

    public c4(C0109s6 c0109s6, C0015o c0015o, S3 s3) {
        this(c0109s6, c0015o, s3, new m(c0015o));
    }

    public final C0015o a() {
        return this.e;
    }

    public final We b(Context context) {
        We we = this.n;
        if (we == null) {
            synchronized (this) {
                we = this.n;
                if (we == null) {
                    we = new We(c(context).a(context));
                    this.n = we;
                }
            }
        }
        return we;
    }

    public final C0083r0 c() {
        return this.k;
    }

    public c4(C0109s6 c0109s6, C0015o c0015o, S3 s3, m mVar) {
        this(c0109s6, new E7(), s3, mVar, new G1(), c0015o, new Xk(c0015o, mVar), new F5(c0015o), new C0014nn(), new C0083r0());
    }

    public static c4 l() {
        if (w == null) {
            synchronized (c4.class) {
                if (w == null) {
                    w = new c4(new C0109s6(), new C0015o(), new S3());
                }
            }
        }
        return w;
    }

    public final synchronized C0205wd a(Context context) {
        if (this.j == null) {
            this.j = new C0205wd(context, new no());
        }
        return this.j;
    }

    public final d4 c(Context context) {
        File file;
        d4 d4Var = this.v;
        if (d4Var == null) {
            synchronized (this) {
                d4Var = this.v;
                if (d4Var == null) {
                    String systemProperty = SystemPropertiesHelper.readSystemProperty("ro.yndx.metrica.db.dir");
                    String systemProperty2 = SystemPropertiesHelper.readSystemProperty("debug.yndx.iaa.db.dir");
                    if (me.l.j(systemProperty)) {
                        systemProperty = systemProperty2;
                    }
                    if (me.l.j(systemProperty)) {
                        file = null;
                    } else {
                        file = new File(systemProperty, context.getPackageName());
                        try {
                            file.mkdirs();
                        } catch (Exception unused) {
                            file = null;
                        }
                    }
                    d4Var = new d4(file);
                    this.v = d4Var;
                }
            }
        }
        return d4Var;
    }

    public final C0263z0 d() {
        return this.p;
    }

    public final G1 e() {
        return this.d;
    }

    public final L1 f() {
        return this.q;
    }

    public final S3 g() {
        return this.c;
    }

    public final F5 h() {
        return this.g;
    }

    public final C0109s6 i() {
        return this.a;
    }

    public final E7 j() {
        return this.b;
    }

    public final da k() {
        return this.r;
    }

    public final Z3 m() {
        Z3 z3 = this.l;
        if (z3 == null) {
            synchronized (this) {
                z3 = this.l;
                if (z3 == null) {
                    z3 = new Z3();
                    this.l = z3;
                }
            }
        }
        return z3;
    }

    public final C0109s6 n() {
        return this.a;
    }

    public final Xk o() {
        return this.f;
    }

    public c4(C0109s6 c0109s6, E7 e7, S3 s3, m mVar, G1 g1, C0015o c0015o, Xk xk, F5 f5, C0014nn c0014nn, C0083r0 c0083r0) {
        this.m = new Tc();
        this.p = new C0263z0();
        this.q = new L1();
        this.r = new da();
        new D7();
        this.u = new H7();
        this.a = c0109s6;
        this.b = e7;
        this.c = s3;
        this.h = mVar;
        this.d = g1;
        this.e = c0015o;
        this.f = xk;
        this.g = f5;
        this.i = c0014nn;
        this.k = c0083r0;
    }

    public final b0 b() {
        b0 b0Var = this.s;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.s;
                if (b0Var == null) {
                    b0Var = new b0(this.p, this.f, this.c);
                    this.s = b0Var;
                }
            }
        }
        return b0Var;
    }
}
