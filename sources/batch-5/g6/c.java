package g6;

import java.util.Iterator;
import java.util.Set;
import z4.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements i {
    private final String a;
    private final d b;

    public static z4.d<i> b() {
        return z4.d.c(i.class).b(r.l(f.class)).f(new z4.h() { // from class: g6.b
            public final Object a(z4.e eVar) {
                return c.c(eVar);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i c(z4.e eVar) {
        return new c(eVar.d(f.class), d.a());
    }

    private static String d(Set<f> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            f next = it.next();
            sb.append(next.b());
            sb.append('/');
            sb.append(next.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // g6.i
    public String getUserAgent() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + d(this.b.b());
    }

    c(Set<f> set, d dVar) {
        this.a = d(set);
        this.b = dVar;
    }
}
