package t1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
interface a0 {

    public static final class a implements a0 {
        private final ByteBuffer a;
        private final List<ImageHeaderParser> b;
        private final n1.b c;

        @Override // t1.a0
        public void c() {
        }

        private InputStream e() {
            return f2.a.g(f2.a.d(this.a));
        }

        @Override // t1.a0
        public int a() {
            return com.bumptech.glide.load.a.c(this.b, f2.a.d(this.a), this.c);
        }

        @Override // t1.a0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.g(this.b, f2.a.d(this.a));
        }

        a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, n1.b bVar) {
            this.a = byteBuffer;
            this.b = list;
            this.c = bVar;
        }

        @Override // t1.a0
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }
    }

    public static final class b implements a0 {
        private final com.bumptech.glide.load.data.k a;
        private final n1.b b;
        private final List<ImageHeaderParser> c;

        @Override // t1.a0
        public int a() {
            return com.bumptech.glide.load.a.b(this.c, this.a.d(), this.b);
        }

        @Override // t1.a0
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.a.d(), null, options);
        }

        @Override // t1.a0
        public void c() {
            this.a.c();
        }

        @Override // t1.a0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.f(this.c, this.a.d(), this.b);
        }

        b(InputStream inputStream, List<ImageHeaderParser> list, n1.b bVar) {
            this.b = (n1.b) f2.k.d(bVar);
            this.c = (List) f2.k.d(list);
            this.a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }
    }

    public static final class c implements a0 {
        private final n1.b a;
        private final List<ImageHeaderParser> b;
        private final ParcelFileDescriptorRewinder c;

        @Override // t1.a0
        public void c() {
        }

        @Override // t1.a0
        public int a() {
            return com.bumptech.glide.load.a.a(this.b, this.c, this.a);
        }

        @Override // t1.a0
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.c.d().getFileDescriptor(), null, options);
        }

        @Override // t1.a0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.e(this.b, this.c, this.a);
        }

        c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, n1.b bVar) {
            this.a = (n1.b) f2.k.d(bVar);
            this.b = (List) f2.k.d(list);
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    int a();

    Bitmap b(BitmapFactory.Options options);

    void c();

    ImageHeaderParser.ImageType d();
}
