package c3;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {

    static final class a extends l implements ee.l<me.h, CharSequence> {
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

    public static final String a(String str, String str2) {
        kotlin.jvm.internal.k.f(str2, "domainKey");
        String strJ = w2.a.a.j(str2);
        boolean z = true;
        if (!(strJ.length() > 0)) {
            return str;
        }
        if (str != null && str.length() != 0) {
            z = false;
        }
        return !z ? new me.j("^(https?://)([^/]+)(.*)").d(str, new a(strJ)) : str;
    }
}
