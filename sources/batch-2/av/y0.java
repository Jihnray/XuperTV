package av;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y0 {
    public static final WeakHashMap a = new WeakHashMap();

    public static void a(ImageView imageView, Drawable drawable) {
        boolean zBooleanValue;
        Bitmap bitmap;
        if (imageView == null) {
            return;
        }
        if (drawable == null) {
            imageView.clearColorFilter();
            return;
        }
        WeakHashMap weakHashMap = a;
        synchronized (weakHashMap) {
            try {
                Boolean bool = (Boolean) weakHashMap.get(drawable);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    boolean zB = false;
                    try {
                        if (!(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled()) {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(24, 24, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            Rect rect = new Rect(drawable.getBounds());
                            drawable.setBounds(0, 0, 24, 24);
                            drawable.draw(canvas);
                            drawable.setBounds(rect);
                            boolean zB2 = b(bitmapCreateBitmap);
                            bitmapCreateBitmap.recycle();
                            zB = zB2;
                        } else {
                            zB = b(bitmap);
                        }
                    } catch (Throwable unused) {
                    }
                    WeakHashMap weakHashMap2 = a;
                    synchronized (weakHashMap2) {
                        weakHashMap2.put(drawable, Boolean.valueOf(zB));
                    }
                    zBooleanValue = zB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zBooleanValue) {
            imageView.setColorFilter(-2861786, PorterDuff.Mode.SRC_IN);
        } else {
            imageView.clearColorFilter();
        }
    }

    public static boolean b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            int iMax = Math.max(1, width / 16);
            int iMax2 = Math.max(1, height / 16);
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < height; i3 += iMax2) {
                for (int i4 = 0; i4 < width; i4 += iMax) {
                    int pixel = bitmap.getPixel(i4, i3);
                    if (Color.alpha(pixel) >= 40) {
                        int iRed = Color.red(pixel);
                        int iGreen = Color.green(pixel);
                        int iBlue = Color.blue(pixel);
                        if (iBlue > iRed + 25 && iBlue > iGreen + 10) {
                            i++;
                        } else if (iRed > iBlue + 25 && iRed > iGreen + 10) {
                            i2++;
                        }
                    }
                }
            }
            if (i >= 2 && i2 == 0) {
                return true;
            }
        }
        return false;
    }
}
