package xe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f extends b {
    private static final bf.g e = new bf.g();
    private static final bf.h f = new bf.h();
    private static final bf.i g = new bf.i();
    private static final bf.j h = new bf.j();
    private bf.b[] a;
    private int b;
    private b.a c;
    private String d;

    public f() {
        bf.b[] bVarArr = new bf.b[4];
        this.a = bVarArr;
        bVarArr[0] = new bf.b(e);
        this.a[1] = new bf.b(f);
        this.a[2] = new bf.b(g);
        this.a[3] = new bf.b(h);
        i();
    }

    @Override // xe.b
    public String c() {
        return this.d;
    }

    @Override // xe.b
    public float d() {
        return 0.99f;
    }

    @Override // xe.b
    public b.a e() {
        return this.c;
    }

    @Override // xe.b
    public b.a f(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3 && this.c == b.a.DETECTING) {
            for (int i4 = this.b - 1; i4 >= 0; i4--) {
                int iC = this.a[i4].c(bArr[i]);
                if (iC == 1) {
                    int i5 = this.b - 1;
                    this.b = i5;
                    if (i5 <= 0) {
                        b.a aVar = b.a.NOT_ME;
                        this.c = aVar;
                        return aVar;
                    }
                    if (i4 != i5) {
                        bf.b[] bVarArr = this.a;
                        bf.b bVar = bVarArr[i5];
                        bVarArr[i5] = bVarArr[i4];
                        bVarArr[i4] = bVar;
                    }
                } else if (iC == 2) {
                    this.c = b.a.FOUND_IT;
                    this.d = this.a[i4].a();
                    return this.c;
                }
            }
            i++;
        }
        return this.c;
    }

    @Override // xe.b
    public void i() {
        this.c = b.a.DETECTING;
        int i = 0;
        while (true) {
            bf.b[] bVarArr = this.a;
            if (i >= bVarArr.length) {
                this.b = bVarArr.length;
                this.d = null;
                return;
            } else {
                bVarArr[i].d();
                i++;
            }
        }
    }
}
