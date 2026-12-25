package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Kn implements Hi {
    public final int a;
    public final int b;
    public int c = 0;

    public final void c() {
        this.c = 0;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        int i = this.c;
        this.c = i + 1;
        return i < this.a;
    }

    public Kn(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
