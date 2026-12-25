package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.executors.SynchronizedBlockingExecutor;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.FinalConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Bm {
    public final Cm a;
    public volatile NetworkTask b;

    public final Context b() {
        return this.a.a;
    }

    public final synchronized NetworkTask c() {
        NetworkTask networkTask;
        if (g()) {
            networkTask = this.b;
            if (networkTask == null || networkTask.isRemoved()) {
                cm cmVarD = d();
                Wd wd = Wd.a;
                Yl yl = new Yl(new he(), oa.I.p());
                FinalConfigProvider finalConfigProvider = new FinalConfigProvider(cmVarD);
                networkTask = new NetworkTask(new SynchronizedBlockingExecutor(), new q5(this.a.a), new AllHostsExponentialBackoffPolicy(Wd.a.a(Ud.b)), new zm(this, new Sl(), new FullUrlFormer(yl, finalConfigProvider), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), finalConfigProvider), ud.j.e(), Wd.c);
                this.b = networkTask;
            }
        } else {
            networkTask = null;
        }
        return networkTask;
    }

    public final synchronized boolean g() {
        boolean z;
        boolean z2 = false;
        if (oa.I.h().isRestrictedForSdk()) {
            return false;
        }
        gm gmVarE = e();
        Set set = dm.a;
        boolean z3 = true;
        if (gmVarE.w) {
            z = true;
        } else {
            if (dm.b.currentTimeSeconds() > gmVarE.o + ((long) gmVarE.z.a)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            z3 = z;
        } else {
            if (dm.a(gmVarE.d) && dm.a(gmVarE.a) && dm.a(gmVarE.b)) {
                z2 = true;
            }
            boolean z4 = !z2;
            D3 d3 = this.a.k;
            Map map = d().h;
            A3 a3 = this.a.j;
            d3.getClass();
            boolean zA = D3.a(map, gmVarE, a3);
            if (z4 || zA) {
                z3 = z4;
            }
        }
        return z3;
    }

    public final synchronized void h() {
        this.b = null;
    }

    public final R4 a() {
        return this.a.f;
    }

    public final cm d() {
        return (cm) this.a.l.a();
    }

    public final gm e() {
        gm gmVar;
        Jl jl = this.a.l;
        synchronized (jl) {
            gmVar = jl.c.a;
        }
        return gmVar;
    }

    public final void f() {
        gm gmVar;
        Jl jl = this.a.l;
        synchronized (jl) {
            gmVar = jl.c.a;
        }
        km kmVar = gmVar.c;
        jm jmVarA = kmVar.a(kmVar.m);
        String strA = gmVar.a;
        String str = gmVar.b;
        qo qoVar = this.a.n;
        String str2 = gmVar.d;
        qoVar.getClass();
        if (!qo.a(str2)) {
            jmVarA.a = this.a.m.a().id;
        }
        String str3 = gmVar.a;
        if (str3 == null || str3.length() == 0) {
            strA = this.a.h.a();
            str = "";
        }
        List list = this.a.c.e;
        if (list == null || !(!list.isEmpty())) {
            list = null;
        }
        jmVarA.g = list;
        gm gmVar2 = new gm(strA, str, new km(jmVarA));
        b(gmVar2);
        a(gmVar2);
    }

    public Bm(Cm cm) {
        this.a = cm;
    }

    public final synchronized void b(gm gmVar) {
        this.a.l.a(gmVar);
        fm fmVar = this.a.g;
        fmVar.b.a(gmVar.a);
        fmVar.b.b(gmVar.b);
        fmVar.a.save(gmVar.c);
        this.a.e.a(gmVar);
    }

    public final synchronized boolean a(List<String> list, Map<String, String> map) {
        return !dm.a(e(), list, map, new Am(this));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e */
    public final gm a(em emVar, cm cmVar, long j) {
        String str;
        boolean zEquals;
        String strA = Gm.a(cmVar.h);
        Map map = cmVar.i.a;
        String str2 = emVar.j;
        String str3 = e().k;
        if (!Gm.a(Gm.a(str2))) {
            str2 = Gm.a(Gm.a(str3)) ? str3 : null;
        }
        String str4 = e().a;
        if (str4 != null) {
            str = me.l.j(str4) ^ true ? str4 : null;
            if (str == null) {
                str = emVar.h;
            }
        } else {
            str = emVar.h;
        }
        jm jmVar = new jm(emVar.b);
        String str5 = emVar.i;
        jmVar.o = this.a.i.currentTimeSeconds();
        jmVar.a = e().d;
        jmVar.c = emVar.d;
        jmVar.f = emVar.c;
        jmVar.g = cmVar.e;
        jmVar.b = emVar.e;
        jmVar.d = emVar.f;
        jmVar.e = emVar.g;
        jmVar.h = emVar.n;
        jmVar.i = emVar.o;
        jmVar.j = str2;
        jmVar.k = strA;
        this.a.k.getClass();
        HashMap mapA = Gm.a(str2);
        if (mo.a(map)) {
            zEquals = mo.a(mapA);
        } else {
            zEquals = mapA.equals(map);
        }
        jmVar.q = zEquals;
        jmVar.l = Gm.a(map);
        jmVar.r = emVar.m;
        jmVar.n = emVar.k;
        jmVar.s = emVar.p;
        jmVar.p = true;
        jmVar.t = j;
        cm cmVarD = d();
        if (cmVarD.n == 0) {
            cmVarD.n = j;
        }
        jmVar.u = cmVarD.n;
        jmVar.v = false;
        jmVar.w = emVar.q;
        jmVar.x = emVar.r;
        jmVar.y = emVar.s;
        jmVar.z = emVar.t;
        jmVar.A = emVar.u;
        jmVar.B = emVar.v;
        return new gm(str, str5, new km(jmVar));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034 */
    public final void a(em emVar, cm cmVar, Map<String, ? extends List<String>> map) {
        Long lValueOf;
        gm gmVarA;
        synchronized (this) {
            if (mo.a(map)) {
                lValueOf = null;
            } else {
                List list = (List) CollectionUtils.getFromMapIgnoreCase(map, "Date");
                if (mo.a(list)) {
                    lValueOf = null;
                } else {
                    try {
                        lValueOf = Long.valueOf(new SimpleDateFormat("E, d MMM yyyy HH:mm:ss z", Locale.US).parse((String) list.get(0)).getTime());
                    } catch (Throwable unused) {
                        lValueOf = null;
                    }
                }
            }
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
            Xj.a.a(jLongValue, emVar.l);
            gmVarA = a(emVar, cmVar, jLongValue);
            h();
            b(gmVarA);
            td.t tVar = td.t.a;
        }
        a(gmVarA);
    }

    public final void a(gm gmVar) {
        ArrayList arrayList;
        Cm cm = this.a;
        Gl gl = cm.d;
        String str = cm.b;
        synchronized (gl.a.b) {
            Il il = gl.a;
            il.c = gmVar;
            Collection collection = (Collection) il.a.a.get(str);
            if (collection == null) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(collection);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Rl) it.next()).a(gmVar);
        }
    }

    public final void a(Kl kl) {
        synchronized (this) {
            this.b = null;
        }
        Cm cm = this.a;
        cm.d.a(((R4) cm.f).a, kl, e());
    }

    public final synchronized void a(am amVar) {
        this.a.l.a(amVar);
        cm cmVarD = d();
        if (cmVarD.k) {
            List list = cmVarD.j;
            if (list != null && !list.isEmpty()) {
                if (!mo.a(list, cmVarD.e)) {
                    gm gmVarE = e();
                    km kmVar = gmVarE.c;
                    jm jmVarA = kmVar.a(kmVar.m);
                    String str = gmVarE.a;
                    String str2 = gmVarE.b;
                    jmVarA.g = list;
                    gm gmVar = new gm(str, str2, new km(jmVarA));
                    b(gmVar);
                    a(gmVar);
                }
            } else {
                List list2 = cmVarD.e;
                if (list2 != null && (!list2.isEmpty())) {
                    gm gmVarE2 = e();
                    km kmVar2 = gmVarE2.c;
                    jm jmVarA2 = kmVar2.a(kmVar2.m);
                    String str3 = gmVarE2.a;
                    String str4 = gmVarE2.b;
                    jmVarA2.g = null;
                    gm gmVar2 = new gm(str3, str4, new km(jmVarA2));
                    b(gmVar2);
                    a(gmVar2);
                }
            }
        }
    }
}
