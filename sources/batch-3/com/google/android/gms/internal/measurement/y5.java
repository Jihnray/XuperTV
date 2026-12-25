package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y5 {
    private static UserManager a;
    private static volatile boolean b = !b();

    private y5() {
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0053 */
    public static boolean a(Context context) {
        boolean z;
        if (b() && !b) {
            synchronized (y5.class) {
                if (!b) {
                    int i = 1;
                    while (true) {
                        if (i <= 2) {
                            if (a == null) {
                                a = (UserManager) androidx.appcompat.widget.h0.a(context, UserManager.class);
                            }
                            UserManager userManager = a;
                            if (userManager == null) {
                                z = true;
                            } else {
                                try {
                                    if (t.l.a(userManager) || !userManager.isUserRunning(Process.myUserHandle())) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        a = null;
                                    }
                                } catch (NullPointerException e) {
                                    Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);
                                    a = null;
                                    i++;
                                }
                            }
                        } else {
                            z = false;
                            if (z) {
                                a = null;
                            }
                        }
                        if (z) {
                            b = true;
                        }
                        if (!z) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
