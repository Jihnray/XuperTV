package y8;

import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLException;
import retrofit2.HttpException;
import w8.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private static b a;

    private static int a(Throwable th) {
        if (th instanceof HttpException) {
            return ((HttpException) th).a();
        }
        if (th instanceof TimeoutException) {
            return 50010;
        }
        if (th instanceof ConnectException) {
            return 50011;
        }
        if (th instanceof SocketTimeoutException) {
            return 50012;
        }
        if (th instanceof SSLException) {
            return 50013;
        }
        return th instanceof UnknownHostException ? 50014 : 50015;
    }

    public static void b(String str, Throwable th) {
        if (a == null) {
            return;
        }
        int iB = 50015;
        if (th instanceof e7.a) {
            e7.a aVar = (e7.a) th;
            if (aVar.a() == 3 || aVar.a() == 8) {
                iB = aVar.b();
            } else {
                Throwable cause = aVar.getCause();
                if (cause != null) {
                    iB = a(cause);
                }
            }
        }
        a.c(str, String.valueOf(iB));
    }

    public static void c(String str, long j, int i, String str2, long j2, String str3) {
        b bVar = a;
        if (bVar == null) {
            return;
        }
        bVar.b(str, j, i, str2, j2, str3);
    }

    public static void d(String str, long j, String str2) {
        b bVar = a;
        if (bVar == null) {
            return;
        }
        bVar.a(str, j, str2);
    }

    public static void e(String str, Throwable th) {
        b bVar = a;
        if (bVar == null) {
            return;
        }
        bVar.d(str, String.valueOf(a(th)));
    }

    public static void f(b bVar) {
        a = bVar;
    }
}
