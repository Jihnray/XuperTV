package q1;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a<Data> implements p<Uri, Data> {
    private static final int c = 22;
    private final AssetManager a;
    private final InterfaceC0001a<Data> b;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0001a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements q<Uri, AssetFileDescriptor>, InterfaceC0001a<AssetFileDescriptor> {
        private final AssetManager a;

        public void e() {
        }

        @Override // q1.a.InterfaceC0001a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        public p<Uri, AssetFileDescriptor> c(t tVar) {
            return new a(this.a, this);
        }

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }
    }

    public static class c implements q<Uri, InputStream>, InterfaceC0001a<InputStream> {
        private final AssetManager a;

        public void e() {
        }

        @Override // q1.a.InterfaceC0001a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.o(assetManager, str);
        }

        public p<Uri, InputStream> c(t tVar) {
            return new a(this.a, this);
        }

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }
    }

    public a(AssetManager assetManager, InterfaceC0001a<Data> interfaceC0001a) {
        this.a = assetManager;
        this.b = interfaceC0001a;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<Data> b(Uri uri, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(uri), this.b.a(this.a, uri.toString().substring(c)));
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri) {
        if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }
}
