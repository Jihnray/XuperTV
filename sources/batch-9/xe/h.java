package xe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h extends b {
    private int a;
    private int b;
    private byte c;
    private byte d;
    private b e = null;
    private b f = null;

    public h() {
        i();
    }

    protected static boolean j(byte b) {
        int i = b & 255;
        return i == 234 || i == 237 || i == 239 || i == 243 || i == 245;
    }

    protected static boolean k(byte b) {
        int i = b & 255;
        return i == 235 || i == 238 || i == 240 || i == 244;
    }

    @Override // xe.b
    public String c() {
        int i = this.a - this.b;
        if (i >= 5) {
            return we.b.t;
        }
        if (i <= -5) {
            return we.b.f;
        }
        float fD = this.e.d() - this.f.d();
        if (fD > 0.01f) {
            return we.b.t;
        }
        if (fD >= -0.01f && i >= 0) {
            return we.b.t;
        }
        return we.b.f;
    }

    @Override // xe.b
    public float d() {
        return 0.0f;
    }

    @Override // xe.b
    public b.a e() {
        b.a aVarE = this.e.e();
        b.a aVar = b.a.NOT_ME;
        return (aVarE == aVar && this.f.e() == aVar) ? aVar : b.a.DETECTING;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a */
    @Override // xe.b
    public b.a f(byte[] bArr, int i, int i2) {
        b.a aVarE = e();
        b.a aVar = b.a.NOT_ME;
        if (aVarE == aVar) {
            return aVar;
        }
        int i3 = i2 + i;
        while (i < i3) {
            byte b = bArr[i];
            byte b2 = this.d;
            if (b == 32) {
                if (b2 != 32) {
                    if (j(this.c)) {
                        this.a++;
                    } else if (k(this.c)) {
                        this.b++;
                    }
                }
            } else if (b2 == 32 && j(this.c) && b != 32) {
                this.b++;
            }
            this.d = this.c;
            this.c = b;
            i++;
        }
        return b.a.DETECTING;
    }

    @Override // xe.b
    public void i() {
        this.a = 0;
        this.b = 0;
        this.c = (byte) 32;
        this.d = (byte) 32;
    }

    public void l(b bVar, b bVar2) {
        this.e = bVar;
        this.f = bVar2;
    }
}
