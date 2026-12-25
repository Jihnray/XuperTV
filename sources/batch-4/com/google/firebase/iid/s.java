package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class s {
    private final Executor a;

    @GuardedBy("this")
    private final Map<Pair<String, String>, Task<l>> b = new l.a();

    interface a {
        Task<l> start();
    }

    synchronized Task<l> a(String str, String str2, a aVar) {
        final Pair<String, String> pair = new Pair<>(str, str2);
        Task<l> task = this.b.get(pair);
        if (task != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return task;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(strValueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        Task<l> taskH = aVar.start().h(this.a, new v4.a(this, pair) { // from class: com.google.firebase.iid.r
            private final s a;
            private final Pair b;

            {
                this.a = this;
                this.b = pair;
            }

            @Override // v4.a
            public Object a(Task task2) {
                this.a.b(this.b, task2);
                return task2;
            }
        });
        this.b.put(pair, taskH);
        return taskH;
    }

    final /* synthetic */ Task b(Pair pair, Task task) {
        synchronized (this) {
            this.b.remove(pair);
        }
        return task;
    }

    s(Executor executor) {
        this.a = executor;
    }
}
