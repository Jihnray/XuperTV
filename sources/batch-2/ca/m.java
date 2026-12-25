package ca;

import android.content.Context;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m implements Thread.UncaughtExceptionHandler {
    private static m e;
    private String a = "CrashHandler";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f382b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f383c;
    private Thread.UncaughtExceptionHandler d;

    public static m a() {
        if (e == null) {
            e = new m();
        }
        return e;
    }

    public void b(Context context) {
        this.f383c = context;
        this.d = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    private m() {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if ((!thread.getName().equals("FinalizerWatchdogDaemon") || !(th instanceof TimeoutException)) && (uncaughtExceptionHandler = this.d) != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
