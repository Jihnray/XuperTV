package fb;

import gb.c;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a extends c {
    private static final byte[] b = new byte[256];
    byte[] a = new byte[4];

    @Override // gb.c
    protected int a() {
        return 4;
    }

    @Override // gb.c
    protected int b() {
        return 72;
    }

    static {
        for (int i = 0; i < 255; i++) {
            b[i] = -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083 */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:57:? */
    @Override // gb.c
    protected void c(PushbackInputStream pushbackInputStream, OutputStream outputStream, int i) throws IOException {
        byte b2;
        byte b3;
        byte b4;
        char[] cArr = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        for (int i2 = 0; i2 < 64; i2++) {
            b[cArr[i2]] = (byte) i2;
        }
        if (i < 2) {
            throw new gb.a("BASE64Decoder: Not enough bytes for an atom.");
        }
        while (true) {
            int i3 = pushbackInputStream.read();
            byte b5 = -1;
            if (i3 == -1) {
                throw new gb.b();
            }
            if (i3 != 10 && i3 != 13) {
                byte[] bArr = this.a;
                bArr[0] = (byte) i3;
                if (j(pushbackInputStream, bArr, 1, i - 1) == -1) {
                    throw new gb.b();
                }
                if (i > 3 && this.a[3] == 61) {
                    i = 3;
                }
                if (i > 2 && this.a[2] == 61) {
                    i = 2;
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            b4 = -1;
                            b2 = -1;
                            b3 = -1;
                        } else {
                            b5 = b[this.a[3] & 255];
                        }
                        if (i != 2) {
                            outputStream.write((byte) (((b3 >>> 4) & 3) | ((b5 << 2) & 252)));
                            return;
                        }
                        if (i != 3) {
                            outputStream.write((byte) (((b5 << 2) & 252) | (3 & (b3 >>> 4))));
                            outputStream.write((byte) (((b3 << 4) & 240) | ((b4 >>> 2) & 15)));
                            return;
                        } else {
                            if (i != 4) {
                                return;
                            }
                            outputStream.write((byte) (((b5 << 2) & 252) | ((b3 >>> 4) & 3)));
                            outputStream.write((byte) (((b3 << 4) & 240) | ((b4 >>> 2) & 15)));
                            outputStream.write((byte) (((b4 << 6) & 192) | (b2 & 63)));
                            return;
                        }
                    }
                    b2 = b5;
                    b5 = b[this.a[2] & 255];
                } else {
                    b2 = -1;
                }
                byte[] bArr2 = b;
                byte[] bArr3 = this.a;
                b3 = bArr2[bArr3[1] & 255];
                byte b6 = b5;
                b5 = bArr2[bArr3[0] & 255];
                b4 = b6;
                if (i != 2) {
                    outputStream.write((byte) (((b3 >>> 4) & 3) | ((b5 << 2) & 252)));
                    return;
                }
                if (i != 3) {
                    outputStream.write((byte) (((b5 << 2) & 252) | (3 & (b3 >>> 4))));
                    outputStream.write((byte) (((b3 << 4) & 240) | ((b4 >>> 2) & 15)));
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    outputStream.write((byte) (((b5 << 2) & 252) | ((b3 >>> 4) & 3)));
                    outputStream.write((byte) (((b3 << 4) & 240) | ((b4 >>> 2) & 15)));
                    outputStream.write((byte) (((b4 << 6) & 192) | (b2 & 63)));
                    return;
                }
            }
        }
    }
}
