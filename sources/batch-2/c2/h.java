package c2;

import f2.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
public abstract class h<Z> extends a<Z> {
    private final int height;
    private final int width;

    public h() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // c2.j
    public void removeCallback(i iVar) {
    }

    public h(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    @Override // c2.j
    public final void getSize(i iVar) {
        if (l.v(this.width, this.height)) {
            iVar.d(this.width, this.height);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.width + " and height: " + this.height + ", either provide dimensions in the constructor or call override()");
    }
}
