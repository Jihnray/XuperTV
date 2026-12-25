package v1;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import m1.v;
import s1.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h {
    private final List<ImageHeaderParser> a;
    private final n1.b b;

    private static final class a implements v<Drawable> {
        private final AnimatedImageDrawable a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public AnimatedImageDrawable get() {
            return this.a;
        }

        public void b() {
            this.a.stop();
            this.a.clearAnimationCallbacks();
        }

        public Class<Drawable> c() {
            return Drawable.class;
        }

        public int getSize() {
            return this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * f2.l.j(Bitmap.Config.ARGB_8888) * 2;
        }

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.a = animatedImageDrawable;
        }
    }

    private static final class b implements k1.j<ByteBuffer, Drawable> {
        private final h a;

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public boolean a(ByteBuffer byteBuffer, k1.h hVar) {
            return this.a.d(byteBuffer);
        }

        b(h hVar) {
            this.a = hVar;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public v<Drawable> b(ByteBuffer byteBuffer, int i, int i2, k1.h hVar) {
            return this.a.b(t1.j.a(byteBuffer), i, i2, hVar);
        }
    }

    private static final class c implements k1.j<InputStream, Drawable> {
        private final h a;

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public boolean a(InputStream inputStream, k1.h hVar) {
            return this.a.c(inputStream);
        }

        c(h hVar) {
            this.a = hVar;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public v<Drawable> b(InputStream inputStream, int i, int i2, k1.h hVar) {
            return this.a.b(t1.j.a(f2.a.b(inputStream)), i, i2, hVar);
        }
    }

    public static k1.j<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, n1.b bVar) {
        return new b(new h(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF);
    }

    public static k1.j<InputStream, Drawable> f(List<ImageHeaderParser> list, n1.b bVar) {
        return new c(new h(list, bVar));
    }

    v<Drawable> b(ImageDecoder.Source source, int i, int i2, k1.h hVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new n(i, i2, hVar));
        if (v1.b.a(drawableDecodeDrawable)) {
            return new a(v1.c.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) {
        return e(com.bumptech.glide.load.a.f(this.a, inputStream, this.b));
    }

    boolean d(ByteBuffer byteBuffer) {
        return e(com.bumptech.glide.load.a.g(this.a, byteBuffer));
    }

    private h(List<ImageHeaderParser> list, n1.b bVar) {
        this.a = list;
        this.b = bVar;
    }
}
