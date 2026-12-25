package d4;

import a4.k1;
import a4.n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import e4.k;
import g4.e;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    private static final Object b = new Object();

    @Nullable
    private static volatile b c;
    public ConcurrentHashMap a = new ConcurrentHashMap();

    public final boolean d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, @Nullable Executor executor) {
        return f(context, str, intent, serviceConnection, i, true, executor);
    }

    public static b b() {
        if (c == null) {
            synchronized (b) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        b bVar = c;
        n.i(bVar);
        return bVar;
    }

    private static boolean g(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof k1);
    }

    private b() {
    }

    private static void e(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    private final boolean f(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, boolean z, @Nullable Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((e.a(context).c(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (g(serviceConnection)) {
            ServiceConnection serviceConnection2 = (ServiceConnection) this.a.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
            }
            try {
                boolean zH = h(context, intent, serviceConnection, i, executor);
                if (!zH) {
                    this.a.remove(serviceConnection, serviceConnection);
                    return false;
                }
                return zH;
            } catch (Throwable th) {
                this.a.remove(serviceConnection, serviceConnection);
                throw th;
            }
        }
        return h(context, intent, serviceConnection, i, executor);
    }

    private static final boolean h(Context context, Intent intent, ServiceConnection serviceConnection, int i, @Nullable Executor executor) {
        if (k.j() && executor != null) {
            return context.bindService(intent, i, executor, serviceConnection);
        }
        return context.bindService(intent, serviceConnection, i);
    }

    public boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return f(context, context.getClass().getName(), intent, serviceConnection, i, true, null);
    }

    public void c(Context context, ServiceConnection serviceConnection) {
        if (g(serviceConnection) && this.a.containsKey(serviceConnection)) {
            try {
                e(context, (ServiceConnection) this.a.get(serviceConnection));
                return;
            } finally {
                this.a.remove(serviceConnection);
            }
        }
        e(context, serviceConnection);
    }
}
