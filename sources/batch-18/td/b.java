package td;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class b {
    public static void a(Throwable th, Throwable th2) {
        kotlin.jvm.internal.k.f(th, "<this>");
        kotlin.jvm.internal.k.f(th2, "exception");
        if (th != th2) {
            zd.b.a.a(th, th2);
        }
    }

    public static String b(Throwable th) {
        kotlin.jvm.internal.k.f(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        kotlin.jvm.internal.k.e(string, "sw.toString()");
        return string;
    }
}
