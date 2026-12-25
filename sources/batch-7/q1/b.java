package q1;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b<Data> implements p<byte[], Data> {
    private final InterfaceC0003b<Data> a;

    public static class a implements q<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: q1.b$a$a, reason: collision with other inner class name */
        class C0002a implements InterfaceC0003b<ByteBuffer> {
            C0002a() {
            }

            @Override // q1.b.InterfaceC0003b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // q1.b.InterfaceC0003b
            /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        public void e() {
        }

        public p<byte[], ByteBuffer> c(t tVar) {
            return new b(new C0002a());
        }
    }

    /* JADX INFO: renamed from: q1.b$b, reason: collision with other inner class name */
    public interface InterfaceC0003b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final byte[] a;
        private final InterfaceC0003b<Data> b;

        public void b() {
        }

        public void cancel() {
        }

        public Class<Data> a() {
            return this.b.a();
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.e(this.b.b(this.a));
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        c(byte[] bArr, InterfaceC0003b<Data> interfaceC0003b) {
            this.a = bArr;
            this.b = interfaceC0003b;
        }
    }

    public static class d implements q<byte[], InputStream> {

        class a implements InterfaceC0003b<InputStream> {
            a() {
            }

            @Override // q1.b.InterfaceC0003b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // q1.b.InterfaceC0003b
            /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        public void e() {
        }

        public p<byte[], InputStream> c(t tVar) {
            return new b(new a());
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(byte[] bArr) {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<Data> b(byte[] bArr, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(bArr), new c(bArr, this.a));
    }

    public b(InterfaceC0003b<Data> interfaceC0003b) {
        this.a = interfaceC0003b;
    }
}
