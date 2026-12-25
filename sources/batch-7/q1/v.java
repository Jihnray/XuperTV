package q1;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v<DataT> implements p<Uri, DataT> {
    private final Context a;
    private final p<Integer, DataT> b;

    private static final class a implements q<Uri, AssetFileDescriptor> {
        private final Context a;

        public void e() {
        }

        public p<Uri, AssetFileDescriptor> c(t tVar) {
            return new v(this.a, tVar.d(Integer.class, AssetFileDescriptor.class));
        }

        a(Context context) {
            this.a = context;
        }
    }

    private static final class b implements q<Uri, InputStream> {
        private final Context a;

        public void e() {
        }

        public p<Uri, InputStream> c(t tVar) {
            return new v(this.a, tVar.d(Integer.class, InputStream.class));
        }

        b(Context context) {
            this.a = context;
        }
    }

    public static q<Uri, AssetFileDescriptor> e(Context context) {
        return new a(context);
    }

    public static q<Uri, InputStream> f(Context context) {
        return new b(context);
    }

    private p.a<DataT> g(Uri uri, int i, int i2, k1.h hVar) {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.b.b(Integer.valueOf(i3), i, i2, hVar);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e);
            }
            return null;
        }
    }

    v(Context context, p<Integer, DataT> pVar) {
        this.a = context.getApplicationContext();
        this.b = pVar;
    }

    private p.a<DataT> h(Uri uri, int i, int i2, k1.h hVar) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.a.getPackageName());
        if (identifier == 0) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
                return null;
            }
            return null;
        }
        return this.b.b(Integer.valueOf(identifier), i, i2, hVar);
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<DataT> b(Uri uri, int i, int i2, k1.h hVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i, i2, hVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i, i2, hVar);
        }
        if (Log.isLoggable("ResourceUriLoader", 5)) {
            Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri) {
        if ("android.resource".equals(uri.getScheme()) && this.a.getPackageName().equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }
}
