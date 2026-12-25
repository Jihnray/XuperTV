package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class i extends Service {
    private Binder b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f292d;
    final ExecutorService a = n.d();
    private final Object c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f293e = 0;

    class a implements e1.a {
        a() {
        }

        @Override // com.google.firebase.messaging.e1.a
        public Task<Void> a(Intent intent) {
            return i.this.j(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Intent intent, v4.i iVar) {
        try {
            f(intent);
        } finally {
            iVar.c(null);
        }
    }

    protected Intent e(Intent intent) {
        return intent;
    }

    public abstract void f(Intent intent);

    public boolean g(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.b == null) {
            this.b = new e1(new a());
        }
        return this.b;
    }

    private void d(Intent intent) {
        if (intent != null) {
            c1.c(intent);
        }
        synchronized (this.c) {
            int i = this.f293e - 1;
            this.f293e = i;
            if (i == 0) {
                k(this.f292d);
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.c) {
            this.f292d = i2;
            this.f293e++;
        }
        Intent intentE = e(intent);
        if (intentE == null) {
            d(intent);
            return 2;
        }
        Task<Void> taskJ = j(intentE);
        if (taskJ.n()) {
            d(intent);
            return 2;
        }
        taskJ.b(new androidx.profileinstaller.i(), new v4.d() { // from class: com.google.firebase.messaging.g
            public final void onComplete(Task task) {
                this.a.h(intent, task);
            }
        });
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Intent intent, Task task) {
        d(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> j(final Intent intent) {
        if (g(intent)) {
            return v4.k.e(null);
        }
        final v4.i iVar = new v4.i();
        this.a.execute(new Runnable() { // from class: com.google.firebase.messaging.h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(intent, iVar);
            }
        });
        return iVar.a();
    }

    boolean k(int i) {
        return stopSelfResult(i);
    }
}
