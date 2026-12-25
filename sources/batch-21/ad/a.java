package ad;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import bd.d;
import bd.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    private static a f = new a();
    private int a;
    private int b;
    private int c;
    private int d;
    private boolean e;

    public a i() {
        this.e = true;
        return this;
    }

    public static a d() {
        return f;
    }

    public void a() {
        if (this.d <= 0 || this.c <= 0) {
            throw new RuntimeException("you must set design_width and design_height  in your manifest file.");
        }
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.a;
    }

    private a() {
    }

    private void e(Context context) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                this.c = ((Integer) bundle.get("design_width")).intValue();
                this.d = ((Integer) applicationInfo.metaData.get("design_height")).intValue();
            }
            d.a(" designWidth =" + this.c + " , designHeight = " + this.d);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("you must set design_width and design_height  in your manifest file.", e);
        }
    }

    public void h(Context context) {
        e(context);
        int[] iArrA = e.a(context, this.e);
        this.a = iArrA[0];
        this.b = iArrA[1];
        d.a(" screenWidth =" + this.a + " ,screenHeight = " + this.b);
    }
}
