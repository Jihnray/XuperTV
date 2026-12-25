package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y3 {
    final String a;
    private final String b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ a4 f211e;

    /* synthetic */ y3(a4 a4Var, String str, long j, r4.i iVar) {
        this.f211e = a4Var;
        a4.n.e("health_monitor");
        a4.n.a(j > 0);
        this.a = "health_monitor:start";
        this.b = "health_monitor:count";
        this.c = "health_monitor:value";
        this.f210d = j;
    }

    private final long c() {
        return this.f211e.o().getLong(this.a, 0L);
    }

    private final void d() {
        this.f211e.h();
        long jCurrentTimeMillis = ((j5) this.f211e).a.c().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.f211e.o().edit();
        editorEdit.remove(this.b);
        editorEdit.remove(this.c);
        editorEdit.putLong(this.a, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public final Pair a() {
        long jAbs;
        this.f211e.h();
        this.f211e.h();
        long jC = c();
        if (jC == 0) {
            d();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jC - ((j5) this.f211e).a.c().currentTimeMillis());
        }
        long j = this.f210d;
        if (jAbs < j) {
            return null;
        }
        if (jAbs > j + j) {
            d();
            return null;
        }
        String string = this.f211e.o().getString(this.c, null);
        long j2 = this.f211e.o().getLong(this.b, 0L);
        d();
        return (string == null || j2 <= 0) ? a4.x : new Pair(string, Long.valueOf(j2));
    }

    public final void b(String str, long j) {
        this.f211e.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j2 = this.f211e.o().getLong(this.b, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = this.f211e.o().edit();
            editorEdit.putString(this.c, str);
            editorEdit.putLong(this.b, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = ((j5) this.f211e).a.N().u().nextLong();
        long j3 = j2 + 1;
        long j4 = Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = this.f211e.o().edit();
        if ((jNextLong & Long.MAX_VALUE) < j4) {
            editorEdit2.putString(this.c, str);
        }
        editorEdit2.putLong(this.b, j3);
        editorEdit2.apply();
    }
}
