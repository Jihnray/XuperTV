package q1;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g<DataT> implements p<Integer, DataT> {
    private final Context a;
    private final e<DataT> b;

    private static final class a implements q<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {
        private final Context a;

        public void e() {
        }

        @Override // q1.g.e
        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        public p<Integer, AssetFileDescriptor> c(t tVar) {
            return new g(this.a, this);
        }

        a(Context context) {
            this.a = context;
        }

        @Override // q1.g.e
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // q1.g.e
        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public AssetFileDescriptor d(Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResourceFd(i);
        }
    }

    private static final class b implements q<Integer, Drawable>, e<Drawable> {
        private final Context a;

        public void e() {
        }

        @Override // q1.g.e
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void b(Drawable drawable) {
        }

        @Override // q1.g.e
        public Class<Drawable> a() {
            return Drawable.class;
        }

        public p<Integer, Drawable> c(t tVar) {
            return new g(this.a, this);
        }

        @Override // q1.g.e
        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public Drawable d(Resources.Theme theme, Resources resources, int i) {
            return v1.i.a(this.a, i, theme);
        }

        b(Context context) {
            this.a = context;
        }
    }

    private static final class c implements q<Integer, InputStream>, e<InputStream> {
        private final Context a;

        public void e() {
        }

        @Override // q1.g.e
        public Class<InputStream> a() {
            return InputStream.class;
        }

        public p<Integer, InputStream> c(t tVar) {
            return new g(this.a, this);
        }

        c(Context context) {
            this.a = context;
        }

        @Override // q1.g.e
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // q1.g.e
        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public InputStream d(Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResource(i);
        }
    }

    private static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {
        private final Resources.Theme a;
        private final Resources b;
        private final e<DataT> c;
        private final int d;
        private DataT e;

        public void cancel() {
        }

        public Class<DataT> a() {
            return this.c.a();
        }

        public void b() {
            DataT datat = this.e;
            if (datat != null) {
                try {
                    this.c.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                DataT datatD = this.c.d(this.a, this.b, this.d);
                this.e = datatD;
                aVar.e(datatD);
            } catch (Resources.NotFoundException e) {
                aVar.c(e);
            }
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i) {
            this.a = theme;
            this.b = resources;
            this.c = eVar;
            this.d = i;
        }
    }

    private interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat);

        DataT d(Resources.Theme theme, Resources resources, int i);
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public boolean a(Integer num) {
        return true;
    }

    public static q<Integer, AssetFileDescriptor> c(Context context) {
        return new a(context);
    }

    public static q<Integer, Drawable> e(Context context) {
        return new b(context);
    }

    public static q<Integer, InputStream> g(Context context) {
        return new c(context);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public p.a<DataT> b(Integer num, int i, int i2, k1.h hVar) {
        Resources.Theme theme = (Resources.Theme) hVar.c(v1.l.b);
        return new p.a<>(new e2.b(num), new d(theme, (Build.VERSION.SDK_INT < 21 || theme == null) ? this.a.getResources() : theme.getResources(), this.b, num.intValue()));
    }

    g(Context context, e<DataT> eVar) {
        this.a = context.getApplicationContext();
        this.b = eVar;
    }
}
