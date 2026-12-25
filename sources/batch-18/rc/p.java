package rc;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.text.TextUtils;
import ca.p1;
import core.request.result.AssetList;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p implements pc.g, va.m {
    private e9.a a;
    private pc.h b;
    private final String c;
    private String d;
    private int e;
    private final int f;
    private final td.f g;

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, Bitmap> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Bitmap invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            return m2.m.c(str, bd.b.j(320), bd.b.j(320));
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Bitmap, td.t> {
        b() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            p.this.H3().k(bitmap);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
            p.this.H3().k(null);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<cb.p> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.p invoke() {
            return new cb.p(p.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public p(e9.a aVar, pc.h hVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(hVar, "view");
        this.a = aVar;
        this.b = hVar;
        this.c = "RestrictLevelSearchPresenter";
        this.d = "";
        this.f = 20;
        this.g = td.h.a(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap B3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final cb.p G3() {
        return (cb.p) this.g.getValue();
    }

    public final pc.h H3() {
        return this.b;
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.e1
    public void Y2(List<AssetList> list, int i, String str) {
        kotlin.jvm.internal.k.f(list, "assetLists");
        kotlin.jvm.internal.k.f(str, "searchStr");
        this.b.b();
        if (this.e > 1) {
            this.b.q(list);
        } else if (i <= 0 || wa.b.d(list)) {
            this.b.m();
        } else {
            this.b.t(list, i);
        }
    }

    @Override // pc.g
    public void a2() {
        this.e++;
        this.b.a();
        G3().d(null, this.d, "1", this.f, this.e, null);
    }

    @Override // va.m
    public void g4() {
        this.b.b();
        if (this.e <= 1) {
            this.b.m();
        }
    }

    @Override // pc.g
    @SuppressLint({"CheckResult"})
    public void m(String str) {
        kotlin.jvm.internal.k.f(str, "url");
        Observable observableJust = Observable.just(str);
        final a aVar = a.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: rc.m
            public final Object apply(Object obj) {
                return p.B3(aVar, obj);
            }
        }).compose(this.a.N3()).compose(v2.f.a());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: rc.n
            public final void accept(Object obj) {
                p.C3(bVar, obj);
            }
        };
        final c cVar = new c();
        observableCompose.subscribe(consumer, new Consumer() { // from class: rc.o
            public final void accept(Object obj) {
                p.F3(cVar, obj);
            }
        });
    }

    @Override // va.e1
    public void q3(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        kotlin.jvm.internal.k.f(str2, "searchStr");
        int i = this.e;
        if (i <= 1) {
            this.d = "";
        }
        this.e = i - 1;
        this.b.b();
        this.b.i(str);
    }

    @Override // pc.g
    public void c(String str) {
        if (!wa.b.c(str) && !TextUtils.equals(str, this.d)) {
            this.e = 1;
            kotlin.jvm.internal.k.c(str);
            this.d = str;
            this.b.a();
            G3().d(null, this.d, "1", this.f, this.e, null);
            p1.a.s("EVENT_SEARCH_BL", this.d, 1);
        }
    }
}
