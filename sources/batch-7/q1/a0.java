package q1;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a0<Data> implements p<Uri, Data> {
    private static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    private final p<i, Data> a;

    public static class a implements q<Uri, InputStream> {
        public void e() {
        }

        public p<Uri, InputStream> c(t tVar) {
            return new a0(tVar.d(i.class, InputStream.class));
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<Data> b(Uri uri, int i, int i2, k1.h hVar) {
        return this.a.b(new i(uri.toString()), i, i2, hVar);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri) {
        return b.contains(uri.getScheme());
    }

    public a0(p<i, Data> pVar) {
        this.a = pVar;
    }
}
