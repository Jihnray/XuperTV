package je;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f extends e {
    public static int a(int i8, int i9) {
        return i8 < i9 ? i9 : i8;
    }

    public static long b(long j2, long j8) {
        return j2 < j8 ? j8 : j2;
    }

    public static float c(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static int d(int i8, int i9) {
        return i8 > i9 ? i9 : i8;
    }

    public static long e(long j2, long j8) {
        return j2 > j8 ? j8 : j2;
    }

    public static int f(int i8, int i9, int i10) {
        if (i9 <= i10) {
            if (i8 < i9) {
                return i9;
            }
            return i8 > i10 ? i10 : i8;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i10 + " is less than minimum " + i9 + '.');
    }

    public static a g(int i8, int i9) {
        return a.d.a(i8, i9, -1);
    }

    public static c h(int i8, int i9) {
        return i9 <= Integer.MIN_VALUE ? c.e.a() : new c(i8, i9 - 1);
    }
}
