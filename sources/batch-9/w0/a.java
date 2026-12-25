package w0;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bigbee.bean.ServerTime;
import com.dcs.bean.DomainInfo;
import com.google.gson.Gson;
import d1.b;
import d1.d;
import d1.e;
import g1.f;
import g1.h;
import kotlin.jvm.internal.k;
import okhttp3.Dns;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private final String a = a.class.getSimpleName();

    /* JADX INFO: renamed from: w0.a$a, reason: collision with other inner class name */
    public static final class C0010a implements b {
        C0010a() {
        }

        public void a(d dVar, e1.a aVar) {
            k.f(dVar, "request");
            k.f(aVar, "response");
            g1.a aVar2 = g1.a.a;
            aVar2.k(false);
            if (!aVar.c() || TextUtils.isEmpty(aVar.b())) {
                aVar2.m(SystemClock.elapsedRealtime());
                return;
            }
            try {
                ServerTime serverTime = (ServerTime) new Gson().fromJson(aVar.b(), ServerTime.class);
                if (serverTime != null) {
                    h.a.b(serverTime.getTimestamp());
                    aVar2.m(SystemClock.elapsedRealtime());
                }
            } catch (Exception unused) {
            }
        }

        public void b(d dVar, Exception exc) {
            k.f(dVar, "request");
            k.f(exc, "e");
            g1.a aVar = g1.a.a;
            aVar.k(false);
            aVar.m(SystemClock.elapsedRealtime());
            exc.printStackTrace();
            if (y0.a.d != null) {
                w2.a aVar2 = w2.a.a;
                DomainInfo domainInfo = y0.a.d;
                k.e(domainInfo, "TDC");
                aVar2.v(domainInfo, "key_tdc");
            }
        }
    }

    public final void a(Dns dns, Interceptor interceptor) {
        k.f(dns, "dns");
        f fVar = f.a;
        String str = y0.a.e;
        k.e(str, "URL_HOST_MAIN");
        String str2 = fVar.a(str) ? "http://" : "https://";
        String str3 = str2 + y0.a.e + y0.a.c + y0.a.b;
        String str4 = str2 + y0.a.f + y0.a.c + y0.a.b;
        g1.a.a.k(true);
        c1.a.b.a().d(new d1.a().g(str3, str4).f(e.b).b(dns).e(interceptor).a(new C0010a()));
    }
}
