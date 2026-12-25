package q1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m implements p<Uri, File> {
    private final Context a;

    public static final class a implements q<Uri, File> {
        private final Context a;

        public void e() {
        }

        public p<Uri, File> c(t tVar) {
            return new m(this.a);
        }

        public a(Context context) {
            this.a = context;
        }
    }

    private static class b implements com.bumptech.glide.load.data.d<File> {
        private static final String[] c = {"_data"};
        private final Context a;
        private final Uri b;

        public void b() {
        }

        public void cancel() {
        }

        public Class<File> a() {
            return File.class;
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super File> aVar) {
            Cursor cursorQuery = this.a.getContentResolver().query(this.b, c, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.e(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.b));
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        b(Context context, Uri uri) {
            this.a = context;
            this.b = uri;
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<File> b(Uri uri, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(uri), new b(this.a, uri));
    }

    public m(Context context) {
        this.a = context;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri) {
        return l1.b.c(uri);
    }
}
