package xe;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends b {
    private static final byte[] d = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1, 0, 1, 7, 1, 1, 1, 1, 1, 1, 5, 1, 5, 0, 5, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 7, 1, 7, 0, 7, 5, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 4, 4, 4, 4, 4, 4, 5, 5, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 4, 4, 4, 4, 4, 1, 4, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 6, 6, 6, 6, 6, 1, 6, 6, 6, 6, 6, 7, 7, 7};
    private static final byte[] e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 1, 1, 3, 3, 0, 3, 3, 3, 1, 2, 1, 2, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 1, 3, 1, 1, 1, 3, 0, 3, 1, 3, 1, 1, 3, 3};
    private b.a a;
    private byte b;
    private int[] c = new int[4];

    public i() {
        i();
    }

    @Override // xe.b
    public String c() {
        return we.b.r;
    }

    @Override // xe.b
    public float d() {
        int[] iArr;
        float f;
        if (this.a == b.a.NOT_ME) {
            return 0.01f;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            iArr = this.c;
            if (i >= iArr.length) {
                break;
            }
            i2 += iArr[i];
            i++;
        }
        if (i2 <= 0) {
            f = 0.0f;
        } else {
            float f2 = i2;
            f = ((iArr[3] * 1.0f) / f2) - ((iArr[1] * 20.0f) / f2);
        }
        return (f >= 0.0f ? f : 0.0f) * 0.5f;
    }

    @Override // xe.b
    public b.a e() {
        return this.a;
    }

    @Override // xe.b
    public b.a f(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferA = a(bArr, i, i2);
        byte[] bArrArray = byteBufferA.array();
        int iPosition = byteBufferA.position();
        for (int i3 = 0; i3 < iPosition; i3++) {
            byte b = d[bArrArray[i3] & 255];
            byte b2 = e[(this.b * 8) + b];
            if (b2 == 0) {
                this.a = b.a.NOT_ME;
                break;
            }
            int[] iArr = this.c;
            iArr[b2] = iArr[b2] + 1;
            this.b = b;
        }
        return this.a;
    }

    @Override // xe.b
    public void i() {
        this.a = b.a.DETECTING;
        this.b = (byte) 1;
        int i = 0;
        while (true) {
            int[] iArr = this.c;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }
}
