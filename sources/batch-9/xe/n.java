package xe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class n extends b {
    private static final bf.m d = new bf.n();
    private b.a b;
    private int c = 0;
    private bf.b a = new bf.b(d);

    public n() {
        i();
    }

    @Override // xe.b
    public String c() {
        return we.b.f19u;
    }

    @Override // xe.b
    public float d() {
        float f = 0.99f;
        if (this.c >= 6) {
            return 0.99f;
        }
        for (int i = 0; i < this.c; i++) {
            f *= 0.5f;
        }
        return 1.0f - f;
    }

    @Override // xe.b
    public b.a e() {
        return this.b;
    }

    @Override // xe.b
    public b.a f(byte[] bArr, int i, int i2) {
        b.a aVar;
        int i3 = i2 + i;
        while (i < i3) {
            int iC = this.a.c(bArr[i]);
            if (iC == 1) {
                aVar = b.a.NOT_ME;
            } else if (iC == 2) {
                aVar = b.a.FOUND_IT;
            } else {
                if (iC == 0 && this.a.b() >= 2) {
                    this.c++;
                }
                i++;
            }
            this.b = aVar;
            break;
        }
        if (this.b == b.a.DETECTING && d() > 0.95f) {
            this.b = b.a.FOUND_IT;
        }
        return this.b;
    }

    @Override // xe.b
    public void i() {
        this.a.d();
        this.c = 0;
        this.b = b.a.DETECTING;
    }
}
