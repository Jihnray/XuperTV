package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n implements e {
    public final c a = new c();
    public final s b;
    boolean c;

    class a extends InputStream {
        @Override // java.io.InputStream
        public int read() throws IOException {
            n nVar = n.this;
            if (nVar.c) {
                throw new IOException("closed");
            }
            c cVar = nVar.a;
            if (cVar.b == 0 && nVar.b.read(cVar, 8192L) == -1) {
                return -1;
            }
            return n.this.a.readByte() & 255;
        }

        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            n nVar = n.this;
            if (nVar.c) {
                throw new IOException("closed");
            }
            return (int) Math.min(nVar.a.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            n.this.close();
        }

        public String toString() {
            return n.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!n.this.c) {
                u.b(bArr.length, i, i2);
                n nVar = n.this;
                c cVar = nVar.a;
                if (cVar.b == 0 && nVar.b.read(cVar, 8192L) == -1) {
                    return -1;
                }
                return n.this.a.Y(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.e
    public boolean H(long j, f fVar) {
        return b(j, fVar, 0, fVar.v());
    }

    @Override // okio.s
    public long read(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        c cVar2 = this.a;
        if (cVar2.b == 0 && this.b.read(cVar2, 8192L) == -1) {
            return -1L;
        }
        return this.a.read(cVar, Math.min(j, this.a.b));
    }

    @Override // okio.e
    public void readFully(byte[] bArr) throws EOFException {
        try {
            c0(bArr.length);
            this.a.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                c cVar = this.a;
                long j = cVar.b;
                if (j <= 0) {
                    throw e;
                }
                int iY = cVar.Y(bArr, i, (int) j);
                if (iY == -1) {
                    throw new AssertionError();
                }
                i += iY;
            }
        }
    }

    @Override // okio.e
    public long B() throws EOFException {
        c0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!request(i2)) {
                break;
            }
            byte bJ = this.a.j(i);
            if ((bJ < 48 || bJ > 57) && !(i == 0 && bJ == 45)) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(bJ)));
            }
            i = i2;
        }
        return this.a.B();
    }

    @Override // okio.e
    public String D(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.a.l0(jA);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && this.a.j(j2 - 1) == 13 && request(1 + j2) && this.a.j(j2) == 10) {
            return this.a.l0(j2);
        }
        c cVar = new c();
        c cVar2 = this.a;
        cVar2.d(cVar, 0L, Math.min(32L, cVar2.m0()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.a.m0(), j) + " content=" + cVar.a0().n() + (char) 8230);
    }

    @Override // okio.e
    public String I(Charset charset) {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.a.M(this.b);
        return this.a.I(charset);
    }

    @Override // okio.e
    public int R() throws EOFException {
        c0(4L);
        return this.a.R();
    }

    @Override // okio.e
    public short W() throws EOFException {
        c0(2L);
        return this.a.W();
    }

    @Override // okio.e
    public long X(r rVar) {
        if (rVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.b.read(this.a, 8192L) != -1) {
            long jC = this.a.c();
            if (jC > 0) {
                j += jC;
                rVar.write(this.a, jC);
            }
        }
        if (this.a.m0() <= 0) {
            return j;
        }
        long jM0 = j + this.a.m0();
        c cVar = this.a;
        rVar.write(cVar, cVar.m0());
        return jM0;
    }

    public long a(byte b, long j, long j2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jN = this.a.n(b, j, j2);
            if (jN != -1) {
                return jN;
            }
            c cVar = this.a;
            long j3 = cVar.b;
            if (j3 >= j2 || this.b.read(cVar, 8192L) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    public boolean b(long j, f fVar, int i, int i2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || i2 < 0 || fVar.v() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!request(1 + j2) || this.a.j(j2) != fVar.m(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        this.a.a();
    }

    @Override // okio.e, okio.d
    public c e() {
        return this.a;
    }

    @Override // okio.e
    public long e0(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.e
    public void f(long j) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            c cVar = this.a;
            if (cVar.b == 0 && this.b.read(cVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.m0());
            this.a.f(jMin);
            j -= jMin;
        }
    }

    @Override // okio.e
    public long f0() throws EOFException {
        c0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!request(i2)) {
                break;
            }
            byte bJ = this.a.j(i);
            if ((bJ < 48 || bJ > 57) && ((bJ < 97 || bJ > 102) && (bJ < 65 || bJ > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bJ)));
            }
            i = i2;
        }
        return this.a.f0();
    }

    @Override // okio.e
    public InputStream g0() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // okio.e
    public byte readByte() throws EOFException {
        c0(1L);
        return this.a.readByte();
    }

    @Override // okio.e
    public int readInt() throws EOFException {
        c0(4L);
        return this.a.readInt();
    }

    @Override // okio.e
    public long readLong() throws EOFException {
        c0(8L);
        return this.a.readLong();
    }

    @Override // okio.e
    public short readShort() throws EOFException {
        c0(2L);
        return this.a.readShort();
    }

    @Override // okio.e
    public boolean request(long j) {
        c cVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            cVar = this.a;
            if (cVar.b >= j) {
                return true;
            }
        } while (this.b.read(cVar, 8192L) != -1);
        return false;
    }

    @Override // okio.e
    public byte[] s() {
        this.a.M(this.b);
        return this.a.s();
    }

    @Override // okio.e
    public boolean t() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.t() && this.b.read(this.a, 8192L) == -1;
    }

    @Override // okio.s
    public t timeout() {
        return this.b.timeout();
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }

    n(s sVar) {
        if (sVar != null) {
            this.b = sVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // okio.e
    public byte[] S(long j) throws EOFException {
        c0(j);
        return this.a.S(j);
    }

    @Override // okio.e
    public void c0(long j) throws EOFException {
        if (request(j)) {
        } else {
            throw new EOFException();
        }
    }

    @Override // okio.e
    public f k(long j) throws EOFException {
        c0(j);
        return this.a.k(j);
    }

    @Override // okio.e
    public void z(c cVar, long j) throws EOFException {
        try {
            c0(j);
            this.a.z(cVar, j);
        } catch (EOFException e) {
            cVar.M(this.a);
            throw e;
        }
    }

    @Override // okio.e
    public String Q() {
        return D(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        c cVar = this.a;
        if (cVar.b == 0 && this.b.read(cVar, 8192L) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }
}
