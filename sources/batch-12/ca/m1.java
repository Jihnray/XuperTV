package ca;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m1 {
    public static final m1 a = new m1();

    static final class a extends kotlin.jvm.internal.l implements ee.l<me.h, CharSequence> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(me.h hVar) {
            kotlin.jvm.internal.k.f(hVar, "matchResult");
            return ((String) hVar.a().get(1)) + this.e + ((String) hVar.a().get(3));
        }
    }

    private m1() {
    }

    public final q1.i b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "url");
        kotlin.jvm.internal.k.f(str2, "domainKey");
        String strJ = w2.a.a.j(str2);
        if (strJ.length() > 0) {
            if (!(str.length() == 0)) {
                str = new me.j("^(https?://)([^/]+)(.*)").d(str, new a(strJ));
            }
        }
        return c(str);
    }

    public final q1.i c(String str) {
        kotlin.jvm.internal.k.f(str, "<this>");
        try {
            return new q1.i(str, new q1.l.a().a("ReqSource", "own").c());
        } catch (Exception unused) {
            return null;
        }
    }

    public final String a(String str) {
        if (wa.b.f(str)) {
            kotlin.jvm.internal.k.c(str);
            return (String) new me.j(";").f(str, 2).get(0);
        }
        return null;
    }
}
