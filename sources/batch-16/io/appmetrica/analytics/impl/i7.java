package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i7 {
    public final Context a;
    public final int b;
    public final yo c;
    public final A8 d;
    public final i0 e;
    public final K8 f;
    public final l7 g;
    public final Q5 h;

    public i7(Context context, Uk uk, int i, yo yoVar, A8 a8, i0 i0Var, K8 k8, l7 l7Var) {
        this.a = context;
        this.b = i;
        this.c = yoVar;
        this.d = a8;
        this.e = i0Var;
        this.f = k8;
        this.g = l7Var;
        this.h = a8.a;
    }

    public static String b() {
        kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        C0060pn c0060pnC = C0026oa.I.C();
        h7 h7Var = new h7(wVar);
        synchronized (c0060pnC) {
            c0060pnC.b.a(h7Var);
        }
        return (String) wVar.a;
    }

    public final e7 a() {
        long jOptLong;
        Jo jo;
        Integer numValueOf = Integer.valueOf(this.h.e);
        String name = this.h.getName();
        String value = this.h.getValue();
        yo yoVar = this.c;
        int i = this.b;
        synchronized (yoVar) {
            JSONObject jSONObjectA = yoVar.a.a();
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("numbers_of_type");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jOptLong = jSONObjectOptJSONObject.optLong(String.valueOf(i));
            jSONObjectOptJSONObject.put(String.valueOf(i), 1 + jOptLong);
            yoVar.a.a(jSONObjectA.put("numbers_of_type", jSONObjectOptJSONObject));
        }
        Long lValueOf = Long.valueOf(jOptLong);
        l7 l7Var = this.g;
        l7Var.getClass();
        Lb lbM = C0026oa.I.m();
        Location userLocation = lbM.getUserLocation();
        if (userLocation != null) {
            int i2 = Jo.b;
            Location location = new Location(userLocation);
            String provider = location.getProvider();
            location.setProvider("");
            jo = new Jo(location, provider);
        } else {
            Location systemLocation = lbM.getSystemLocation();
            jo = systemLocation != null ? new Jo(new Location(systemLocation), "") : null;
        }
        boolean z = l7Var.a.d;
        Double dValueOf = jo != null ? Double.valueOf(jo.getLatitude()) : null;
        Double dValueOf2 = jo != null ? Double.valueOf(jo.getLongitude()) : null;
        Long lValueOf2 = jo != null ? Long.valueOf(jo.getTime()) : null;
        Integer numValueOf2 = jo != null ? Integer.valueOf((int) jo.getAccuracy()) : null;
        Integer numValueOf3 = jo != null ? Integer.valueOf((int) jo.getBearing()) : null;
        Integer numValueOf4 = jo != null ? Integer.valueOf((int) jo.getSpeed()) : null;
        j7 j7Var = new j7(Boolean.valueOf(z), dValueOf2, dValueOf, jo != null ? Integer.valueOf((int) jo.getAltitude()) : null, numValueOf3, numValueOf2, numValueOf4, lValueOf2, jo != null ? jo.getProvider() : null, jo != null ? jo.a : null);
        String str = this.h.c;
        i0 i0Var = this.e;
        String str2 = i0Var.a;
        Long lValueOf3 = Long.valueOf(i0Var.b);
        Integer numValueOf5 = Integer.valueOf(this.h.g);
        Context context = this.a;
        De de = He.a;
        Integer numValueOf6 = Integer.valueOf(((Integer) He.c.a((NetworkType) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", NetworkType.UNDEFINED, new Ge()))).intValue());
        String strB = b();
        J8 j8 = this.d.b;
        Q5 q5 = this.h;
        return new e7(numValueOf, name, value, lValueOf, j7Var, str, str2, lValueOf3, numValueOf5, numValueOf6, strB, j8, q5.h, q5.k, q5.l, q5.n, q5.o, this.f.a(q5.p));
    }

    public /* synthetic */ i7(Context context, Uk uk, int i, yo yoVar, A8 a8, lh lhVar, i0 i0Var) {
        this(context, uk, i, yoVar, a8, i0Var, new K8(), new l7(lhVar));
    }
}
