package x3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g0 {
    private static volatile a4.q0 e;
    private static Context g;
    static final e0 a = new y(c0.i("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
    static final e0 b = new z(c0.i("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    static final e0 c = new a0(c0.i("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
    static final e0 d = new b0(c0.i("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
    private static final Object f = new Object();

    static q0 b(String str, boolean z, boolean z7, boolean z8) {
        return g(str, z, false, false, true);
    }

    static /* synthetic */ String c(boolean z, String str, c0 c0Var) {
        String str2 = true != (!z && f(str, c0Var, true, false).a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = e4.a.b("SHA-256");
        a4.n.i(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, e4.i.a(messageDigestB.digest(c0Var.g0())), Boolean.valueOf(z), "12451000.false");
    }

    static synchronized void d(Context context) {
        if (g != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            g = context.getApplicationContext();
        }
    }

    private static q0 f(final String str, final c0 c0Var, final boolean z, boolean z7) {
        try {
            h();
            a4.n.i(g);
            try {
                return e.y(new l0(str, c0Var, z, z7), h4.b.g0(g.getPackageManager())) ? q0.b() : new o0(new Callable() { // from class: x3.x
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return g0.c(z, str, c0Var);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return q0.d("module call", e2);
            }
        } catch (DynamiteModule.a e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return q0.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, h4.a] */
    private static q0 g(String str, boolean z, boolean z7, boolean z8, boolean z9) {
        q0 q0VarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            a4.n.i(g);
            try {
                h();
                h0 h0Var = new h0(str, z, false, h4.b.g0(g), false);
                try {
                    j0 j0VarN = z9 ? e.n(h0Var) : e.z(h0Var);
                    if (j0VarN.h()) {
                        q0VarD = q0.f(j0VarN.i());
                    } else {
                        String strF = j0VarN.f();
                        PackageManager.NameNotFoundException nameNotFoundException = j0VarN.k() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strF == null) {
                            strF = "error checking package certificate";
                        }
                        q0VarD = q0.g(j0VarN.i(), j0VarN.k(), strF, nameNotFoundException);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    q0VarD = q0.d("module call", e2);
                }
            } catch (DynamiteModule.a e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                q0VarD = q0.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
            }
            return q0VarD;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    private static void h() {
        if (e != null) {
            return;
        }
        a4.n.i(g);
        synchronized (f) {
            if (e == null) {
                e = a4.p0.g(DynamiteModule.d(g, DynamiteModule.f, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
    }

    static q0 a(String str, c0 c0Var, boolean z, boolean z7) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, c0Var, z, z7);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static boolean e() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                return e.f();
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.a e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return false;
        }
    }
}
