package e5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    public final String a;
    public final String b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f485f;
    public final b5.e g;

    public a(String str, String str2, String str3, String str4, String str5, String str6, b5.e eVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.f483d = str4;
        this.f484e = str5;
        this.f485f = str6;
        this.g = eVar;
    }

    public static a a(Context context, w wVar, String str, String str2, b5.e eVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = wVar.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new a(str, str2, strG, packageName, string, str3, eVar);
    }
}
