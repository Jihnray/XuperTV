package k5;

import android.content.Context;
import e3.e;
import e5.b0;
import e5.p;
import g3.t;
import g5.a0;
import h5.g;
import java.nio.charset.Charset;
import l5.i;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    private static final g c = new g();
    private static final String d = e("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    private static final String e = e("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    private static final e<a0, byte[]> f = new e() { // from class: k5.a
        public final Object apply(Object obj) {
            return b.d((a0) obj);
        }
    };
    private final d a;
    private final e<a0, byte[]> b;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] d(a0 a0Var) {
        return c.E(a0Var).getBytes(Charset.forName("UTF-8"));
    }

    public Task<p> c(p pVar, boolean z) {
        return this.a.h(pVar, z).a();
    }

    b(d dVar, e<a0, byte[]> eVar) {
        this.a = dVar;
        this.b = eVar;
    }

    public static b b(Context context, i iVar, b0 b0Var) {
        t.f(context);
        e3.g gVarG = t.c().g(new com.google.android.datatransport.cct.a(d, e));
        e3.b bVarB = e3.b.b("json");
        e<a0, byte[]> eVar = f;
        return new b(new d(gVarG.a("FIREBASE_CRASHLYTICS_REPORT", a0.class, bVarB, eVar), iVar.b(), b0Var), eVar);
    }

    private static String e(String str, String str2) {
        int length = str.length() - str2.length();
        if (length >= 0 && length <= 1) {
            StringBuilder sb = new StringBuilder(str.length() + str2.length());
            for (int i8 = 0; i8 < str.length(); i8++) {
                sb.append(str.charAt(i8));
                if (str2.length() > i8) {
                    sb.append(str2.charAt(i8));
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Invalid input received");
    }
}
