package ob;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l {
    private static final int a;
    private static final int b;
    private static final int c;
    private static final int d;
    private static ExecutorService e;
    private static final Handler f;
    private static ThreadPoolExecutor g;

    public static final void f(Runnable runnable) {
        kotlin.jvm.internal.k.f(runnable, "command");
        try {
            e.execute(runnable);
        } catch (Exception e2) {
            j.c("TheRouterThreadPool", "rejected execute runnable", new a(e2));
        }
    }

    public static final boolean g(Runnable runnable) {
        kotlin.jvm.internal.k.f(runnable, "command");
        if (!kotlin.jvm.internal.k.a(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            return f.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "str.toString()");
        return string;
    }

    public static final ThreadFactory i(String str) {
        kotlin.jvm.internal.k.f(str, "threadName");
        return new b(str);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a = iAvailableProcessors;
        int iMax = Math.max(3, Math.min(iAvailableProcessors - 1, 6));
        b = iMax;
        c = iAvailableProcessors * 4;
        d = iAvailableProcessors * 8;
        e = new a();
        f = new Handler(Looper.getMainLooper());
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMax, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque(10), i("TheRouterLibThread"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        g = threadPoolExecutor;
    }
}
