package n;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    protected f a;
    protected f b;
    protected f c;
    protected f d;
    protected f e;
    protected f f;
    protected f g;
    protected ArrayList<f> h;
    protected int i;
    protected int j;
    protected float k = 0.0f;
    private int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f34m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected boolean f35n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f36o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f37p;
    private boolean q;

    private void b() {
        int i;
        int i2 = this.l * 2;
        f fVar = this.a;
        boolean z = false;
        f fVar2 = fVar;
        boolean z2 = false;
        while (!z2) {
            this.i++;
            f[] fVarArr = fVar.f46r0;
            int i3 = this.l;
            f fVar3 = null;
            fVarArr[i3] = null;
            fVar.q0[i3] = null;
            if (fVar.C() != 8) {
                if (this.b == null) {
                    this.b = fVar;
                }
                this.d = fVar;
                f.b[] bVarArr = fVar.E;
                int i4 = this.l;
                if (bVarArr[i4] == f.b.MATCH_CONSTRAINT && ((i = fVar.g[i4]) == 0 || i == 3 || i == 2)) {
                    this.j++;
                    float f = fVar.f45p0[i4];
                    if (f > 0.0f) {
                        this.k += f;
                    }
                    if (c(fVar, i4)) {
                        if (f < 0.0f) {
                            this.f35n = true;
                        } else {
                            this.f36o = true;
                        }
                        if (this.h == null) {
                            this.h = new ArrayList<>();
                        }
                        this.h.add(fVar);
                    }
                    if (this.f == null) {
                        this.f = fVar;
                    }
                    f fVar4 = this.g;
                    if (fVar4 != null) {
                        fVar4.q0[this.l] = fVar;
                    }
                    this.g = fVar;
                }
            }
            if (fVar2 != fVar) {
                fVar2.f46r0[this.l] = fVar;
            }
            e eVar = fVar.C[i2 + 1].d;
            if (eVar != null) {
                f fVar5 = eVar.b;
                e eVar2 = fVar5.C[i2].d;
                if (eVar2 != null && eVar2.b == fVar) {
                    fVar3 = fVar5;
                }
            }
            if (fVar3 == null) {
                fVar3 = fVar;
                z2 = true;
            }
            fVar2 = fVar;
            fVar = fVar3;
        }
        this.c = fVar;
        if (this.l == 0 && this.f34m) {
            this.e = fVar;
        } else {
            this.e = this.a;
        }
        if (this.f36o && this.f35n) {
            z = true;
        }
        this.f37p = z;
    }

    public void a() {
        if (!this.q) {
            b();
        }
        this.q = true;
    }

    public d(f fVar, int i, boolean z) {
        this.a = fVar;
        this.l = i;
        this.f34m = z;
    }

    private static boolean c(f fVar, int i) {
        int i2;
        if (fVar.C() != 8 && fVar.E[i] == f.b.MATCH_CONSTRAINT && ((i2 = fVar.g[i]) == 0 || i2 == 3)) {
            return true;
        }
        return false;
    }
}
