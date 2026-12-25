package xe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j extends b {
    private b.a a;
    private b[] b;
    private boolean[] c = new boolean[7];
    private int d;
    private int e;

    public j() {
        b[] bVarArr = new b[7];
        this.b = bVarArr;
        bVarArr[0] = new n();
        this.b[1] = new l();
        this.b[2] = new c();
        this.b[3] = new g();
        this.b[4] = new d();
        this.b[5] = new a();
        this.b[6] = new e();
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
        float f = 0.0f;
        int i = 0;
        while (true) {
            b[] bVarArr = this.b;
            if (i >= bVarArr.length) {
                return f;
            }
            if (this.c[i]) {
                float fD = bVarArr[i].d();
                if (f < fD) {
                    this.d = i;
                    f = fD;
                }
            }
            i++;
        }
    }

    @Override // xe.b
    public b.a e() {
        return this.a;
    }

    @Override // xe.b
    public b.a f(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        int i3 = i2 + i;
        boolean z = true;
        int i4 = 0;
        while (i < i3) {
            byte b = bArr[i];
            if ((b & 128) != 0) {
                bArr2[i4] = b;
                i4++;
                z = true;
            } else if (z) {
                bArr2[i4] = b;
                i4++;
                z = false;
            }
            i++;
        }
        int i5 = 0;
        while (true) {
            b[] bVarArr = this.b;
            if (i5 >= bVarArr.length) {
                break;
            }
            if (this.c[i5]) {
                b.a aVarF = bVarArr[i5].f(bArr2, 0, i4);
                b.a aVar = b.a.FOUND_IT;
                if (aVarF == aVar) {
                    this.d = i5;
                } else {
                    aVar = b.a.NOT_ME;
                    if (aVarF == aVar) {
                        this.c[i5] = false;
                        int i6 = this.e - 1;
                        this.e = i6;
                        if (i6 <= 0) {
                        }
                    } else {
                        continue;
                    }
                }
                this.a = aVar;
                break;
            }
            i5++;
        }
        return this.a;
    }

    @Override // xe.b
    public void i() {
        int i = 0;
        this.e = 0;
        while (true) {
            b[] bVarArr = this.b;
            if (i >= bVarArr.length) {
                this.d = -1;
                this.a = b.a.DETECTING;
                return;
            } else {
                bVarArr[i].i();
                this.c[i] = true;
                this.e++;
                i++;
            }
        }
    }
}
