package a4;

import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f129a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x3.j f130b;

    public final int a(Context context, int i) {
        return this.f129a.get(i, -1);
    }

    public final void c() {
        this.f129a.clear();
    }

    public f0(x3.j jVar) {
        n.i(jVar);
        this.f130b = jVar;
    }

    public final int b(Context context, y3.a.f fVar) {
        n.i(context);
        n.i(fVar);
        int i = 0;
        if (!fVar.j()) {
            return 0;
        }
        int iK = fVar.k();
        int iA = a(context, iK);
        if (iA == -1) {
            int i2 = 0;
            while (true) {
                if (i2 < this.f129a.size()) {
                    int iKeyAt = this.f129a.keyAt(i2);
                    if (iKeyAt > iK && this.f129a.get(iKeyAt) == 0) {
                        break;
                    }
                    i2++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                iA = this.f130b.h(context, iK);
            } else {
                iA = i;
            }
            this.f129a.put(iK, iA);
        }
        return iA;
    }
}
