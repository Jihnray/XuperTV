package q1;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e<Model, Data> implements p<Model, Data> {
    private final a<Data> a;

    public interface a<Data> {
        Class<Data> a();

        void b(Data data);

        Data c(String str);
    }

    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final String a;
        private final a<Data> b;
        private Data c;

        public void cancel() {
        }

        public Class<Data> a() {
            return this.b.a();
        }

        public void b() {
            try {
                this.b.b(this.c);
            } catch (IOException unused) {
            }
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                Data dataC = this.b.c(this.a);
                this.c = dataC;
                aVar.e(dataC);
            } catch (IllegalArgumentException e) {
                aVar.c(e);
            }
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        b(String str, a<Data> aVar) {
            this.a = str;
            this.b = aVar;
        }
    }

    public static final class c<Model> implements q<Model, InputStream> {
        private final a<InputStream> a = new a();

        class a implements a<InputStream> {
            a() {
            }

            @Override // q1.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // q1.e.a
            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public InputStream c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // q1.e.a
            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public void e() {
        }

        public p<Model, InputStream> c(t tVar) {
            return new e(this.a);
        }
    }

    public p.a<Data> b(Model model, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(model), new b(model.toString(), this.a));
    }

    public e(a<Data> aVar) {
        this.a = aVar;
    }

    public boolean a(Model model) {
        return model.toString().startsWith("data:image");
    }
}
