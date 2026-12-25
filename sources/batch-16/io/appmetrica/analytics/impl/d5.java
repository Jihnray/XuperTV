package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d5 {
    public final b5 a;
    public final c5 b;
    protected final Context c;
    public final R4 d;
    public final C0044p4 e;
    public final W4 f;
    protected final gm g;
    public final ih h;
    public final I8 i;
    public final ICommonExecutor j;
    public final Gb k;
    public final InterfaceC0131t9 l;
    public final int m;

    public d5(Context context, R4 r4, C0044p4 c0044p4, W4 w4, gm gmVar, ih ihVar, ICommonExecutor iCommonExecutor, int i, Gb gb, InterfaceC0131t9 interfaceC0131t9) {
        this(context, r4, c0044p4, w4, gmVar, ihVar, iCommonExecutor, new I8(), i, new b5(c0044p4.a), new c5(context, r4), gb, interfaceC0131t9);
    }

    public static Y8 c(Y4 y4) {
        return new Y8(y4);
    }

    public final N8 a() {
        Context context = this.c;
        R4 r4 = this.d;
        return new N8(new S8(context, r4), this.m);
    }

    public final M6 b(Y4 y4) {
        return new M6(y4, C0026oa.I.B().c(this.c, this.d), new I6(y4.c()), new g7());
    }

    public final b5 d() {
        return this.a;
    }

    public d5(Context context, R4 r4, C0044p4 c0044p4, W4 w4, gm gmVar, ih ihVar, ICommonExecutor iCommonExecutor, I8 i8, int i, b5 b5Var, c5 c5Var, Gb gb, InterfaceC0131t9 interfaceC0131t9) {
        this.c = context;
        this.d = r4;
        this.e = c0044p4;
        this.f = w4;
        this.g = gmVar;
        this.h = ihVar;
        this.j = iCommonExecutor;
        this.i = i8;
        this.m = i;
        this.a = b5Var;
        this.b = c5Var;
        this.k = gb;
        this.l = interfaceC0131t9;
    }

    public final Kk c() {
        return new Kk(this.c, this.d);
    }

    public final C0210wi d(Y4 y4) {
        C0210wi c0210wi = new C0210wi(y4, this.f.a(), this.j);
        Gb gb = this.k;
        synchronized (gb) {
            gb.c.add(c0210wi);
        }
        return c0210wi;
    }

    public final c5 e() {
        return this.b;
    }

    public final yo f() {
        yo yoVar;
        Co caVar;
        Bo boD = C0026oa.I.D();
        R4 r4 = this.d;
        synchronized (boD) {
            String strValueOf = String.valueOf(r4);
            LinkedHashMap linkedHashMap = boD.b;
            Object yoVar2 = linkedHashMap.get(strValueOf);
            if (yoVar2 == null) {
                Xe xe = new Xe(C0026oa.I.B().b(boD.a, r4));
                if (r4.d()) {
                    String str = "appmetrica_vital_" + r4.b + ".dat";
                    caVar = new h5(ud.j.h(new td.l[]{td.q.a(str, new ca(boD.a, str)), td.q.a("appmetrica_vital_main.dat", new ca(boD.a, "appmetrica_vital_main.dat"))}));
                } else {
                    caVar = new ca(boD.a, "appmetrica_vital_" + r4.b + ".dat");
                }
                yoVar2 = new yo(xe, caVar, strValueOf);
                linkedHashMap.put(strValueOf, yoVar2);
            }
            yoVar = (yo) yoVar2;
        }
        return yoVar;
    }

    public final Rg a(Y4 y4) {
        return new Rg(new jh(y4, this.h, new D3()), this.g, new gh(this.e));
    }

    public static Sk a(Y4 y4, yo yoVar, X4 x4) {
        Rk rk = new Rk(yoVar);
        return new Sk(y4, rk, x4, new ia(y4, rk, new Vk(y4.h(), ia.g), AbstractC0242y1.a(), new SystemTimeProvider()), new A2(y4, rk, new Vk(y4.h(), "background"), AbstractC0242y1.a(), new SystemTimeProvider()));
    }

    public static T4 b() {
        return new T4();
    }

    public final n3 b(Xe xe) {
        Context context = this.c;
        return new n3(context, xe, context.getPackageName(), new SafePackageManager());
    }

    public final l9 a(Xe xe, yo yoVar, Sk sk, M6 m6, j0 j0Var, Kk kk, C0210wi c0210wi) {
        return new l9(xe, yoVar, sk, m6, j0Var, this.i, kk, this.m, new a5(c0210wi), new SystemTimeProvider());
    }

    public static C0163ui a(Y4 y4, Y8 y8) {
        return new C0163ui(y8, y4);
    }

    public InterfaceC0092r9 a(InterfaceC0201w9 interfaceC0201w9, M6 m6, Rg rg, C0044p4 c0044p4, R4 r4, Xe xe) {
        return this.l.a(interfaceC0201w9, m6, rg, c0044p4, r4, xe).a();
    }

    public final C0064q2 a(Xe xe) {
        return new C0064q2(this.d, xe);
    }
}
