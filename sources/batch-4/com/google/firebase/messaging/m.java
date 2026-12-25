package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m {
    private static final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static h1 f294d;
    private final Context a;
    private final Executor b = new androidx.profileinstaller.i();

    private static Task<Integer> d(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        if (r0.b().e(context)) {
            c1.f(context, e(context, "com.google.firebase.MESSAGING_EVENT"), intent);
        } else {
            e(context, "com.google.firebase.MESSAGING_EVENT").c(intent);
        }
        return v4.k.e(-1);
    }

    private static h1 e(Context context, String str) {
        h1 h1Var;
        synchronized (c) {
            if (f294d == null) {
                f294d = new h1(context, str);
            }
            h1Var = f294d;
        }
        return h1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer g(Task task) {
        return 403;
    }

    public Task<Integer> i(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return j(this.a, intent);
    }

    public m(Context context) {
        this.a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer f(Context context, Intent intent) {
        return Integer.valueOf(r0.b().g(context, intent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task h(Context context, Intent intent, Task task) {
        if (e4.k.h() && ((Integer) task.k()).intValue() == 402) {
            return d(context, intent).f(new androidx.profileinstaller.i(), new v4.a() { // from class: com.google.firebase.messaging.l
                @Override // v4.a
                public final Object a(Task task2) {
                    return m.g(task2);
                }
            });
        }
        return task;
    }

    @SuppressLint({"InlinedApi"})
    public Task<Integer> j(final Context context, final Intent intent) {
        boolean z;
        boolean z2 = true;
        if (e4.k.h() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) == 0) {
            z2 = false;
        }
        if (z && !z2) {
            return d(context, intent);
        }
        return v4.k.c(this.b, new Callable() { // from class: com.google.firebase.messaging.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return m.f(context, intent);
            }
        }).h(this.b, new v4.a() { // from class: com.google.firebase.messaging.k
            @Override // v4.a
            public final Object a(Task task) {
                return m.h(context, intent, task);
            }
        });
    }
}
