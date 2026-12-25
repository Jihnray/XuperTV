package r1;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import k1.h;
import q1.p;
import q1.q;
import q1.t;
import t1.l0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements p<Uri, InputStream> {
    private final Context a;

    public static class a implements q<Uri, InputStream> {
        private final Context a;

        public void e() {
        }

        public p<Uri, InputStream> c(t tVar) {
            return new c(this.a);
        }

        public a(Context context) {
            this.a = context;
        }
    }

    private boolean e(h hVar) {
        Long l = (Long) hVar.c(l0.d);
        return l != null && l.longValue() == -1;
    }

    public c(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<InputStream> b(Uri uri, int i, int i2, h hVar) {
        if (l1.b.e(i, i2) && e(hVar)) {
            return new p.a<>(new e2.b(uri), l1.c.f(this.a, uri));
        }
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri) {
        return l1.b.d(uri);
    }
}
