package n;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class q extends f {
    protected ArrayList<f> v0 = new ArrayList<>();

    public void I0(f fVar) {
        this.v0.add(fVar);
        if (fVar.u() != null) {
            ((q) fVar.u()).L0(fVar);
        }
        fVar.p0(this);
    }

    public void L0(f fVar) {
        this.v0.remove(fVar);
        fVar.p0(null);
    }

    public void M0() {
        this.v0.clear();
    }

    @Override // n.f
    public void Q() {
        this.v0.clear();
        super.Q();
    }

    @Override // n.f
    public void F0() {
        super.F0();
        ArrayList<f> arrayList = this.v0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.v0.get(i);
            fVar.n0(p(), q());
            if (!(fVar instanceof g)) {
                fVar.F0();
            }
        }
    }

    public g J0() {
        g gVar;
        f fVarU = u();
        if (this instanceof g) {
            gVar = (g) this;
        } else {
            gVar = null;
        }
        while (fVarU != null) {
            f fVarU2 = fVarU.u();
            if (fVarU instanceof g) {
                gVar = (g) fVarU;
            }
            fVarU = fVarU2;
        }
        return gVar;
    }

    public void K0() {
        F0();
        ArrayList<f> arrayList = this.v0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.v0.get(i);
            if (fVar instanceof q) {
                ((q) fVar).K0();
            }
        }
    }

    @Override // n.f
    public void T(m.c cVar) {
        super.T(cVar);
        int size = this.v0.size();
        for (int i = 0; i < size; i++) {
            this.v0.get(i).T(cVar);
        }
    }

    @Override // n.f
    public void n0(int i, int i2) {
        super.n0(i, i2);
        int size = this.v0.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.v0.get(i3).n0(z(), A());
        }
    }
}
