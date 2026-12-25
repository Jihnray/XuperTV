package o1;

import android.annotation.SuppressLint;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h extends f2.h<k1.f, v<?>> implements i {
    private i.a e;

    @Override // o1.i
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // o1.i
    public void c(i.a aVar) {
        this.e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public int i(v<?> vVar) {
        return vVar == null ? super.i(null) : vVar.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public void j(k1.f fVar, v<?> vVar) {
        i.a aVar = this.e;
        if (aVar == null || vVar == null) {
            return;
        }
        aVar.d(vVar);
    }

    public h(long j) {
        super(j);
    }

    @Override // o1.i
    public /* bridge */ /* synthetic */ v d(k1.f fVar, v vVar) {
        return (v) super.k(fVar, vVar);
    }

    @Override // o1.i
    public /* bridge */ /* synthetic */ v e(k1.f fVar) {
        return (v) super.l(fVar);
    }
}
