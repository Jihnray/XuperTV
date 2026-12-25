package y9;

import android.graphics.BitmapRegionDecoder;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.widget.ImageView;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final a a;
    private static final String b;
    private static ImageView c;
    private static AnimationDrawable d;
    private static BitmapRegionDecoder e;
    private static String f;
    private static InputStream g;
    private static Handler h;
    private static Handler i;
    private static HandlerThread j;

    private a() {
    }

    public final void b(ImageView imageView, long j2) {
        k.f(imageView, "imageView");
    }

    static {
        a aVar = new a();
        a = aVar;
        b = aVar.getClass().getSimpleName();
        f = "";
        h = new Handler(Looper.getMainLooper());
    }

    public final void c() throws IOException {
        f = "";
        InputStream inputStream = g;
        if (inputStream != null) {
            inputStream.close();
        }
        BitmapRegionDecoder bitmapRegionDecoder = e;
        if (bitmapRegionDecoder != null) {
            bitmapRegionDecoder.recycle();
        }
        Handler handler = i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = j;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        c = null;
        AnimationDrawable animationDrawable = d;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        d = null;
        i = null;
        j = null;
    }

    public final String a(long j2) {
        long j3 = j2 / ((long) 60000);
        long j4 = 60;
        long j5 = j3 / j4;
        long j6 = (j2 / ((long) 1000)) % j4;
        long j7 = j3 % j4;
        if (j5 > 0) {
            z zVar = z.a;
            String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5), Long.valueOf(j7), Long.valueOf(j6)}, 3));
            k.e(str, "format(locale, format, *args)");
            return str;
        }
        z zVar2 = z.a;
        String str2 = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(j6)}, 2));
        k.e(str2, "format(locale, format, *args)");
        return str2;
    }
}
