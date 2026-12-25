package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX WARN: Enum visitor error
kcn96a.hn6rpj: Init of enum field 'e' uses external variables
	at d26mrd.b4mqaw.nag3n9(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:3)
	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:133)
	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:80)
	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:52)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:46)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:139)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p9 {
    public static final p9 d;
    public static final p9 e;
    public static final p9 f;
    public static final p9 g;
    public static final p9 h;
    public static final p9 i;
    public static final p9 j;
    public static final p9 k;
    public static final p9 l;
    public static final p9 m;
    private static final /* synthetic */ p9[] n;
    private final Class a;
    private final Class b;
    private final Object c;

    public final Class a() {
        return this.b;
    }

    static {
        p9 p9Var = new p9("VOID", 0, Void.class, Void.class, null);
        d = p9Var;
        Class cls = Integer.TYPE;
        p9 p9Var2 = new p9("INT", 1, cls, Integer.class, 0);
        e = p9Var2;
        p9 p9Var3 = new p9("LONG", 2, Long.TYPE, Long.class, 0L);
        f = p9Var3;
        p9 p9Var4 = new p9("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        g = p9Var4;
        p9 p9Var5 = new p9("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        h = p9Var5;
        p9 p9Var6 = new p9("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        i = p9Var6;
        p9 p9Var7 = new p9("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        j = p9Var7;
        p9 p9Var8 = new p9("BYTE_STRING", 7, e8.class, e8.class, e8.b);
        k = p9Var8;
        p9 p9Var9 = new p9("ENUM", 8, cls, Integer.class, null);
        l = p9Var9;
        p9 p9Var10 = new p9("MESSAGE", 9, Object.class, Object.class, null);
        m = p9Var10;
        n = new p9[]{p9Var, p9Var2, p9Var3, p9Var4, p9Var5, p9Var6, p9Var7, p9Var8, p9Var9, p9Var10};
    }

    public static p9[] values() {
        return (p9[]) n.clone();
    }

    private p9(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.a = cls;
        this.b = cls2;
        this.c = obj;
    }
}
