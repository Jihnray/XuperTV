package w3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r implements ServiceConnection {
    s c;
    final /* synthetic */ x f;

    @GuardedBy("this")
    int a = 0;
    final Messenger b = new Messenger(new m4.f(Looper.getMainLooper(), new Handler.Callback() { // from class: w3.k
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            r rVar = this.a;
            int i = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                StringBuilder sb = new StringBuilder(41);
                sb.append("Received response to request: ");
                sb.append(i);
                Log.d("MessengerIpcClient", sb.toString());
            }
            synchronized (rVar) {
                u<?> uVar = rVar.e.get(i);
                if (uVar == null) {
                    StringBuilder sb2 = new StringBuilder(50);
                    sb2.append("Received response for unknown request: ");
                    sb2.append(i);
                    Log.w("MessengerIpcClient", sb2.toString());
                    return true;
                }
                rVar.e.remove(i);
                rVar.f();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    uVar.c(new v(4, "Not supported by GmsCore", null));
                    return true;
                }
                uVar.a(data);
                return true;
            }
        }
    }));

    @GuardedBy("this")
    final Queue<u<?>> d = new ArrayDeque();

    @GuardedBy("this")
    final SparseArray<u<?>> e = new SparseArray<>();

    final synchronized void a(int i, String str) {
        b(i, str, null);
    }

    final synchronized void b(int i, String str, Throwable th) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", strValueOf.length() != 0 ? "Disconnected: ".concat(strValueOf) : new String("Disconnected: "));
        }
        int i2 = this.a;
        if (i2 == 0) {
            throw new IllegalStateException();
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                return;
            }
            this.a = 4;
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.a = 4;
        d4.b.b().c(this.f.a, this);
        v vVar = new v(i, str, th);
        Iterator<u<?>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c(vVar);
        }
        this.d.clear();
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            this.e.valueAt(i3).c(vVar);
        }
        this.e.clear();
    }

    final synchronized void d() {
        if (this.a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i) {
        u<?> uVar = this.e.get(i);
        if (uVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            Log.w("MessengerIpcClient", sb.toString());
            this.e.remove(i);
            uVar.c(new v(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.a = 3;
            d4.b.b().c(this.f.a, this);
        }
    }

    final synchronized boolean g(u<?> uVar) {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                this.d.add(uVar);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.d.add(uVar);
            c();
            return true;
        }
        this.d.add(uVar);
        a4.n.l(this.a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (d4.b.b().a(this.f.a, intent, this, 1)) {
                this.f.b.schedule(new Runnable() { // from class: w3.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b(0, "Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f.b.execute(new Runnable() { // from class: w3.o
            @Override // java.lang.Runnable
            public final void run() {
                r rVar = this.a;
                IBinder iBinder2 = iBinder;
                synchronized (rVar) {
                    try {
                        if (iBinder2 == null) {
                            rVar.a(0, "Null service connection");
                            return;
                        }
                        try {
                            rVar.c = new s(iBinder2);
                            rVar.a = 2;
                            rVar.c();
                        } catch (RemoteException e) {
                            rVar.a(0, e.getMessage());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f.b.execute(new Runnable() { // from class: w3.l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(2, "Service disconnected");
            }
        });
    }

    /* synthetic */ r(x xVar, q qVar) {
        this.f = xVar;
    }

    final void c() {
        this.f.b.execute(new Runnable() { // from class: w3.m
            @Override // java.lang.Runnable
            public final void run() {
                final u<?> uVarPoll;
                final r rVar = this.a;
                while (true) {
                    synchronized (rVar) {
                        if (rVar.a != 2) {
                            return;
                        }
                        if (rVar.d.isEmpty()) {
                            rVar.f();
                            return;
                        } else {
                            uVarPoll = rVar.d.poll();
                            rVar.e.put(uVarPoll.a, uVarPoll);
                            rVar.f.b.schedule(new Runnable() { // from class: w3.p
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rVar.e(uVarPoll.a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        String strValueOf = String.valueOf(uVarPoll);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
                        sb.append("Sending ");
                        sb.append(strValueOf);
                        Log.d("MessengerIpcClient", sb.toString());
                    }
                    Context context = rVar.f.a;
                    Messenger messenger = rVar.b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = uVarPoll.c;
                    messageObtain.arg1 = uVarPoll.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", uVarPoll.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", uVarPoll.d);
                    messageObtain.setData(bundle);
                    try {
                        rVar.c.a(messageObtain);
                    } catch (RemoteException e) {
                        rVar.a(2, e.getMessage());
                    }
                }
            }
        });
    }
}
