package com.google.firebase.messaging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class p0 {
    private final Executor a;
    private final Map<String, Task<String>> b = new l.a();

    interface a {
        Task<String> start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task c(String str, Task task) {
        synchronized (this) {
            this.b.remove(str);
        }
        return task;
    }

    synchronized Task<String> b(final String str, a aVar) {
        Task<String> task = this.b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task<String> taskH = aVar.start().h(this.a, new v4.a() { // from class: com.google.firebase.messaging.o0
            @Override // v4.a
            public final Object a(Task task2) {
                return this.a.c(str, task2);
            }
        });
        this.b.put(str, taskH);
        return taskH;
    }

    p0(Executor executor) {
        this.a = executor;
    }
}
