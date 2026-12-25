package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.bytedance.boost_multidex.BuildConfig;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a4 extends k5 {
    static final Pair x = new Pair(BuildConfig.FLAVOR, 0L);
    private SharedPreferences c;
    public y3 d;
    public final w3 e;
    public final w3 f;
    public final z3 g;
    private String h;
    private boolean i;
    private long j;
    public final w3 k;
    public final u3 l;
    public final z3 m;
    public final u3 n;
    public final w3 o;
    public boolean p;
    public final u3 q;
    public final u3 r;
    public final w3 s;
    public final z3 t;
    public final z3 u;
    public final w3 v;
    public final v3 w;

    @Override // com.google.android.gms.measurement.internal.k5
    protected final boolean j() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.k5
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    protected final void i() {
        SharedPreferences sharedPreferences = this.a.f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.p = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.a.z();
        this.d = new y3(this, "health_monitor", Math.max(0L, ((Long) c3.d.a(null)).longValue()), null);
    }

    final Pair p(String str) {
        h();
        long jElapsedRealtime = this.a.c().elapsedRealtime();
        String str2 = this.h;
        if (str2 != null && jElapsedRealtime < this.j) {
            return new Pair(str2, Boolean.valueOf(this.i));
        }
        this.j = jElapsedRealtime + this.a.z().r(str, c3.c);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a.f());
            this.h = BuildConfig.FLAVOR;
            String id = advertisingIdInfo.getId();
            if (id != null) {
                this.h = id;
            }
            this.i = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Exception e) {
            this.a.b().q().b("Unable to get advertising id", e);
            this.h = BuildConfig.FLAVOR;
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.h, Boolean.valueOf(this.i));
    }

    final boolean u() {
        SharedPreferences sharedPreferences = this.c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean v(long j) {
        return j - this.k.a() > this.o.a();
    }

    a4(q4 q4Var) {
        super(q4Var);
        this.k = new w3(this, "session_timeout", 1800000L);
        this.l = new u3(this, "start_new_session", true);
        this.o = new w3(this, "last_pause_time", 0L);
        this.m = new z3(this, "non_personalized_ads", null);
        this.n = new u3(this, "allow_remote_dynamite", false);
        this.e = new w3(this, "first_open_time", 0L);
        this.f = new w3(this, "app_install_time", 0L);
        this.g = new z3(this, "app_instance_id", null);
        this.q = new u3(this, "app_backgrounded", false);
        this.r = new u3(this, "deep_link_retrieval_complete", false);
        this.s = new w3(this, "deep_link_retrieval_attempts", 0L);
        this.t = new z3(this, "firebase_feature_rollouts", null);
        this.u = new z3(this, "deferred_attribution_cache", null);
        this.v = new w3(this, "deferred_attribution_cache_timestamp", 0L);
        this.w = new v3(this, "default_event_parameters", null);
    }

    protected final SharedPreferences o() {
        h();
        k();
        a4.n.i(this.c);
        return this.c;
    }

    final r4.b q() {
        h();
        return r4.b.b(o().getString("consent_settings", "G1"));
    }

    final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = o().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final void t(boolean z) {
        h();
        this.a.b().v().b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    final boolean w(int i) {
        return r4.b.j(i, o().getInt("consent_source", 100));
    }
}
