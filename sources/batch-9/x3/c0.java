package x3;

import a4.p1;
import a4.q1;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class c0 extends p1 {
    private final int a;

    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        h4.a aVarE;
        if (obj != null && (obj instanceof q1)) {
            try {
                q1 q1Var = (q1) obj;
                if (q1Var.d() == this.a && (aVarE = q1Var.e()) != null) {
                    return Arrays.equals(g0(), (byte[]) h4.b.i(aVarE));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    abstract byte[] g0();

    public final int hashCode() {
        return this.a;
    }

    protected static byte[] i(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    protected c0(byte[] bArr) {
        boolean z;
        if (bArr.length == 25) {
            z = true;
        } else {
            z = false;
        }
        a4.n.a(z);
        this.a = Arrays.hashCode(bArr);
    }

    public final h4.a e() {
        return h4.b.g0(g0());
    }
}
