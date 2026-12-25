package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c1 {
    static final long a = TimeUnit.MINUTES.toMillis(1L);
    private static final Object b = new Object();
    private static u4.a c;

    private static void b(Context context) {
        if (c == null) {
            u4.a aVar = new u4.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (b) {
            if (c != null && d(intent)) {
                g(intent, false);
                c.c();
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void f(Context context, h1 h1Var, final Intent intent) {
        synchronized (b) {
            b(context);
            boolean zD = d(intent);
            g(intent, true);
            if (!zD) {
                c.a(a);
            }
            h1Var.c(intent).b(new androidx.profileinstaller.i(), new v4.d() { // from class: com.google.firebase.messaging.b1
                public final void onComplete(Task task) {
                    c1.c(intent);
                }
            });
        }
    }

    private static void g(Intent intent, boolean z) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z);
    }

    static ComponentName h(Context context, Intent intent) {
        synchronized (b) {
            b(context);
            boolean zD = d(intent);
            g(intent, true);
            ComponentName componentNameStartService = context.startService(intent);
            if (componentNameStartService == null) {
                return null;
            }
            if (!zD) {
                c.a(a);
            }
            return componentNameStartService;
        }
    }
}
