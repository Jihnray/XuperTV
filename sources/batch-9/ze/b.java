package ze;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b {
    private int a;
    private int b;
    protected int[] c;
    protected float d;
    protected boolean e;

    public b() {
        e();
    }

    public float a() {
        int i;
        int i2 = this.b;
        if (i2 <= 0 || (i = this.a) <= 4) {
            return 0.01f;
        }
        if (i2 != i) {
            float f = (i / (i2 - i)) * this.d;
            if (f < 0.99f) {
                return f;
            }
        }
        return 0.99f;
    }

    protected abstract int b(byte[] bArr, int i);

    public boolean c() {
        return this.b > 1024;
    }

    public void d(byte[] bArr, int i, int i2) {
        int iB = i2 == 2 ? b(bArr, i) : -1;
        if (iB >= 0) {
            this.b++;
            int[] iArr = this.c;
            if (iB >= iArr.length || 512 <= iArr[iB]) {
                return;
            }
            this.a++;
        }
    }

    public void e() {
        this.e = false;
        this.b = 0;
        this.a = 0;
    }
}
