package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r {
    final String a;
    final String b;
    final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f160f;
    final long g;
    final Long h;
    final Long i;
    final Long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Boolean f161k;

    r(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l2, Long l3, Long l4, Boolean bool) {
        a4.n.e(str);
        a4.n.e(str2);
        a4.n.a(j >= 0);
        a4.n.a(j2 >= 0);
        a4.n.a(j3 >= 0);
        a4.n.a(j5 >= 0);
        this.a = str;
        this.b = str2;
        this.c = j;
        this.f158d = j2;
        this.f159e = j3;
        this.f160f = j4;
        this.g = j5;
        this.h = l2;
        this.i = l3;
        this.j = l4;
        this.f161k = bool;
    }

    final r a(Long l2, Long l3, Boolean bool) {
        return new r(this.a, this.b, this.c, this.f158d, this.f159e, this.f160f, this.g, this.h, l2, l3, (bool == null || bool.booleanValue()) ? bool : null);
    }

    final r b(long j, long j2) {
        return new r(this.a, this.b, this.c, this.f158d, this.f159e, this.f160f, j, Long.valueOf(j2), this.i, this.j, this.f161k);
    }

    final r c(long j) {
        return new r(this.a, this.b, this.c, this.f158d, this.f159e, j, this.g, this.h, this.i, this.j, this.f161k);
    }
}
