package n8;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import cb.v0;
import cb.w0;
import com.mine.R;
import core.request.result.BaseResult;
import core.request.result.GetQrResult;
import core.request.result.GetQrTokenResult;
import eb.e0;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m2.m;
import td.t;
import va.n0;
import va.o0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements l8.a, o0, va.h, n0 {
    private e9.a a;
    private l8.b b;
    private final String c;
    private w0 d;
    private cb.g e;
    private v0 f;
    private Disposable g;
    private String h;

    static final class a extends l implements ee.l<String, Bitmap> {
        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Bitmap invoke(String str) {
            k.f(str, "it");
            return m.b(str, bd.b.j(240), BitmapFactory.decodeResource(f.this.P3().getResources(), R.mipmap.icon_logo_qrcode));
        }
    }

    static final class b extends l implements ee.l<Bitmap, t> {
        b() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            f.this.W3().k(bitmap);
            f fVar = f.this;
            fVar.Q3(fVar.h);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return t.a;
        }
    }

    static final class c extends l implements ee.l<Throwable, t> {
        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
            f.this.W3().k(null);
        }
    }

    static final class d extends l implements ee.l<Long, t> {
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(1);
            this.f = str;
        }

        public final void b(Long l) {
            v0.c(f.this.f, this.f, null, 2, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return t.a;
        }
    }

    static final class e extends l implements ee.l<Throwable, t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }
    }

    @Override // va.h
    public void j1(BaseResult baseResult) {
        k.f(baseResult, "result");
    }

    public void q0() {
        y(true);
    }

    @Override // va.h
    public void t1(String str) {
        k.f(str, "errorCode");
    }

    public f(e9.a aVar, l8.b bVar) {
        k.f(aVar, "activity");
        k.f(bVar, "view");
        this.a = aVar;
        this.b = bVar;
        this.c = f.class.getSimpleName();
        this.h = "";
        this.d = new w0(this);
        this.e = new cb.g(this);
        this.f = new v0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap J3(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L3(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public void H3(String str, String str2) {
        k.f(str, "isAllow");
        k.f(str2, "qrToken");
        cb.g.c(this.e, str, str2, null, 4, null);
    }

    @Override // va.n0
    public void L0(GetQrResult getQrResult) {
        String str;
        Disposable disposable;
        k.f(getQrResult, "qrResultResponse");
        String status = getQrResult.getData().getStatus();
        switch (status.hashCode()) {
            case 49:
                status.equals("1");
                return;
            case 50:
                if (status.equals("2")) {
                    H3("1", this.h);
                    return;
                }
                return;
            case 51:
                str = "3";
                break;
            case 52:
                str = "4";
                break;
            case 53:
                if (status.equals("5")) {
                    Disposable disposable2 = this.g;
                    if (((disposable2 == null || disposable2.isDisposed()) ? false : true) && (disposable = this.g) != null) {
                        disposable.dispose();
                    }
                    l8.a.C0005a.a(this, false, 1, null);
                    return;
                }
                return;
            default:
                return;
        }
        status.equals(str);
    }

    public <T> ic.b<T> N3() {
        return this.a.G4(jc.a.DESTROY);
    }

    public final e9.a P3() {
        return this.a;
    }

    public void Q3(String str) {
        Disposable disposable;
        k.f(str, "qrToken");
        Disposable disposable2 = this.g;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.g) != null) {
            disposable.dispose();
        }
        Observable observableInterval = Observable.interval(0L, 2L, TimeUnit.SECONDS);
        final d dVar = new d(str);
        Consumer consumer = new Consumer() { // from class: n8.d
            public final void accept(Object obj) {
                f.S3(dVar, obj);
            }
        };
        final e eVar = e.e;
        this.g = observableInterval.subscribe(consumer, new Consumer() { // from class: n8.e
            public final void accept(Object obj) {
                f.U3(eVar, obj);
            }
        });
    }

    public final l8.b W3() {
        return this.b;
    }

    public void h2() {
        Disposable disposable;
        Disposable disposable2 = this.g;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (!z || (disposable = this.g) == null) {
            return;
        }
        disposable.dispose();
    }

    @Override // va.o0
    public void p0(String str) {
        k.f(str, "errorCode");
        this.b.I();
        this.b.p0(str);
    }

    @Override // va.o0
    public void s1(GetQrTokenResult getQrTokenResult) {
        k.f(getQrTokenResult, "getQrTokenResponse");
        this.b.I();
        this.h = getQrTokenResult.getData().getQrtoken();
        I3(this.b.r2() + "?lang=" + m2.i.b() + "&qrtoken=" + this.h + "&userId=" + e0.a.o() + "&appId=" + k2.a.a.a().j(this.a) + "&timeStamp=" + new Date().getTime());
    }

    @Override // va.n0
    public void x1(String str) {
        Disposable disposable;
        k.f(str, "errorCode");
        Disposable disposable2 = this.g;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.g) != null) {
            disposable.dispose();
        }
        this.b.p0(str);
    }

    @Override // l8.a
    public void y(boolean z) {
        if (z) {
            this.b.a();
        }
        w0.c(this.d, null, 1, null);
    }

    private final void I3(String str) {
        Observable observableJust = Observable.just(str);
        final a aVar = new a();
        Observable observableCompose = observableJust.map(new Function() { // from class: n8.a
            public final Object apply(Object obj) {
                return f.J3(aVar, obj);
            }
        }).compose(this.a.N3()).compose(v2.f.a());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: n8.b
            public final void accept(Object obj) {
                f.L3(bVar, obj);
            }
        };
        final c cVar = new c();
        observableCompose.subscribe(consumer, new Consumer() { // from class: n8.c
            public final void accept(Object obj) {
                f.O3(cVar, obj);
            }
        });
    }
}
