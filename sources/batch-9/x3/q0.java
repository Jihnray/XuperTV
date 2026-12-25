package x3;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class q0 {
    private static final q0 e = new q0(true, 3, 1, null, null);
    final boolean a;

    @Nullable
    final String b;

    @Nullable
    final Throwable c;
    final int d;

    private q0(boolean z, int i, int i2, @Nullable String str, @Nullable Throwable th) {
        this.a = z;
        this.d = i;
        this.b = str;
        this.c = th;
    }

    @Deprecated
    static q0 b() {
        return e;
    }

    static q0 c(String str) {
        return new q0(false, 1, 5, str, null);
    }

    static q0 d(String str, Throwable th) {
        return new q0(false, 1, 5, str, th);
    }

    static q0 f(int i) {
        return new q0(true, i, 1, null, null);
    }

    static q0 g(int i, int i2, String str, @Nullable Throwable th) {
        return new q0(false, i, i2, str, th);
    }

    @Nullable
    String a() {
        return this.b;
    }

    final void e() {
        if (this.a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
