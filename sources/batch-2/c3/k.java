package c3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.bumptech.glide.manager.s;
import com.dcs.bean.ExtraData;
import com.dcs.bean.PBException;
import com.dcs.bean.SSLJniException;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k {
    public static final k a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f373b = ud.j.h(new String[]{"googleadservices", "googleapis", "googleanalysis", "googleadmob", "googleMessaging", "umengacs", "aws"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f374c = ud.j.h(new String[]{"log?s=", "rpc?alt=json", "vpkg?asfast=true", "zip?g=true", "log_event"});
    private static final td.f d = td.g.a(a.e);
    private static final td.f e = td.g.a(b.e);

    private k() {
    }

    public final String f() {
        return "";
    }

    static final class a extends l implements ee.a<String> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return cc.c.a().toJson(new ExtraData(false));
        }
    }

    static final class b extends l implements ee.a<String> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return cc.c.a().toJson(new ExtraData(true));
        }
    }

    public final int a() {
        try {
            w2.a aVar = w2.a.a;
            return aVar.a().getPackageManager().getPackageInfo(aVar.a().getPackageName(), 64).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public final String b() {
        Object value = d.getValue();
        kotlin.jvm.internal.k.e(value, "<get-extraData>(...)");
        return (String) value;
    }

    public final List<String> c() {
        return f373b;
    }

    public final List<String> d() {
        return f374c;
    }

    public final String e(List<String> list) {
        kotlin.jvm.internal.k.f(list, "strings");
        return (String) ud.j.L(list, he.c.a);
    }

    public final String g() {
        Object value = e.getValue();
        kotlin.jvm.internal.k.e(value, "<get-tdcExtraData>(...)");
        return (String) value;
    }

    public final boolean h(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        return l(context) || m(context) || i(context) || k(context);
    }

    public final boolean i(Context context) {
        NetworkCapabilities networkCapabilities;
        kotlin.jvm.internal.k.f(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (Build.VERSION.SDK_INT < 23) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
                return networkInfo != null && networkInfo.isConnected();
            }
            Network networkA = s.a(connectivityManager);
            if (networkA == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(networkA)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(0);
        } catch (Exception unused) {
            return true;
        }
    }

    public final boolean j(Throwable th) {
        kotlin.jvm.internal.k.f(th, "t");
        return (th instanceof PBException) || ((th instanceof SSLJniException) && ((SSLJniException) th).getErrCode() == 899);
    }

    @SuppressLint({"MissingPermission"})
    public final boolean k(Context context) {
        NetworkCapabilities networkCapabilities;
        kotlin.jvm.internal.k.f(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (Build.VERSION.SDK_INT < 23) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            }
            Network networkA = s.a(connectivityManager);
            if (networkA == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(networkA)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
        } catch (Exception unused) {
            return true;
        }
    }

    public final boolean l(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        Object systemService = context.getSystemService("connectivity");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
    }

    public final boolean m(Context context) {
        NetworkCapabilities networkCapabilities;
        kotlin.jvm.internal.k.f(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (Build.VERSION.SDK_INT < 23) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                return networkInfo != null && networkInfo.isConnected();
            }
            Network networkA = s.a(connectivityManager);
            if (networkA == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(networkA)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1);
        } catch (Exception unused) {
            return true;
        }
    }
}
