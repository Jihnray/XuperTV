package av;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(new a(runnable, 1), "xuper-cache-persist");
                thread.setDaemon(true);
                return thread;
            default:
                Thread thread2 = new Thread(runnable, "x5-tv-cards");
                thread2.setDaemon(true);
                thread2.setPriority(1);
                return thread2;
        }
    }
}
