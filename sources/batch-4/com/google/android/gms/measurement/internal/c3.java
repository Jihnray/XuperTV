package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.internal.measurement.ad;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.ed;
import com.google.android.gms.internal.measurement.ge;
import com.google.android.gms.internal.measurement.hd;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.internal.measurement.je;
import com.google.android.gms.internal.measurement.kd;
import com.google.android.gms.internal.measurement.lc;
import com.google.android.gms.internal.measurement.me;
import com.google.android.gms.internal.measurement.nd;
import com.google.android.gms.internal.measurement.oc;
import com.google.android.gms.internal.measurement.pe;
import com.google.android.gms.internal.measurement.qd;
import com.google.android.gms.internal.measurement.rc;
import com.google.android.gms.internal.measurement.td;
import com.google.android.gms.internal.measurement.uc;
import com.google.android.gms.internal.measurement.xc;
import com.google.android.gms.internal.measurement.zd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c3 {
    public static final b3 A0;
    public static final b3 B0;
    public static final b3 C0;
    public static final b3 D0;
    public static final b3 L;
    public static final b3 M;
    public static final b3 N;
    public static final b3 O;
    public static final b3 P;
    public static final b3 Q;
    public static final b3 R;
    public static final b3 S;
    public static final b3 T;
    public static final b3 U;
    public static final b3 V;
    public static final b3 W;
    public static final b3 X;
    public static final b3 Y;
    public static final b3 Z;
    public static final b3 a0;
    public static final b3 b0;
    public static final b3 c0;
    public static final b3 d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final b3 f36e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final b3 f38f0;
    public static final b3 g0;
    public static final b3 h0;
    public static final b3 i0;
    public static final b3 j0;
    public static final b3 k0;
    public static final b3 l0;
    public static final b3 m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final b3 f41n0;
    public static final b3 o0;
    public static final b3 p0;
    public static final b3 q0;
    public static final b3 r0;
    public static final b3 s0;
    public static final b3 t0;
    public static final b3 u0;
    public static final b3 v0;
    public static final b3 w0;
    public static final b3 x0;
    public static final b3 y0;
    public static final b3 z0;
    private static final List a = Collections.synchronizedList(new ArrayList());
    private static final Set b = Collections.synchronizedSet(new HashSet());
    public static final b3 c = a("measurement.ad_id_cache_time", 10000L, 10000L, new y2() { // from class: com.google.android.gms.measurement.internal.i0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.n());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b3 f34d = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, a0.a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b3 f35e = a("measurement.config.cache_time", 86400000L, 3600000L, new y2() { // from class: com.google.android.gms.measurement.internal.m0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.p());
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b3 f37f = a("measurement.config.url_scheme", "https", "https", new y2() { // from class: com.google.android.gms.measurement.internal.y0
        public final Object b() {
            b3 b3Var = c3.c;
            return oc.l();
        }
    });
    public static final b3 g = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new y2() { // from class: com.google.android.gms.measurement.internal.l1
        public final Object b() {
            b3 b3Var = c3.c;
            return oc.k();
        }
    });
    public static final b3 h = a("measurement.upload.max_bundles", 100, 100, new y2() { // from class: com.google.android.gms.measurement.internal.x1
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.I());
        }
    });
    public static final b3 i = a("measurement.upload.max_batch_size", 65536, 65536, new y2() { // from class: com.google.android.gms.measurement.internal.k2
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.f());
        }
    });
    public static final b3 j = a("measurement.upload.max_bundle_size", 65536, 65536, new y2() { // from class: com.google.android.gms.measurement.internal.s2
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.H());
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b3 f39k = a("measurement.upload.max_events_per_bundle", 1000, 1000, new y2() { // from class: com.google.android.gms.measurement.internal.t2
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.L());
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b3 f40l = a("measurement.upload.max_events_per_day", 100000, 100000, new y2() { // from class: com.google.android.gms.measurement.internal.u2
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.a());
        }
    });
    public static final b3 m = a("measurement.upload.max_error_events_per_day", 1000, 1000, new y2() { // from class: com.google.android.gms.measurement.internal.t0
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.K());
        }
    });
    public static final b3 n = a("measurement.upload.max_public_events_per_day", 50000, 50000, new y2() { // from class: com.google.android.gms.measurement.internal.f1
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.c());
        }
    });
    public static final b3 o = a("measurement.upload.max_conversions_per_day", 10000, 10000, new y2() { // from class: com.google.android.gms.measurement.internal.q1
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.J());
        }
    });
    public static final b3 p = a("measurement.upload.max_realtime_events_per_day", 10, 10, new y2() { // from class: com.google.android.gms.measurement.internal.c2
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.e());
        }
    });
    public static final b3 q = a("measurement.store.max_stored_events_per_app", 100000, 100000, new y2() { // from class: com.google.android.gms.measurement.internal.n2
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.s());
        }
    });
    public static final b3 r = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new y2() { // from class: com.google.android.gms.measurement.internal.v2
        public final Object b() {
            b3 b3Var = c3.c;
            return oc.m();
        }
    });
    public static final b3 s = a("measurement.upload.backoff_period", 43200000L, 43200000L, new y2() { // from class: com.google.android.gms.measurement.internal.w2
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.E());
        }
    });
    public static final b3 t = a("measurement.upload.window_interval", 3600000L, 3600000L, new y2() { // from class: com.google.android.gms.measurement.internal.x2
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.i());
        }
    });
    public static final b3 u = a("measurement.upload.interval", 3600000L, 3600000L, new y2() { // from class: com.google.android.gms.measurement.internal.x
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.G());
        }
    });
    public static final b3 v = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new y2() { // from class: com.google.android.gms.measurement.internal.z
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.y());
        }
    });
    public static final b3 w = a("measurement.upload.debug_upload_interval", 1000L, 1000L, b0.a);
    public static final b3 x = a("measurement.upload.minimum_delay", 500L, 500L, new y2() { // from class: com.google.android.gms.measurement.internal.c0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.w());
        }
    });
    public static final b3 y = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new y2() { // from class: com.google.android.gms.measurement.internal.d0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.v());
        }
    });
    public static final b3 z = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new y2() { // from class: com.google.android.gms.measurement.internal.e0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.B());
        }
    });
    public static final b3 A = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new y2() { // from class: com.google.android.gms.measurement.internal.f0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.z());
        }
    });
    public static final b3 B = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new y2() { // from class: com.google.android.gms.measurement.internal.g0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.F());
        }
    });
    public static final b3 C = a("measurement.upload.retry_time", 1800000L, 1800000L, new y2() { // from class: com.google.android.gms.measurement.internal.h0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.h());
        }
    });
    public static final b3 D = a("measurement.upload.retry_count", 6, 6, new y2() { // from class: com.google.android.gms.measurement.internal.j0
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.g());
        }
    });
    public static final b3 E = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new y2() { // from class: com.google.android.gms.measurement.internal.k0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.d());
        }
    });
    public static final b3 F = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new y2() { // from class: com.google.android.gms.measurement.internal.l0
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.r());
        }
    });
    public static final b3 G = a("measurement.audience.filter_result_max_count", 200, 200, new y2() { // from class: com.google.android.gms.measurement.internal.n0
        public final Object b() {
            b3 b3Var = c3.c;
            return Integer.valueOf((int) oc.u());
        }
    });
    public static final b3 H = a("measurement.upload.max_public_user_properties", 25, 25, null);
    public static final b3 I = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
    public static final b3 J = a("measurement.upload.max_public_event_params", 25, 25, null);
    public static final b3 K = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new y2() { // from class: com.google.android.gms.measurement.internal.o0
        public final Object b() {
            b3 b3Var = c3.c;
            return Long.valueOf(oc.A());
        }
    });

    static {
        Boolean bool = Boolean.FALSE;
        L = a("measurement.test.boolean_flag", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.p0
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(td.g());
            }
        });
        M = a("measurement.test.string_flag", "---", "---", new y2() { // from class: com.google.android.gms.measurement.internal.q0
            public final Object b() {
                b3 b3Var = c3.c;
                return td.f();
            }
        });
        N = a("measurement.test.long_flag", -1L, -1L, new y2() { // from class: com.google.android.gms.measurement.internal.r0
            public final Object b() {
                b3 b3Var = c3.c;
                return Long.valueOf(td.d());
            }
        });
        O = a("measurement.test.int_flag", -2, -2, new y2() { // from class: com.google.android.gms.measurement.internal.s0
            public final Object b() {
                b3 b3Var = c3.c;
                return Integer.valueOf((int) td.c());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        P = a("measurement.test.double_flag", dValueOf, dValueOf, new y2() { // from class: com.google.android.gms.measurement.internal.u0
            public final Object b() {
                b3 b3Var = c3.c;
                return Double.valueOf(td.a());
            }
        });
        Q = a("measurement.experiment.max_ids", 50, 50, new y2() { // from class: com.google.android.gms.measurement.internal.v0
            public final Object b() {
                b3 b3Var = c3.c;
                return Integer.valueOf((int) oc.t());
            }
        });
        R = a("measurement.max_bundles_per_iteration", 100, 100, new y2() { // from class: com.google.android.gms.measurement.internal.w0
            public final Object b() {
                b3 b3Var = c3.c;
                return Integer.valueOf((int) oc.o());
            }
        });
        S = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new y2() { // from class: com.google.android.gms.measurement.internal.x0
            public final Object b() {
                b3 b3Var = c3.c;
                return Long.valueOf(oc.C());
            }
        });
        T = a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, a1.a);
        Boolean bool2 = Boolean.TRUE;
        U = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, b1.a);
        V = a("measurement.quality.checksum", bool, bool, null);
        W = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.c1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ad.e());
            }
        });
        X = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.d1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ad.d());
            }
        });
        Y = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.e1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ad.f());
            }
        });
        Z = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.g1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(me.c());
            }
        });
        a0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.h1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(nd.c());
            }
        });
        b0 = a("measurement.lifecycle.app_in_background_parameter", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.i1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(qd.c());
            }
        });
        c0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.j1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(je.d());
            }
        });
        d0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.k1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(pe.c());
            }
        });
        f36e0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.m1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(xc.d());
            }
        });
        f38f0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.n1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(hd.d());
            }
        });
        g0 = a("measurement.collection.synthetic_data_mitigation", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.o1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ge.c());
            }
        });
        h0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new y2() { // from class: com.google.android.gms.measurement.internal.p1
            public final Object b() {
                b3 b3Var = c3.c;
                return Integer.valueOf((int) rc.a());
            }
        });
        i0 = a("measurement.client.click_identifier_control.dev", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.r1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ic.c());
            }
        });
        j0 = a("measurement.service.click_identifier_control", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.s1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(lc.c());
            }
        });
        k0 = a("measurement.service.store_null_safelist", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.t1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(uc.d());
            }
        });
        l0 = a("measurement.service.store_safelist", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.u1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(uc.e());
            }
        });
        m0 = a("measurement.redaction.no_aiid_in_config_request", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.v1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.l());
            }
        });
        f41n0 = a("measurement.redaction.config_redacted_fields", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.w1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.f());
            }
        });
        o0 = a("measurement.redaction.upload_redacted_fields", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.y1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.o());
            }
        });
        p0 = a("measurement.redaction.upload_subdomain_override", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.z1
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.p());
            }
        });
        q0 = a("measurement.redaction.device_info", bool2, bool2, b2.a);
        r0 = a("measurement.redaction.user_id", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.d2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.q());
            }
        });
        s0 = a("measurement.redaction.google_signals", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.e2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.k());
            }
        });
        t0 = a("measurement.collection.enable_session_stitching_token.service", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.f2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ce.e());
            }
        });
        u0 = a("measurement.collection.enable_session_stitching_token.client.dev", bool, bool, new y2() { // from class: com.google.android.gms.measurement.internal.g2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ce.d());
            }
        });
        v0 = a("measurement.redaction.app_instance_id", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.h2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.d());
            }
        });
        w0 = a("measurement.redaction.populate_ephemeral_app_instance_id", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.i2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.j());
            }
        });
        x0 = a("measurement.redaction.enhanced_uid", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.j2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.i());
            }
        });
        y0 = a("measurement.redaction.e_tag", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.l2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.h());
            }
        });
        z0 = a("measurement.redaction.client_ephemeral_aiid_generation", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.m2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.e());
            }
        });
        A0 = a("measurement.redaction.retain_major_os_version", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.o2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.m());
            }
        });
        B0 = a("measurement.redaction.scion_payload_generator", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.p2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(zd.n());
            }
        });
        C0 = a("measurement.audience.dynamic_filters.oob_fix", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.q2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(ed.d());
            }
        });
        D0 = a("measurement.service.clear_global_params_on_uninstall", bool2, bool2, new y2() { // from class: com.google.android.gms.measurement.internal.r2
            public final Object b() {
                b3 b3Var = c3.c;
                return Boolean.valueOf(kd.d());
            }
        });
    }

    static b3 a(String str, Object obj, Object obj2, y2 y2Var) {
        b3 b3Var = new b3(str, obj, obj2, y2Var, null);
        a.add(b3Var);
        return b3Var;
    }

    public static Map c(Context context) {
        com.google.android.gms.internal.measurement.c6 c6VarB = com.google.android.gms.internal.measurement.c6.b(context.getContentResolver(), com.google.android.gms.internal.measurement.o6.a("com.google.android.gms.measurement"), r4.c.a);
        if (c6VarB == null) {
            return Collections.emptyMap();
        }
        return c6VarB.c();
    }
}
