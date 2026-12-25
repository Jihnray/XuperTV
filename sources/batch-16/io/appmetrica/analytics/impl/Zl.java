package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zl {
    public final C0249ya a;
    public final X9 b;
    public final Gi c;
    public final Ae d;
    public final Im e;
    public final h3 f;
    public final C0042p2 g;
    public final ib h;
    public final Fm i;
    public final C0114sd j;
    public final E9 k;

    public Zl() {
        this(new ib(), new C0249ya(), new X9(), new Gi(), new Ae(), new Im(), new h3(), new C0042p2(), new Fm(), new C0114sd(), new E9());
    }

    public Zl(ib ibVar, C0249ya c0249ya, X9 x9, Gi gi, Ae ae, Im im, h3 h3Var, C0042p2 c0042p2, Fm fm, C0114sd c0114sd, E9 e9) {
        this.a = c0249ya;
        this.b = x9;
        this.c = gi;
        this.d = ae;
        this.e = im;
        this.f = h3Var;
        this.g = c0042p2;
        this.h = ibVar;
        this.i = fm;
        this.j = c0114sd;
        this.k = e9;
    }

    public final void a(em emVar, gb gbVar) {
        long jOptLong;
        long jOptLong2;
        String string;
        ArrayList arrayListA;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4 = gbVar.optJSONObject("queries");
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("list")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("host")) != null) {
            emVar.g = jSONObjectOptJSONObject3.optString("url", null);
        }
        Object jSONObject = new JSONObject();
        try {
            jSONObject = gbVar.get("distribution_customization");
        } catch (Throwable unused) {
        }
        JSONObject jSONObjectOptJSONObject5 = ((JSONObject) jSONObject).optJSONObject("clids");
        if (jSONObjectOptJSONObject5 != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(next);
                if (jSONObjectOptJSONObject6 != null && jSONObjectOptJSONObject6.has("value")) {
                    map.put(next, jSONObjectOptJSONObject6.getString("value"));
                }
            }
            emVar.j = Gm.a(map);
        }
        JSONObject jSONObjectOptJSONObject7 = gbVar.optJSONObject(CommonUrlParts.LOCALE);
        String string2 = "";
        emVar.m = (jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject7.optJSONObject("country")) == null || !jSONObjectOptJSONObject.optBoolean("reliable", false)) ? "" : jSONObjectOptJSONObject.optString("value", "");
        JSONObject jSONObjectOptJSONObject8 = gbVar.optJSONObject("time");
        if (jSONObjectOptJSONObject8 != null) {
            try {
                emVar.l = Long.valueOf(jSONObjectOptJSONObject8.getLong("max_valid_difference_seconds"));
            } catch (Throwable unused2) {
            }
        }
        C0214wm c0214wm = new C0214wm();
        JSONObject jSONObjectOptJSONObject9 = gbVar.optJSONObject("stat_sending");
        if (jSONObjectOptJSONObject9 != null) {
            c0214wm.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject9, "disabled_reporting_interval_seconds", c0214wm.a);
        }
        this.e.getClass();
        emVar.p = new Hm(c0214wm.a);
        this.b.getClass();
        sm smVar = new sm();
        try {
            Object jSONObject2 = new JSONObject();
            try {
                jSONObject2 = gbVar.get("features");
            } catch (Throwable unused3) {
            }
            JSONObject jSONObjectOptJSONObject10 = ((JSONObject) jSONObject2).optJSONObject("list");
            if (jSONObjectOptJSONObject10 != null) {
                k4 k4Var = new k4();
                k4Var.a = X9.a(jSONObjectOptJSONObject10, "permissions_collecting", smVar.a);
                k4Var.b = X9.a(jSONObjectOptJSONObject10, "features_collecting", smVar.b);
                k4Var.c = X9.a(jSONObjectOptJSONObject10, "google_aid", smVar.c);
                k4Var.d = X9.a(jSONObjectOptJSONObject10, "sim_info", smVar.d);
                k4Var.e = X9.a(jSONObjectOptJSONObject10, "huawei_oaid", smVar.e);
                k4Var.f = jSONObjectOptJSONObject10.has("ssl_pinning") ? Boolean.valueOf(jSONObjectOptJSONObject10.getJSONObject("ssl_pinning").getBoolean("enabled")) : null;
                emVar.b = new m4(k4Var);
            }
        } catch (Throwable unused4) {
        }
        this.a.getClass();
        try {
            Object jSONObject3 = new JSONObject();
            try {
                jSONObject3 = gbVar.get("query_hosts");
            } catch (Throwable unused5) {
            }
            JSONObject jSONObjectOptJSONObject11 = ((JSONObject) jSONObject3).optJSONObject("list");
            if (jSONObjectOptJSONObject11 != null) {
                try {
                    string = jSONObjectOptJSONObject11.getJSONObject("get_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused6) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    emVar.d = string;
                }
                ArrayList arrayListA2 = C0249ya.a(jSONObjectOptJSONObject11, "report");
                if (!mo.a((Collection) arrayListA2)) {
                    emVar.e = arrayListA2;
                }
                try {
                    string2 = jSONObjectOptJSONObject11.getJSONObject("report_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused7) {
                }
                if (!TextUtils.isEmpty(string2)) {
                    emVar.f = string2;
                }
                ArrayList arrayListA3 = C0249ya.a(jSONObjectOptJSONObject11, "startup");
                if (!mo.a((Collection) arrayListA3)) {
                    emVar.c = arrayListA3;
                }
                ArrayList arrayListA4 = C0249ya.a(jSONObjectOptJSONObject11, "diagnostic");
                if (!mo.a((Collection) arrayListA4)) {
                    emVar.n = arrayListA4;
                }
                HashMap map2 = new HashMap();
                Iterator<String> itKeys2 = jSONObjectOptJSONObject11.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!C0249ya.a.contains(next2) && (arrayListA = C0249ya.a(jSONObjectOptJSONObject11, next2)) != null) {
                        map2.put(next2, arrayListA);
                    }
                }
                emVar.o = map2;
            }
        } catch (Throwable unused8) {
        }
        this.c.getClass();
        C0238xm c0238xm = new C0238xm();
        JSONObject jSONObjectOptJSONObject12 = gbVar.optJSONObject("retry_policy");
        int iOptInt = c0238xm.w;
        int iOptInt2 = c0238xm.x;
        if (jSONObjectOptJSONObject12 != null) {
            iOptInt = jSONObjectOptJSONObject12.optInt("max_interval_seconds", iOptInt);
            iOptInt2 = jSONObjectOptJSONObject12.optInt("exponential_multiplier", c0238xm.x);
        }
        emVar.q = new RetryPolicyConfig(iOptInt, iOptInt2);
        this.d.getClass();
        if (emVar.b.a) {
            JSONObject jSONObjectOptJSONObject13 = gbVar.optJSONObject("permissions_collecting");
            C0167um c0167um = new C0167um();
            if (jSONObjectOptJSONObject13 != null) {
                jOptLong = jSONObjectOptJSONObject13.optLong("check_interval_seconds", c0167um.a);
                jOptLong2 = jSONObjectOptJSONObject13.optLong("force_send_interval_seconds", c0167um.b);
            } else {
                jOptLong = c0167um.a;
                jOptLong2 = c0167um.b;
            }
            emVar.k = new C0253ye(jOptLong, jOptLong2);
        }
        h3 h3Var = this.f;
        h3Var.getClass();
        C0059pm c0059pm = new C0059pm();
        JSONObject jSONObjectOptJSONObject14 = gbVar.optJSONObject("cache_control");
        if (jSONObjectOptJSONObject14 != null) {
            c0059pm.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject14, "last_known_location_ttl", c0059pm.a);
        }
        h3Var.a.getClass();
        emVar.r = new e3(c0059pm.a);
        this.g.getClass();
        C0042p2.a(emVar, gbVar);
        Fm fm = this.i;
        fm.getClass();
        JSONObject jSONObjectOptJSONObject15 = gbVar.optJSONObject("startup_update");
        C0190vm c0190vm = new C0190vm();
        Integer numA = hb.a(jSONObjectOptJSONObject15, "interval_seconds", null);
        if (numA != null) {
            c0190vm.a = numA.intValue();
        }
        fm.a.getClass();
        emVar.t = new Dm(c0190vm.a);
        Map<String, Zc> mapC = this.j.a.c();
        C0095rd c0095rd = new C0095rd(gbVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Zc> entry : mapC.entrySet()) {
            Object objInvoke = c0095rd.invoke(entry);
            if (objInvoke != null) {
                linkedHashMap.put(entry.getKey(), objInvoke);
            }
        }
        emVar.u = linkedHashMap;
        D9 d9 = this.k.a;
        rm rmVar = new rm();
        JSONObject jSONObjectOptJSONObject16 = gbVar.optJSONObject("external_attribution");
        if (jSONObjectOptJSONObject16 != null) {
            rmVar.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject16, "collecting_interval_seconds", rmVar.a);
        }
        d9.getClass();
        emVar.v = new C9(rmVar.a);
    }
}
