package q1;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class x<Data> implements p<String, Data> {
    private final p<Uri, Data> a;

    public static final class a implements q<String, AssetFileDescriptor> {
        public void e() {
        }

        public p<String, AssetFileDescriptor> c(t tVar) {
            return new x(tVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements q<String, ParcelFileDescriptor> {
        public void e() {
        }

        public p<String, ParcelFileDescriptor> c(t tVar) {
            return new x(tVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements q<String, InputStream> {
        public void e() {
        }

        public p<String, InputStream> c(t tVar) {
            return new x(tVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(String str) {
        return true;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    public x(p<Uri, Data> pVar) {
        this.a = pVar;
    }

    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        if (uri.getScheme() == null) {
            return f(str);
        }
        return uri;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<Data> b(String str, int i, int i2, k1.h hVar) {
        Uri uriE = e(str);
        if (uriE != null && this.a.a(uriE)) {
            return this.a.b(uriE, i, i2, hVar);
        }
        return null;
    }
}
