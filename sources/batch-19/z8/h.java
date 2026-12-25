package z8;

import ee.l;
import me.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CharSequence b(String str, me.h hVar) {
        return ((String) hVar.a().get(1)) + str + ((String) hVar.a().get(3));
    }

    public static String c(String str) {
        final String strA = u8.a.i.a();
        return (strA == null || strA.length() == 0 || str == null || str.length() == 0) ? str : new j("^(https?://)([^/]+)(.*)").d(str, new l() { // from class: z8.g
            public final Object invoke(Object obj) {
                return h.b(strA, (me.h) obj);
            }
        });
    }
}
