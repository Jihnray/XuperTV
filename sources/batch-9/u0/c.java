package u0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    public static final c a = new c();

    private c() {
    }

    public final boolean a(InputStream inputStream, File file) {
        k.f(inputStream, "ins");
        k.f(file, "file");
        return e(inputStream, file, 8192);
    }

    public final void b(File file) {
        k.f(file, "file");
        if (file.exists()) {
            file.delete();
        }
    }

    public final void c(String str) {
        k.f(str, "filePath");
        b(new File(str));
    }

    public final void d(String str) throws IOException {
        k.f(str, "filePath");
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    public final boolean e(InputStream inputStream, File file, int i) {
        m0.f fVar;
        k.f(inputStream, "ins");
        k.f(file, "file");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[i];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    fileOutputStream.flush();
                    return true;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } finally {
            fVar = m0.f.a;
            fVar.a(inputStream);
            fVar.a(fileOutputStream);
        }
    }
}
