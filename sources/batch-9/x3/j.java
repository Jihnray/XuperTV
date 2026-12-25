package x3;

import a4.l1;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j {
    public static final int a = q.a;
    private static final j b = new j();

    j() {
    }

    public static j f() {
        return b;
    }

    public Intent b(Context context, int i, String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            return l1.c("com.google.android.gms");
        }
        if (context != null && e4.h.d(context)) {
            return l1.a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(g4.e.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return l1.b("com.google.android.gms", sb.toString());
    }

    public PendingIntent c(Context context, int i, int i2) {
        return d(context, i, i2, null);
    }

    public int g(Context context) {
        return h(context, a);
    }

    public int a(Context context) {
        return q.a(context);
    }

    public PendingIntent d(Context context, int i, int i2, String str) {
        Intent intentB = b(context, i, str);
        if (intentB == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i2, intentB, n4.d.a | 134217728);
    }

    public String e(int i) {
        return q.b(i);
    }

    public int h(Context context, int i) {
        int iE = q.e(context, i);
        if (q.f(context, iE)) {
            return 18;
        }
        return iE;
    }

    public boolean i(Context context, String str) {
        return q.j(context, str);
    }

    public boolean j(int i) {
        return q.h(i);
    }
}
