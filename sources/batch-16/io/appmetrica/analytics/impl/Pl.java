package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Pl implements Ql {
    public static final Map k = Collections.unmodifiableMap(new Ml());
    public final List a;
    public final C0234xi b;
    public final Xl c;
    public final Handler d;
    public PublicLogger e;
    public final Nl f;
    public final Object g;
    public final WeakHashMap h;
    public HashMap i;
    public boolean j;

    public Pl(Context context, C0234xi c0234xi, We we, Handler handler) {
        this(c0234xi, new Xl(context, we), handler);
    }

    public final void a(StartupParamsCallback startupParamsCallback, List<String> list, Map<String, String> map) {
        synchronized (this.g) {
            Xl xl = this.c;
            xl.getClass();
            if (!mo.a((Map) map) && !mo.a(map, xl.e)) {
                xl.e = new HashMap(map);
                xl.g = true;
                xl.c();
            }
            a(startupParamsCallback, list);
            if (this.c.a((List) list)) {
                a(list, new Ol(this, startupParamsCallback), map, true);
            } else {
                a(new Bundle(), startupParamsCallback);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x008e */
    public final void b(Bundle bundle) {
        IdentifiersResult identifiersResultA = T3.a(bundle, "Uuid");
        IdentifiersResult identifiersResultA2 = T3.a(bundle, "DeviceId");
        IdentifiersResult identifiersResultA3 = T3.a(bundle, "DeviceIdHash");
        IdentifiersResult identifiersResultA4 = T3.a(bundle, "AdUrlReport");
        IdentifiersResult identifiersResultA5 = T3.a(bundle, "AdUrlGet");
        IdentifiersResult identifiersResultA6 = T3.a(bundle, "Clids");
        IdentifiersResult identifiersResultA7 = T3.a(bundle, "RequestClids");
        IdentifiersResult identifiersResultA8 = T3.a(bundle, "GAID");
        IdentifiersResult identifiersResultA9 = T3.a(bundle, "HOAID");
        IdentifiersResult identifiersResultA10 = T3.a(bundle, "YANDEX_ADV_ID");
        IdentifiersResult identifiersResultA11 = T3.a(bundle, "CUSTOM_SDK_HOSTS");
        long j = bundle.getLong("ServerTimeOffset");
        long j2 = bundle.getLong("NextStartupTime");
        W9 w9A = T3.a(bundle);
        Bundle bundle2 = bundle.getBundle("module_configs");
        Xl xl = this.c;
        synchronized (xl) {
            IdentifiersResult identifiersResult = (IdentifiersResult) xl.b.get("appmetrica_uuid");
            if (identifiersResult != null) {
                qo qoVar = xl.o;
                String str = identifiersResult.id;
                qoVar.getClass();
                if (!qo.a(str)) {
                    xl.c(identifiersResultA);
                }
            } else {
                xl.c(identifiersResultA);
            }
            xl.a("appmetrica_device_id", identifiersResultA2);
            xl.a("appmetrica_device_id_hash", identifiersResultA3);
            xl.b.put("appmetrica_google_adv_id", identifiersResultA8);
            xl.b.put("appmetrica_huawei_oaid", identifiersResultA9);
            xl.b.put("appmetrica_yandex_adv_id", identifiersResultA10);
            xl.l.a(identifiersResultA11);
            xl.m.a(w9A);
            if (!Xl.a(identifiersResultA5)) {
                xl.b.put("appmetrica_get_ad_url", identifiersResultA5);
            }
            if (!Xl.a(identifiersResultA4)) {
                xl.b.put("appmetrica_report_ad_url", identifiersResultA4);
            }
            xl.f = j;
            D3 d3 = xl.k;
            HashMap map = xl.e;
            HashMap mapA = hb.a(identifiersResultA7.id);
            d3.getClass();
            if (mo.a((Map) map) ? mo.a((Map) mapA) : map.equals(mapA)) {
                xl.b.put("appmetrica_clids", identifiersResultA6);
                xl.g = false;
            }
            xl.h = j2;
            xl.c();
        }
        c4.l().m().a(bundle2, new SdkIdentifiers(identifiersResultA.id, identifiersResultA2.id, identifiersResultA3.id));
        h();
    }

    public Pl(C0234xi c0234xi, Xl xl, Handler handler) {
        this.a = Arrays.asList("appmetrica_uuid", "appmetrica_device_id", "appmetrica_device_id_hash", "appmetrica_get_ad_url", "appmetrica_report_ad_url", "appmetrica_clids");
        this.g = new Object();
        this.h = new WeakHashMap();
        this.j = false;
        this.b = c0234xi;
        this.c = xl;
        this.d = handler;
        this.f = new Nl(this);
    }

    public final B6 c() {
        return this.f;
    }

    public final String d() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.c.b.get("appmetrica_device_id");
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.id;
    }

    public final Y9 e() {
        W9 w9;
        Xl xl = this.c;
        T9 t9 = xl.n;
        U9 u9 = xl.m;
        synchronized (u9) {
            w9 = u9.b;
        }
        t9.getClass();
        Boolean bool = w9.a;
        return new Y9();
    }

    public final long f() {
        return this.c.f;
    }

    public final String g() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.c.b.get("appmetrica_uuid");
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.id;
    }

    public final void h() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry entry : this.h.entrySet()) {
            List list = (List) entry.getValue();
            if (this.c.a((Collection) list)) {
                weakHashMap.put((StartupParamsCallback) entry.getKey(), list);
            }
        }
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            StartupParamsCallback startupParamsCallback = (StartupParamsCallback) ((Map.Entry) it.next()).getKey();
            if (startupParamsCallback != null) {
                a(new Bundle(), startupParamsCallback);
            }
        }
        weakHashMap.clear();
    }

    public final void i() {
        synchronized (this.g) {
            if (!this.j || this.c.b()) {
                this.j = true;
                a(this.a, this.f, this.i, false);
            }
        }
    }

    public final void a(Bundle bundle) {
        b(bundle, null);
    }

    public final void a(PublicLogger publicLogger) {
        this.e = publicLogger;
    }

    public final void a(List list, B6 b6, Map map, boolean z) {
        C6 c6 = new C6(this.d, b6);
        C0234xi c0234xi = this.b;
        c0234xi.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.IdentifiersData", new Ya(c6, list, map, z));
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = AbstractC0226x9.a;
        N3 n3 = new N3("", "", 1536, 0, anonymousInstance);
        ((Q5) n3).m = bundle;
        G4 g4 = c0234xi.a;
        c0234xi.a(C0234xi.a(n3, g4), g4, 1, (Map) null);
    }

    public final void a(Map<String, String> map) {
        if (mo.a((Map) map)) {
            return;
        }
        synchronized (this.g) {
            HashMap mapB = Gm.b(map);
            this.i = mapB;
            this.b.a(mapB);
            Xl xl = this.c;
            xl.getClass();
            if (!mo.a((Map) mapB) && !mo.a(mapB, xl.e)) {
                xl.e = new HashMap(mapB);
                xl.g = true;
                xl.c();
            }
        }
    }

    public final void a(String str) {
        synchronized (this.g) {
            this.b.a(str);
        }
    }

    public final void a(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        Kl kl;
        if (this.h.containsKey(startupParamsCallback)) {
            List list = (List) this.h.get(startupParamsCallback);
            if (this.c.a((Collection) list)) {
                startupParamsCallback.onReceive(a(list));
            } else {
                StartupParamsCallback.Reason reason = null;
                if (bundle.containsKey("startup_error_key_code")) {
                    int i = bundle.getInt("startup_error_key_code");
                    kl = Kl.b;
                    if (i == 1) {
                        kl = Kl.c;
                    } else if (i == 2) {
                        kl = Kl.d;
                    }
                } else {
                    kl = null;
                }
                if (kl == null) {
                    if (!this.c.a()) {
                        PublicLogger publicLogger = this.e;
                        if (publicLogger != null) {
                            publicLogger.warning("Clids error. Passed clids: %s, and clids from server are empty.", this.i);
                        }
                        reason = new StartupParamsCallback.Reason("INCONSISTENT_CLIDS");
                    } else {
                        kl = Kl.b;
                    }
                }
                if (reason == null) {
                    reason = (StartupParamsCallback.Reason) CollectionUtils.getOrDefault(k, kl, StartupParamsCallback.Reason.UNKNOWN);
                }
                startupParamsCallback.onRequestError(reason, a(list));
            }
            this.h.remove(startupParamsCallback);
            if (this.h.isEmpty()) {
                C0040p0 c0040p0 = this.b.d;
                synchronized (c0040p0.f) {
                    c0040p0.c = false;
                    c0040p0.c();
                }
            }
        }
    }

    public final void b(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        synchronized (this.g) {
            b(bundle);
            h();
            if (startupParamsCallback != null) {
                a(bundle, startupParamsCallback);
            }
        }
    }

    public final void b(List<String> list) {
        synchronized (this.g) {
            List list2 = this.c.d;
            if (mo.a((Collection) list)) {
                if (!mo.a((Collection) list2)) {
                    Xl xl = this.c;
                    xl.d = null;
                    xl.i.a((List<String>) null);
                    this.b.a((List) null);
                }
            } else if (!mo.a(list, list2)) {
                Xl xl2 = this.c;
                xl2.d = list;
                xl2.i.a(list);
                this.b.a(list);
            } else {
                this.b.a(list2);
            }
        }
    }

    public final StartupParamsCallback.Result a(List list) {
        HashMap map = new HashMap();
        Xl xl = this.c;
        synchronized (xl) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                IdentifiersResult identifiersResult = (IdentifiersResult) xl.b.get(str);
                if (identifiersResult != null) {
                    map.put(str, xl.c.a(identifiersResult));
                }
            }
            xl.l.a(list, map);
            xl.m.a(list, map);
        }
        return new StartupParamsCallback.Result(map);
    }

    public final void b(String str) {
        synchronized (this.g) {
            this.b.b(str);
        }
    }

    public final Map<String, String> b() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.c.b.get("appmetrica_clids");
        String str = identifiersResult == null ? null : identifiersResult.id;
        if (!TextUtils.isEmpty(str)) {
            return hb.a(str);
        }
        return this.i;
    }

    public final void a(StartupParamsCallback startupParamsCallback, List list) {
        if (this.h.isEmpty()) {
            C0040p0 c0040p0 = this.b.d;
            synchronized (c0040p0.f) {
                c0040p0.c = true;
                c0040p0.b();
            }
        }
        this.h.put(startupParamsCallback, list);
    }

    public final AdvIdentifiersResult a() {
        Xl xl = this.c;
        P p = xl.j;
        IdentifiersResult identifiersResult = (IdentifiersResult) xl.b.get("appmetrica_google_adv_id");
        IdentifiersResult identifiersResult2 = (IdentifiersResult) xl.b.get("appmetrica_huawei_oaid");
        IdentifiersResult identifiersResult3 = (IdentifiersResult) xl.b.get("appmetrica_yandex_adv_id");
        p.getClass();
        return new AdvIdentifiersResult(P.a(identifiersResult), P.a(identifiersResult2), P.a(identifiersResult3));
    }
}
