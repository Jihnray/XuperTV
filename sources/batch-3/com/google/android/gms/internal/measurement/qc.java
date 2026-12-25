package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qc implements pc {
    public static final a7 A;
    public static final a7 B;
    public static final a7 C;
    public static final a7 D;
    public static final a7 E;
    public static final a7 F;
    public static final a7 G;
    public static final a7 H;
    public static final a7 I;
    public static final a7 J;
    public static final a7 K;
    public static final a7 L;
    public static final a7 M;
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;
    public static final a7 e;
    public static final a7 f;
    public static final a7 g;
    public static final a7 h;
    public static final a7 i;
    public static final a7 j;
    public static final a7 k;
    public static final a7 l;
    public static final a7 m;
    public static final a7 n;
    public static final a7 o;
    public static final a7 p;
    public static final a7 q;
    public static final a7 r;
    public static final a7 s;
    public static final a7 t;
    public static final a7 u;
    public static final a7 v;
    public static final a7 w;
    public static final a7 x;
    public static final a7 y;
    public static final a7 z;

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).a();
        a = w6VarA.d("measurement.ad_id_cache_time", 10000L);
        b = w6VarA.d("measurement.max_bundles_per_iteration", 100L);
        c = w6VarA.d("measurement.config.cache_time", 86400000L);
        d = w6VarA.e("measurement.log_tag", "FA");
        e = w6VarA.e("measurement.config.url_authority", "app-measurement.com");
        f = w6VarA.e("measurement.config.url_scheme", "https");
        g = w6VarA.d("measurement.upload.debug_upload_interval", 1000L);
        h = w6VarA.d("measurement.lifetimevalue.max_currency_tracked", 4L);
        i = w6VarA.d("measurement.store.max_stored_events_per_app", 100000L);
        j = w6VarA.d("measurement.experiment.max_ids", 50L);
        k = w6VarA.d("measurement.audience.filter_result_max_count", 200L);
        l = w6VarA.d("measurement.alarm_manager.minimum_interval", 60000L);
        m = w6VarA.d("measurement.upload.minimum_delay", 500L);
        n = w6VarA.d("measurement.monitoring.sample_period_millis", 86400000L);
        o = w6VarA.d("measurement.upload.realtime_upload_interval", 10000L);
        p = w6VarA.d("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        q = w6VarA.d("measurement.config.cache_time.service", 3600000L);
        r = w6VarA.d("measurement.service_client.idle_disconnect_millis", 5000L);
        s = w6VarA.e("measurement.log_tag.service", "FA-SVC");
        t = w6VarA.d("measurement.upload.stale_data_deletion_interval", 86400000L);
        u = w6VarA.d("measurement.sdk.attribution.cache.ttl", 604800000L);
        v = w6VarA.d("measurement.redaction.app_instance_id.ttl", 7200000L);
        w = w6VarA.d("measurement.upload.backoff_period", 43200000L);
        x = w6VarA.d("measurement.upload.initial_upload_delay_time", 15000L);
        y = w6VarA.d("measurement.upload.interval", 3600000L);
        z = w6VarA.d("measurement.upload.max_bundle_size", 65536L);
        A = w6VarA.d("measurement.upload.max_bundles", 100L);
        B = w6VarA.d("measurement.upload.max_conversions_per_day", 500L);
        C = w6VarA.d("measurement.upload.max_error_events_per_day", 1000L);
        D = w6VarA.d("measurement.upload.max_events_per_bundle", 1000L);
        E = w6VarA.d("measurement.upload.max_events_per_day", 100000L);
        F = w6VarA.d("measurement.upload.max_public_events_per_day", 50000L);
        G = w6VarA.d("measurement.upload.max_queue_time", 2419200000L);
        H = w6VarA.d("measurement.upload.max_realtime_events_per_day", 10L);
        I = w6VarA.d("measurement.upload.max_batch_size", 65536L);
        J = w6VarA.d("measurement.upload.retry_count", 6L);
        K = w6VarA.d("measurement.upload.retry_time", 1800000L);
        L = w6VarA.e("measurement.upload.url", "https://app-measurement.com/a");
        M = w6VarA.d("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final String A() {
        return (String) L.b();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long B() {
        return ((Long) G.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long C() {
        return ((Long) z.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long D() {
        return ((Long) A.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long E() {
        return ((Long) H.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final String F() {
        return (String) e.b();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long G() {
        return ((Long) x.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final String H() {
        return (String) f.b();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long I() {
        return ((Long) F.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long J() {
        return ((Long) y.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long a() {
        return ((Long) k.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long b() {
        return ((Long) a.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long c() {
        return ((Long) b.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long d() {
        return ((Long) c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long e() {
        return ((Long) g.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long f() {
        return ((Long) l.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long g() {
        return ((Long) h.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long h() {
        return ((Long) j.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long i() {
        return ((Long) o.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long j() {
        return ((Long) m.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long k() {
        return ((Long) n.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long l() {
        return ((Long) r.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long m() {
        return ((Long) i.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long n() {
        return ((Long) t.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long o() {
        return ((Long) p.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long p() {
        return ((Long) u.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long q() {
        return ((Long) K.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long r() {
        return ((Long) D.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long s() {
        return ((Long) v.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long t() {
        return ((Long) E.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long u() {
        return ((Long) M.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long v() {
        return ((Long) w.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long w() {
        return ((Long) B.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long x() {
        return ((Long) I.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long y() {
        return ((Long) J.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.pc
    public final long z() {
        return ((Long) C.b()).longValue();
    }
}
