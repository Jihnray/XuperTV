package com.google.android.gms.measurement.internal;

import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d8 extends w8 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f53d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w3 f54e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w3 f55f;
    public final w3 g;
    public final w3 h;
    public final w3 i;

    @Override // com.google.android.gms.measurement.internal.w8
    protected final boolean l() {
        return false;
    }

    @Deprecated
    final Pair m(String str) {
        c8 c8Var;
        h();
        long jElapsedRealtime = ((j5) this).a.c().elapsedRealtime();
        c8 c8Var2 = (c8) this.f53d.get(str);
        if (c8Var2 != null && jElapsedRealtime < c8Var2.c) {
            return new Pair(c8Var2.a, Boolean.valueOf(c8Var2.b));
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        long jR = jElapsedRealtime + ((j5) this).a.z().r(str, c3.c);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(((j5) this).a.f());
            if (advertisingIdInfo == null) {
                return new Pair("", Boolean.FALSE);
            }
            String id = advertisingIdInfo.getId();
            c8Var = id != null ? new c8(id, advertisingIdInfo.isLimitAdTrackingEnabled(), jR) : new c8("", advertisingIdInfo.isLimitAdTrackingEnabled(), jR);
            this.f53d.put(str, c8Var);
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
            return new Pair(c8Var.a, Boolean.valueOf(c8Var.b));
        } catch (Exception e8) {
            ((j5) this).a.b().q().b("Unable to get advertising id", e8);
            c8Var = new c8("", false, jR);
        }
    }

    final Pair n(String str, r4.b bVar) {
        return bVar.i(r4.a.b) ? m(str) : new Pair("", Boolean.FALSE);
    }

    d8(g9 g9Var) {
        super(g9Var);
        this.f53d = new HashMap();
        a4 a4VarF = ((j5) this).a.F();
        a4VarF.getClass();
        this.f54e = new w3(a4VarF, "last_delete_stale", 0L);
        a4 a4VarF2 = ((j5) this).a.F();
        a4VarF2.getClass();
        this.f55f = new w3(a4VarF2, "backoff", 0L);
        a4 a4VarF3 = ((j5) this).a.F();
        a4VarF3.getClass();
        this.g = new w3(a4VarF3, "last_upload", 0L);
        a4 a4VarF4 = ((j5) this).a.F();
        a4VarF4.getClass();
        this.h = new w3(a4VarF4, "last_upload_attempt", 0L);
        a4 a4VarF5 = ((j5) this).a.F();
        a4VarF5.getClass();
        this.i = new w3(a4VarF5, "midnight_offset", 0L);
    }

    @Deprecated
    final String o(String str, boolean z) {
        String str2;
        h();
        if (z) {
            str2 = (String) m(str).first;
        } else {
            str2 = "00000000-0000-0000-0000-000000000000";
        }
        MessageDigest messageDigestT = o9.t();
        if (messageDigestT == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestT.digest(str2.getBytes())));
    }
}
