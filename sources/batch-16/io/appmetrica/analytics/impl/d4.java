package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d4 {
    public final b7 a;
    public C0133tb b;
    public C0156ub c;
    public ac d;

    public final synchronized Ia a(Context context) {
        C0156ub c0156ub;
        c0156ub = this.c;
        if (c0156ub == null) {
            c0156ub = new C0156ub(c(context));
            this.c = c0156ub;
        }
        return c0156ub;
    }

    public final synchronized Ia b(Context context) {
        return c(context);
    }

    public final Ia c(Context context) {
        ac acVar;
        C0133tb c0133tb = this.b;
        if (c0133tb == null) {
            synchronized (this) {
                acVar = this.d;
                if (acVar == null) {
                    b7 b7Var = this.a;
                    String strA = new a7(b7Var.a, b7Var.b, true).a(context, new O3());
                    N6 n6 = AbstractC0222x5.c;
                    n6.getClass();
                    HashMap map = new HashMap();
                    map.put("preferences", InterfaceC0151u5.a);
                    in inVar = n6.c;
                    X6 x6 = n6.a;
                    T6 t6 = x6.c;
                    U6 u6 = x6.d;
                    qa qaVar = new qa(false);
                    qaVar.a(112, new P3());
                    ln lnVar = new ln("service database", map);
                    inVar.getClass();
                    acVar = new ac(context, strA, new Z9(strA), new jn(t6, u6, qaVar, lnVar));
                    this.d = acVar;
                }
            }
            c0133tb = new C0133tb(acVar);
            this.b = c0133tb;
        }
        return c0133tb;
    }

    public d4(File file) {
        this.a = new b7(file);
    }
}
