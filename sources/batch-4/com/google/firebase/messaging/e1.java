package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e1 extends Binder {
    private final a a;

    interface a {
        Task<Void> a(Intent intent);
    }

    e1(a aVar) {
        this.a = aVar;
    }

    void c(final h1.a aVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            this.a.a(aVar.a).b(new androidx.profileinstaller.i(), new v4.d() { // from class: com.google.firebase.messaging.d1
                public final void onComplete(Task task) {
                    aVar.d();
                }
            });
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
