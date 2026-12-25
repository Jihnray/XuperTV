package sb;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    private String a;
    private String b;
    private int c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private String h;

    public b(String str, String str2, int i, String str3, String str4, String str5, boolean z, String str6) {
        k.f(str, "type");
        k.f(str2, "key");
        k.f(str3, "args");
        k.f(str4, "className");
        k.f(str5, "fieldName");
        k.f(str6, "description");
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
        this.h = str6;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }
}
