package c2;

import android.graphics.drawable.Drawable;
import f2.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c<T> implements j<T> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b2.e f359c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // c2.j
    public void onLoadFailed(Drawable drawable) {
    }

    @Override // c2.j
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    @Override // c2.j
    public final void removeCallback(i iVar) {
    }

    public c(int i, int i2) {
        if (l.v(i, i2)) {
            this.a = i;
            this.f358b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // c2.j
    public final b2.e getRequest() {
        return this.f359c;
    }

    @Override // c2.j
    public final void getSize(i iVar) {
        iVar.d(this.a, this.f358b);
    }

    @Override // c2.j
    public final void setRequest(b2.e eVar) {
        this.f359c = eVar;
    }
}
