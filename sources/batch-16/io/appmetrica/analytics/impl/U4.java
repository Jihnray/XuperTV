package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class U4 {
    public final Y4 a;
    public final String b = "[ComponentMigrationToV113]";

    public final Y4 a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public abstract boolean b(int i);

    public abstract void c();

    public final void a(int i) {
        if (b(i)) {
            c();
        }
    }

    public U4(Y4 y4) {
        this.a = y4;
    }
}
