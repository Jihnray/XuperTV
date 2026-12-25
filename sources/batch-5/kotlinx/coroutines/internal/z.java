package kotlinx.coroutines.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class z {
    public static final int a(String str, int i8, int i9, int i10) {
        return (int) x.c(str, i8, i9, i10);
    }

    public static /* synthetic */ int d(String str, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i9 = 1;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return x.b(str, i8, i9, i10);
    }

    public static /* synthetic */ long e(String str, long j2, long j8, long j9, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            j8 = 1;
        }
        long j10 = j8;
        if ((i8 & 8) != 0) {
            j9 = Long.MAX_VALUE;
        }
        return x.c(str, j2, j10, j9);
    }

    public static final long b(String str, long j2, long j8, long j9) {
        String strD = x.d(str);
        if (strD == null) {
            return j2;
        }
        Long lC = me.l.c(strD);
        if (lC != null) {
            long jLongValue = lC.longValue();
            boolean z = false;
            if (j8 <= jLongValue && jLongValue <= j9) {
                z = true;
            }
            if (z) {
                return jLongValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j8 + ".." + j9 + ", but is '" + jLongValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strD + '\'').toString());
    }

    public static final boolean c(String str, boolean z) {
        String strD = x.d(str);
        if (strD != null) {
            return Boolean.parseBoolean(strD);
        }
        return z;
    }
}
