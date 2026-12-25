package org.xutils.common.task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class a implements Runnable {
    long a;
    public final Priority b;
    private final Runnable c;

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    public a(Priority priority, Runnable runnable) {
        this.b = priority == null ? Priority.DEFAULT : priority;
        this.c = runnable;
    }
}
