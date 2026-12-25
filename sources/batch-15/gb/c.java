package gb;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c {
    protected abstract int a();

    protected abstract int b();

    protected abstract void c(PushbackInputStream pushbackInputStream, OutputStream outputStream, int i);

    protected void f(PushbackInputStream pushbackInputStream, OutputStream outputStream) {
    }

    protected void g(PushbackInputStream pushbackInputStream, OutputStream outputStream) {
    }

    protected void i(PushbackInputStream pushbackInputStream, OutputStream outputStream) {
    }

    protected int j(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = inputStream.read();
            if (i4 == -1) {
                if (i3 == 0) {
                    return -1;
                }
                return i3;
            }
            bArr[i3 + i] = (byte) i4;
        }
        return i2;
    }

    public void d(InputStream inputStream, OutputStream outputStream) {
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream);
        f(pushbackInputStream, outputStream);
        while (true) {
            try {
                int iH = h(pushbackInputStream, outputStream);
                int iA = 0;
                while (a() + iA < iH) {
                    c(pushbackInputStream, outputStream, a());
                    iA += a();
                }
                if (a() + iA == iH) {
                    c(pushbackInputStream, outputStream, a());
                } else {
                    c(pushbackInputStream, outputStream, iH - iA);
                }
                i(pushbackInputStream, outputStream);
            } catch (b unused) {
                g(pushbackInputStream, outputStream);
                return;
            }
        }
    }

    public byte[] e(String str) {
        byte[] bArr = new byte[str.length()];
        str.getBytes(0, str.length(), bArr, 0);
        InputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        d(byteArrayInputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    protected int h(PushbackInputStream pushbackInputStream, OutputStream outputStream) {
        return b();
    }
}
