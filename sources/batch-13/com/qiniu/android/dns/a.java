package com.qiniu.android.dns;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final a c = new a(EnumC0003a.NO_NETWORK, 0);
    public static final a d = new a(EnumC0003a.WIFI, 0);
    public final int a;
    public final EnumC0003a b;

    /* JADX INFO: renamed from: com.qiniu.android.dns.a$a, reason: collision with other inner class name */
    public enum EnumC0003a {
        NO_NETWORK,
        WIFI,
        MOBILE
    }

    public a(EnumC0003a enumC0003a, int i) {
        this.b = enumC0003a;
        this.a = i;
    }
}
