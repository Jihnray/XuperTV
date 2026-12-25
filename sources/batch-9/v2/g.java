package v2;

import android.os.Process;
import android.text.TextUtils;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g {

    private static final class a {
        static final ScheduledThreadPoolExecutor a = new b(2, 32, 100L, TimeUnit.MILLISECONDS, new c("base-cpu"));
    }

    private static final class c extends AtomicLong implements ThreadFactory {
        final String a;
        final int b;

        private c(String str) {
            this(str, 5);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.a + '-' + incrementAndGet());
            thread.setPriority(this.b);
            thread.setDaemon(true);
            return thread;
        }

        private c(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }

    private static final class d {
        static final ScheduledThreadPoolExecutor a = new b(4, 512, 1L, TimeUnit.SECONDS, new c("base-io"));
    }

    public static final class e implements Runnable {
        private final int a;
        private final String b;
        private final Runnable c;

        public e(String str, Runnable runnable, boolean z) {
            this(str, runnable, z ? -2 : 10);
        }

        public e(String str, Runnable runnable, int i) {
            this.a = i;
            this.b = str;
            this.c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(this.a);
            if (this.c != null) {
                if (!TextUtils.isEmpty(this.b)) {
                    Thread.currentThread().setName(this.b);
                }
                try {
                    this.c.run();
                } catch (Exception e) {
                    o2.b.a(e, "thread pool manager");
                }
            }
        }
    }

    private static final class b extends ScheduledThreadPoolExecutor {
        public b(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            super(i, threadFactory);
            setMaximumPoolSize(i2);
            setKeepAliveTime(j, timeUnit);
        }
    }

    private static Runnable a(String str, Runnable runnable, boolean z) {
        return new e(str, runnable, z);
    }

    public static void b(String str, Runnable runnable, boolean z) {
        a.a.execute(a(str, runnable, z));
    }

    public static void c(String str, Runnable runnable, boolean z) {
        d.a.execute(a(str, runnable, z));
    }

    public static ScheduledThreadPoolExecutor d() {
        return d.a;
    }
}
