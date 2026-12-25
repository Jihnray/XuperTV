package t5;

import java.io.OutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends OutputStream {
    private long a = 0L;

    @Override // java.io.OutputStream
    public void write(int i) {
        this.a++;
    }

    long a() {
        return this.a;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.a += (long) bArr.length;
    }

    b() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
            this.a += (long) i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
