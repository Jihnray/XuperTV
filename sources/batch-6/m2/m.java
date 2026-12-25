package m2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m {
    public static Bitmap c(String str, int i, int i2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Hashtable hashtable = new Hashtable();
            hashtable.put(i6.b.b, "utf-8");
            hashtable.put(i6.b.f, 0);
            j6.b bVarA = new l6.a().a(str, i6.a.l, i, i2, hashtable);
            int[] iArr = new int[i * i2];
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i; i4++) {
                    if (bVarA.c(i4, i3)) {
                        iArr[(i3 * i) + i4] = -16777216;
                    } else {
                        iArr[(i3 * i) + i4] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
            bitmapCreateBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Bitmap a(String str, int i) {
        try {
            Hashtable hashtable = new Hashtable();
            hashtable.put(i6.b.b, "utf-8");
            hashtable.put(i6.b.a, m6.a.M);
            hashtable.put(i6.b.f, 0);
            j6.b bVarA = new l6.a().a(str, i6.a.l, i, i, hashtable);
            int[] iArr = new int[i * i];
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (bVarA.c(i3, i2)) {
                        iArr[(i2 * i) + i3] = -16777216;
                    } else {
                        iArr[(i2 * i) + i3] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i, 0, 0, i, i);
            return bitmapCreateBitmap;
        } catch (i6.c e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Bitmap b(String str, int i, Bitmap bitmap) {
        try {
            int i2 = i / 8;
            Hashtable hashtable = new Hashtable();
            hashtable.put(i6.b.b, "utf-8");
            hashtable.put(i6.b.a, m6.a.M);
            hashtable.put(i6.b.f, 0);
            j6.b bVarA = new l6.a().a(str, i6.a.l, i, i, hashtable);
            int iE = bVarA.e();
            int iD = bVarA.d();
            Math.min(iE / i, iD / i);
            int i3 = iE / 2;
            int i4 = iD / 2;
            Matrix matrix = new Matrix();
            float f = i2 * 2.0f;
            matrix.setScale(f / bitmap.getWidth(), f / bitmap.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            int[] iArr = new int[i * i];
            for (int i5 = 0; i5 < i; i5++) {
                for (int i6 = 0; i6 < i; i6++) {
                    if (i6 > i3 - i2 && i6 < i3 + i2 && i5 > i4 - i2 && i5 < i4 + i2) {
                        iArr[(i5 * iE) + i6] = bitmapCreateBitmap.getPixel((i6 - i3) + i2, (i5 - i4) + i2);
                    } else if (bVarA.c(i6, i5)) {
                        iArr[(i5 * i) + i6] = -16777216;
                    } else {
                        iArr[(i5 * i) + i6] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap2.setPixels(iArr, 0, i, 0, 0, i, i);
            return bitmapCreateBitmap2;
        } catch (i6.c e) {
            e.printStackTrace();
            return null;
        }
    }
}
