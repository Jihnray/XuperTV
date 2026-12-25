package o1;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f extends d {

    class a implements d.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;

        a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        private File b() {
            File cacheDir = this.a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.b != null ? new File(cacheDir, this.b) : cacheDir;
        }

        @Override // o1.d.a
        public File a() {
            File externalCacheDir;
            File fileB = b();
            if ((fileB == null || !fileB.exists()) && (externalCacheDir = this.a.getExternalCacheDir()) != null && externalCacheDir.canWrite()) {
                if (this.b != null) {
                    return new File(externalCacheDir, this.b);
                }
                return externalCacheDir;
            }
            return fileB;
        }
    }

    public f(Context context, long j) {
        this(context, "image_manager_disk_cache", j);
    }

    public f(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
