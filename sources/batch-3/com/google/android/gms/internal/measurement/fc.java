package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
kcn96a.hn6rpj: Init of enum field 'd' uses external variables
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
public final class fc {
    public static final fc b;
    public static final fc c;
    public static final fc d;
    public static final fc e;
    public static final fc f;
    public static final fc g;
    public static final fc h;
    public static final fc i;
    public static final fc j;
    public static final fc k;
    public static final fc l;
    public static final fc m;
    public static final fc n;
    public static final fc o;
    public static final fc p;
    public static final fc q;
    public static final fc r;
    public static final fc s;
    private static final /* synthetic */ fc[] t;
    private final gc a;

    public final gc a() {
        return this.a;
    }

    static {
        fc fcVar = new fc("DOUBLE", 0, gc.DOUBLE, 1);
        b = fcVar;
        fc fcVar2 = new fc("FLOAT", 1, gc.FLOAT, 5);
        c = fcVar2;
        gc gcVar = gc.LONG;
        fc fcVar3 = new fc("INT64", 2, gcVar, 0);
        d = fcVar3;
        fc fcVar4 = new fc("UINT64", 3, gcVar, 0);
        e = fcVar4;
        gc gcVar2 = gc.INT;
        fc fcVar5 = new fc("INT32", 4, gcVar2, 0);
        f = fcVar5;
        fc fcVar6 = new fc("FIXED64", 5, gcVar, 1);
        g = fcVar6;
        fc fcVar7 = new fc("FIXED32", 6, gcVar2, 5);
        h = fcVar7;
        fc fcVar8 = new fc("BOOL", 7, gc.BOOLEAN, 0);
        i = fcVar8;
        fc fcVar9 = new fc("STRING", 8, gc.STRING, 2);
        j = fcVar9;
        gc gcVar3 = gc.MESSAGE;
        fc fcVar10 = new fc("GROUP", 9, gcVar3, 3);
        k = fcVar10;
        fc fcVar11 = new fc("MESSAGE", 10, gcVar3, 2);
        l = fcVar11;
        fc fcVar12 = new fc("BYTES", 11, gc.BYTE_STRING, 2);
        m = fcVar12;
        fc fcVar13 = new fc("UINT32", 12, gcVar2, 0);
        n = fcVar13;
        fc fcVar14 = new fc("ENUM", 13, gc.ENUM, 0);
        o = fcVar14;
        fc fcVar15 = new fc("SFIXED32", 14, gcVar2, 5);
        p = fcVar15;
        fc fcVar16 = new fc("SFIXED64", 15, gcVar, 1);
        q = fcVar16;
        fc fcVar17 = new fc("SINT32", 16, gcVar2, 0);
        r = fcVar17;
        fc fcVar18 = new fc("SINT64", 17, gcVar, 0);
        s = fcVar18;
        t = new fc[]{fcVar, fcVar2, fcVar3, fcVar4, fcVar5, fcVar6, fcVar7, fcVar8, fcVar9, fcVar10, fcVar11, fcVar12, fcVar13, fcVar14, fcVar15, fcVar16, fcVar17, fcVar18};
    }

    public static fc[] values() {
        return (fc[]) t.clone();
    }

    private fc(String str, int i2, gc gcVar, int i3) {
        super(str, i2);
        this.a = gcVar;
    }
}
