package ue;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b {
    private static final Handler a = null;
    private static final Thread b = null;
    public static final b c = null;

    static {
        new b();
    }

    public final Handler a() {
        return a;
    }

    public final Thread b() {
        return b;
    }

    private b() {
        c = this;
        a = new Handler(Looper.getMainLooper());
        Thread thread = Looper.getMainLooper().getThread();
        k.b(thread, "Looper.getMainLooper().thread");
        b = thread;
    }
}
