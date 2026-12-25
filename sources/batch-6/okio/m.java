package okio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m implements d {
    public final c a = new c();
    public final r b;
    boolean c;

    @Override // okio.r
    public void write(c cVar, long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(cVar, j);
        A();
    }

    @Override // okio.d
    public d A() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jC = this.a.c();
        if (jC > 0) {
            this.b.write(this.a, jC);
        }
        return this;
    }

    @Override // okio.d
    public d G(String str) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.G(str);
        return A();
    }

    @Override // okio.d
    public d K(byte[] bArr, int i, int i2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.K(bArr, i, i2);
        return A();
    }

    @Override // okio.d
    public long M(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = sVar.read(this.a, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            A();
        }
    }

    @Override // okio.d
    public d N(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.N(j);
        return A();
    }

    @Override // okio.d
    public d T(byte[] bArr) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.T(bArr);
        return A();
    }

    @Override // okio.d
    public d U(f fVar) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.U(fVar);
        return A();
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.c) {
            return;
        }
        c cVar = this.a;
        long j = cVar.b;
        if (j > 0) {
            this.b.write(cVar, j);
        }
        Throwable th = null;
        try {
            this.b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th != null) {
            u.e(th);
        }
    }

    @Override // okio.d
    public d d0(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.d0(j);
        return A();
    }

    @Override // okio.d
    public c e() {
        return this.a;
    }

    @Override // okio.d, okio.r, java.io.Flushable
    public void flush() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        c cVar = this.a;
        long j = cVar.b;
        if (j > 0) {
            this.b.write(cVar, j);
        }
        this.b.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // okio.d
    public d l() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jM0 = this.a.m0();
        if (jM0 > 0) {
            this.b.write(this.a, jM0);
        }
        return this;
    }

    @Override // okio.d
    public d m(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.m(i);
        return A();
    }

    @Override // okio.d
    public d o(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.o(i);
        return A();
    }

    @Override // okio.r
    public t timeout() {
        return this.b.timeout();
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override // okio.d
    public d u(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.u(i);
        return A();
    }

    m(r rVar) {
        if (rVar != null) {
            this.b = rVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (!this.c) {
            int iWrite = this.a.write(byteBuffer);
            A();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }
}
