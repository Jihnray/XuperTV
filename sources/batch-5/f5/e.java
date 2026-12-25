package f5;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f24g = Logger.getLogger(e.class.getName());
    private final RandomAccessFile a;
    int b;
    private int c;
    private b d;
    private b e;
    private final byte[] f = new byte[16];

    class a implements d {
        boolean a = true;
        final /* synthetic */ StringBuilder b;

        a(StringBuilder sb) {
            this.b = sb;
        }

        @Override // f5.e.d
        public void a(InputStream inputStream, int i8) {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(", ");
            }
            this.b.append(i8);
        }
    }

    static class b {
        static final b c = new b(0, 0);
        final int a;
        final int b;

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.a + ", length = " + this.b + "]";
        }

        b(int i8, int i9) {
            this.a = i8;
            this.b = i9;
        }
    }

    private final class c extends InputStream {
        private int a;
        private int b;

        /* synthetic */ c(e eVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) throws IOException {
            e.C(bArr, "buffer");
            if ((i8 | i9) < 0 || i9 > bArr.length - i8) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i10 = this.b;
            if (i10 <= 0) {
                return -1;
            }
            if (i9 > i10) {
                i9 = i10;
            }
            e.this.a0(this.a, bArr, i8, i9);
            this.a = e.this.k0(this.a + i9);
            this.b -= i9;
            return i9;
        }

        private c(b bVar) {
            this.a = e.this.k0(bVar.a + 4);
            this.b = bVar.b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.b == 0) {
                return -1;
            }
            e.this.a.seek(this.a);
            int i8 = e.this.a.read();
            this.a = e.this.k0(this.a + 1);
            this.b--;
            return i8;
        }
    }

    public interface d {
        void a(InputStream inputStream, int i8);
    }

    private static void n0(byte[] bArr, int... iArr) {
        int i8 = 0;
        for (int i9 : iArr) {
            m0(bArr, i8, i9);
            i8 += 4;
        }
    }

    public synchronized void Z() {
        if (x()) {
            throw new NoSuchElementException();
        }
        if (this.c == 1) {
            n();
        } else {
            b bVar = this.d;
            int iK0 = k0(bVar.a + 4 + bVar.b);
            a0(iK0, this.f, 0, 4);
            int iV = V(this.f, 0);
            l0(this.b, this.c - 1, iK0, this.e.a);
            this.c--;
            this.d = new b(iK0, iV);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.a.close();
    }

    public void g(byte[] bArr) {
        j(bArr, 0, bArr.length);
    }

    public synchronized void j(byte[] bArr, int i8, int i9) {
        int iK0;
        C(bArr, "buffer");
        if ((i8 | i9) < 0 || i9 > bArr.length - i8) {
            throw new IndexOutOfBoundsException();
        }
        q(i9);
        boolean zX = x();
        if (zX) {
            iK0 = 16;
        } else {
            b bVar = this.e;
            iK0 = k0(bVar.a + 4 + bVar.b);
        }
        b bVar2 = new b(iK0, i9);
        m0(this.f, 0, i9);
        h0(bVar2.a, this.f, 0, 4);
        h0(bVar2.a + 4, bArr, i8, i9);
        l0(this.b, this.c + 1, zX ? bVar2.a : this.d.a, bVar2.a);
        this.e = bVar2;
        this.c++;
        if (zX) {
            this.d = bVar2;
        }
    }

    public synchronized void n() {
        l0(4096, 0, 0, 0);
        this.c = 0;
        b bVar = b.c;
        this.d = bVar;
        this.e = bVar;
        if (this.b > 4096) {
            i0(4096);
        }
        this.b = 4096;
    }

    public synchronized void r(d dVar) {
        int iK0 = this.d.a;
        for (int i8 = 0; i8 < this.c; i8++) {
            b bVarO = O(iK0);
            dVar.a(new c(this, bVarO, null), bVarO.b);
            iK0 = k0(bVarO.a + 4 + bVarO.b);
        }
    }

    public synchronized boolean x() {
        return this.c == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T C(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile E(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    private b O(int i8) throws IOException {
        if (i8 == 0) {
            return b.c;
        }
        this.a.seek(i8);
        return new b(i8, this.a.readInt());
    }

    private void P() throws IOException {
        this.a.seek(0L);
        this.a.readFully(this.f);
        int iV = V(this.f, 0);
        this.b = iV;
        if (iV <= this.a.length()) {
            this.c = V(this.f, 4);
            int iV2 = V(this.f, 8);
            int iV3 = V(this.f, 12);
            this.d = O(iV2);
            this.e = O(iV3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.b + ", Actual length: " + this.a.length());
    }

    private static int V(byte[] bArr, int i8) {
        return ((bArr[i8] & 255) << 24) + ((bArr[i8 + 1] & 255) << 16) + ((bArr[i8 + 2] & 255) << 8) + (bArr[i8 + 3] & 255);
    }

    private int Y() {
        return this.b - j0();
    }

    private void i0(int i8) throws IOException {
        this.a.setLength(i8);
        this.a.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int k0(int i8) {
        int i9 = this.b;
        return i8 < i9 ? i8 : (i8 + 16) - i9;
    }

    private void l0(int i8, int i9, int i10, int i11) throws IOException {
        n0(this.f, i8, i9, i10, i11);
        this.a.seek(0L);
        this.a.write(this.f);
    }

    private static void m0(byte[] bArr, int i8, int i9) {
        bArr[i8] = (byte) (i9 >> 24);
        bArr[i8 + 1] = (byte) (i9 >> 16);
        bArr[i8 + 2] = (byte) (i9 >> 8);
        bArr[i8 + 3] = (byte) i9;
    }

    private void q(int i8) throws IOException {
        int i9 = i8 + 4;
        int iY = Y();
        if (iY >= i9) {
            return;
        }
        int i10 = this.b;
        do {
            iY += i10;
            i10 <<= 1;
        } while (iY < i9);
        i0(i10);
        b bVar = this.e;
        int iK0 = k0(bVar.a + 4 + bVar.b);
        if (iK0 < this.d.a) {
            FileChannel channel = this.a.getChannel();
            channel.position(this.b);
            long j2 = iK0 - 4;
            if (channel.transferTo(16L, j2, channel) != j2) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i11 = this.e.a;
        int i12 = this.d.a;
        if (i11 < i12) {
            int i13 = (this.b + i11) - 16;
            l0(i10, this.c, i12, i13);
            this.e = new b(i13, this.e.b);
        } else {
            l0(i10, this.c, i12, i11);
        }
        this.b = i10;
    }

    private static void w(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileE = E(file2);
        try {
            randomAccessFileE.setLength(4096L);
            randomAccessFileE.seek(0L);
            byte[] bArr = new byte[16];
            n0(bArr, 4096, 0, 0, 0);
            randomAccessFileE.write(bArr);
            randomAccessFileE.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileE.close();
            throw th;
        }
    }

    public int j0() {
        if (this.c == 0) {
            return 16;
        }
        b bVar = this.e;
        int i8 = bVar.a;
        int i9 = this.d.a;
        return i8 >= i9 ? (i8 - i9) + 4 + bVar.b + 16 : (((i8 + 4) + bVar.b) + this.b) - i9;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", first=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", element lengths=[");
        try {
            r(new a(sb));
        } catch (IOException e) {
            f24g.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public e(File file) throws IOException {
        if (!file.exists()) {
            w(file);
        }
        this.a = E(file);
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(int i8, byte[] bArr, int i9, int i10) throws IOException {
        int iK0 = k0(i8);
        int i11 = iK0 + i10;
        int i12 = this.b;
        if (i11 <= i12) {
            this.a.seek(iK0);
            this.a.readFully(bArr, i9, i10);
            return;
        }
        int i13 = i12 - iK0;
        this.a.seek(iK0);
        this.a.readFully(bArr, i9, i13);
        this.a.seek(16L);
        this.a.readFully(bArr, i9 + i13, i10 - i13);
    }

    private void h0(int i8, byte[] bArr, int i9, int i10) throws IOException {
        int iK0 = k0(i8);
        int i11 = iK0 + i10;
        int i12 = this.b;
        if (i11 <= i12) {
            this.a.seek(iK0);
            this.a.write(bArr, i9, i10);
            return;
        }
        int i13 = i12 - iK0;
        this.a.seek(iK0);
        this.a.write(bArr, i9, i13);
        this.a.seek(16L);
        this.a.write(bArr, i9 + i13, i10 - i13);
    }
}
