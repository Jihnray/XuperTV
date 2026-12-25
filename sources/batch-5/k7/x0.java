package k7;

import android.annotation.SuppressLint;
import com.live.bean.MatchDate;
import com.live.ui.activity.MatchScheduleActivity;
import core.request.result.Match;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x0 implements h9.a, va.y {
    private e9.a a;
    private i7.n b;
    private final String c;
    private cb.d0 d;
    private boolean e;
    private Disposable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Disposable f209g;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Match, Match> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Match invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            it.setGameTime(eb.d0.a.f(it.getGameTime(), "yyyy-MM-dd HH:mm"));
            return it;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Match, Boolean> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            String strSubstring = it.getGameTime().substring(0, 10);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return Boolean.valueOf(kotlin.jvm.internal.k.a(me.l.f0(me.l.m(strSubstring, "-", "", false, 4, null)).toString(), this.e));
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Match, Match> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Match invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            it.setSubscribed(g7.c0.a.l(it));
            return it;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Match, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<ArrayList<Match>> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(kotlin.jvm.internal.w<ArrayList<Match>> wVar) {
            super(1);
            this.e = wVar;
        }

        public final void b(Match match) {
            this.e.a.add(match);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Match) obj);
            return td.t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final e e = new e();

        e() {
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

    static final class f extends kotlin.jvm.internal.l implements ee.l<Match, Boolean> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            return Boolean.valueOf(kotlin.jvm.internal.k.a(it.getMatchId(), this.e));
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Match, Match> {
        public static final g e = new g();

        g() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Match invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            it.setSubscribed(g7.c0.a.l(it));
            return it;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Match, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<ArrayList<Match>> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(kotlin.jvm.internal.w<ArrayList<Match>> wVar) {
            super(1);
            this.e = wVar;
        }

        public final void b(Match match) {
            this.e.a.add(match);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Match) obj);
            return td.t.a;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final i e = new i();

        i() {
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

    static final class j extends kotlin.jvm.internal.l implements ee.l<ArrayList<MatchDate>, td.t> {
        j() {
            super(1);
        }

        public final void b(ArrayList<MatchDate> it) {
            i7.n nVarP4 = x0.this.P4();
            kotlin.jvm.internal.k.e(it, "it");
            nVarP4.A3(it);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final k e = new k();

        k() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        l() {
            super(1);
        }

        public final void b(Integer it) {
            i7.n nVarP4 = x0.this.P4();
            kotlin.jvm.internal.k.e(it, "it");
            nVarP4.b2(it.intValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final m e = new m();

        m() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    static final class n extends kotlin.jvm.internal.l implements ee.l<ArrayList<Match>, ArrayList<Match>> {
        public static final n e = new n();

        n() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<Match> invoke(ArrayList<Match> matchs) {
            kotlin.jvm.internal.k.f(matchs, "matchs");
            for (Match match : matchs) {
                g7.c0 c0Var = g7.c0.a;
                kotlin.jvm.internal.k.e(match, "match");
                match.setSubscribed(c0Var.l(match));
            }
            return matchs;
        }
    }

    static final class o extends kotlin.jvm.internal.l implements ee.l<ArrayList<Match>, td.t> {
        o() {
            super(1);
        }

        public final void b(ArrayList<Match> arrayList) {
            x0.this.P4().s3();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class p extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final p e = new p();

        p() {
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

    public void h2() {
    }

    public x0(e9.a activity, i7.n view) {
        kotlin.jvm.internal.k.f(activity, "activity");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = activity;
        this.b = view;
        this.c = "MatchSchedulePresenter";
        this.d = new cb.d0(this);
        this.e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B4(x0 this$0, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(it, "it");
        it.onNext(this$0.Q4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void H4(ArrayList matchList, kotlin.jvm.internal.w currentTime, int i8, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(matchList, "$matchList");
        kotlin.jvm.internal.k.f(currentTime, "$currentTime");
        kotlin.jvm.internal.k.f(it, "it");
        Iterator it2 = matchList.iterator();
        if (it2.hasNext()) {
            String gameTime = ((Match) it2.next()).getGameTime();
            T currentTime2 = currentTime.a;
            kotlin.jvm.internal.k.e(currentTime2, "currentTime");
            if (gameTime.compareTo((String) currentTime2) > 0) {
                it.onNext(0);
            } else if (i8 < 0) {
                it.onNext(0);
            } else {
                it.onNext(Integer.valueOf(i8));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList X4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList] */
    private final void b4(List<Match> list, final String str, final String str2) {
        final kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        wVar.a = new ArrayList();
        Observable observableFromIterable = Observable.fromIterable(list);
        final a aVar = a.e;
        Observable map = observableFromIterable.map(new Function() { // from class: k7.q0
            public final Object apply(Object obj) {
                return x0.c4(aVar, obj);
            }
        });
        final b bVar = new b(str);
        Observable observableFilter = map.filter(new Predicate() { // from class: k7.r0
            public final boolean test(Object obj) {
                return x0.d4(bVar, obj);
            }
        });
        final c cVar = c.e;
        Observable observableCompose = observableFilter.map(new Function() { // from class: k7.s0
            public final Object apply(Object obj) {
                return x0.f4(cVar, obj);
            }
        }).compose(v2.f.a());
        final d dVar = new d(wVar);
        Consumer consumer = new Consumer() { // from class: k7.t0
            public final void accept(Object obj) {
                x0.j4(dVar, obj);
            }
        };
        final e eVar = e.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: k7.u0
            public final void accept(Object obj) {
                x0.k4(eVar, obj);
            }
        }, new Action() { // from class: k7.v0
            public final void run() {
                x0.l4(wVar, str, this, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Match c4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Match) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Match f4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Match) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void l4(kotlin.jvm.internal.w filterMatchList, String date, x0 this$0, String matchId) {
        kotlin.jvm.internal.k.f(filterMatchList, "$filterMatchList");
        kotlin.jvm.internal.k.f(date, "$date");
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(matchId, "$matchId");
        if (((ArrayList) filterMatchList.a).isEmpty()) {
            MatchScheduleActivity.X.a().put(date, new ArrayList());
            this$0.b.Q1(date, matchId);
        } else {
            this$0.n4((ArrayList) filterMatchList.a, date, matchId);
            MatchScheduleActivity.X.a().put(date, filterMatchList.a);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void n4(ArrayList<Match> arrayList, final String str, final String str2) {
        Disposable disposable;
        Disposable disposable2 = this.f;
        boolean z = false;
        if (disposable2 != null && disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.f) != null) {
            disposable.dispose();
        }
        if (kotlin.jvm.internal.k.a(str2, "all")) {
            this.b.J2(arrayList, str, str2);
            return;
        }
        final kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        wVar.a = new ArrayList();
        Observable observableFromIterable = Observable.fromIterable(arrayList);
        final f fVar = new f(str2);
        Observable observableFilter = observableFromIterable.filter(new Predicate() { // from class: k7.j0
            public final boolean test(Object obj) {
                return x0.o4(fVar, obj);
            }
        });
        final g gVar = g.e;
        Observable observableCompose = observableFilter.map(new Function() { // from class: k7.k0
            public final Object apply(Object obj) {
                return x0.p4(gVar, obj);
            }
        }).compose(v2.f.a());
        final h hVar = new h(wVar);
        Consumer consumer = new Consumer() { // from class: k7.l0
            public final void accept(Object obj) {
                x0.q4(hVar, obj);
            }
        };
        final i iVar = i.e;
        this.f = observableCompose.subscribe(consumer, new Consumer() { // from class: k7.m0
            public final void accept(Object obj) {
                x0.u4(iVar, obj);
            }
        }, new Action() { // from class: k7.n0
            public final void run() {
                x0.v4(wVar, this, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Match p4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Match) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void v4(kotlin.jvm.internal.w filterMatchList, x0 this$0, String date, String matchId) {
        kotlin.jvm.internal.k.f(filterMatchList, "$filterMatchList");
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(date, "$date");
        kotlin.jvm.internal.k.f(matchId, "$matchId");
        if (((ArrayList) filterMatchList.a).isEmpty()) {
            this$0.b.Q1(date, matchId);
        } else {
            this$0.b.J2((ArrayList) filterMatchList.a, date, matchId);
        }
    }

    private final void z4() {
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: k7.d0
            public final void subscribe(ObservableEmitter observableEmitter) {
                x0.B4(this.a, observableEmitter);
            }
        }).compose(v2.f.a());
        final j jVar = new j();
        Consumer consumer = new Consumer() { // from class: k7.o0
            public final void accept(Object obj) {
                x0.D4(jVar, obj);
            }
        };
        final k kVar = k.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: k7.p0
            public final void accept(Object obj) {
                x0.E4(kVar, obj);
            }
        });
    }

    public void F4(MatchDate matchDate, String selectedMatchId) {
        kotlin.jvm.internal.k.f(matchDate, "matchDate");
        kotlin.jvm.internal.k.f(selectedMatchId, "selectedMatchId");
        String string = me.l.f0(me.l.m(matchDate.getYearInfo(), "-", "", false, 4, null)).toString();
        if (m2.d.l(matchDate.getYearInfo(), "yyyy-MM-dd") && this.e) {
            this.d.c("all", string, selectedMatchId, null);
            this.e = false;
            return;
        }
        MatchScheduleActivity.a aVar = MatchScheduleActivity.X;
        if (!aVar.a().containsKey(string)) {
            this.d.c("all", string, selectedMatchId, null);
            return;
        }
        Collection collection = (Collection) aVar.a().get(string);
        if (collection == null || collection.isEmpty()) {
            this.b.Q1(string, selectedMatchId);
            return;
        }
        Object obj = aVar.a().get(string);
        kotlin.jvm.internal.k.c(obj);
        n4((ArrayList) obj, string, selectedMatchId);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
    public void G4(final ArrayList<Match> matchList, final int i8) {
        Disposable disposable;
        kotlin.jvm.internal.k.f(matchList, "matchList");
        Disposable disposable2 = this.f209g;
        boolean z = false;
        if (disposable2 != null && disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.f209g) != null) {
            disposable.dispose();
        }
        final kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        wVar.a = m2.d.h("yyyy-MM-dd HH:mm");
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: k7.g0
            public final void subscribe(ObservableEmitter observableEmitter) {
                x0.H4(matchList, wVar, i8, observableEmitter);
            }
        }).compose(v2.f.a());
        final l lVar = new l();
        Consumer consumer = new Consumer() { // from class: k7.h0
            public final void accept(Object obj) {
                x0.J4(lVar, obj);
            }
        };
        final m mVar = m.e;
        this.f209g = observableCompose.subscribe(consumer, new Consumer() { // from class: k7.i0
            public final void accept(Object obj) {
                x0.N4(mVar, obj);
            }
        });
    }

    public void L1(List<Match> list, String date, String matchId) {
        kotlin.jvm.internal.k.f(date, "date");
        kotlin.jvm.internal.k.f(matchId, "matchId");
        if (!(list == null || list.isEmpty())) {
            b4(list, date, matchId);
        } else {
            MatchScheduleActivity.X.a().put(date, new ArrayList());
            this.b.Q1(date, matchId);
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public final i7.n P4() {
        return this.b;
    }

    public void S4(String errCode, String date, String matchId) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        kotlin.jvm.internal.k.f(date, "date");
        kotlin.jvm.internal.k.f(matchId, "matchId");
        if (MatchScheduleActivity.X.a().containsKey(date)) {
            return;
        }
        this.b.I0(date, matchId);
    }

    private final ArrayList<MatchDate> Q4() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<MatchDate> arrayList = new ArrayList<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        for (int i8 = -14; i8 < 16; i8++) {
            String yearInfo = simpleDateFormat.format(new Date(((long) (i8 * 24 * 3600000)) + jCurrentTimeMillis));
            kotlin.jvm.internal.k.e(yearInfo, "yearInfo");
            String strSubstring = yearInfo.substring(5);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            arrayList.add(new MatchDate(strSubstring, yearInfo));
        }
        return arrayList;
    }

    @SuppressLint({"CheckResult"})
    public void U4(ArrayList<Match> arrayList) {
        if (wa.b.d(arrayList)) {
            return;
        }
        Observable observableJust = Observable.just(arrayList);
        final n nVar = n.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: k7.w0
            public final Object apply(Object obj) {
                return x0.X4(nVar, obj);
            }
        }).compose(v2.f.b());
        final o oVar = new o();
        Consumer consumer = new Consumer() { // from class: k7.e0
            public final void accept(Object obj) {
                x0.a5(oVar, obj);
            }
        };
        final p pVar = p.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: k7.f0
            public final void accept(Object obj) {
                x0.c5(pVar, obj);
            }
        });
    }

    public void q0() {
        z4();
    }
}
