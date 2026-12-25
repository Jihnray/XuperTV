package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CopyOnWriteArrayList<a> f358b = new CopyOnWriteArrayList<>();

    public abstract void b();

    void a(a aVar) {
        this.f358b.add(aVar);
    }

    public final boolean c() {
        return this.f357a;
    }

    public final void d() {
        Iterator<a> it = this.f358b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    void e(a aVar) {
        this.f358b.remove(aVar);
    }

    public final void f(boolean z2) {
        this.f357a = z2;
    }

    public b(boolean z2) {
        this.f357a = z2;
    }
}
