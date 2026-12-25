package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b {

    private static class a {
        static File a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.b$b, reason: collision with other inner class name */
    private static class C0005b {
        static File a(Context context) {
            return context.createDeviceProtectedStorageContext().getCodeCacheDir();
        }
    }

    static void b(Context context, ProfileInstallReceiver.a aVar) {
        File fileA;
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            fileA = C0005b.a(context);
        } else {
            fileA = i >= 23 ? a.a(context) : context.getCacheDir();
        }
        if (a(fileA)) {
            aVar.b(14, null);
        } else {
            aVar.b(15, null);
        }
    }

    static boolean a(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return false;
            }
            boolean z = true;
            for (File file2 : fileArrListFiles) {
                if (a(file2) && z) {
                    z = true;
                } else {
                    z = false;
                }
            }
            return z;
        }
        file.delete();
        return true;
    }
}
