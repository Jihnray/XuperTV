package ob;

import android.util.Log;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j {
    private static boolean a = false;
    private static boolean b = true;

    public static final void c(String str, String str2, ee.a<t> aVar) {
        kotlin.jvm.internal.k.f(str, "tag");
        kotlin.jvm.internal.k.f(str2, "msg");
        kotlin.jvm.internal.k.f(aVar, "block");
        if (i.o()) {
            Log.d("TheRouter::" + str, str2);
            aVar.invoke();
            return;
        }
        i.g().invoke("TheRouter::" + str, str2);
    }

    public static /* synthetic */ void d(String str, String str2, ee.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = a.e;
        }
        c(str, str2, aVar);
    }

    public static final boolean e() {
        return b;
    }

    public static final void f(boolean z, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "tag");
        kotlin.jvm.internal.k.f(str2, "msg");
        if (z) {
            return;
        }
        if (i.o()) {
            throw new IllegalArgumentException("TheRouter::" + str + "::" + str2);
        }
        i.g().invoke("TheRouter::" + str, str2);
    }
}
