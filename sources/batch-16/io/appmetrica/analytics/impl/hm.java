package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hm implements ProtobufConverter {
    public final C0275ze a = new C0275ze();
    public final ga b = new ga();
    public final Im c = new Im();
    public final g3 d = new g3();
    public final C0018o2 e = new C0018o2();
    public final C0223x6 f = new C0223x6();
    public final Em g = new Em();
    public final C0072qd h = new C0072qd();
    public final D9 i = new D9();

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0238xm fromModel(km kmVar) {
        C0238xm c0238xm = new C0238xm();
        c0238xm.s = kmVar.u;
        c0238xm.t = kmVar.v;
        String str = kmVar.a;
        if (str != null) {
            c0238xm.a = str;
        }
        List list = kmVar.f;
        if (list != null) {
            c0238xm.f = (String[]) list.toArray(new String[list.size()]);
        }
        List list2 = kmVar.g;
        if (list2 != null) {
            c0238xm.g = (String[]) list2.toArray(new String[list2.size()]);
        }
        List list3 = kmVar.b;
        if (list3 != null) {
            c0238xm.c = (String[]) list3.toArray(new String[list3.size()]);
        }
        List list4 = kmVar.h;
        if (list4 != null) {
            c0238xm.o = (String[]) list4.toArray(new String[list4.size()]);
        }
        Map<String, ? extends List<String>> map = kmVar.i;
        if (map != null) {
            c0238xm.h = this.f.fromModel(map);
        }
        C0253ye c0253ye = kmVar.s;
        if (c0253ye != null) {
            c0238xm.v = this.a.fromModel(c0253ye);
        }
        String str2 = kmVar.j;
        if (str2 != null) {
            c0238xm.j = str2;
        }
        String str3 = kmVar.c;
        if (str3 != null) {
            c0238xm.d = str3;
        }
        String str4 = kmVar.d;
        if (str4 != null) {
            c0238xm.e = str4;
        }
        String str5 = kmVar.e;
        if (str5 != null) {
            c0238xm.r = str5;
        }
        c0238xm.i = this.b.fromModel(kmVar.m);
        String str6 = kmVar.k;
        if (str6 != null) {
            c0238xm.k = str6;
        }
        String str7 = kmVar.l;
        if (str7 != null) {
            c0238xm.l = str7;
        }
        c0238xm.m = kmVar.p;
        c0238xm.b = kmVar.n;
        c0238xm.q = kmVar.o;
        RetryPolicyConfig retryPolicyConfig = kmVar.t;
        c0238xm.w = retryPolicyConfig.maxIntervalSeconds;
        c0238xm.x = retryPolicyConfig.exponentialMultiplier;
        String str8 = kmVar.q;
        if (str8 != null) {
            c0238xm.n = str8;
        }
        Hm hm = kmVar.r;
        if (hm != null) {
            this.c.getClass();
            C0214wm c0214wm = new C0214wm();
            c0214wm.a = hm.a;
            c0238xm.p = c0214wm;
        }
        c0238xm.u = kmVar.w;
        e3 e3Var = kmVar.x;
        if (e3Var != null) {
            this.d.getClass();
            C0059pm c0059pm = new C0059pm();
            c0059pm.a = e3Var.a;
            c0238xm.y = c0059pm;
        }
        n2 n2Var = kmVar.y;
        if (n2Var != null) {
            c0238xm.z = this.e.fromModel(n2Var);
        }
        c0238xm.A = this.g.a(kmVar.z);
        c0238xm.B = this.h.fromModel(kmVar.A);
        c0238xm.C = this.i.a(kmVar.B);
        return c0238xm;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final km toModel(C0238xm c0238xm) {
        jm jmVar = new jm(this.b.toModel(c0238xm.i));
        jmVar.a = c0238xm.a;
        jmVar.j = c0238xm.j;
        jmVar.c = c0238xm.d;
        jmVar.b = Arrays.asList(c0238xm.c);
        jmVar.g = Arrays.asList(c0238xm.g);
        jmVar.f = Arrays.asList(c0238xm.f);
        jmVar.d = c0238xm.e;
        jmVar.e = c0238xm.r;
        jmVar.h = Arrays.asList(c0238xm.o);
        jmVar.k = c0238xm.k;
        jmVar.l = c0238xm.l;
        jmVar.q = c0238xm.m;
        jmVar.o = c0238xm.b;
        jmVar.p = c0238xm.q;
        jmVar.t = c0238xm.s;
        jmVar.u = c0238xm.t;
        jmVar.r = c0238xm.n;
        jmVar.v = c0238xm.u;
        jmVar.w = new RetryPolicyConfig(c0238xm.w, c0238xm.x);
        jmVar.i = this.f.toModel(c0238xm.h);
        C0167um c0167um = c0238xm.v;
        if (c0167um != null) {
            this.a.getClass();
            jmVar.n = new C0253ye(c0167um.a, c0167um.b);
        }
        C0214wm c0214wm = c0238xm.p;
        if (c0214wm != null) {
            this.c.getClass();
            jmVar.s = new Hm(c0214wm.a);
        }
        C0059pm c0059pm = c0238xm.y;
        if (c0059pm != null) {
            this.d.getClass();
            jmVar.x = new e3(c0059pm.a);
        }
        C0037om c0037om = c0238xm.z;
        if (c0037om != null) {
            jmVar.y = this.e.toModel(c0037om);
        }
        C0190vm c0190vm = c0238xm.A;
        if (c0190vm != null) {
            this.g.getClass();
            jmVar.z = new Dm(c0190vm.a);
        }
        jmVar.A = this.h.toModel(c0238xm.B);
        rm rmVar = c0238xm.C;
        if (rmVar != null) {
            this.i.getClass();
            jmVar.B = new C9(rmVar.a);
        }
        return new km(jmVar);
    }
}
