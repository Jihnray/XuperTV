package okio;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p {

    @Nullable
    static o a;
    static long b;

    static void a(o oVar) {
        if (oVar.f != null || oVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (oVar.d) {
            return;
        }
        synchronized (p.class) {
            long j = b;
            if (j + 8192 > 65536) {
                return;
            }
            b = j + 8192;
            oVar.f = a;
            oVar.c = 0;
            oVar.b = 0;
            a = oVar;
        }
    }

    static o b() {
        synchronized (p.class) {
            o oVar = a;
            if (oVar == null) {
                return new o();
            }
            a = oVar.f;
            oVar.f = null;
            b -= 8192;
            return oVar;
        }
    }

    private p() {
    }
}
