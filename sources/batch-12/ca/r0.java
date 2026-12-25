package ca;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r0 {
    public static final b b = new b(null);
    private static final td.f<r0> c = td.g.a(a.e);
    private final String a;

    static final class a extends kotlin.jvm.internal.l implements ee.a<r0> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final r0 invoke() {
            return new r0(null);
        }
    }

    public /* synthetic */ r0(kotlin.jvm.internal.g gVar) {
        this();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final r0 a() {
            return (r0) r0.c.getValue();
        }
    }

    private r0() {
        this.a = r0.class.getSimpleName();
    }

    public final String b(String str, String str2) {
        String strSubstring;
        kotlin.jvm.internal.k.f(str, "url");
        kotlin.jvm.internal.k.f(str2, "field");
        try {
            int iC = me.l.C(str, str2, 0, false, 6, null);
            if (iC == -1) {
                return "";
            }
            int iC2 = me.l.C(str, "=", iC, false, 4, null);
            int iC3 = me.l.C(str, "&", iC, false, 4, null);
            if (iC2 == -1) {
                return "";
            }
            if (iC3 == -1) {
                strSubstring = str.substring(iC2 + 1);
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            } else {
                strSubstring = str.substring(iC2 + 1, iC3);
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            return strSubstring;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
