package ta;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d {
    /* JADX WARN: Code duplicated, block: B:31:0x008a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Process] */
    public static String a(String str, String str2) throws Throwable {
        Throwable th;
        LineNumberReader lineNumberReader;
        IOException e;
        ?? r2 = 0;
        try {
            try {
                str = Runtime.getRuntime().exec("getprop " + ((String) str));
                try {
                    lineNumberReader = new LineNumberReader(new InputStreamReader(str.getInputStream()));
                    try {
                        String line = lineNumberReader.readLine();
                        if (line == null || TextUtils.isEmpty(line)) {
                            str.destroy();
                            a.a(lineNumberReader);
                            return str2;
                        }
                        str.destroy();
                        a.a(lineNumberReader);
                        return line;
                    } catch (IOException e2) {
                        e = e2;
                        b.c("PropUtil", "Exception in getProp and exception info is " + e.getLocalizedMessage());
                        if (str != 0) {
                            str.destroy();
                        }
                        a.a(lineNumberReader);
                        return str2;
                    }
                } catch (IOException e3) {
                    lineNumberReader = null;
                    e = e3;
                } catch (Throwable th2) {
                    th = th2;
                    r2 = str;
                    if (r2 != 0) {
                        r2.destroy();
                    }
                    a.a(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e4) {
            lineNumberReader = null;
            e = e4;
            str = 0;
        } catch (Throwable th4) {
            th = th4;
            if (r2 != 0) {
                r2.destroy();
            }
            a.a(null);
            throw th;
        }
    }
}
