package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gm {
    public final Map A;
    public final C9 B;
    public final String a;
    public final String b;
    public final km c;
    public final String d;
    public final List e;
    public final List f;
    public final List g;
    public final Map h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final m4 n;
    public final long o;
    public final boolean p;
    public final boolean q;
    public final String r;
    public final C0253ye s;
    public final RetryPolicyConfig t;
    public final long u;
    public final long v;
    public final boolean w;
    public final e3 x;
    public final n2 y;
    public final Dm z;

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.d;
    }

    public final String toString() {
        return "StartupState(deviceId=" + this.a + ", deviceIdHash=" + this.b + ", startupStateModel=" + this.c + ')';
    }

    public gm(String str, String str2, km kmVar) {
        this.a = str;
        this.b = str2;
        this.c = kmVar;
        this.d = kmVar.a;
        this.e = kmVar.b;
        this.f = kmVar.f;
        this.g = kmVar.g;
        this.h = kmVar.i;
        this.i = kmVar.c;
        this.j = kmVar.d;
        this.k = kmVar.j;
        this.l = kmVar.k;
        this.m = kmVar.l;
        this.n = kmVar.m;
        this.o = kmVar.n;
        this.p = kmVar.o;
        this.q = kmVar.p;
        this.r = kmVar.q;
        this.s = kmVar.s;
        this.t = kmVar.t;
        this.u = kmVar.u;
        this.v = kmVar.v;
        this.w = kmVar.w;
        this.x = kmVar.x;
        this.y = kmVar.y;
        this.z = kmVar.z;
        this.A = kmVar.A;
        this.B = kmVar.B;
    }
}
