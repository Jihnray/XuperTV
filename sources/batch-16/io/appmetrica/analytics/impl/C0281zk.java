package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.common.TableDescription;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0281zk {
    public final b7 a;
    public Z6 b;
    public T2 c;
    public U2 d;
    public C0133tb e;
    public C0156ub f;
    public C0144tn g;
    public C0168un h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final LinkedHashMap j = new LinkedHashMap();
    public final LinkedHashMap k = new LinkedHashMap();

    public final IBinaryDataHelper a(Context context) {
        T2 t2 = this.c;
        if (t2 != null) {
            return t2;
        }
        T2 t3 = new T2(new rl(f(context)), "binary_data");
        this.c = t3;
        return t3;
    }

    public final synchronized IBinaryDataHelper b(Context context) {
        U2 u2;
        u2 = this.d;
        if (u2 == null) {
            u2 = new U2(a(context));
            this.d = u2;
        }
        return u2;
    }

    public final synchronized IBinaryDataHelper c(Context context) {
        return a(context);
    }

    public final synchronized Ia d(Context context) {
        C0156ub c0156ub;
        c0156ub = this.f;
        if (c0156ub == null) {
            C0133tb c0133tb = this.e;
            if (c0133tb == null) {
                c0133tb = new C0133tb(new rl(f(context)));
                this.e = c0133tb;
            }
            c0156ub = new C0156ub(c0133tb);
            this.f = c0156ub;
        }
        return c0156ub;
    }

    public final synchronized Ia e(Context context) {
        C0133tb c0133tb;
        c0133tb = this.e;
        if (c0133tb == null) {
            c0133tb = new C0133tb(new rl(f(context)));
            this.e = c0133tb;
        }
        return c0133tb;
    }

    public final synchronized Z6 f(Context context) {
        Z6 z6;
        z6 = this.b;
        if (z6 == null) {
            b7 b7Var = this.a;
            String strA = new a7(b7Var.a, b7Var.b, true).a(context, new gk());
            N6 n6 = AbstractC0222x5.c;
            n6.getClass();
            HashMap map = new HashMap();
            map.put("preferences", InterfaceC0151u5.a);
            map.put("binary_data", AbstractC0108s5.a);
            map.put("temp_cache", AbstractC0215wn.a);
            Iterator<ModuleServicesDatabase> it = C0026oa.I.p().b().iterator();
            while (it.hasNext()) {
                for (TableDescription tableDescription : it.next().getTables()) {
                    map.put(tableDescription.getTableName(), tableDescription.getColumnNames());
                }
            }
            in inVar = n6.c;
            X6 x6 = n6.a;
            V6 v6 = x6.e;
            W6 w6 = x6.f;
            qa qaVar = new qa(false);
            qaVar.a(114, new hk());
            Iterator<ModuleServicesDatabase> it2 = C0026oa.I.p().b().iterator();
            while (it2.hasNext()) {
                Iterator<TableDescription> it3 = it2.next().getTables().iterator();
                while (it3.hasNext()) {
                    for (Map.Entry<Integer, DatabaseScript> entry : it3.next().getDatabaseProviderUpgradeScript().entrySet()) {
                        qaVar.a(entry.getKey(), entry.getValue());
                    }
                }
            }
            ln lnVar = new ln("service database", map);
            inVar.getClass();
            z6 = new Z6(context, strA, new jn(v6, w6, qaVar, lnVar), PublicLogger.getAnonymousInstance());
            this.b = z6;
        }
        return z6;
    }

    public final synchronized Z6 c(Context context, R4 r4) {
        Object z6;
        String str = new I4(r4).a;
        LinkedHashMap linkedHashMap = this.i;
        z6 = linkedHashMap.get(str);
        if (z6 == null) {
            b7 b7Var = this.a;
            String strA = new a7(b7Var.a, b7Var.b, false).a(context, new I4(r4));
            N6 n6 = AbstractC0222x5.c;
            n6.getClass();
            Object[] objArr = new Object[1];
            String str2 = r4.b;
            if (str2 == null) {
                str2 = "main";
            }
            objArr[0] = str2;
            String str3 = String.format("component-%s", objArr);
            in inVar = n6.c;
            X6 x6 = n6.a;
            P6 p6 = x6.a;
            Q6 q6 = x6.b;
            qa qaVar = new qa(false);
            qaVar.a(112, new L4());
            ln lnVar = new ln(str3, n6.b.a);
            inVar.getClass();
            z6 = new Z6(context, strA, new jn(p6, q6, qaVar, lnVar), PublicLogger.getAnonymousInstance());
            linkedHashMap.put(str, z6);
        }
        return (Z6) z6;
    }

    public C0281zk(File file) {
        this.a = new b7(file);
    }

    public final synchronized IBinaryDataHelper a(Context context, R4 r4) {
        Object t2;
        String str = new I4(r4).a;
        LinkedHashMap linkedHashMap = this.k;
        t2 = linkedHashMap.get(str);
        if (t2 == null) {
            t2 = new T2(new rl(c(context, r4)), "binary_data");
            linkedHashMap.put(str, t2);
        }
        return (IBinaryDataHelper) t2;
    }

    public final synchronized Ia b(Context context, R4 r4) {
        Object c0133tb;
        String str = new I4(r4).a;
        LinkedHashMap linkedHashMap = this.j;
        c0133tb = linkedHashMap.get(str);
        if (c0133tb == null) {
            c0133tb = new C0133tb(new rl(c(context, r4)));
            linkedHashMap.put(str, c0133tb);
        }
        return (Ia) c0133tb;
    }
}
