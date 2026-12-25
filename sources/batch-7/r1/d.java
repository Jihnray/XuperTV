package r1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.widget.a0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import k1.h;
import q1.p;
import q1.q;
import q1.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d<DataT> implements p<Uri, DataT> {
    private final Context a;
    private final p<File, DataT> b;
    private final p<Uri, DataT> c;
    private final Class<DataT> d;

    private static abstract class a<DataT> implements q<Uri, DataT> {
        private final Context a;
        private final Class<DataT> b;

        public final void e() {
        }

        public final p<Uri, DataT> c(t tVar) {
            return new d(this.a, tVar.d(File.class, this.b), tVar.d(Uri.class, this.b), this.b);
        }

        a(Context context, Class<DataT> cls) {
            this.a = context;
            this.b = cls;
        }
    }

    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: r1.d$d, reason: collision with other inner class name */
    private static final class C0006d<DataT> implements com.bumptech.glide.load.data.d<DataT> {
        private static final String[] k = {"_data"};
        private final Context a;
        private final p<File, DataT> b;
        private final p<Uri, DataT> c;
        private final Uri d;
        private final int e;
        private final int f;
        private final h g;
        private final Class<DataT> h;
        private volatile boolean i;
        private volatile com.bumptech.glide.load.data.d<DataT> j;

        private File g(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.a.getContentResolver().query(uri, k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        public void cancel() {
            this.i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        private boolean f() {
            return a0.a(this.a, "android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        public Class<DataT> a() {
            return this.h;
        }

        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.j;
            if (dVar != null) {
                dVar.b();
            }
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        C0006d(Context context, p<File, DataT> pVar, p<Uri, DataT> pVar2, Uri uri, int i, int i2, h hVar, Class<DataT> cls) {
            this.a = context.getApplicationContext();
            this.b = pVar;
            this.c = pVar2;
            this.d = uri;
            this.e = i;
            this.f = i2;
            this.g = hVar;
            this.h = cls;
        }

        private p.a<DataT> c() {
            Uri requireOriginal;
            if (Environment.isExternalStorageLegacy()) {
                return this.b.b(g(this.d), this.e, this.f, this.g);
            }
            if (l1.b.a(this.d)) {
                return this.c.b(this.d, this.e, this.f, this.g);
            }
            if (f()) {
                requireOriginal = MediaStore.setRequireOriginal(this.d);
            } else {
                requireOriginal = this.d;
            }
            return this.c.b(requireOriginal, this.e, this.f, this.g);
        }

        private com.bumptech.glide.load.data.d<DataT> e() {
            p.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.c;
            }
            return null;
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarE = e();
                if (dVarE == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.j = dVarE;
                if (this.i) {
                    cancel();
                } else {
                    dVarE.d(hVar, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.c(e);
            }
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<DataT> b(Uri uri, int i, int i2, h hVar) {
        return new p.a<>(new e2.b(uri), new C0006d(this.a, this.b, this.c, uri, i, i2, hVar, this.d));
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && l1.b.c(uri);
    }

    d(Context context, p<File, DataT> pVar, p<Uri, DataT> pVar2, Class<DataT> cls) {
        this.a = context.getApplicationContext();
        this.b = pVar;
        this.c = pVar2;
        this.d = cls;
    }
}
