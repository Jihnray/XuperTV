package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j implements s {
    private final e b;
    private final Inflater c;
    private final k d;
    private int a = 0;
    private final CRC32 e = new CRC32();

    private void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    private void b() throws IOException {
        this.b.c0(10L);
        byte bJ = this.b.e().j(3L);
        boolean z = ((bJ >> 1) & 1) == 1;
        if (z) {
            d(this.b.e(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.b.readShort());
        this.b.f(8L);
        if (((bJ >> 2) & 1) == 1) {
            this.b.c0(2L);
            if (z) {
                d(this.b.e(), 0L, 2L);
            }
            long jW = this.b.e().W();
            this.b.c0(jW);
            if (z) {
                d(this.b.e(), 0L, jW);
            }
            this.b.f(jW);
        }
        if (((bJ >> 3) & 1) == 1) {
            long jE0 = this.b.e0((byte) 0);
            if (jE0 == -1) {
                throw new EOFException();
            }
            if (z) {
                d(this.b.e(), 0L, jE0 + 1);
            }
            this.b.f(jE0 + 1);
        }
        if (((bJ >> 4) & 1) == 1) {
            long jE1 = this.b.e0((byte) 0);
            if (jE1 == -1) {
                throw new EOFException();
            }
            if (z) {
                d(this.b.e(), 0L, jE1 + 1);
            }
            this.b.f(jE1 + 1);
        }
        if (z) {
            a("FHCRC", this.b.W(), (short) this.e.getValue());
            this.e.reset();
        }
    }

    private void c() throws IOException {
        a("CRC", this.b.R(), (int) this.e.getValue());
        a("ISIZE", this.b.R(), (int) this.c.getBytesWritten());
    }

    private void d(c cVar, long j, long j2) {
        o oVar = cVar.a;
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
            int i3 = (int) (((long) oVar.b) + j);
            int iMin = (int) Math.min(oVar.c - i3, j2);
            this.e.update(oVar.a, i3, iMin);
            j2 -= (long) iMin;
            oVar = oVar.f;
            j = 0;
        }
    }

    @Override // okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.close();
    }

    @Override // okio.s
    public long read(c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.a == 0) {
            b();
            this.a = 1;
        }
        if (this.a == 1) {
            long j2 = cVar.b;
            long j3 = this.d.read(cVar, j);
            if (j3 != -1) {
                d(cVar, j2, j3);
                return j3;
            }
            this.a = 2;
        }
        if (this.a == 2) {
            c();
            this.a = 3;
            if (!this.b.t()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.s
    public t timeout() {
        return this.b.timeout();
    }

    public j(s sVar) {
        if (sVar != null) {
            Inflater inflater = new Inflater(true);
            this.c = inflater;
            e eVarD = l.d(sVar);
            this.b = eVarD;
            this.d = new k(eVarD, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }
}
