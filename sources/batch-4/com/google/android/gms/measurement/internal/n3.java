package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n3 {
    public final String a;
    public final String b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f112d;

    public n3(String str, String str2, Bundle bundle, long j) {
        this.a = str;
        this.b = str2;
        this.f112d = bundle;
        this.c = j;
    }

    public static n3 b(v vVar) {
        return new n3(vVar.a, vVar.c, vVar.b.i(), vVar.f190d);
    }

    public final v a() {
        return new v(this.a, new t(new Bundle(this.f112d)), this.b, this.c);
    }

    public final String toString() {
        return "origin=" + this.b + ",name=" + this.a + ",params=" + this.f112d.toString();
    }
}
