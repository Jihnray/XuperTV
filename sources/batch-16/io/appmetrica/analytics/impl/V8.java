package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class V8 {
    public static final Map h;
    public static final V8 i;
    public final InterfaceC0252yd a;
    public final uo b;
    public final z8 c;
    public final InterfaceC0155u9 d;
    public final Wb e;
    public final Vd f;
    public final O9 g;

    public V8(U8 u8) {
        this(u8.a, u8.b, u8.c, u8.d, u8.e, u8.f, u8.g);
    }

    static {
        HashMap map = new HashMap();
        map.put(ea.FIRST_OCCURRENCE, 1);
        map.put(ea.NON_FIRST_OCCURENCE, 0);
        map.put(ea.UNKNOWN, -1);
        h = Collections.unmodifiableMap(map);
        i = new V8(new Si(), new an(), new de(), new Ri(), new ka(), new la(), new ja());
    }

    public final f9 a(O8 o8, lh lhVar) {
        f9 f9Var = new f9();
        e9 e9VarA = this.f.a(o8.l, o8.m);
        a9 a9VarA = this.e.a(o8.g);
        if (e9VarA != null) {
            f9Var.g = e9VarA;
        }
        if (a9VarA != null) {
            f9Var.f = a9VarA;
        }
        String strA = this.a.a(o8.a);
        if (strA != null) {
            f9Var.d = strA;
        }
        f9Var.e = this.b.a(o8, lhVar);
        String str = o8.j;
        if (str != null) {
            f9Var.h = str;
        }
        Integer numA = this.d.a(o8);
        if (numA != null) {
            f9Var.c = numA.intValue();
        }
        Long l = o8.c;
        if (l != null) {
            f9Var.a = l.longValue();
        }
        Long l2 = o8.d;
        if (l2 != null) {
            f9Var.n = l2.longValue();
        }
        Long l3 = o8.e;
        if (l3 != null) {
            f9Var.o = l3.longValue();
        }
        Long l4 = o8.f;
        if (l4 != null) {
            f9Var.b = l4.longValue();
        }
        Integer num = o8.k;
        if (num != null) {
            f9Var.i = num.intValue();
        }
        f9Var.j = this.c.a(o8.o);
        j7 j7Var = o8.g;
        f9Var.k = j7Var != null ? new i6().a(j7Var.a) : -1;
        String str2 = o8.n;
        if (str2 != null) {
            f9Var.l = str2.getBytes();
        }
        ea eaVar = o8.p;
        Integer num2 = eaVar != null ? (Integer) h.get(eaVar) : null;
        if (num2 != null) {
            f9Var.m = num2.intValue();
        }
        n9 n9Var = o8.q;
        if (n9Var != null) {
            int iOrdinal = n9Var.ordinal();
            if (iOrdinal == 0) {
                f9Var.p = 0;
            } else if (iOrdinal == 1) {
                f9Var.p = 1;
            } else if (iOrdinal == 2) {
                f9Var.p = 2;
            }
        }
        Boolean bool = o8.r;
        if (bool != null) {
            f9Var.q = bool.booleanValue();
        }
        Integer num3 = o8.s;
        if (num3 != null) {
            f9Var.r = num3.intValue();
        }
        f9Var.s = ((ja) this.g).a(o8.t);
        return f9Var;
    }

    public V8(InterfaceC0252yd interfaceC0252yd, uo uoVar, z8 z8Var, InterfaceC0155u9 interfaceC0155u9, Wb wb, Vd vd, O9 o9) {
        this.a = interfaceC0252yd;
        this.b = uoVar;
        this.c = z8Var;
        this.d = interfaceC0155u9;
        this.e = wb;
        this.f = vd;
        this.g = o9;
    }

    public static U8 a() {
        return new U8(i);
    }
}
