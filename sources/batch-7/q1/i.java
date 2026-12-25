package q1;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i implements k1.f {
    private final j b;
    private final URL c;
    private final String d;
    private String e;
    private URL f;
    private volatile byte[] g;
    private int h;

    public i(URL url) {
        this(url, j.b);
    }

    public i(String str) {
        this(str, j.b);
    }

    private byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(k1.f.a);
        }
        return this.g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) f2.k.d(this.c)).toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    private URL g() {
        if (this.f == null) {
            this.f = new URL(f());
        }
        return this.f;
    }

    public String c() {
        String str = this.d;
        return str != null ? str : ((URL) f2.k.d(this.c)).toString();
    }

    public Map<String, String> e() {
        return this.b.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return c().equals(iVar.c()) && this.b.equals(iVar.b);
    }

    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.b.hashCode();
        }
        return this.h;
    }

    public i(URL url, j jVar) {
        this.c = (URL) f2.k.d(url);
        this.d = null;
        this.b = (j) f2.k.d(jVar);
    }

    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String h() {
        return f();
    }

    public URL i() {
        return g();
    }

    public String toString() {
        return c();
    }

    public i(String str, j jVar) {
        this.c = null;
        this.d = f2.k.b(str);
        this.b = (j) f2.k.d(jVar);
    }
}
