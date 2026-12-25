package p;

import android.graphics.Color;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static final ThreadLocal<double[]> a = new ThreadLocal<>();

    private static int e(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        return i > i3 ? i3 : i;
    }

    private static int b(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / 255);
    }

    private static int d(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * 255) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * 255);
    }

    public static int f(int i, int i2) {
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i & 16777215) | (i2 << 24);
    }

    public static int c(int i, int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int iB = b(iAlpha2, iAlpha);
        return Color.argb(iB, d(Color.red(i), iAlpha2, Color.red(i2), iAlpha, iB), d(Color.green(i), iAlpha2, Color.green(i2), iAlpha, iB), d(Color.blue(i), iAlpha2, Color.blue(i2), iAlpha, iB));
    }

    public static int a(double d, double d2, double d3) {
        double dPow;
        double dPow2;
        double dPow3;
        double d4 = (((3.2406d * d) + ((-1.5372d) * d2)) + ((-0.4986d) * d3)) / 100.0d;
        double d5 = ((((-0.9689d) * d) + (1.8758d * d2)) + (0.0415d * d3)) / 100.0d;
        double d6 = (((0.0557d * d) + ((-0.204d) * d2)) + (1.057d * d3)) / 100.0d;
        if (d4 > 0.0031308d) {
            dPow = (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            dPow = d4 * 12.92d;
        }
        if (d5 > 0.0031308d) {
            dPow2 = (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            dPow2 = d5 * 12.92d;
        }
        if (d6 > 0.0031308d) {
            dPow3 = (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            dPow3 = d6 * 12.92d;
        }
        return Color.rgb(e((int) Math.round(dPow * 255.0d), 0, 255), e((int) Math.round(dPow2 * 255.0d), 0, 255), e((int) Math.round(dPow3 * 255.0d), 0, 255));
    }
}
