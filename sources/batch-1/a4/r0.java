package a4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f183a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("sLock")
    private static boolean f184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f186d;

    private static void b(Context context) {
        synchronized (f183a) {
            if (f184b) {
                return;
            }
            f184b = true;
            try {
                Bundle bundle = g4.e.a(context).c(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    return;
                }
                f185c = bundle.getString("com.google.app.id");
                f186d = bundle.getInt("com.google.android.gms.version");
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("MetadataValueReader", "This should never happen.", e);
            }
        }
    }

    public static int a(Context context) {
        b(context);
        return f186d;
    }
}
