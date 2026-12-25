package q1;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class u<Data> implements p<Integer, Data> {
    private final p<Uri, Data> a;
    private final Resources b;

    public static final class a implements q<Integer, AssetFileDescriptor> {
        private final Resources a;

        public void e() {
        }

        public p<Integer, AssetFileDescriptor> c(t tVar) {
            return new u(this.a, tVar.d(Uri.class, AssetFileDescriptor.class));
        }

        public a(Resources resources) {
            this.a = resources;
        }
    }

    public static class b implements q<Integer, InputStream> {
        private final Resources a;

        public void e() {
        }

        public p<Integer, InputStream> c(t tVar) {
            return new u(this.a, tVar.d(Uri.class, InputStream.class));
        }

        public b(Resources resources) {
            this.a = resources;
        }
    }

    public static class c implements q<Integer, Uri> {
        private final Resources a;

        public void e() {
        }

        public p<Integer, Uri> c(t tVar) {
            return new u(this.a, y.c());
        }

        public c(Resources resources) {
            this.a = resources;
        }
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public boolean a(Integer num) {
        return true;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + '/' + this.b.getResourceTypeName(num.intValue()) + '/' + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    public u(Resources resources, p<Uri, Data> pVar) {
        this.b = resources;
        this.a = pVar;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<Data> b(Integer num, int i, int i2, k1.h hVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.a.b(uriD, i, i2, hVar);
    }
}
