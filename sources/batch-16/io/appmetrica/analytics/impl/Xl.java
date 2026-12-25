package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Xl {
    public final HashSet a;
    public final HashMap b;
    public final Ul c;
    public List d;
    public HashMap e;
    public long f;
    public boolean g;
    public long h;
    public final We i;
    public final P j;
    public final D3 k;
    public final y6 l;
    public final U9 m;
    public final T9 n;
    public final qo o;

    public Xl(Context context, We we) {
        this(we, new P(), new D3(), c4.l().a(context), new y6(), new U9(), new T9(), new qo());
    }

    public final synchronized boolean a(List list) {
        boolean z;
        boolean z2;
        z = true;
        boolean z3 = !a(ud.j.D(list, dm.a));
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            if (this.a.contains((String) it.next())) {
                z2 = true;
                break;
            }
        }
        boolean z4 = dm.b.currentTimeSeconds() > this.h;
        if (!z3 && !z2 && !z4 && !this.g) {
            z = false;
        }
        return z;
    }

    public final void b(IdentifiersResult identifiersResult) {
        if (a(identifiersResult)) {
            return;
        }
        this.b.put("appmetrica_clids", identifiersResult);
    }

    public final void c(IdentifiersResult identifiersResult) {
        if (identifiersResult != null) {
            qo qoVar = this.o;
            String str = identifiersResult.id;
            qoVar.getClass();
            if (qo.a(str)) {
                this.b.put("appmetrica_uuid", identifiersResult);
            }
        }
    }

    public final synchronized boolean b() {
        return a(Arrays.asList("appmetrica_clids", "appmetrica_device_id_hash", "appmetrica_device_id", "appmetrica_get_ad_url", "appmetrica_report_ad_url", "appmetrica_uuid"));
    }

    public final void c() {
        W9 w9;
        We weD = this.i.i((IdentifiersResult) this.b.get("appmetrica_uuid")).e((IdentifiersResult) this.b.get("appmetrica_device_id")).d((IdentifiersResult) this.b.get("appmetrica_device_id_hash")).a((IdentifiersResult) this.b.get("appmetrica_get_ad_url")).b((IdentifiersResult) this.b.get("appmetrica_report_ad_url")).e(this.f).h((IdentifiersResult) this.b.get("appmetrica_clids")).j(Gm.a(this.e)).f((IdentifiersResult) this.b.get("appmetrica_google_adv_id")).g((IdentifiersResult) this.b.get("appmetrica_huawei_oaid")).j((IdentifiersResult) this.b.get("appmetrica_yandex_adv_id")).b(this.g).c(this.l.d).d(this.h);
        U9 u9 = this.m;
        synchronized (u9) {
            w9 = u9.b;
        }
        weD.a(w9).b();
    }

    public Xl(We we, P p, D3 d3, C0205wd c0205wd, y6 y6Var, U9 u9, T9 t9, qo qoVar) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.b = new HashMap();
        this.c = new Ul();
        hashSet.add("appmetrica_google_adv_id");
        hashSet.add("appmetrica_huawei_oaid");
        hashSet.add("appmetrica_yandex_adv_id");
        this.i = we;
        this.j = p;
        this.k = d3;
        this.l = y6Var;
        this.m = u9;
        this.n = t9;
        this.o = qoVar;
        c(c0205wd.a());
        a("appmetrica_device_id", we.j());
        a("appmetrica_device_id_hash", we.i());
        a("appmetrica_get_ad_url", we.d());
        a("appmetrica_report_ad_url", we.e());
        b(we.o());
        a("appmetrica_google_adv_id", we.l());
        a("appmetrica_huawei_oaid", we.m());
        a("appmetrica_yandex_adv_id", we.r());
        y6Var.a(we.h());
        u9.a(we.k());
        this.d = we.g();
        String strI = we.i((String) null);
        this.e = strI != null ? Gm.a(strI) : null;
        this.g = we.a(true);
        this.f = we.b(0L);
        this.h = we.n();
        c();
    }

    public final boolean a() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.b.get("appmetrica_clids");
        if (!a(identifiersResult) && identifiersResult.id.isEmpty()) {
            return mo.a((Map) this.e);
        }
        return true;
    }

    public static boolean a(IdentifiersResult identifiersResult) {
        return identifiersResult == null || identifiersResult.id == null;
    }

    public final void a(String str, IdentifiersResult identifiersResult) {
        if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.id)) {
            return;
        }
        this.b.put(str, identifiersResult);
    }

    public final synchronized boolean a(Collection collection) {
        Boolean bool;
        String str;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            IdentifiersResult identifiersResult = (IdentifiersResult) this.b.get(str2);
            if (identifiersResult == null) {
                identifiersResult = (IdentifiersResult) this.l.c.get(str2);
            }
            if (identifiersResult == null) {
                W9 w9 = this.m.b;
                if (!kotlin.jvm.internal.k.a(str2, "appmetrica_lib_ssl_enabled") || (bool = w9.a) == null) {
                    identifiersResult = null;
                } else {
                    boolean zBooleanValue = bool.booleanValue();
                    IdentifierStatus identifierStatus = w9.b;
                    String str3 = w9.c;
                    if (zBooleanValue) {
                        str = "true";
                    } else {
                        if (zBooleanValue) {
                            throw new td.k();
                        }
                        str = "false";
                    }
                    identifiersResult = new IdentifiersResult(str, identifierStatus, str3);
                }
            }
            if ("appmetrica_clids".equals(str2)) {
                if (this.g || a(identifiersResult) || (identifiersResult.id.isEmpty() && !mo.a((Map) this.e))) {
                    return false;
                }
            } else if ("appmetrica_lib_ssl_enabled".equals(str2)) {
                if (identifiersResult == null) {
                    return false;
                }
            } else if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.id)) {
                return false;
            }
        }
        return true;
    }
}
