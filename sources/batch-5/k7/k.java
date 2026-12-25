package k7;

import cb.h2;
import core.request.result.Match;
import core.request.result.ShelveMatchList;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import va.j1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k implements i7.f, j1, va.g {
    private e9.a a;
    private i7.g b;
    private final int c;
    private final int d;
    private final int e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f203j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f204l;
    private final td.f m;
    private final td.f n;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Match, Match> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Match invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            it.setSubscribed(g7.c0.a.l(it));
            return it;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Match, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public final void b(Match match) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Match) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Match, Match> {
        public static final d e = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Match invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            it.setSubscribed(g7.c0.a.l(it));
            return it;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Match, td.t> {
        final /* synthetic */ Match f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Match match) {
            super(1);
            this.f = match;
        }

        public final void b(Match match) {
            k.this.O3().W2(this.f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Match) obj);
            return td.t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final f e = new f();

        f() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.a<cb.f> {
        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.f invoke() {
            return new cb.f(k.this);
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.a<h2> {
        h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final h2 invoke() {
            return new h2(k.this);
        }
    }

    public void h2() {
    }

    @Override // i7.f
    public void i3() {
        this.f200g = 0;
        this.f201h = 0;
        this.f202i = true;
        this.f203j = true;
        this.f = 0;
        this.k = this.c;
    }

    public k(e9.a act, i7.g view) {
        kotlin.jvm.internal.k.f(act, "act");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = act;
        this.b = view;
        this.d = 1;
        this.e = 2;
        this.f202i = true;
        this.f203j = true;
        this.k = this.c;
        this.f204l = "";
        this.m = td.g.a(new h());
        this.n = td.g.a(new g());
    }

    private final void H3(String str, String str2, int i8) {
        this.b.c0(true);
        I3().d(str, str2, i8);
    }

    private final cb.f I3() {
        return (cb.f) this.n.getValue();
    }

    private final h2 J3() {
        return (h2) this.m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Match Q3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Match) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W3(k this$0, ArrayList matchList, int i8) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(matchList, "$matchList");
        this$0.b.c0(false);
        this$0.b.f2(matchList, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Match Y3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Match) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void L3() {
        this.b.c0(true);
        J3().b();
    }

    public void M5(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.b.y();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public final i7.g O3() {
        return this.b;
    }

    @Override // i7.f
    public void P2(Match match) {
        kotlin.jvm.internal.k.f(match, "match");
        Observable observableJust = Observable.just(match);
        final d dVar = d.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: k7.d
            public final Object apply(Object obj) {
                return k.Y3(dVar, obj);
            }
        }).compose(v2.f.a());
        final e eVar = new e(match);
        Consumer consumer = new Consumer() { // from class: k7.e
            public final void accept(Object obj) {
                k.Z3(eVar, obj);
            }
        };
        final f fVar = f.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: k7.f
            public final void accept(Object obj) {
                k.a4(fVar, obj);
            }
        });
    }

    public void P3(final ArrayList<Match> matchList, final int i8) {
        kotlin.jvm.internal.k.f(matchList, "matchList");
        if (matchList.isEmpty()) {
            this.b.c0(false);
            return;
        }
        Observable observableFromIterable = Observable.fromIterable(matchList);
        final a aVar = a.e;
        Observable observableCompose = observableFromIterable.map(new Function() { // from class: k7.g
            public final Object apply(Object obj) {
                return k.Q3(aVar, obj);
            }
        }).compose(v2.f.a());
        final b bVar = b.e;
        Consumer consumer = new Consumer() { // from class: k7.h
            public final void accept(Object obj) {
                k.S3(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: k7.i
            public final void accept(Object obj) {
                k.U3(cVar, obj);
            }
        }, new Action() { // from class: k7.j
            public final void run() {
                k.W3(this.a, matchList, i8);
            }
        });
    }

    public void R5(ShelveMatchList shelveMatchList) {
        List matchList;
        if (((shelveMatchList == null || (matchList = shelveMatchList.getMatchList()) == null) ? 0 : matchList.size()) <= 0) {
            this.b.x();
            return;
        }
        i7.g gVar = this.b;
        kotlin.jvm.internal.k.c(shelveMatchList);
        List matchList2 = shelveMatchList.getMatchList();
        kotlin.jvm.internal.k.c(matchList2);
        gVar.N(matchList2);
    }

    @Override // i7.f
    public boolean b2() {
        return this.f202i;
    }

    public void e1(String errCode, int i8) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.k = this.c;
        if (i8 == 0) {
            this.b.y();
        } else {
            this.b.c0(false);
        }
    }

    @Override // i7.f
    public void f2() {
        if (this.k == this.d || !b2()) {
            return;
        }
        this.k = this.d;
        int i8 = this.f200g - 10;
        this.f = i8;
        H3(this.f204l, "", i8);
    }

    @Override // i7.f
    public boolean o3() {
        return this.f203j;
    }

    @Override // i7.f
    public void s3() {
        if (this.k == this.e || !o3()) {
            return;
        }
        this.k = this.e;
        int i8 = this.f201h + 10;
        this.f = i8;
        H3(this.f204l, "", i8);
    }

    @Override // i7.f
    public void u2(String match, String gameId) {
        kotlin.jvm.internal.k.f(match, "match");
        kotlin.jvm.internal.k.f(gameId, "gameId");
        this.f204l = match;
        H3(match, gameId, 0);
    }

    public void z5(List<Match> list, int i8) {
        this.k = this.c;
        if (i8 == 0) {
            if (!wa.b.g(list)) {
                this.b.x();
                return;
            } else {
                kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.Match>{ kotlin.collections.TypeAliasesKt.ArrayList<core.request.result.Match> }");
                P3((ArrayList) list, i8);
                return;
            }
        }
        if (i8 < 0) {
            if ((list != null ? list.size() : 0) < 10) {
                this.f202i = false;
            }
            this.f200g = i8;
            kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.Match>{ kotlin.collections.TypeAliasesKt.ArrayList<core.request.result.Match> }");
            P3((ArrayList) list, i8);
            return;
        }
        if ((list != null ? list.size() : 0) < 10) {
            this.f203j = false;
        }
        this.f201h = i8;
        kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.Match>{ kotlin.collections.TypeAliasesKt.ArrayList<core.request.result.Match> }");
        P3((ArrayList) list, i8);
    }

    public void q0() {
        L3();
    }
}
