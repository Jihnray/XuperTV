package m0;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i implements k1.f {
    private final String b;
    private final k1.f c;

    public i(String str, k1.f fVar) {
        k.f(str, "id");
        k.f(fVar, "signature");
        this.b = str;
        this.c = fVar;
    }

    public void a(MessageDigest messageDigest) {
        k.f(messageDigest, "messageDigest");
        String str = this.b;
        Charset charset = k1.f.a;
        k.e(charset, "CHARSET");
        byte[] bytes = str.getBytes(charset);
        k.e(bytes, "this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes);
        this.c.a(messageDigest);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !k.a(i.class, obj.getClass())) {
            return false;
        }
        i iVar = (i) obj;
        if (k.a(this.b, iVar.b)) {
            return k.a(this.c, iVar.c);
        }
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }
}
