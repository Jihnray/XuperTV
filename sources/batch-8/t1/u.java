package t1;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u {
    public static final k1.g<k1.b> f = k1.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", k1.b.c);
    public static final k1.g<k1.i> g = k1.g.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    @Deprecated
    public static final k1.g<o> h = o.h;
    public static final k1.g<Boolean> i;
    public static final k1.g<Boolean> j;
    private static final Set<String> k;
    private static final b l;
    private static final Set<ImageHeaderParser.ImageType> m;
    private static final Queue<BitmapFactory.Options> n;
    private final n1.d a;
    private final DisplayMetrics b;
    private final n1.b c;
    private final List<ImageHeaderParser> d;
    private final z e = z.b();

    class a implements b {
        a() {
        }

        @Override // t1.u.b
        public void a(n1.d dVar, Bitmap bitmap) {
        }

        @Override // t1.u.b
        public void b() {
        }
    }

    public interface b {
        void a(n1.d dVar, Bitmap bitmap);

        void b();
    }

    private static void c(ImageHeaderParser.ImageType imageType, a0 a0Var, b bVar, n1.d dVar, o oVar, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) {
        int i7;
        int i8;
        int i9;
        int iFloor;
        double dFloor;
        int iRound;
        if (i3 <= 0 || i4 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i5 + "x" + i6 + "]");
                return;
            }
            return;
        }
        if (r(i2)) {
            i8 = i3;
            i7 = i4;
        } else {
            i7 = i3;
            i8 = i4;
        }
        float fB = oVar.b(i7, i8, i5, i6);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + oVar + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        }
        o.g gVarA = oVar.a(i7, i8, i5, i6);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f2 = i7;
        float f3 = i8;
        int iX = i7 / x(fB * f2);
        int iX2 = i8 / x(fB * f3);
        o.g gVar = o.g.MEMORY;
        int iMax = gVarA == gVar ? Math.max(iX, iX2) : Math.min(iX, iX2);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 23 || !k.contains(options.outMimeType)) {
            int iMax2 = Math.max(1, Integer.highestOneBit(iMax));
            if (gVarA == gVar && iMax2 < 1.0f / fB) {
                iMax2 <<= 1;
            }
            i9 = iMax2;
        } else {
            i9 = 1;
        }
        options.inSampleSize = i9;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(i9, 8);
            iFloor = (int) Math.ceil(f2 / fMin);
            iRound = (int) Math.ceil(f3 / fMin);
            int i11 = i9 / 8;
            if (i11 > 0) {
                iFloor /= i11;
                iRound /= i11;
            }
        } else {
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f4 = i9;
                iFloor = (int) Math.floor(f2 / f4);
                dFloor = Math.floor(f3 / f4);
            } else if (imageType.isWebp()) {
                if (i10 >= 24) {
                    float f5 = i9;
                    iFloor = Math.round(f2 / f5);
                    iRound = Math.round(f3 / f5);
                } else {
                    float f6 = i9;
                    iFloor = (int) Math.floor(f2 / f6);
                    dFloor = Math.floor(f3 / f6);
                }
            } else if (i7 % i9 == 0 && i8 % i9 == 0) {
                iFloor = i7 / i9;
                iRound = i8 / i9;
            } else {
                int[] iArrM = m(a0Var, options, bVar, dVar);
                iFloor = iArrM[0];
                iRound = iArrM[1];
            }
            iRound = (int) dFloor;
        }
        double dB = oVar.b(iFloor, iRound, i5, i6);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i3 + "x" + i4 + "], degreesToRotate: " + i2 + ", target: [" + i5 + "x" + i6 + "], power of two scaled: [" + iFloor + "x" + iRound + "], exact scale factor: " + fB + ", power of 2 sample size: " + i9 + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private m1.v<Bitmap> g(a0 a0Var, int i2, int i3, k1.h hVar, b bVar) {
        byte[] bArr = (byte[]) this.c.e(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        k1.b bVar2 = (k1.b) hVar.c(f);
        k1.i iVar = (k1.i) hVar.c(g);
        o oVar = (o) hVar.c(o.h);
        boolean zBooleanValue = ((Boolean) hVar.c(i)).booleanValue();
        k1.g<Boolean> gVar = j;
        try {
            return g.e(h(a0Var, optionsK, oVar, bVar2, iVar, hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue(), i2, i3, zBooleanValue, bVar), this.a);
        } finally {
            v(optionsK);
            this.c.d(bArr);
        }
    }

    private Bitmap h(a0 a0Var, BitmapFactory.Options options, o oVar, k1.b bVar, k1.i iVar, boolean z, int i2, int i3, boolean z2, b bVar2) {
        int i4;
        int i5;
        int i6;
        String str;
        int iRound;
        int iRound2;
        long jB = f2.g.b();
        int[] iArrM = m(a0Var, options, bVar2, this.a);
        boolean z3 = false;
        int i7 = iArrM[0];
        int i8 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z4 = (i7 == -1 || i8 == -1) ? false : z;
        int iA = a0Var.a();
        int i9 = i0.i(iA);
        boolean zL = i0.l(iA);
        if (i2 == Integer.MIN_VALUE) {
            i4 = i3;
            i5 = r(i9) ? i8 : i7;
        } else {
            i4 = i3;
            i5 = i2;
        }
        if (i4 == Integer.MIN_VALUE) {
            i6 = r(i9) ? i7 : i8;
        } else {
            i6 = i4;
        }
        ImageHeaderParser.ImageType imageTypeD = a0Var.d();
        c(imageTypeD, a0Var, bVar2, this.a, oVar, i9, i7, i8, i5, i6, options);
        b(a0Var, bVar, z4, zL, options, i5, i6);
        int i10 = Build.VERSION.SDK_INT;
        int i11 = options.inSampleSize;
        if (z(imageTypeD)) {
            if (i7 < 0 || i8 < 0 || !z2) {
                float f2 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i12 = options.inSampleSize;
                float f3 = i12;
                int iCeil = (int) Math.ceil(i7 / f3);
                int iCeil2 = (int) Math.ceil(i8 / f3);
                iRound = Math.round(iCeil * f2);
                iRound2 = Math.round(iCeil2 * f2);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + iRound + "x" + iRound2 + "] for source [" + i7 + "x" + i8 + "], sampleSize: " + i12 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f2);
                }
            } else {
                str = "Downsampler";
                iRound = i5;
                iRound2 = i6;
            }
            if (iRound > 0 && iRound2 > 0) {
                y(options, this.a, iRound, iRound2);
            }
        } else {
            str = "Downsampler";
        }
        if (iVar != null) {
            if (i10 >= 28) {
                if (iVar == k1.i.b && options.outColorSpace != null && s1.i.a(options.outColorSpace)) {
                    z3 = true;
                }
                options.inPreferredColorSpace = s1.l.a(z3 ? s1.j.a() : s1.k.a());
            } else if (i10 >= 26) {
                options.inPreferredColorSpace = s1.l.a(s1.k.a());
            }
        }
        Bitmap bitmapI = i(a0Var, options, bVar2, this.a);
        bVar2.a(this.a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i7, i8, str2, options, bitmapI, i2, i3, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.b.densityDpi);
        Bitmap bitmapM = i0.m(this.a, bitmapI, iA);
        if (bitmapI.equals(bitmapM)) {
            return bitmapM;
        }
        this.a.c(bitmapI);
        return bitmapM;
    }

    private static int[] m(a0 a0Var, BitmapFactory.Options options, b bVar, n1.d dVar) {
        options.inJustDecodeBounds = true;
        i(a0Var, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static boolean r(int i2) {
        return i2 == 90 || i2 == 270;
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d) {
        return (int) (d + 0.5d);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    static {
        Boolean bool = Boolean.FALSE;
        i = k1.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        j = k1.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        l = new a();
        m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        n = f2.l.g(0);
    }

    private void b(a0 a0Var, k1.b bVar, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        boolean zHasAlpha;
        if (this.e.g(i2, i3, options, z, z2)) {
            return;
        }
        if (bVar == k1.b.a) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = a0Var.d().hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Bitmap i(t1.a0 r5, android.graphics.BitmapFactory.Options r6, t1.u.b r7, n1.d r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Ld
            r7.b()
            r5.c()
        Ld:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = t1.i0.h()
            r4.lock()
            android.graphics.Bitmap r5 = r5.b(r6)     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L28
            java.util.concurrent.locks.Lock r6 = t1.i0.h()
            r6.unlock()
            return r5
        L26:
            r5 = move-exception
            goto L52
        L28:
            r4 = move-exception
            java.io.IOException r1 = u(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L26
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L3a
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L26
        L3a:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L51
            r8.c(r0)     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L50
            r0 = 0
            r6.inBitmap = r0     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L50
            android.graphics.Bitmap r5 = i(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L50
            java.util.concurrent.locks.Lock r6 = t1.i0.h()
            r6.unlock()
            return r5
        L50:
            throw r1     // Catch: java.lang.Throwable -> L26
        L51:
            throw r1     // Catch: java.lang.Throwable -> L26
        L52:
            java.util.concurrent.locks.Lock r6 = t1.i0.h()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.u.i(t1.a0, android.graphics.BitmapFactory$Options, t1.u$b, n1.d):android.graphics.Bitmap");
    }

    @TargetApi(19)
    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    private static int l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean s(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    private static void t(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i2 + "x" + i3 + "] " + str + " with inBitmap " + n(options) + " for [" + i4 + "x" + i5 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + f2.g.a(j2));
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    @TargetApi(26)
    private static void y(BitmapFactory.Options options, n1.d dVar, int i2, int i3) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == n1.j.a()) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = dVar.e(i2, i3, config);
    }

    public m1.v<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, k1.h hVar) {
        return g(new a0.c(parcelFileDescriptor, this.d, this.c), i2, i3, hVar, l);
    }

    public m1.v<Bitmap> e(InputStream inputStream, int i2, int i3, k1.h hVar, b bVar) {
        return g(new a0.b(inputStream, this.d, this.c), i2, i3, hVar, bVar);
    }

    public m1.v<Bitmap> f(ByteBuffer byteBuffer, int i2, int i3, k1.h hVar) {
        return g(new a0.a(byteBuffer, this.d, this.c), i2, i3, hVar, l);
    }

    public u(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, n1.d dVar, n1.b bVar) {
        this.d = list;
        this.b = (DisplayMetrics) f2.k.d(displayMetrics);
        this.a = (n1.d) f2.k.d(dVar);
        this.c = (n1.b) f2.k.d(bVar);
    }

    private static int a(double d) {
        int iL = l(d);
        double d2 = iL;
        Double.isNaN(d2);
        int iX = x(d2 * d);
        double d3 = iX / iL;
        Double.isNaN(d3);
        double d4 = iX;
        Double.isNaN(d4);
        return x((d / d3) * d4);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }
}
