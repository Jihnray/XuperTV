package xe;

import af.o;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k extends b {
    private static final af.l f = new af.n();
    private static final af.l g = new af.g();
    private static final af.l h = new af.i();
    private static final af.l i = new af.k();
    private static final af.l j = new af.f();
    private static final af.l k = new af.e();
    private static final af.l l = new af.j();
    private static final af.l m = new o();
    private static final af.l n = new af.h();
    private static final af.l o = new af.m();
    private static final af.l p = new af.d();
    private b.a a;
    private b[] b;
    private boolean[] c = new boolean[13];
    private int d;
    private int e;

    public k() {
        b[] bVarArr = new b[13];
        this.b = bVarArr;
        bVarArr[0] = new m(f);
        this.b[1] = new m(g);
        this.b[2] = new m(h);
        this.b[3] = new m(i);
        this.b[4] = new m(j);
        this.b[5] = new m(k);
        this.b[6] = new m(l);
        this.b[7] = new m(m);
        this.b[8] = new m(n);
        this.b[9] = new m(o);
        h hVar = new h();
        b[] bVarArr2 = this.b;
        bVarArr2[10] = hVar;
        af.l lVar = p;
        bVarArr2[11] = new m(lVar, false, hVar);
        this.b[12] = new m(lVar, true, hVar);
        b[] bVarArr3 = this.b;
        hVar.l(bVarArr3[11], bVarArr3[12]);
        i();
    }

    @Override // xe.b
    public String c() {
        if (this.d == -1) {
            d();
            if (this.d == -1) {
                this.d = 0;
            }
        }
        return this.b[this.d].c();
    }

    @Override // xe.b
    public float d() {
        b.a aVar = this.a;
        if (aVar == b.a.FOUND_IT) {
            return 0.99f;
        }
        if (aVar == b.a.NOT_ME) {
            return 0.01f;
        }
        float f2 = 0.0f;
        int i2 = 0;
        while (true) {
            b[] bVarArr = this.b;
            if (i2 >= bVarArr.length) {
                return f2;
            }
            if (this.c[i2]) {
                float fD = bVarArr[i2].d();
                if (f2 < fD) {
                    this.d = i2;
                    f2 = fD;
                }
            }
            i2++;
        }
    }

    @Override // xe.b
    public b.a e() {
        return this.a;
    }

    @Override // xe.b
    public b.a f(byte[] bArr, int i2, int i3) {
        ByteBuffer byteBufferB = b(bArr, i2, i3);
        if (byteBufferB.position() != 0) {
            int i4 = 0;
            while (true) {
                b[] bVarArr = this.b;
                if (i4 >= bVarArr.length) {
                    break;
                }
                if (this.c[i4]) {
                    b.a aVarF = bVarArr[i4].f(byteBufferB.array(), 0, byteBufferB.position());
                    b.a aVar = b.a.FOUND_IT;
                    if (aVarF == aVar) {
                        this.d = i4;
                    } else {
                        aVar = b.a.NOT_ME;
                        if (aVarF == aVar) {
                            this.c[i4] = false;
                            int i5 = this.e - 1;
                            this.e = i5;
                            if (i5 <= 0) {
                            }
                        } else {
                            continue;
                        }
                    }
                    this.a = aVar;
                    break;
                }
                i4++;
            }
        }
        return this.a;
    }

    @Override // xe.b
    public void i() {
        int i2 = 0;
        this.e = 0;
        while (true) {
            b[] bVarArr = this.b;
            if (i2 >= bVarArr.length) {
                this.d = -1;
                this.a = b.a.DETECTING;
                return;
            } else {
                bVarArr[i2].i();
                this.c[i2] = true;
                this.e++;
                i2++;
            }
        }
    }
}
