package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zb {
    static /* bridge */ /* synthetic */ boolean d(byte b) {
        return b >= 0;
    }

    private static boolean e(byte b) {
        return b > -65;
    }

    static /* bridge */ /* synthetic */ void c(byte b, byte b2, char[] cArr, int i) throws o9 {
        if (b < -62 || e(b2)) {
            throw o9.c();
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    static /* bridge */ /* synthetic */ void a(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws o9 {
        if (!e(b2) && (((b << 28) + (b2 + 112)) >> 30) == 0 && !e(b3) && !e(b4)) {
            int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
            cArr[i] = (char) ((i2 >>> 10) + 55232);
            cArr[i + 1] = (char) ((i2 & 1023) + 56320);
            return;
        }
        throw o9.c();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014 */
    /* JADX WARN: Code duplicated, block: B:11:0x0016 */
    /* JADX WARN: Code duplicated, block: B:12:0x0018 */
    /* JADX WARN: Code duplicated, block: B:14:0x001e */
    static /* bridge */ /* synthetic */ void b(byte b, byte b2, byte b3, char[] cArr, int i) throws o9 {
        if (!e(b2)) {
            if (b == -32) {
                if (b2 >= -96) {
                    b = -32;
                    if (b != -19) {
                        if (b2 < -96) {
                            b = -19;
                            if (!e(b3)) {
                                cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                                return;
                            }
                        }
                    } else if (!e(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                }
            } else if (b != -19) {
                if (b2 < -96) {
                    b = -19;
                    if (!e(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                }
            } else if (!e(b3)) {
                cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                return;
            }
        }
        throw o9.c();
    }
}
