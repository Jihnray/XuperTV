package gb;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class d {
    protected PrintStream a;

    protected abstract int a();

    protected abstract int b();

    protected abstract void e(OutputStream outputStream, byte[] bArr, int i, int i2);

    protected void g(OutputStream outputStream) {
    }

    protected void h(OutputStream outputStream, int i) {
    }

    protected int j(InputStream inputStream, byte[] bArr) throws IOException {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = inputStream.read();
            if (i2 == -1) {
                return i;
            }
            bArr[i] = (byte) i2;
        }
        return bArr.length;
    }

    public String c(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            d(new ByteArrayInputStream(bArr), byteArrayOutputStream);
            return byteArrayOutputStream.toString("8859_1");
        } catch (Exception unused) {
            throw new Error("CharacterEncoder.encode internal error");
        }
    }

    protected void f(OutputStream outputStream) {
        this.a = new PrintStream(outputStream);
    }

    protected void i(OutputStream outputStream) {
        this.a.println();
    }

    public void d(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[b()];
        f(outputStream);
        while (true) {
            int iJ = j(inputStream, bArr);
            if (iJ == 0) {
                break;
            }
            h(outputStream, iJ);
            int iA = 0;
            while (iA < iJ) {
                if (a() + iA <= iJ) {
                    e(outputStream, bArr, iA, a());
                } else {
                    e(outputStream, bArr, iA, iJ - iA);
                }
                iA += a();
            }
            if (iJ < b()) {
                break;
            } else {
                i(outputStream);
            }
        }
        g(outputStream);
    }
}
