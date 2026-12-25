package xe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m extends b {
    private b.a a;
    private af.l b;
    private boolean c;
    private short d;
    private int e;
    private int[] f;
    private int g;
    private int h;
    private b i;

    public m(af.l lVar) {
        this.b = lVar;
        this.c = false;
        this.i = null;
        this.f = new int[4];
        i();
    }

    @Override // xe.b
    public String c() {
        b bVar = this.i;
        return bVar == null ? this.b.a() : bVar.c();
    }

    @Override // xe.b
    public float d() {
        int i = this.e;
        if (i <= 0) {
            return 0.01f;
        }
        float fD = ((((this.f[3] * 1.0f) / i) / this.b.d()) * this.h) / this.g;
        if (fD >= 1.0f) {
            return 0.99f;
        }
        return fD;
    }

    @Override // xe.b
    public b.a e() {
        return this.a;
    }

    @Override // xe.b
    public b.a f(byte[] bArr, int i, int i2) {
        b.a aVar;
        int i3 = i2 + i;
        while (i < i3) {
            short sB = this.b.b(bArr[i]);
            if (sB < 250) {
                this.g++;
            }
            if (sB < 64) {
                this.h++;
                short s = this.d;
                if (s < 64) {
                    this.e++;
                    if (this.c) {
                        int[] iArr = this.f;
                        byte bC = this.b.c((sB * 64) + s);
                        iArr[bC] = iArr[bC] + 1;
                    } else {
                        int[] iArr2 = this.f;
                        byte bC2 = this.b.c((s * 64) + sB);
                        iArr2[bC2] = iArr2[bC2] + 1;
                    }
                }
            }
            this.d = sB;
            i++;
        }
        if (this.a == b.a.DETECTING && this.e > 1024) {
            float fD = d();
            if (fD > 0.95f) {
                aVar = b.a.FOUND_IT;
            } else if (fD < 0.05f) {
                aVar = b.a.NOT_ME;
            }
            this.a = aVar;
        }
        return this.a;
    }

    @Override // xe.b
    public void i() {
        this.a = b.a.DETECTING;
        this.d = (short) 255;
        for (int i = 0; i < 4; i++) {
            this.f[i] = 0;
        }
        this.e = 0;
        this.g = 0;
        this.h = 0;
    }

    public m(af.l lVar, boolean z, b bVar) {
        this.b = lVar;
        this.c = z;
        this.i = bVar;
        this.f = new int[4];
        i();
    }
}
