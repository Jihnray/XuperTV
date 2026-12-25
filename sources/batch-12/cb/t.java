package cb;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.dcs.bean.OwnHttpException;
import com.dcs.bean.PBException;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t extends j<va.q> {
    private final String b;

    public static final class a extends ya.a<String> {
        final /* synthetic */ String c;
        final /* synthetic */ int d;

        a(String str, int i) {
            this.c = str;
            this.d = i;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(String str) {
            kotlin.jvm.internal.k.f(str, "t");
            super.onNext(str);
            ab.a aVar = ab.a.a;
            w2.a aVar2 = w2.a.a;
            aVar.j(String.valueOf(aVar2.k()));
            t.this.c();
            z0.h.q.a().i(aVar2.k());
            l2.a.a.c(ua.c.b.a(), "dcs_realtime", Long.valueOf(SystemClock.elapsedRealtime()));
            if (str.length() == 0) {
                t.this.a().r4("");
                return;
            }
            String strB = gf.b.b(str);
            if (TextUtils.isEmpty(strB)) {
                strB = "unknown";
            }
            va.q qVarA = t.this.a();
            String str2 = this.c;
            kotlin.jvm.internal.k.e(strB, "code");
            qVarA.d5(str2, strB, str, this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            z0.h.q.a().i(w2.a.a.k());
            l2.a.a.c(ua.c.b.a(), "dcs_realtime", Long.valueOf(SystemClock.elapsedRealtime()));
            String strA = wa.a.a(th, "EA7", "EA9", "500");
            if ((th instanceof OwnHttpException) && ((OwnHttpException) th).code() == 401) {
                strA = "DCS0001";
            } else if (th instanceof PBException) {
                strA = b3.e.c.a().h() ? "EA19_INTERNAL" : "EA19";
            }
            t.this.a().r4(strA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(va.q qVar) {
        super(qVar);
        kotlin.jvm.internal.k.f(qVar, "view");
        this.b = t.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        long jCurrentTimeMillis = System.currentTimeMillis() + ((long) (wa.b.h(eb.d0.a.c()) * (-1)));
        ab.a aVar = ab.a.a;
        aVar.n(Math.abs(wa.b.i(aVar.b()) - jCurrentTimeMillis));
    }

    public final void d(String str, String str2, int i) {
        kotlin.jvm.internal.k.f(str, "authVersion");
        kotlin.jvm.internal.k.f(str2, "authCode");
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        Context contextA = aVar2.a();
        m2.h hVar = m2.h.a;
        String str3 = (String) aVar.a(contextA, hVar.n(), "");
        String str4 = (String) aVar.a(aVar2.a(), hVar.o(), "");
        String strJ = k2.a.a.a().j(aVar2.a());
        b3.e eVarA = b3.e.c.a();
        String strV = eb.e0.a.v();
        String str5 = Build.VERSION.RELEASE;
        String strD = eb.f0.d();
        kotlin.jvm.internal.k.e(strD, "getLocalMac()");
        Observable observableSubscribeOn = eVarA.i(strV, str2, str, strJ, str5, strD, str3, str4).subscribeOn(Schedulers.io());
        kotlin.jvm.internal.k.e(observableSubscribeOn, "ApiServiceProxy.get().n1…scribeOn(Schedulers.io())");
        wa.b.a(observableSubscribeOn, a().N3()).subscribe(new a(str, i));
    }
}
