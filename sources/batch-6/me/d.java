package me;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    public static final d a = new d();
    public static final Charset b;
    public static final Charset c;
    public static final Charset d;
    public static final Charset e;
    public static final Charset f;
    public static final Charset g;

    private d() {
    }

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.k.e(charsetForName, "forName(\"UTF-8\")");
        b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        kotlin.jvm.internal.k.e(charsetForName2, "forName(\"UTF-16\")");
        c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        kotlin.jvm.internal.k.e(charsetForName3, "forName(\"UTF-16BE\")");
        d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        kotlin.jvm.internal.k.e(charsetForName4, "forName(\"UTF-16LE\")");
        e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.k.e(charsetForName5, "forName(\"US-ASCII\")");
        f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.k.e(charsetForName6, "forName(\"ISO-8859-1\")");
        g = charsetForName6;
    }
}
