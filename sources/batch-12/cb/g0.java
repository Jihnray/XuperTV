package cb;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import com.dcs.bean.OwnHttpException;
import com.dcs.bean.PBException;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g0 extends j<va.b0> {
    private final String b;
    private final a c;

    public static final class a implements va.q {
        final /* synthetic */ va.b0 a;
        final /* synthetic */ g0 b;

        a(va.b0 b0Var, g0 g0Var) {
            this.a = b0Var;
            this.b = g0Var;
        }

        @Override // va.u1
        public <T> ic.b<T> N3() {
            return this.a.N3();
        }

        @Override // va.q
        public void d5(String str, String str2, String str3, int i) {
            kotlin.jvm.internal.k.f(str, "authVersion");
            kotlin.jvm.internal.k.f(str2, "authCode");
            g0 g0Var = this.b;
            if (str3 == null) {
                str3 = "";
            }
            g0Var.d(str2, str, str3, 0);
        }

        @Override // va.q
        public void r4(String str) {
            kotlin.jvm.internal.k.f(str, "errCode");
            this.a.m2(str, "n1");
        }
    }

    public static final class b extends ya.a<String> {
        b() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(String str) {
            kotlin.jvm.internal.k.f(str, "t");
            ab.a aVar = ab.a.a;
            w2.a aVar2 = w2.a.a;
            aVar.i(aVar2.d());
            aVar.j(String.valueOf(aVar2.k()));
            z0.h.q.a().i(aVar2.k());
            l2.a.a.c(ua.c.b.a(), "dcs_realtime", Long.valueOf(SystemClock.elapsedRealtime()));
            g0.this.a().i1();
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            z0.h.q.a().i(w2.a.a.k());
            l2.a.a.c(ua.c.b.a(), "dcs_realtime", Long.valueOf(SystemClock.elapsedRealtime()));
            try {
                String strA = wa.a.a(th, "EA7", "EA9", "500");
                if ((th instanceof OwnHttpException) && ((OwnHttpException) th).code() == 401) {
                    strA = "DCS0001";
                } else if (th instanceof PBException) {
                    strA = b3.e.c.a().h() ? "EA19_INTERNAL" : "EA19";
                }
                g0.this.a().m2(strA, "v1");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(va.b0 b0Var) {
        super(b0Var);
        kotlin.jvm.internal.k.f(b0Var, "view");
        this.b = g0.class.getSimpleName();
        this.c = new a(b0Var, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str, String str2, String str3, int i) {
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        Context contextA = aVar2.a();
        m2.h hVar = m2.h.a;
        String str4 = (String) aVar.a(contextA, hVar.n(), "");
        String str5 = (String) aVar.a(aVar2.a(), hVar.o(), "");
        b3.e eVarA = b3.e.c.a();
        String strV = eb.e0.a.v();
        String strJ = k2.a.a.a().j(aVar2.a());
        String str6 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str6, "RELEASE");
        String strD = eb.f0.d();
        kotlin.jvm.internal.k.e(strD, "getLocalMac()");
        Observable observableSubscribeOn = eVarA.m(strV, str, str2, str3, null, strJ, str6, strD, i, str4, str5).subscribeOn(Schedulers.io());
        kotlin.jvm.internal.k.e(observableSubscribeOn, "ApiServiceProxy.get().v1…scribeOn(Schedulers.io())");
        wa.b.a(observableSubscribeOn, a().N3()).subscribe(new b());
    }

    public final void c(int i) {
        String str;
        String str2;
        t tVar = new t(this.c);
        if (m2.n.a.b()) {
            Pair pairD = eb.c0.a.d();
            Object obj = pairD.first;
            kotlin.jvm.internal.k.e(obj, "authInfo.first");
            str2 = (String) obj;
            Object obj2 = pairD.second;
            kotlin.jvm.internal.k.e(obj2, "authInfo.second");
            str = (String) obj2;
        } else {
            str = "";
            str2 = str;
        }
        if (eb.c0.a.f()) {
            tVar.d(str2, str, i);
        } else {
            d(str, str2, "", 1);
        }
    }

    public final void e() {
        b3.e.c.a().l();
    }
}
