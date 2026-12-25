package o1;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e implements a {
    private final File b;
    private final long c;
    private h1.b e;
    private final c d = new c();
    private final k a = new k();

    private synchronized h1.b d() {
        if (this.e == null) {
            this.e = h1.b.a0(this.b, 1, 1, this.c);
        }
        return this.e;
    }

    private synchronized void e() {
        this.e = null;
    }

    @Override // o1.a
    public synchronized void clear() {
        try {
            try {
                d().C();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);
                }
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }

    public static a c(File file, long j) {
        return new e(file, j);
    }

    @Override // o1.a
    public void a(k1.f fVar, a.b bVar) {
        String strB = this.a.b(fVar);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fVar);
            }
            try {
                h1.b bVarD = d();
                if (bVarD.Y(strB) != null) {
                    this.d.b(strB);
                    return;
                }
                h1.b.c cVarO = bVarD.O(strB);
                if (cVarO == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                }
                try {
                    if (bVar.a(cVarO.f(0))) {
                        cVarO.e();
                    }
                    cVarO.b();
                    this.d.b(strB);
                } catch (Throwable th) {
                    cVarO.b();
                    throw th;
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } catch (Throwable th2) {
            this.d.b(strB);
            throw th2;
        }
    }

    @Override // o1.a
    public File b(k1.f fVar) {
        String strB = this.a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fVar);
        }
        try {
            h1.b.e eVarY = d().Y(strB);
            if (eVarY != null) {
                return eVarY.a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Deprecated
    protected e(File file, long j) {
        this.b = file;
        this.c = j;
    }
}
