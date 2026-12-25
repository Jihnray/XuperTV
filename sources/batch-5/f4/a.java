package f4;

import a4.n;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements ThreadFactory {
    private final String a;
    private final ThreadFactory b = Executors.defaultThreadFactory();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.b.newThread(new b(runnable, 0));
        threadNewThread.setName(this.a);
        return threadNewThread;
    }

    public a(String str) {
        n.j(str, "Name must not be null");
        this.a = str;
    }
}
