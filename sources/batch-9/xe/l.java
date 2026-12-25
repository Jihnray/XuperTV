package xe;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class l extends b {
    private static final bf.m f = new bf.l();
    private b.a b;
    private bf.b a = new bf.b(f);
    private ye.c c = new ye.c();
    private ze.h d = new ze.h();
    private byte[] e = new byte[2];

    public l() {
        i();
    }

    @Override // xe.b
    public String c() {
        return we.b.l;
    }

    @Override // xe.b
    public float d() {
        return Math.max(this.c.a(), this.d.a());
    }

    @Override // xe.b
    public b.a e() {
        return this.b;
    }

    @Override // xe.b
    public b.a f(byte[] bArr, int i, int i2) {
        b.a aVar;
        int i3 = i2 + i;
        for (int i4 = i; i4 < i3; i4++) {
            int iC = this.a.c(bArr[i4]);
            if (iC == 1) {
                aVar = b.a.NOT_ME;
            } else if (iC == 2) {
                aVar = b.a.FOUND_IT;
            } else {
                if (iC == 0) {
                    int iB = this.a.b();
                    if (i4 == i) {
                        byte[] bArr2 = this.e;
                        bArr2[1] = bArr[i];
                        this.c.d(bArr2, 2 - iB, iB);
                        this.d.d(this.e, 0, iB);
                    } else {
                        this.c.d(bArr, (i4 + 1) - iB, iB);
                        this.d.d(bArr, i4 - 1, iB);
                    }
                }
            }
            this.b = aVar;
        }
        this.e[0] = bArr[i3 - 1];
        if (this.b == b.a.DETECTING && this.c.c() && d() > 0.95f) {
            this.b = b.a.FOUND_IT;
        }
        return this.b;
    }

    @Override // xe.b
    public void i() {
        this.a.d();
        this.b = b.a.DETECTING;
        this.c.e();
        this.d.e();
        Arrays.fill(this.e, (byte) 0);
    }
}
