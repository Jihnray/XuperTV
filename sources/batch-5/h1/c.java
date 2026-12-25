package h1;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class c implements Closeable {
    private final InputStream a;
    private final Charset b;
    private byte[] c;
    private int d;
    private int e;

    class a extends ByteArrayOutputStream {
        a(int i8) {
            super(i8);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i8 = ((ByteArrayOutputStream) this).count;
            if (i8 > 0 && ((ByteArrayOutputStream) this).buf[i8 - 1] == 13) {
                i8--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i8, c.this.b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public c(InputStream inputStream, int i8, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(d.a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.a = inputStream;
        this.b = charset;
        this.c = new byte[i8];
    }

    private void b() throws IOException {
        InputStream inputStream = this.a;
        byte[] bArr = this.c;
        int i8 = inputStream.read(bArr, 0, bArr.length);
        if (i8 == -1) {
            throw new EOFException();
        }
        this.d = 0;
        this.e = i8;
    }

    public boolean c() {
        return this.e == -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.a) {
            if (this.c != null) {
                this.c = null;
                this.a.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002b */
    public String d() {
        int i8;
        byte[] bArr;
        int i9;
        synchronized (this.a) {
            if (this.c == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.d >= this.e) {
                b();
            }
            for (int i10 = this.d; i10 != this.e; i10++) {
                byte[] bArr2 = this.c;
                if (bArr2[i10] == 10) {
                    int i11 = this.d;
                    if (i10 != i11) {
                        i9 = i10 - 1;
                        if (bArr2[i9] != 13) {
                            i9 = i10;
                        }
                    } else {
                        i9 = i10;
                    }
                    String str = new String(bArr2, i11, i9 - i11, this.b.name());
                    this.d = i10 + 1;
                    return str;
                }
            }
            a aVar = new a((this.e - this.d) + 80);
            loop1: while (true) {
                byte[] bArr3 = this.c;
                int i12 = this.d;
                aVar.write(bArr3, i12, this.e - i12);
                this.e = -1;
                b();
                i8 = this.d;
                while (i8 != this.e) {
                    bArr = this.c;
                    if (bArr[i8] == 10) {
                        break loop1;
                    }
                    i8++;
                }
            }
            int i13 = this.d;
            if (i8 != i13) {
                aVar.write(bArr, i13, i8 - i13);
            }
            this.d = i8 + 1;
            return aVar.toString();
        }
    }
}
