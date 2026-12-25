package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0232xg {
    public final Context a;
    public final SafePackageManager b;
    public final Sa c;
    public final Ec d;
    public final long e;
    public final String f;
    public final String g;

    public C0232xg(Context context, SafePackageManager safePackageManager, Sa sa) {
        this.a = context;
        this.b = safePackageManager;
        this.c = sa;
        Ec ec = new Ec(0);
        ec.a(EnumC0007ng.d, 1);
        ec.a(EnumC0007ng.c, 2);
        this.d = ec;
        this.e = TimeUnit.DAYS.toSeconds(1L);
        this.f = "com.android.vending";
        this.g = "com.huawei.appmarket";
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0098 */
    public final C0031og a(List list) {
        C0031og c0031og;
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            return (C0031og) list.get(0);
        }
        SafePackageManager safePackageManager = this.b;
        Context context = this.a;
        PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), 0);
        if (packageInfo != null) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(packageInfo.firstInstallTime);
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            C0031og c0031og2 = (C0031og) it.next();
            td.l lVarA = td.q.a(c0031og2, Long.valueOf(Math.abs(c0031og2.c - seconds)));
            while (it.hasNext()) {
                C0031og c0031og3 = (C0031og) it.next();
                td.l lVarA2 = td.q.a(c0031og3, Long.valueOf(Math.abs(c0031og3.c - seconds)));
                if (vd.a.a((Comparable) lVarA.d(), (Comparable) lVarA2.d()) > 0) {
                    lVarA = lVarA2;
                }
            }
            c0031og = (C0031og) lVarA.a();
            if (((Number) lVarA.b()).longValue() >= this.e) {
                c0031og = null;
            }
        } else {
            c0031og = null;
        }
        if (c0031og == null) {
            Comparator comparator = new Comparator() { // from class: io.appmetrica.analytics.impl.lr
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C0232xg.a(this.a, (C0031og) obj, (C0031og) obj2);
                }
            };
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            C0031og c0031og4 = (C0031og) it2.next();
            while (it2.hasNext()) {
                C0031og c0031og5 = (C0031og) it2.next();
                if (comparator.compare(c0031og4, c0031og5) < 0) {
                    c0031og4 = c0031og5;
                }
            }
            c0031og = c0031og4;
        }
        Sa sa = this.c;
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList(ud.j.m(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C0031og c0031og6 = (C0031og) it3.next();
            arrayList.add(new JSONObject().put("referrer", c0031og6.a).put("install_timestamp_seconds", c0031og6.c).put("click_timestamp_seconds", c0031og6.b).put(AdRevenueConstants.SOURCE_KEY, c0031og6.d.a));
        }
        sa.reportEvent("several_filled_referrers", jSONObject.put("candidates", mo.a((Collection) arrayList) ? null : new JSONArray((Collection) arrayList)).put("chosen", new JSONObject().put("referrer", c0031og.a).put("install_timestamp_seconds", c0031og.c).put("click_timestamp_seconds", c0031og.b).put(AdRevenueConstants.SOURCE_KEY, c0031og.d.a)).putOpt("install_time", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : null).toString());
        return c0031og;
    }

    public /* synthetic */ C0232xg(Context context) {
        this(context, new SafePackageManager(), AbstractC0242y1.a());
    }

    public static final int a(C0232xg c0232xg, C0031og c0031og, C0031og c0031og2) {
        int iA = ge.a.a(c0031og.c - c0031og2.c);
        return iA == 0 ? ((Number) c0232xg.d.a(c0031og.d)).intValue() - ((Number) c0232xg.d.a(c0031og2.d)).intValue() : iA;
    }
}
