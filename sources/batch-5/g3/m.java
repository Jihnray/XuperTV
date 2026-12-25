package g3;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class m implements Executor {
    private final Executor a;

    static class a implements Runnable {
        private final Runnable a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } catch (Exception e) {
                l3.a.d("Executor", "Background execution failure.", e);
            }
        }

        a(Runnable runnable) {
            this.a = runnable;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.execute(new a(runnable));
    }

    m(Executor executor) {
        this.a = executor;
    }
}
