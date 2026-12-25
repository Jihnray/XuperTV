package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n6 {
    static volatile f7 a = f7.c();
    private static final Object b = new Object();

    /* JADX WARN: Code duplicated, block: B:33:0x0090 */
    public static boolean a(Context context, Uri uri) {
        int i;
        String authority = uri.getAuthority();
        boolean z = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (a.b()) {
            return ((Boolean) a.a()).booleanValue();
        }
        synchronized (b) {
            if (a.b()) {
                return ((Boolean) a.a()).booleanValue();
            }
            if (!"com.google.android.gms".equals(context.getPackageName())) {
                PackageManager packageManager = context.getPackageManager();
                if (Build.VERSION.SDK_INT < 29) {
                    i = 0;
                } else {
                    i = 268435456;
                }
                ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider("com.google.android.gms.phenotype", i);
                if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                    try {
                        if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                            z = true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
            } else {
                try {
                    if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                        z = true;
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
            a = f7.d(Boolean.valueOf(z));
            return ((Boolean) a.a()).booleanValue();
        }
    }
}
