package n;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {
    public List<f> a;
    int b;
    int c;
    public boolean d;
    public final int[] e;
    List<f> f;
    List<f> g;
    HashSet<f> h;
    HashSet<f> i;
    List<f> j;
    List<f> k;

    h(List<f> list) {
        this.b = -1;
        this.c = -1;
        this.d = false;
        this.e = new int[]{-1, -1};
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashSet<>();
        this.i = new HashSet<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.a = list;
    }

    private void e(ArrayList<f> arrayList, f fVar) {
        f fVar2;
        if (fVar.k0) {
            return;
        }
        arrayList.add(fVar);
        fVar.k0 = true;
        if (fVar.L()) {
            return;
        }
        if (fVar instanceof j) {
            j jVar = (j) fVar;
            int i = jVar.w0;
            for (int i2 = 0; i2 < i; i2++) {
                e(arrayList, jVar.v0[i2]);
            }
        }
        int length = fVar.C.length;
        for (int i3 = 0; i3 < length; i3++) {
            e eVar = fVar.C[i3].d;
            if (eVar != null && (fVar2 = eVar.b) != fVar.u()) {
                e(arrayList, fVar2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041 */
    private void f(f fVar) {
        int iD;
        if (!fVar.i0 || fVar.L()) {
            return;
        }
        e eVar = fVar.w.d;
        boolean z = eVar != null;
        if (!z) {
            eVar = fVar.f47u.d;
        }
        if (eVar != null) {
            f fVar2 = eVar.b;
            if (!fVar2.j0) {
                f(fVar2);
            }
            e.d dVar = eVar.c;
            if (dVar == e.d.RIGHT) {
                f fVar3 = eVar.b;
                iD = fVar3.K + fVar3.D();
            } else if (dVar == e.d.LEFT) {
                iD = eVar.b.K;
            } else {
                iD = 0;
            }
        } else {
            iD = 0;
        }
        int iD2 = z ? iD - fVar.w.d() : iD + fVar.f47u.d() + fVar.D();
        fVar.f0(iD2 - fVar.D(), iD2);
        e eVar2 = fVar.y.d;
        if (eVar2 != null) {
            f fVar4 = eVar2.b;
            if (!fVar4.j0) {
                f(fVar4);
            }
            f fVar5 = eVar2.b;
            int i = (fVar5.L + fVar5.U) - fVar.U;
            fVar.t0(i, fVar.H + i);
            fVar.j0 = true;
            return;
        }
        e eVar3 = fVar.x.d;
        boolean z2 = eVar3 != null;
        if (!z2) {
            eVar3 = fVar.v.d;
        }
        if (eVar3 != null) {
            f fVar6 = eVar3.b;
            if (!fVar6.j0) {
                f(fVar6);
            }
            e.d dVar2 = eVar3.c;
            if (dVar2 == e.d.BOTTOM) {
                f fVar7 = eVar3.b;
                iD2 = fVar7.L + fVar7.r();
            } else if (dVar2 == e.d.TOP) {
                iD2 = eVar3.b.L;
            }
        }
        int iD3 = z2 ? iD2 - fVar.x.d() : iD2 + fVar.v.d() + fVar.r();
        fVar.t0(iD3 - fVar.r(), iD3);
        fVar.j0 = true;
    }

    void a(f fVar, int i) {
        if (i == 0) {
            this.h.add(fVar);
        } else if (i == 1) {
            this.i.add(fVar);
        }
    }

    public List<f> b(int i) {
        if (i == 0) {
            return this.f;
        }
        if (i == 1) {
            return this.g;
        }
        return null;
    }

    Set<f> c(int i) {
        if (i == 0) {
            return this.h;
        }
        if (i == 1) {
            return this.i;
        }
        return null;
    }

    List<f> d() {
        if (!this.j.isEmpty()) {
            return this.j;
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.a.get(i);
            if (!fVar.i0) {
                e((ArrayList) this.j, fVar);
            }
        }
        this.k.clear();
        this.k.addAll(this.a);
        this.k.removeAll(this.j);
        return this.j;
    }

    void g() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            f(this.k.get(i));
        }
    }

    h(List<f> list, boolean z) {
        this.b = -1;
        this.c = -1;
        this.d = false;
        this.e = new int[]{-1, -1};
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashSet<>();
        this.i = new HashSet<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.a = list;
        this.d = z;
    }
}
