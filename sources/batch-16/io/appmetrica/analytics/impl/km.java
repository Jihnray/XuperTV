package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class km {
    public final Map A;
    public final C9 B;
    public final String a;
    public final List b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final List h;
    public final Map i;
    public final String j;
    public final String k;
    public final String l;
    public final m4 m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final Hm r;
    public final C0253ye s;
    public final RetryPolicyConfig t;
    public final long u;
    public final long v;
    public final boolean w;
    public final e3 x;
    public final n2 y;
    public final Dm z;

    public final jm a(m4 m4Var) {
        jm jmVar = new jm(m4Var);
        jmVar.a = this.a;
        jmVar.f = this.f;
        jmVar.g = this.g;
        jmVar.j = this.j;
        jmVar.b = this.b;
        jmVar.c = this.c;
        jmVar.d = this.d;
        jmVar.e = this.e;
        jmVar.h = this.h;
        jmVar.i = this.i;
        jmVar.k = this.k;
        jmVar.l = this.l;
        jmVar.q = this.p;
        jmVar.o = this.n;
        jmVar.p = this.o;
        jmVar.r = this.q;
        jmVar.n = this.s;
        jmVar.t = this.u;
        jmVar.u = this.v;
        jmVar.s = this.r;
        jmVar.v = this.w;
        jmVar.w = this.t;
        jmVar.x = this.x;
        jmVar.y = this.y;
        jmVar.z = this.z;
        jmVar.A = this.A;
        jmVar.B = this.B;
        return jmVar;
    }

    public final String toString() {
        return "StartupStateModel{uuid='" + this.a + "', reportUrls=" + this.b + ", getAdUrl='" + this.c + "', reportAdUrl='" + this.d + "', certificateUrl='" + this.e + "', hostUrlsFromStartup=" + this.f + ", hostUrlsFromClient=" + this.g + ", diagnosticUrls=" + this.h + ", customSdkHosts=" + this.i + ", encodedClidsFromResponse='" + this.j + "', lastClientClidsForStartupRequest='" + this.k + "', lastChosenForRequestClids='" + this.l + "', collectingFlags=" + this.m + ", obtainTime=" + this.n + ", hadFirstStartup=" + this.o + ", startupDidNotOverrideClids=" + this.p + ", countryInit='" + this.q + "', statSending=" + this.r + ", permissionsCollectingConfig=" + this.s + ", retryPolicyConfig=" + this.t + ", obtainServerTime=" + this.u + ", firstStartupServerTime=" + this.v + ", outdated=" + this.w + ", cacheControl=" + this.x + ", attributionConfig=" + this.y + ", startupUpdateConfig=" + this.z + ", modulesRemoteConfigs=" + this.A + ", externalAttributionConfig=" + this.B + '}';
    }

    public km(jm jmVar) {
        List listUnmodifiableListCopy;
        List listUnmodifiableListCopy2;
        List listUnmodifiableListCopy3;
        List listUnmodifiableListCopy4;
        Dm dm;
        Map mapEmptyMap;
        this.a = jmVar.a;
        List list = jmVar.b;
        if (list == null) {
            listUnmodifiableListCopy = null;
        } else {
            listUnmodifiableListCopy = CollectionUtils.unmodifiableListCopy(list);
        }
        this.b = listUnmodifiableListCopy;
        this.c = jmVar.c;
        this.d = jmVar.d;
        this.e = jmVar.e;
        List list2 = jmVar.f;
        if (list2 == null) {
            listUnmodifiableListCopy2 = null;
        } else {
            listUnmodifiableListCopy2 = CollectionUtils.unmodifiableListCopy(list2);
        }
        this.f = listUnmodifiableListCopy2;
        List list3 = jmVar.g;
        if (list3 == null) {
            listUnmodifiableListCopy3 = null;
        } else {
            listUnmodifiableListCopy3 = CollectionUtils.unmodifiableListCopy(list3);
        }
        this.g = listUnmodifiableListCopy3;
        List list4 = jmVar.h;
        if (list4 == null) {
            listUnmodifiableListCopy4 = null;
        } else {
            listUnmodifiableListCopy4 = CollectionUtils.unmodifiableListCopy(list4);
        }
        this.h = listUnmodifiableListCopy4;
        Map map = jmVar.i;
        this.i = map != null ? CollectionUtils.unmodifiableMapCopy(map) : null;
        this.j = jmVar.j;
        this.k = jmVar.k;
        this.m = jmVar.m;
        this.s = jmVar.n;
        this.n = jmVar.o;
        this.o = jmVar.p;
        this.l = jmVar.l;
        this.p = jmVar.q;
        this.q = jmVar.r;
        this.r = jmVar.s;
        this.u = jmVar.t;
        this.v = jmVar.u;
        this.w = jmVar.v;
        RetryPolicyConfig retryPolicyConfig = jmVar.w;
        if (retryPolicyConfig == null) {
            C0238xm c0238xm = new C0238xm();
            this.t = new RetryPolicyConfig(c0238xm.w, c0238xm.x);
        } else {
            this.t = retryPolicyConfig;
        }
        this.x = jmVar.x;
        this.y = jmVar.y;
        if (jmVar.z != null) {
            dm = jmVar.z;
        } else {
            dm = new Dm(J7.b.a);
        }
        this.z = dm;
        if (jmVar.A != null) {
            mapEmptyMap = jmVar.A;
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.A = mapEmptyMap;
        this.B = jmVar.B;
    }
}
