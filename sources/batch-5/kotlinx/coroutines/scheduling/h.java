package kotlinx.coroutines.scheduling;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h implements Runnable {
    public long a;
    public i b;

    public h(long j2, i iVar) {
        this.a = j2;
        this.b = iVar;
    }

    public h() {
        this(0L, l.f);
    }
}
