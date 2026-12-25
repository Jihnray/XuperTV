package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q {
    final String a;
    final String b;
    final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final t f145f;

    q(q4 q4Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        t tVar;
        a4.n.e(str2);
        a4.n.e(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.f143d = j;
        this.f144e = j2;
        if (j2 != 0 && j2 > j) {
            q4Var.b().w().b("Event created with reverse previous/current timestamps. appId", m3.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            tVar = new t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    q4Var.b().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objO = q4Var.N().o(next, bundle2.get(next));
                    if (objO == null) {
                        q4Var.b().w().b("Param value can't be null", q4Var.D().e(next));
                        it.remove();
                    } else {
                        q4Var.N().C(bundle2, next, objO);
                    }
                }
            }
            tVar = new t(bundle2);
        }
        this.f145f = tVar;
    }

    final q a(q4 q4Var, long j) {
        return new q(q4Var, this.c, this.a, this.b, this.f143d, j, this.f145f);
    }

    public final String toString() {
        return "Event{appId='" + this.a + "', name='" + this.b + "', params=" + this.f145f.toString() + "}";
    }

    private q(q4 q4Var, String str, String str2, String str3, long j, long j2, t tVar) {
        a4.n.e(str2);
        a4.n.e(str3);
        a4.n.i(tVar);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.f143d = j;
        this.f144e = j2;
        if (j2 != 0 && j2 > j) {
            q4Var.b().w().c("Event created with reverse previous/current timestamps. appId, name", m3.z(str2), m3.z(str3));
        }
        this.f145f = tVar;
    }
}
