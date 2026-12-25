package x3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.google.errorprone.annotations.RestrictedInheritance;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class r {

    @Nullable
    private static r c;
    private final Context a;
    private volatile String b;

    public static final boolean e(PackageInfo packageInfo, boolean z) {
        if (z && packageInfo != null && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z ? d(packageInfo, f0.a) : d(packageInfo, f0.a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (e(packageInfo, false)) {
            return true;
        }
        if (e(packageInfo, true)) {
            if (q.d(this.a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    @Nullable
    static final c0 d(PackageInfo packageInfo, c0... c0VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        d0 d0Var = new d0(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < c0VarArr.length; i++) {
            if (c0VarArr[i].equals(d0Var)) {
                return c0VarArr[i];
            }
        }
        return null;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private final q0 f(String str, boolean z, boolean z7) {
        q0 q0VarC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return q0.c("null pkg");
        }
        if (str.equals(this.b)) {
            return q0.b();
        }
        if (g0.e()) {
            q0VarC = g0.b(str, q.d(this.a), false, false);
        } else {
            try {
                PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(str, 64);
                boolean zD = q.d(this.a);
                if (packageInfo == null) {
                    q0VarC = q0.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        q0VarC = q0.c("single cert required");
                    } else {
                        d0 d0Var = new d0(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        q0 q0VarA = g0.a(str2, d0Var, zD, false);
                        q0VarC = (!q0VarA.a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !g0.a(str2, d0Var, false, true).a) ? q0VarA : q0.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                return q0.d("no pkg ".concat(str), e);
            }
        }
        if (q0VarC.a) {
            this.b = str;
        }
        return q0VarC;
    }

    public boolean c(int i) {
        q0 q0VarC;
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            q0VarC = q0.c("no pkgs");
        } else {
            q0VarC = null;
            for (String str : packagesForUid) {
                q0VarC = f(str, false, false);
                if (!q0VarC.a) {
                }
            }
            a4.n.i(q0VarC);
        }
        q0VarC.e();
        return q0VarC.a;
    }

    public r(Context context) {
        this.a = context.getApplicationContext();
    }

    public static r a(Context context) {
        a4.n.i(context);
        synchronized (r.class) {
            if (c == null) {
                g0.d(context);
                c = new r(context);
            }
        }
        return c;
    }
}
