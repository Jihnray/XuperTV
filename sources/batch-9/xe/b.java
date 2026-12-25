package xe;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b {

    public enum a {
        DETECTING,
        FOUND_IT,
        NOT_ME
    }

    private boolean g(byte b) {
        return (b & 128) == 0;
    }

    private boolean h(byte b) {
        int i = b & 255;
        return i < 65 || (i > 90 && i < 97) || i > 122;
    }

    public ByteBuffer a(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
        int i3 = i2 + i;
        int i4 = i;
        boolean z = false;
        while (i < i3) {
            byte b = bArr[i];
            if (b == 62) {
                z = false;
            } else if (b == 60) {
                z = true;
            }
            if (g(b) && h(b)) {
                if (i > i4 && !z) {
                    byteBufferAllocate.put(bArr, i4, i - i4);
                    byteBufferAllocate.put((byte) 32);
                }
                i4 = i + 1;
            }
            i++;
        }
        if (!z && i > i4) {
            byteBufferAllocate.put(bArr, i4, i - i4);
        }
        return byteBufferAllocate;
    }

    public ByteBuffer b(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
        int i3 = i2 + i;
        int i4 = i;
        boolean z = false;
        while (i < i3) {
            byte b = bArr[i];
            if (!g(b)) {
                z = true;
            } else if (h(b)) {
                if (!z || i <= i4) {
                    i4 = i + 1;
                } else {
                    byteBufferAllocate.put(bArr, i4, i - i4);
                    byteBufferAllocate.put((byte) 32);
                    i4 = i + 1;
                    z = false;
                }
            }
            i++;
        }
        if (z && i > i4) {
            byteBufferAllocate.put(bArr, i4, i - i4);
        }
        return byteBufferAllocate;
    }

    public abstract String c();

    public abstract float d();

    public abstract a e();

    public abstract a f(byte[] bArr, int i, int i2);

    public abstract void i();
}
