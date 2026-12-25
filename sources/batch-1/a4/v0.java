package a4;

import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f192b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f193c;

    public v0(c cVar, Object obj) {
        this.f193c = cVar;
        this.f191a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            obj = this.f191a;
            if (this.f192b) {
                Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f192b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f191a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f193c.f92r) {
            this.f193c.f92r.remove(this);
        }
    }
}
