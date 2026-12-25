package cc;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b {
    private static final char[] a = "jWB7YtC3n9iXbEkUcJl1VxF4STpQoOIaRmh2M-efAgLwPqGr6uyD5vNsdH_Kz0Z8".toCharArray();
    private static byte[] b = new byte[256];

    public static byte[] a(char[] cArr) {
        int length = ((cArr.length + 3) / 4) * 3;
        if (cArr.length > 0 && cArr[cArr.length - 1] == '=') {
            length--;
        }
        if (cArr.length > 1 && cArr[cArr.length - 2] == '=') {
            length--;
        }
        byte[] bArr = new byte[length];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (char c : cArr) {
            byte b2 = b[c & 255];
            if (b2 >= 0) {
                i3 += 6;
                i2 = (i2 << 6) | b2;
                if (i3 >= 8) {
                    i3 -= 8;
                    bArr[i] = (byte) ((i2 >> i3) & 255);
                    i++;
                }
            }
        }
        return Arrays.copyOf(bArr, i);
    }

    public static String b(byte[] bArr) {
        boolean z;
        char[] cArr = new char[((bArr.length + 2) / 3) * 4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < bArr.length) {
            int i4 = (bArr[i] & 255) << 8;
            int i5 = i + 1;
            boolean z2 = true;
            if (i5 < bArr.length) {
                i4 |= bArr[i5] & 255;
                z = true;
            } else {
                z = false;
            }
            int i6 = i4 << 8;
            int i7 = i + 2;
            if (i7 < bArr.length) {
                i6 |= bArr[i7] & 255;
            } else {
                z2 = false;
            }
            i2 += 2;
            if (z2) {
                cArr[i3 + 3] = a[i6 & 63];
                i2++;
            }
            int i9 = i6 >> 6;
            if (z) {
                cArr[i3 + 2] = a[i9 & 63];
                i2++;
            }
            int i10 = i9 >> 6;
            char[] cArr2 = a;
            cArr[i3 + 1] = cArr2[i10 & 63];
            cArr[i3] = cArr2[(i10 >> 6) & 63];
            i += 3;
            i3 += 4;
        }
        return new String(cArr, 0, i2);
    }

    static {
        for (int i = 0; i < 256; i++) {
            b[i] = -1;
        }
        for (int i2 = 0; i2 < 64; i2++) {
            b[a[i2]] = (byte) i2;
        }
    }
}
