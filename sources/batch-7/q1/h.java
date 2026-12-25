package q1;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h<Data> implements p<File, Data> {
    private final d<Data> a;

    public static class a<Data> implements q<File, Data> {
        private final d<Data> a;

        public final void e() {
        }

        public final p<File, Data> c(t tVar) {
            return new h(this.a);
        }

        public a(d<Data> dVar) {
            this.a = dVar;
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        class a implements d<ParcelFileDescriptor> {
            a() {
            }

            @Override // q1.h.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // q1.h.d
            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public ParcelFileDescriptor c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // q1.h.d
            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public void b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    private static final class c<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final File a;
        private final d<Data> b;
        private Data c;

        public void cancel() {
        }

        public Class<Data> a() {
            return this.b.a();
        }

        public void b() {
            Data data = this.c;
            if (data != null) {
                try {
                    this.b.b(data);
                } catch (IOException unused) {
                }
            }
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                Data dataC = this.b.c(this.a);
                this.c = dataC;
                aVar.e(dataC);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.c(e);
            }
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        c(File file, d<Data> dVar) {
            this.a = file;
            this.b = dVar;
        }
    }

    public interface d<Data> {
        Class<Data> a();

        void b(Data data);

        Data c(File file);
    }

    public static class e extends a<InputStream> {

        class a implements d<InputStream> {
            a() {
            }

            @Override // q1.h.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // q1.h.d
            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public InputStream c(File file) {
                return new FileInputStream(file);
            }

            @Override // q1.h.d
            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(File file) {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<Data> b(File file, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(file), new c(file, this.a));
    }

    public h(d<Data> dVar) {
        this.a = dVar;
    }
}
