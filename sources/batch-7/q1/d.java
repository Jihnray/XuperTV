package q1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d implements p<File, ByteBuffer> {

    private static final class a implements com.bumptech.glide.load.data.d<ByteBuffer> {
        private final File a;

        public void b() {
        }

        public void cancel() {
        }

        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super ByteBuffer> aVar) {
            try {
                aVar.e(f2.a.a(this.a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                aVar.c(e);
            }
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        a(File file) {
            this.a = file;
        }
    }

    public static class b implements q<File, ByteBuffer> {
        public void e() {
        }

        public p<File, ByteBuffer> c(t tVar) {
            return new d();
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(File file) {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<ByteBuffer> b(File file, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(file), new a(file));
    }
}
