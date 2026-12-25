package r1;

import java.io.InputStream;
import java.net.URL;
import k1.h;
import q1.i;
import q1.p;
import q1.q;
import q1.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g implements p<URL, InputStream> {
    private final p<i, InputStream> a;

    public static class a implements q<URL, InputStream> {
        public void e() {
        }

        public p<URL, InputStream> c(t tVar) {
            return new g(tVar.d(i.class, InputStream.class));
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(URL url) {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<InputStream> b(URL url, int i, int i2, h hVar) {
        return this.a.b(new i(url), i, i2, hVar);
    }

    public g(p<i, InputStream> pVar) {
        this.a = pVar;
    }
}
