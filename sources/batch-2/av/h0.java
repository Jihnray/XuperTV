package av;

import android.graphics.Bitmap;
import antlr.GrammarAnalyzer;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h0 {
    public static final int[][] a = {new int[]{1, 26, 16, 1, 10, 0, 0}, new int[]{2, 44, 28, 1, 16, 0, 18}, new int[]{3, 70, 44, 1, 26, 0, 22}, new int[]{4, 100, 64, 2, 18, 0, 26}, new int[]{5, 134, 86, 2, 24, 0, 30}, new int[]{6, 172, 108, 4, 16, 0, 34}, new int[]{6, 172, 136, 2, 18, 1, 34}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f232b = new int[512];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f233c = new int[256];

    static {
        int i;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            if (i2 >= 255) {
                break;
            }
            f232b[i2] = i3;
            f233c[i3] = i2;
            i3 <<= 1;
            if ((i3 & 256) != 0) {
                i3 ^= 285;
            }
            i2++;
        }
        for (i = 255; i < 512; i++) {
            int[] iArr = f232b;
            iArr[i] = iArr[i - 255];
        }
    }

    public static void a(boolean[][] zArr, boolean[][] zArr2, int i, int i2) {
        int length = zArr.length;
        int i3 = -1;
        while (i3 <= 7) {
            int i4 = -1;
            while (i4 <= 7) {
                int i5 = i + i3;
                int i6 = i2 + i4;
                if (i5 >= 0 && i5 < length && i6 >= 0 && i6 < length) {
                    zArr[i5][i6] = i3 >= 0 && i3 <= 6 && i4 >= 0 && i4 <= 6 && (i3 == 0 || i3 == 6 || i4 == 0 || i4 == 6 || (i3 >= 2 && i3 <= 4 && i4 >= 2 && i4 <= 4));
                    zArr2[i5][i6] = true;
                }
                i4++;
            }
            i3++;
        }
    }

    public static int b(byte[] bArr, int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= 0; i4--) {
            if (((i2 >> i4) & 1) != 0) {
                int i5 = i >> 3;
                bArr[i5] = (byte) (bArr[i5] | ((byte) (1 << (7 - (i & 7)))));
            }
            i++;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0300 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Bitmap c(String str) {
        byte[] bytes;
        int i;
        int[] iArr;
        Bitmap bitmap;
        int[] iArr2;
        int[] iArr3;
        int i2;
        boolean[][] zArr;
        boolean z;
        try {
            bytes = str.getBytes("UTF-8");
            while (true) {
                if (i >= 7) {
                    iArr = null;
                    break;
                }
                int length = bytes.length + 2;
                iArr = a[i];
                if (length <= iArr[2]) {
                    break;
                }
                i++;
            }
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        i = 0;
        if (iArr == null) {
            bitmap = null;
            zArr = null;
        } else {
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            int i6 = iArr[3];
            int i7 = iArr[4];
            int i8 = iArr[5];
            bitmap = null;
            int i9 = iArr[6];
            int i10 = i3 * 4;
            int i11 = i10 + 17;
            char c9 = 7;
            byte[] bArr = new byte[i5];
            int iB = b(bArr, b(bArr, 0, 4, 4), bytes.length, 8);
            for (byte b8 : bytes) {
                iB = b(bArr, iB, b8 & 255, 8);
            }
            int iB2 = b(bArr, iB, 0, Math.min(4, (i5 * 8) - iB));
            while ((iB2 & 7) != 0) {
                iB2++;
            }
            int i12 = iB2 / 8;
            int i13 = 0;
            while (i12 < i5) {
                int i14 = i12 + 1;
                int i15 = i13 + 1;
                bArr[i12] = (byte) ((i13 & 1) == 0 ? 236 : 17);
                i12 = i14;
                i13 = i15;
            }
            int i16 = i5 / i6;
            Class cls = Byte.TYPE;
            byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) cls, i6, i16);
            byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, i6, i7);
            int[] iArr4 = new int[i7 + 1];
            iArr4[0] = 1;
            int i17 = 0;
            int i18 = 1;
            while (true) {
                iArr2 = f233c;
                iArr3 = f232b;
                if (i17 >= i7) {
                    break;
                }
                int i19 = iArr3[i17];
                for (int i20 = i18; i20 >= 1; i20--) {
                    int i21 = iArr4[i20];
                    int i22 = iArr4[i20 - 1];
                    iArr4[i20] = i21 ^ ((i22 == 0 || i19 == 0) ? 0 : iArr3[iArr2[i22] + iArr2[i19]]);
                }
                i18++;
                i17++;
            }
            int i23 = 0;
            while (i23 < i6) {
                int i24 = 0;
                System.arraycopy(bArr, i23 * i16, bArr2[i23], 0, i16);
                byte[] bArr4 = bArr2[i23];
                int[] iArr5 = new int[i7];
                byte[][] bArr5 = bArr3;
                while (i24 < bArr4.length) {
                    int i25 = (bArr4[i24] & 255) ^ iArr5[0];
                    int i26 = i7 - 1;
                    int i27 = i23;
                    byte[] bArr6 = bArr4;
                    System.arraycopy(iArr5, 1, iArr5, 0, i26);
                    iArr5[i26] = 0;
                    if (i25 != 0) {
                        int i28 = 0;
                        while (i28 < i7) {
                            int i29 = iArr5[i28];
                            int i30 = i28 + 1;
                            int i31 = iArr4[i30];
                            iArr5[i28] = i29 ^ ((i31 == 0 || i25 == 0) ? 0 : iArr3[iArr2[i31] + iArr2[i25]]);
                            i28 = i30;
                        }
                    }
                    i24++;
                    i23 = i27;
                    bArr4 = bArr6;
                }
                int i32 = i23;
                byte[] bArr7 = new byte[i7];
                for (int i33 = 0; i33 < i7; i33++) {
                    bArr7[i33] = (byte) iArr5[i33];
                }
                bArr5[i32] = bArr7;
                i23 = i32 + 1;
                bArr3 = bArr5;
            }
            byte[][] bArr8 = bArr3;
            byte[] bArr9 = new byte[i4];
            int i34 = 0;
            for (int i35 = 0; i35 < i16; i35++) {
                int i36 = 0;
                while (i36 < i6) {
                    bArr9[i34] = bArr2[i36][i35];
                    i36++;
                    i34++;
                }
            }
            for (int i37 = 0; i37 < i7; i37++) {
                int i38 = 0;
                while (i38 < i6) {
                    bArr9[i34] = bArr8[i38][i37];
                    i38++;
                    i34++;
                }
            }
            Class cls2 = Boolean.TYPE;
            boolean[][] zArr2 = (boolean[][]) Array.newInstance((Class<?>) cls2, i11, i11);
            boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) cls2, i11, i11);
            a(zArr2, zArr3, 0, 0);
            int i39 = i10 + 10;
            a(zArr2, zArr3, 0, i39);
            a(zArr2, zArr3, i39, 0);
            if (i9 > 0) {
                int i40 = -2;
                while (true) {
                    if (i40 > 2) {
                        break;
                    }
                    int i41 = -2;
                    for (int i42 = 2; i41 <= i42; i42 = 2) {
                        int i43 = i9 + i40;
                        int i44 = i9 + i41;
                        zArr2[i43][i44] = Math.max(Math.abs(i40), Math.abs(i41)) != 1;
                        zArr3[i43][i44] = true;
                        i41++;
                    }
                    i40++;
                }
            }
            int i45 = 8;
            while (true) {
                i2 = i10 + 9;
                if (i45 >= i2) {
                    break;
                }
                boolean z2 = (i45 & 1) == 0;
                zArr2[6][i45] = z2;
                zArr3[6][i45] = true;
                zArr2[i45][6] = z2;
                zArr3[i45][6] = true;
                i45++;
            }
            for (int i46 = 0; i46 < 9; i46++) {
                zArr3[8][i46] = true;
                zArr3[i46][8] = true;
            }
            for (int i47 = 0; i47 < 8; i47++) {
                int i48 = (i10 + 16) - i47;
                zArr3[8][i48] = true;
                zArr3[i48][8] = true;
            }
            zArr2[i2][8] = true;
            zArr3[i2][8] = true;
            int i49 = i4 * 8;
            int i50 = i10 + 16;
            int i51 = i50;
            boolean z4 = true;
            int i52 = 0;
            for (int i53 = 1; i51 >= i53; i53 = 1) {
                if (i51 == 6) {
                    i51 = 5;
                }
                int i54 = i52;
                for (int i55 = 0; i55 < i11; i55++) {
                    int i56 = z4 ? i50 - i55 : i55;
                    for (int i57 = 0; i57 < 2; i57++) {
                        int i58 = i51 - i57;
                        if (!zArr3[i56][i58]) {
                            if (i54 < i49) {
                                z = ((bArr9[i54 >> 3] >> (7 - (i54 & 7))) & 1) != 0;
                                i54++;
                            } else {
                                z = false;
                            }
                            zArr2[i56][i58] = z;
                        }
                    }
                }
                z4 = !z4;
                i51 -= 2;
                i52 = i54;
            }
            int i59 = GrammarAnalyzer.NONDETERMINISTIC;
            zArr = null;
            int i60 = 0;
            while (i60 < 8) {
                boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i11, i11);
                for (int i61 = 0; i61 < i11; i61++) {
                    for (int i62 = 0; i62 < i11; i62++) {
                        boolean z5 = zArr2[i61][i62];
                        if (!zArr3[i61][i62]) {
                            switch (i60) {
                                case 0:
                                    if (((i61 + i62) & 1) == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                                case 1:
                                    if ((i61 & 1) == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                                case 2:
                                    if (i62 % 3 == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                                case 3:
                                    if ((i61 + i62) % 3 == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                                case 4:
                                    if ((((i62 / 3) + (i61 / 2)) & 1) == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                                case 5:
                                    int i63 = i61 * i62;
                                    if ((i63 % 3) + (i63 & 1) == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                                case 6:
                                    int i64 = i61 * i62;
                                    if ((((i64 % 3) + (i64 & 1)) & 1) == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                                default:
                                    if (((((i61 * i62) % 3) + ((i61 + i62) & 1)) & 1) == 0) {
                                        z5 = !z5;
                                    }
                                    break;
                            }
                        }
                        zArr4[i61][i62] = z5;
                    }
                }
                int i65 = (i8 << 3) | i60;
                int i66 = i65;
                for (int i67 = 0; i67 < 10; i67++) {
                    i66 = (((i66 >> 9) & 1) * 1335) ^ (i66 << 1);
                }
                int i68 = ((i65 << 10) | i66) ^ 21522;
                for (int i69 = 0; i69 <= 5; i69++) {
                    zArr4[8][i69] = ((i68 >> (14 - i69)) & 1) != 0;
                }
                boolean[] zArr5 = zArr4[8];
                zArr5[c9] = ((i68 >> 8) & 1) != 0;
                char c10 = '\b';
                zArr5[8] = ((i68 >> 7) & 1) != 0;
                zArr4[c9][8] = ((i68 >> 6) & 1) != 0;
                int i70 = 0;
                while (i70 <= 5) {
                    int i71 = 5 - i70;
                    zArr4[i71][c10] = ((i68 >> i71) & 1) != 0;
                    i70++;
                    c10 = '\b';
                }
                for (int i72 = 0; i72 < 7; i72++) {
                    zArr4[i50 - i72][8] = ((i68 >> (14 - i72)) & 1) != 0;
                }
                for (int i73 = 0; i73 < 8; i73++) {
                    zArr4[8][i2 + i73] = ((i68 >> (7 - i73)) & 1) != 0;
                }
                zArr4[i2][8] = true;
                int i74 = 0;
                int i75 = 0;
                while (i74 < i11) {
                    int i76 = i75;
                    int i77 = 1;
                    for (int i78 = 1; i78 < i11; i78++) {
                        boolean[] zArr6 = zArr4[i74];
                        if (zArr6[i78] == zArr6[i78 - 1]) {
                            int i79 = i77 + 1;
                            if (i79 == 5) {
                                i76 += 3;
                            } else if (i79 > 5) {
                                i76++;
                            }
                            i77 = i79;
                        } else {
                            i77 = 1;
                        }
                    }
                    i74++;
                    i75 = i76;
                }
                int i80 = 0;
                while (i80 < i11) {
                    int i81 = i75;
                    int i82 = 1;
                    int i83 = 1;
                    while (i82 < i11) {
                        boolean[][] zArr7 = zArr3;
                        if (zArr4[i82][i80] == zArr4[i82 - 1][i80]) {
                            i83++;
                            if (i83 == 5) {
                                i81 += 3;
                            } else if (i83 > 5) {
                                i81++;
                            }
                        } else {
                            i83 = 1;
                        }
                        i82++;
                        zArr3 = zArr7;
                    }
                    i80++;
                    i75 = i81;
                }
                boolean[][] zArr8 = zArr3;
                for (int i84 = 0; i84 < i50; i84++) {
                    int i85 = 0;
                    while (i85 < i50) {
                        boolean[] zArr9 = zArr4[i84];
                        boolean z6 = zArr9[i85];
                        int i86 = i85 + 1;
                        if (z6 == zArr9[i86]) {
                            boolean[] zArr10 = zArr4[i84 + 1];
                            if (z6 == zArr10[i85] && z6 == zArr10[i86]) {
                                i75 += 3;
                            }
                        }
                        i85 = i86;
                    }
                }
                int i87 = 0;
                for (int i88 = 0; i88 < i11; i88++) {
                    for (int i89 = 0; i89 < i11; i89++) {
                        if (zArr4[i88][i89]) {
                            i87++;
                        }
                    }
                }
                int i90 = i11 * i11;
                int iAbs = ((Math.abs((i87 * 20) - (i90 * 10)) / i90) * 10) + i75;
                if (iAbs < i59) {
                    zArr = zArr4;
                    i59 = iAbs;
                }
                i60++;
                zArr3 = zArr8;
                c9 = 7;
            }
        }
        if (zArr == null) {
            return bitmap;
        }
        int length2 = zArr.length;
        int i91 = length2 + 4;
        int iMax = Math.max(4, 320 / i91);
        int i92 = i91 * iMax;
        int i93 = i92 * i92;
        int[] iArr6 = new int[i93];
        for (int i94 = 0; i94 < i93; i94++) {
            iArr6[i94] = -1;
        }
        for (int i95 = 0; i95 < length2; i95++) {
            for (int i96 = 0; i96 < length2; i96++) {
                if (zArr[i95][i96]) {
                    int i97 = (i95 + 2) * iMax;
                    int i98 = (i96 + 2) * iMax;
                    for (int i99 = 0; i99 < iMax; i99++) {
                        int i100 = ((i97 + i99) * i92) + i98;
                        for (int i101 = 0; i101 < iMax; i101++) {
                            iArr6[i100 + i101] = -15789803;
                        }
                    }
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i92, i92, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr6, 0, i92, 0, 0, i92, i92);
        return bitmapCreateBitmap;
    }
}
