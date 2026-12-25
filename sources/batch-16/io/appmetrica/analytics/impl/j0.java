package io.appmetrica.analytics.impl;

import android.util.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j0 {
    public Gc a;
    public long b;
    public boolean c;
    public final C0121sl d;

    public final synchronized void a(Pair pair) {
        if (this.d.b(this.a, (String) pair.first, (String) pair.second)) {
            this.c = true;
        }
    }

    public final synchronized String toString() {
        return "Map size " + this.a.size() + ". Is changed " + this.c + ". Current revision " + this.b;
    }

    public j0(String str, long j, C0121sl c0121sl) {
        this.b = j;
        try {
            this.a = new Gc(str);
        } catch (Throwable unused) {
            this.a = new Gc();
        }
        this.d = c0121sl;
    }

    public final synchronized i0 a() {
        if (this.c) {
            this.b++;
            this.c = false;
        }
        return new i0(hb.b(this.a), this.b);
    }
}
