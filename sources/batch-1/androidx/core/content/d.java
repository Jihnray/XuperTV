package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.core.app.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    public static int a(Context context, String str, int i, int i2, String str2) {
        boolean z2;
        int iB;
        if (context.checkPermission(str, i, i2) == -1) {
            return -1;
        }
        String strC = h.c(str);
        if (strC == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (iMyUid == i2 && w.c.a(packageName, str2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            iB = h.a(context, i2, strC, str2);
        } else {
            iB = h.b(context, strC, str2);
        }
        if (iB == 0) {
            return 0;
        }
        return -2;
    }

    public static int b(Context context, String str) {
        return a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
