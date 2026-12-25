package q1;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class z<Data> implements p<Uri, Data> {
    private static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));
    private final c<Data> a;

    public static final class a implements q<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {
        private final ContentResolver a;

        public void e() {
        }

        @Override // q1.z.c
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.a, uri);
        }

        public p<Uri, AssetFileDescriptor> c(t tVar) {
            return new z(this);
        }

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }
    }

    public static class b implements q<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {
        private final ContentResolver a;

        public void e() {
        }

        @Override // q1.z.c
        public com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.a, uri);
        }

        public p<Uri, ParcelFileDescriptor> c(t tVar) {
            return new z(this);
        }

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }
    }

    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(Uri uri);
    }

    public static class d implements q<Uri, InputStream>, c<InputStream> {
        private final ContentResolver a;

        public void e() {
        }

        @Override // q1.z.c
        public com.bumptech.glide.load.data.d<InputStream> a(Uri uri) {
            return new com.bumptech.glide.load.data.p(this.a, uri);
        }

        public p<Uri, InputStream> c(t tVar) {
            return new z(this);
        }

        public d(ContentResolver contentResolver) {
            this.a = contentResolver;
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<Data> b(Uri uri, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(uri), this.a.a(uri));
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri) {
        return b.contains(uri.getScheme());
    }

    public z(c<Data> cVar) {
        this.a = cVar;
    }
}
