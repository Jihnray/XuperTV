package ca;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k {
    public static final k a;
    private static final String b;
    private static boolean c;
    private static String d;

    private k() {
    }

    public final String f(String str) {
        kotlin.jvm.internal.k.f(str, "fileName");
        String strK = av.e.k(a(d), str);
        if (TextUtils.isEmpty(strK)) {
            return null;
        }
        return kd.c.b(strK, k2.a.a.a().o());
    }

    static {
        k kVar = new k();
        a = kVar;
        b = kVar.getClass().getSimpleName();
        d = "Documents";
    }

    public final String a(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        StringBuilder sb = new StringBuilder();
        File externalFilesDir = ua.c.b.a().getExternalFilesDir(str);
        sb.append(externalFilesDir != null ? externalFilesDir.getPath() : null);
        sb.append('/');
        return sb.toString();
    }

    public final String b(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        return ua.c.b.a().getFilesDir().getAbsolutePath() + '/' + str + '/';
    }

    public final String c(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        return Environment.getExternalStorageDirectory().toString() + '/' + str + '/';
    }

    public final String d() {
        return d;
    }

    public final boolean e() {
        return c;
    }

    public final void g(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "fileName");
        kotlin.jvm.internal.k.f(str2, "fileContent");
        try {
            String strD = kd.c.d(str2, k2.a.a.a().o());
            String strA = a(d);
            File file = new File(strA);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(strA + str);
            kotlin.jvm.internal.k.e(strD, "encryptString");
            byte[] bytes = strD.getBytes(me.d.b);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception e) {
            i2.b.c(b, e.toString(), new Object[0]);
        }
    }
}
