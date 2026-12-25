package wa;

import com.dcs.bean.OtherJniException;
import com.dcs.bean.OwnHttpException;
import com.dcs.bean.PBException;
import com.dcs.bean.SSLJniException;
import core.request.converterFactory.bean.ResultException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.k;
import retrofit2.HttpException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final String a(Throwable th, String str, String str2, String str3) {
        k.f(th, "<this>");
        k.f(str, "httpErrCode");
        k.f(str2, "ukHostErrCode");
        k.f(str3, "ukErrCode");
        if (c(th)) {
            String returnCode = ((ResultException) th).getReturnCode();
            k.e(returnCode, "this as ResultException).returnCode");
            return returnCode;
        }
        if (b(th)) {
            return str3;
        }
        if (d(th)) {
            return str;
        }
        if (e(th)) {
            return "EA9";
        }
        if (th instanceof SSLJniException) {
            return "EA22";
        }
        if (th instanceof OtherJniException) {
            return "EA21";
        }
        if (th instanceof PBException) {
            return w2.a.a.q() ? "EA19_INTERNAL" : "EA19";
        }
        return str3;
    }

    public static final boolean b(Throwable th) {
        k.f(th, "<this>");
        return (th instanceof HttpException) || (th instanceof OwnHttpException);
    }

    public static final boolean c(Throwable th) {
        k.f(th, "<this>");
        return th instanceof ResultException;
    }

    public static final boolean d(Throwable th) {
        k.f(th, "<this>");
        return (th instanceof TimeoutException) || (th instanceof ConnectException) || (th instanceof SocketTimeoutException);
    }

    public static final boolean e(Throwable th) {
        k.f(th, "<this>");
        return th instanceof UnknownHostException;
    }
}
