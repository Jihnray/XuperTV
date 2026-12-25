package a4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f137a = 4225;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f138b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j1 f139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static HandlerThread f140d;
    private static boolean e;

    public static int a() {
        return f137a;
    }

    protected abstract void d(e1 e1Var, ServiceConnection serviceConnection, String str);

    protected abstract boolean f(e1 e1Var, ServiceConnection serviceConnection, String str, Executor executor);

    public static h b(Context context) {
        synchronized (f138b) {
            if (f139c == null) {
                f139c = new j1(context.getApplicationContext(), e ? c().getLooper() : context.getMainLooper());
            }
        }
        return f139c;
    }

    public static HandlerThread c() {
        synchronized (f138b) {
            HandlerThread handlerThread = f140d;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            f140d = handlerThread2;
            handlerThread2.start();
            return f140d;
        }
    }

    public final void e(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z2) {
        d(new e1(str, str2, i, z2), serviceConnection, str3);
    }
}
