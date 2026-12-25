package o1;

import f2.l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k {
    private final f2.h<k1.f, String> a = new f2.h<>(1000L);
    private final w.d<b> b = g2.a.d(10, new a());

    class a implements g2.a.d<b> {
        a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static final class b implements g2.a.f {
        final MessageDigest a;
        private final g2.c b = g2.c.a();

        public g2.c g() {
            return this.b;
        }

        b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }
    }

    private String a(k1.f fVar) {
        b bVar = (b) f2.k.d(this.b.b());
        try {
            fVar.a(bVar.a);
            return l.y(bVar.a.digest());
        } finally {
            this.b.a(bVar);
        }
    }

    public String b(k1.f fVar) {
        String strA;
        synchronized (this.a) {
            strA = (String) this.a.g(fVar);
        }
        if (strA == null) {
            strA = a(fVar);
        }
        synchronized (this.a) {
            this.a.k(fVar, strA);
        }
        return strA;
    }
}
