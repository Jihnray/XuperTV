package okio;

import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    o a;
    long b;

    class a extends OutputStream {
        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            c.this.u((byte) i);
        }

        a() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            c.this.K(bArr, i, i2);
        }
    }

    class b extends InputStream {
        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.b > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.b, 2147483647L);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return c.this.Y(bArr, i, i2);
        }

        public String toString() {
            return c.this + ".inputStream()";
        }
    }

    /* JADX INFO: renamed from: okio.c$c, reason: collision with other inner class name */
    public static final class C0010c implements Closeable {
        public c a;
        public boolean b;
        private o c;
        public byte[] e;
        public long d = -1L;
        public int f = -1;
        public int g = -1;

        public final int a() {
            long j = this.d;
            if (j != this.a.b) {
                return j == -1 ? b(0L) : b(j + ((long) (this.g - this.f)));
            }
            throw new IllegalStateException();
        }

        public final int b(long j) {
            if (j >= -1) {
                c cVar = this.a;
                long j2 = cVar.b;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.c = null;
                        this.d = j;
                        this.e = null;
                        this.f = -1;
                        this.g = -1;
                        return -1;
                    }
                    o oVar = cVar.a;
                    o oVarC = this.c;
                    long j3 = 0;
                    if (oVarC != null) {
                        long j4 = this.d - ((long) (this.f - oVarC.b));
                        if (j4 > j) {
                            j2 = j4;
                            oVarC = oVar;
                            oVar = oVarC;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        oVarC = oVar;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            int i = oVarC.c;
                            int i2 = oVarC.b;
                            if (j < ((long) (i - i2)) + j3) {
                                break;
                            }
                            j3 += (long) (i - i2);
                            oVarC = oVarC.f;
                        }
                    } else {
                        while (j2 > j) {
                            oVar = oVar.g;
                            j2 -= (long) (oVar.c - oVar.b);
                        }
                        oVarC = oVar;
                        j3 = j2;
                    }
                    if (this.b && oVarC.d) {
                        o oVarF = oVarC.f();
                        c cVar2 = this.a;
                        if (cVar2.a == oVarC) {
                            cVar2.a = oVarF;
                        }
                        oVarC = oVarC.c(oVarF);
                        oVarC.g.b();
                    }
                    this.c = oVarC;
                    this.d = j;
                    this.e = oVarC.a;
                    int i3 = oVarC.b + ((int) (j - j3));
                    this.f = i3;
                    int i4 = oVarC.c;
                    this.g = i4;
                    return i4 - i3;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.a.b)));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.a = null;
            this.c = null;
            this.d = -1L;
            this.e = null;
            this.f = -1;
            this.g = -1;
        }
    }

    @Override // okio.e
    public boolean H(long j, f fVar) {
        return V(j, fVar, 0, fVar.v());
    }

    public int Y(byte[] bArr, int i, int i2) {
        u.b(bArr.length, i, i2);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, oVar.c - oVar.b);
        System.arraycopy(oVar.a, oVar.b, bArr, i, iMin);
        int i3 = oVar.b + iMin;
        oVar.b = i3;
        this.b -= (long) iMin;
        if (i3 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.e, okio.d
    public c e() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.b;
        if (j != cVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i = oVar.b;
        int i2 = oVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(oVar.c - i, oVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (oVar.a[i] != oVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == oVar.c) {
                oVar = oVar.f;
                i = oVar.b;
            }
            if (i2 == oVar2.c) {
                oVar2 = oVar2.f;
                i2 = oVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // okio.d, okio.r, java.io.Flushable
    public void flush() {
    }

    @Override // okio.d
    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public c A() {
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // okio.d
    public d l() {
        return this;
    }

    public long n(byte b2, long j, long j2) {
        o oVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.b;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (oVar = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                oVar = oVar.g;
                j4 -= (long) (oVar.c - oVar.b);
            }
        } else {
            while (true) {
                long j6 = ((long) (oVar.c - oVar.b)) + j3;
                if (j6 >= j) {
                    break;
                }
                oVar = oVar.f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = oVar.a;
            int iMin = (int) Math.min(oVar.c, (((long) oVar.b) + j5) - j4);
            for (int i = (int) ((((long) oVar.b) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - oVar.b)) + j4;
                }
            }
            j4 += (long) (oVar.c - oVar.b);
            oVar = oVar.f;
            j7 = j4;
        }
        return -1L;
    }

    o p0(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        o oVar = this.a;
        if (oVar != null) {
            o oVar2 = oVar.g;
            return (oVar2.c + i > 8192 || !oVar2.e) ? oVar2.c(p.b()) : oVar2;
        }
        o oVarB = p.b();
        this.a = oVarB;
        oVarB.g = oVarB;
        oVarB.f = oVarB;
        return oVarB;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), oVar.c - oVar.b);
        byteBuffer.put(oVar.a, oVar.b, iMin);
        int i = oVar.b + iMin;
        oVar.b = i;
        this.b -= (long) iMin;
        if (i == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // okio.e
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iY = Y(bArr, i, bArr.length - i);
            if (iY == -1) {
                throw new EOFException();
            }
            i += iY;
        }
    }

    @Override // okio.d
    /* JADX INFO: renamed from: t0, reason: from bridge method before code generation */
    public c u(int i) {
        o oVarP0 = p0(1);
        byte[] bArr = oVarP0.a;
        int i2 = oVarP0.c;
        oVarP0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // okio.d
    /* JADX INFO: renamed from: w0, reason: from bridge method before code generation */
    public c o(int i) {
        o oVarP0 = p0(4);
        byte[] bArr = oVarP0.a;
        int i2 = oVarP0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        oVarP0.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            o oVarP0 = p0(1);
            int iMin = Math.min(i, 8192 - oVarP0.c);
            byteBuffer.get(oVarP0.a, oVarP0.c, iMin);
            i -= iMin;
            oVarP0.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.d
    /* JADX INFO: renamed from: y0, reason: from bridge method before code generation */
    public c m(int i) {
        o oVarP0 = p0(2);
        byte[] bArr = oVarP0.a;
        int i2 = oVarP0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        oVarP0.c = i3 + 1;
        this.b += 2;
        return this;
    }

    @Override // okio.e
    public long B() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i = 0;
        long j = -7;
        boolean z = false;
        long j2 = 0;
        boolean z2 = false;
        do {
            o oVar = this.a;
            byte[] bArr = oVar.a;
            int i2 = oVar.b;
            int i3 = oVar.c;
            while (i2 < i3) {
                byte b2 = bArr[i2];
                if (b2 >= 48 && b2 <= 57) {
                    int i4 = 48 - b2;
                    if (j2 < -922337203685477580L || (j2 == -922337203685477580L && i4 < j)) {
                        c cVarU = new c().d0(j2).u(b2);
                        if (!z) {
                            cVarU.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + cVarU.i0());
                    }
                    j2 = (j2 * 10) + ((long) i4);
                } else {
                    if (b2 != 45 || i != 0) {
                        if (i != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b2));
                    }
                    j--;
                    z = true;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i2;
            }
            if (z2) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i;
        return z ? j2 : -j2;
    }

    public long C(f fVar, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        o oVar = this.a;
        if (oVar == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                oVar = oVar.g;
                j3 -= (long) (oVar.c - oVar.b);
            }
        } else {
            while (true) {
                long j4 = ((long) (oVar.c - oVar.b)) + j2;
                if (j4 >= j) {
                    break;
                }
                oVar = oVar.f;
                j2 = j4;
            }
            j3 = j2;
        }
        if (fVar.v() == 2) {
            byte bM = fVar.m(0);
            byte bM2 = fVar.m(1);
            while (j3 < this.b) {
                byte[] bArr = oVar.a;
                i = (int) ((((long) oVar.b) + j) - j3);
                int i3 = oVar.c;
                while (i < i3) {
                    byte b2 = bArr[i];
                    if (b2 == bM || b2 == bM2) {
                        i2 = oVar.b;
                        return ((long) (i - i2)) + j3;
                    }
                    i++;
                }
                j3 += (long) (oVar.c - oVar.b);
                oVar = oVar.f;
                j = j3;
            }
            return -1L;
        }
        byte[] bArrO = fVar.o();
        while (j3 < this.b) {
            byte[] bArr2 = oVar.a;
            i = (int) ((((long) oVar.b) + j) - j3);
            int i4 = oVar.c;
            while (i < i4) {
                byte b3 = bArr2[i];
                for (byte b4 : bArrO) {
                    if (b3 == b4) {
                        i2 = oVar.b;
                        return ((long) (i - i2)) + j3;
                    }
                }
                i++;
            }
            j3 += (long) (oVar.c - oVar.b);
            oVar = oVar.f;
            j = j3;
        }
        return -1L;
    }

    public c C0(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                o oVarP0 = p0(1);
                byte[] bArr = oVarP0.a;
                int i3 = oVarP0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = oVarP0.c;
                int i6 = (i3 + i4) - i5;
                oVarP0.c = i5 + i6;
                this.b += (long) i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    u((cCharAt >> 6) | 192);
                    u((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    u((cCharAt >> '\f') | 224);
                    u(((cCharAt >> 6) & 63) | 128);
                    u((cCharAt & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        u(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        u((i8 >> 18) | 240);
                        u(((i8 >> 12) & 63) | 128);
                        u(((i8 >> 6) & 63) | 128);
                        u((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // okio.e
    public String D(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jN = n((byte) 10, 0L, j2);
        if (jN != -1) {
            return l0(jN);
        }
        if (j2 < m0() && j(j2 - 1) == 13 && j(j2) == 10) {
            return l0(j2);
        }
        c cVar = new c();
        d(cVar, 0L, Math.min(32L, m0()));
        throw new EOFException("\\n not found: limit=" + Math.min(m0(), j) + " content=" + cVar.a0().n() + (char) 8230);
    }

    public c D0(int i) {
        if (i < 128) {
            u(i);
        } else if (i < 2048) {
            u((i >> 6) | 192);
            u((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                u((i >> 12) | 224);
                u(((i >> 6) & 63) | 128);
                u((i & 63) | 128);
            } else {
                u(63);
            }
        } else {
            if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
            }
            u((i >> 18) | 240);
            u(((i >> 12) & 63) | 128);
            u(((i >> 6) & 63) | 128);
            u((i & 63) | 128);
        }
        return this;
    }

    @Override // okio.e
    public String I(Charset charset) {
        try {
            return h0(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.d
    public long M(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = sVar.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public OutputStream O() {
        return new a();
    }

    @Override // okio.e
    public byte[] S(long j) throws EOFException {
        u.b(this.b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    public boolean V(long j, f fVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.b - j < i2 || fVar.v() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (j(((long) i3) + j) != fVar.m(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.e
    public long X(r rVar) {
        long j = this.b;
        if (j > 0) {
            rVar.write(this, j);
        }
        return j;
    }

    public final C0010c Z(C0010c c0010c) {
        if (c0010c.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        c0010c.a = this;
        c0010c.b = true;
        return c0010c;
    }

    public final void a() {
        try {
            f(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public f a0() {
        return new f(s());
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public c clone() {
        c cVar = new c();
        if (this.b == 0) {
            return cVar;
        }
        o oVarD = this.a.d();
        cVar.a = oVarD;
        oVarD.g = oVarD;
        oVarD.f = oVarD;
        o oVar = this.a;
        while (true) {
            oVar = oVar.f;
            if (oVar == this.a) {
                cVar.b = this.b;
                return cVar;
            }
            cVar.a.g.c(oVar.d());
        }
    }

    public final long c() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        o oVar = this.a.g;
        int i = oVar.c;
        return (i >= 8192 || !oVar.e) ? j : j - ((long) (i - oVar.b));
    }

    @Override // okio.e
    public void c0(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    public final c d(c cVar, long j, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        u.b(this.b, j, j2);
        if (j2 == 0) {
            return this;
        }
        cVar.b += j2;
        o oVar = this.a;
        while (true) {
            int i = oVar.c;
            int i2 = oVar.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            oVar = oVar.f;
        }
        while (j2 > 0) {
            o oVarD = oVar.d();
            int i3 = (int) (((long) oVarD.b) + j);
            oVarD.b = i3;
            oVarD.c = Math.min(i3 + ((int) j2), oVarD.c);
            o oVar2 = cVar.a;
            if (oVar2 == null) {
                oVarD.g = oVarD;
                oVarD.f = oVarD;
                cVar.a = oVarD;
            } else {
                oVar2.g.c(oVarD);
            }
            j2 -= (long) (oVarD.c - oVarD.b);
            oVar = oVar.f;
            j = 0;
        }
        return this;
    }

    @Override // okio.e
    public long e0(byte b2) {
        return n(b2, 0L, Long.MAX_VALUE);
    }

    @Override // okio.e
    public void f(long j) throws EOFException {
        while (j > 0) {
            o oVar = this.a;
            if (oVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, oVar.c - oVar.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            o oVar2 = this.a;
            int i = oVar2.b + iMin;
            oVar2.b = i;
            if (i == oVar2.c) {
                this.a = oVar2.b();
                p.a(oVar2);
            }
        }
    }

    @Override // okio.e
    public long f0() {
        int i;
        int i2;
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i3 = 0;
        long j = 0;
        boolean z = false;
        do {
            o oVar = this.a;
            byte[] bArr = oVar.a;
            int i4 = oVar.b;
            int i5 = oVar.c;
            while (i4 < i5) {
                byte b2 = bArr[i4];
                if (b2 < 48 || b2 > 57) {
                    if (b2 >= 97 && b2 <= 102) {
                        i = b2 - 97;
                    } else {
                        if (b2 < 65 || b2 > 70) {
                            if (i3 != 0) {
                                z = true;
                                break;
                            }
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b2));
                        }
                        i = b2 - 65;
                    }
                    i2 = i + 10;
                } else {
                    i2 = b2 - 48;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new c().N(j).u(b2).i0());
                }
                j = (j << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i4;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i3;
        return j;
    }

    @Override // okio.e
    public InputStream g0() {
        return new b();
    }

    public String h0(long j, Charset charset) {
        u.b(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return BuildConfig.FLAVOR;
        }
        o oVar = this.a;
        int i = oVar.b;
        if (((long) i) + j > oVar.c) {
            return new String(S(j), charset);
        }
        String str = new String(oVar.a, i, (int) j, charset);
        int i2 = (int) (((long) oVar.b) + j);
        oVar.b = i2;
        this.b -= j;
        if (i2 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return str;
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oVar.c;
            for (int i3 = oVar.b; i3 < i2; i3++) {
                i = (i * 31) + oVar.a[i3];
            }
            oVar = oVar.f;
        } while (oVar != this.a);
        return i;
    }

    public String i0() {
        try {
            return h0(this.b, u.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final byte j(long j) {
        int i;
        u.b(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j <= j) {
            long j3 = j - j2;
            o oVar = this.a;
            do {
                oVar = oVar.g;
                int i2 = oVar.c;
                i = oVar.b;
                j3 += (long) (i2 - i);
            } while (j3 < 0);
            return oVar.a[i + ((int) j3)];
        }
        o oVar2 = this.a;
        while (true) {
            int i3 = oVar2.c;
            int i4 = oVar2.b;
            long j4 = i3 - i4;
            if (j < j4) {
                return oVar2.a[i4 + ((int) j)];
            }
            j -= j4;
            oVar2 = oVar2.f;
        }
    }

    public String j0(long j) {
        return h0(j, u.a);
    }

    @Override // okio.e
    public f k(long j) {
        return new f(S(j));
    }

    public int k0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            throw new EOFException();
        }
        byte bJ = j(0L);
        if ((bJ & 128) == 0) {
            i = bJ & 127;
            i2 = 1;
            i3 = 0;
        } else if ((bJ & 224) == 192) {
            i = bJ & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bJ & 240) == 224) {
            i = bJ & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bJ & 248) != 240) {
                f(1L);
                return 65533;
            }
            i = bJ & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.b < j) {
            throw new EOFException("size < " + i2 + ": " + this.b + " (to read code point prefixed 0x" + Integer.toHexString(bJ) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bJ2 = j(j2);
            if ((bJ2 & 192) != 128) {
                f(j2);
                return 65533;
            }
            i = (i << 6) | (bJ2 & 63);
        }
        f(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    String l0(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (j(j2) == 13) {
                String strJ0 = j0(j2);
                f(2L);
                return strJ0;
            }
        }
        String strJ1 = j0(j);
        f(1L);
        return strJ1;
    }

    public final long m0() {
        return this.b;
    }

    public final f n0() {
        long j = this.b;
        if (j <= 2147483647L) {
            return o0((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }

    public final f o0(int i) {
        return i == 0 ? f.e : new q(this, i);
    }

    public long q(f fVar) {
        return C(fVar, 0L);
    }

    @Override // okio.d
    /* JADX INFO: renamed from: q0, reason: from bridge method before code generation */
    public c U(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        fVar.B(this);
        return this;
    }

    @Override // okio.d
    /* JADX INFO: renamed from: r0, reason: from bridge method before code generation */
    public c T(byte[] bArr) {
        if (bArr != null) {
            return K(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.e
    public byte readByte() {
        long j = this.b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        int i3 = i + 1;
        byte b2 = oVar.a[i];
        this.b = j - 1;
        if (i3 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i3;
        }
        return b2;
    }

    @Override // okio.e
    public int readInt() {
        long j = this.b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b = j - 4;
        if (i8 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i8;
        }
        return i9;
    }

    @Override // okio.e
    public long readLong() {
        long j = this.b;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        long j2 = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        long j3 = ((((long) bArr[i3]) & 255) << 48) | j2;
        int i5 = i4 + 1;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 32) | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 8);
        int i10 = i9 + 1;
        long j8 = j7 | (((long) bArr[i9]) & 255);
        this.b = j - 8;
        if (i10 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i10;
        }
        return j8;
    }

    @Override // okio.e
    public short readShort() {
        long j = this.b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.b = j - 2;
        if (i4 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i4;
        }
        return (short) i5;
    }

    @Override // okio.e
    public boolean request(long j) {
        return this.b >= j;
    }

    @Override // okio.e
    public byte[] s() {
        try {
            return S(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.d
    /* JADX INFO: renamed from: s0, reason: from bridge method before code generation */
    public c K(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        u.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            o oVarP0 = p0(1);
            int iMin = Math.min(i3 - i, 8192 - oVarP0.c);
            System.arraycopy(bArr, i, oVarP0.a, oVarP0.c, iMin);
            i += iMin;
            oVarP0.c += iMin;
        }
        this.b += j;
        return this;
    }

    @Override // okio.e
    public boolean t() {
        return this.b == 0;
    }

    @Override // okio.s
    public t timeout() {
        return t.NONE;
    }

    @Override // okio.d
    /* JADX INFO: renamed from: u0, reason: from bridge method before code generation */
    public c d0(long j) {
        boolean z;
        if (j == 0) {
            return u(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return G("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        o oVarP0 = p0(i);
        byte[] bArr = oVarP0.a;
        int i2 = oVarP0.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        oVarP0.c += i;
        this.b += (long) i;
        return this;
    }

    @Override // okio.d
    /* JADX INFO: renamed from: v0, reason: from bridge method before code generation */
    public c N(long j) {
        if (j == 0) {
            return u(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o oVarP0 = p0(iNumberOfTrailingZeros);
        byte[] bArr = oVarP0.a;
        int i = oVarP0.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        oVarP0.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    public c x0(long j) {
        o oVarP0 = p0(8);
        byte[] bArr = oVarP0.a;
        int i = oVarP0.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        oVarP0.c = i8 + 1;
        this.b += 8;
        return this;
    }

    @Override // okio.e
    public void z(c cVar, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            cVar.write(this, j);
        } else {
            cVar.write(this, j2);
            throw new EOFException();
        }
    }

    public c z0(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 <= str.length()) {
            if (charset == null) {
                throw new IllegalArgumentException("charset == null");
            }
            if (charset.equals(u.a)) {
                return C0(str, i, i2);
            }
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return K(bytes, 0, bytes.length);
        }
        throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
    }

    public c A0(String str, Charset charset) {
        return z0(str, 0, str.length(), charset);
    }

    @Override // okio.d
    /* JADX INFO: renamed from: B0, reason: from bridge method before code generation */
    public c G(String str) {
        return C0(str, 0, str.length());
    }

    @Override // okio.e
    public int R() {
        return u.c(readInt());
    }

    @Override // okio.e
    public short W() {
        return u.d(readShort());
    }

    public String toString() {
        return n0().toString();
    }

    @Override // okio.e
    public String Q() {
        return D(Long.MAX_VALUE);
    }

    @Override // okio.r
    public void write(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar != this) {
            u.b(cVar.b, 0L, j);
            while (j > 0) {
                o oVar = cVar.a;
                if (j < oVar.c - oVar.b) {
                    o oVar2 = this.a;
                    o oVar3 = oVar2 != null ? oVar2.g : null;
                    if (oVar3 != null && oVar3.e) {
                        if ((((long) oVar3.c) + j) - ((long) (oVar3.d ? 0 : oVar3.b)) <= 8192) {
                            oVar.g(oVar3, (int) j);
                            cVar.b -= j;
                            this.b += j;
                            return;
                        }
                    }
                    cVar.a = oVar.e((int) j);
                }
                o oVar4 = cVar.a;
                long j2 = oVar4.c - oVar4.b;
                cVar.a = oVar4.b();
                o oVar5 = this.a;
                if (oVar5 == null) {
                    this.a = oVar4;
                    oVar4.g = oVar4;
                    oVar4.f = oVar4;
                } else {
                    oVar5.g.c(oVar4).a();
                }
                cVar.b -= j2;
                this.b += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // okio.s
    public long read(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j2 = this.b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.write(this, j);
            return j;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }
}
