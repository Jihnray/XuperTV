package f5;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class f implements f5.a {
    private static final Charset d = Charset.forName("UTF-8");
    private final File a;
    private final int b;
    private e c;

    class a implements e.d {
        final /* synthetic */ byte[] a;
        final /* synthetic */ int[] b;

        a(byte[] bArr, int[] iArr) {
            this.a = bArr;
            this.b = iArr;
        }

        @Override // f5.e.d
        public void a(InputStream inputStream, int i8) throws IOException {
            try {
                inputStream.read(this.a, this.b[0], i8);
                int[] iArr = this.b;
                iArr[0] = iArr[0] + i8;
            } finally {
                inputStream.close();
            }
        }
    }

    private static class b {
        public final byte[] a;
        public final int b;

        b(byte[] bArr, int i8) {
            this.a = bArr;
            this.b = i8;
        }
    }

    private void f(long j2, String str) {
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i8 = this.b / 4;
            if (str.length() > i8) {
                str = "..." + str.substring(str.length() - i8);
            }
            this.c.g(String.format(Locale.US, "%d %s%n", Long.valueOf(j2), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(d));
            while (!this.c.x() && this.c.j0() > this.b) {
                this.c.Z();
            }
        } catch (IOException e) {
            b5.f.f().e("There was a problem writing to the Crashlytics log.", e);
        }
    }

    private b g() {
        if (!this.a.exists()) {
            return null;
        }
        h();
        e eVar = this.c;
        if (eVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[eVar.j0()];
        try {
            this.c.r(new a(bArr, iArr));
        } catch (IOException e) {
            b5.f.f().e("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.c == null) {
            try {
                this.c = new e(this.a);
            } catch (IOException e) {
                b5.f.f().e("Could not open log file: " + this.a, e);
            }
        }
    }

    @Override // f5.a
    public void a() {
        e5.g.e(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    f(File file, int i8) {
        this.a = file;
        this.b = i8;
    }

    @Override // f5.a
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, d);
        }
        return null;
    }

    @Override // f5.a
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i8 = bVarG.b;
        byte[] bArr = new byte[i8];
        System.arraycopy(bVarG.a, 0, bArr, 0, i8);
        return bArr;
    }

    @Override // f5.a
    public void d() {
        a();
        this.a.delete();
    }

    @Override // f5.a
    public void e(long j2, String str) {
        h();
        f(j2, str);
    }
}
