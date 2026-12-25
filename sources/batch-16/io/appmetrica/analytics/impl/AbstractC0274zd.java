package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractC0274zd extends Ye implements InterfaceC0189vl {
    public AbstractC0274zd(Ia ia, String str) {
        super(ia, str);
    }

    public final String c(String str, String str2) {
        return this.a.getString(f(str), str2);
    }

    public final InterfaceC0189vl d(String str, String str2) {
        return (InterfaceC0189vl) b(f(str), str2);
    }

    public abstract String f(String str);

    public AbstractC0274zd(Ia ia) {
        this(ia, null);
    }

    public final InterfaceC0189vl d(String str, int i) {
        return (InterfaceC0189vl) b(f(str), i);
    }

    public final int c(String str, int i) {
        return this.a.getInt(f(str), i);
    }

    public final InterfaceC0189vl d(String str, long j) {
        return (InterfaceC0189vl) b(f(str), j);
    }

    public final boolean e(String str) {
        return this.a.a(f(str));
    }

    public InterfaceC0189vl g(String str) {
        return (InterfaceC0189vl) d(f(str));
    }

    public final InterfaceC0189vl d(String str, boolean z) {
        return (InterfaceC0189vl) b(f(str), z);
    }

    public final long c(String str, long j) {
        return this.a.getLong(f(str), j);
    }

    public final boolean c(String str, boolean z) {
        return this.a.getBoolean(f(str), z);
    }
}
