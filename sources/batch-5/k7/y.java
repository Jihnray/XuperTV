package k7;

import android.annotation.SuppressLint;
import ca.p1;
import com.live.bean.EpgDate;
import core.request.result.Channel;
import core.request.result.EpgData;
import core.request.result.EpgProgram;
import core.request.result.Match;
import core.request.result.MatchChannel;
import core.request.result.Team;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import p7.c2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y implements i7.j, va.y, va.v {
    private e9.a a;
    private i7.k b;
    private final String c;
    private final List<String> d;
    private Match e;
    private cb.d0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Disposable f210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final td.f f211h;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Match, Boolean> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (it.isSubscribed()) {
                g7.c0.a.x(it);
                it.setSubscribed(false);
            } else {
                g7.c0 c0Var = g7.c0.a;
                c0Var.u(it);
                it.setInFifteenMinutes(it.calcInFifteenMinutes());
                if (it.isInFifteenMinutes()) {
                    c0Var.s(it.getGameId());
                }
                it.setSubscribed(true);
            }
            return Boolean.valueOf(it.isSubscribed());
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        b() {
            super(1);
        }

        public final void b(Boolean it) {
            i7.k kVarB4 = y.this.b4();
            kotlin.jvm.internal.k.e(it, "it");
            kVarB4.X0(it.booleanValue());
            i7.k kVarB5 = y.this.b4();
            boolean zBooleanValue = it.booleanValue();
            Match match = y.this.e;
            kVarB5.e3(zBooleanValue, match != null ? match.isInFifteenMinutes() : false);
            p1.a.G(it.booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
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

    static final class d extends kotlin.jvm.internal.l implements ee.l<k7.l, k7.l> {
        final /* synthetic */ Match f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Match match) {
            super(1);
            this.f = match;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final k7.l invoke(k7.l it) {
            kotlin.jvm.internal.k.f(it, "it");
            y.this.q4(it, this.f);
            y.this.o4(it, this.f);
            return it;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<k7.l, td.t> {
        final /* synthetic */ Match f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Match match) {
            super(1);
            this.f = match;
        }

        public final void b(k7.l it) {
            y.this.b4().f1();
            i7.k kVarB4 = y.this.b4();
            kotlin.jvm.internal.k.e(it, "it");
            kVarB4.T1(it);
            y.this.b4().t0(it, this.f);
            y.this.p4(it, this.f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((k7.l) obj);
            return td.t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        f() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            y.this.b4().f1();
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<List<? extends EpgProgram>, ArrayList<EpgProgram>> {
        public static final g e = new g();

        g() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(List<EpgProgram> it) {
            kotlin.jvm.internal.k.f(it, "it");
            return g7.v.a.q(it);
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, ArrayList<EpgProgram>> {
        public static final h e = new h();

        h() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(ArrayList<EpgProgram> it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.v.a.t0(it);
            return it;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, ArrayList<EpgProgram>> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(ArrayList<EpgProgram> it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.v.a.a0(it, this.e);
            return it;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, td.t> {
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str) {
            super(1);
            this.f = str;
        }

        public final void b(ArrayList<EpgProgram> it) {
            g7.v vVar = g7.v.a;
            String str = this.f;
            kotlin.jvm.internal.k.e(it, "it");
            vVar.p0(str, it);
            Match match = y.this.e;
            if ((match != null ? match.getFirstChannel() : null) != null) {
                y yVar = y.this;
                Match match2 = yVar.e;
                kotlin.jvm.internal.k.c(match2);
                if (yVar.Z3(match2)) {
                    return;
                }
                y.this.b4().w1();
                y.this.b4().h3();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        k() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            y.this.b4().w1();
            y.this.b4().h3();
            th.printStackTrace();
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.a<cb.y> {
        l() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.y invoke() {
            return new cb.y(y.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public y(e9.a activity, i7.k view) {
        kotlin.jvm.internal.k.f(activity, "activity");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = activity;
        this.b = view;
        this.c = y.class.getSimpleName();
        this.d = ud.j.h(new String[]{"Brazilian Campeonato Paulista", "Brazilian Campeonato Gaucho", "Brazilian Campeonato Mineiro", "Copa Do Brasil"});
        this.f = new cb.d0(this);
        this.f211h = td.g.a(new l());
    }

    private final void B4(List<EpgProgram> list, String str) {
        Disposable disposable;
        Disposable disposable2 = this.f210g;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.f210g) != null) {
            disposable.dispose();
        }
        Observable observableJust = Observable.just(list);
        final g gVar = g.e;
        Observable map = observableJust.map(new Function() { // from class: k7.v
            public final Object apply(Object obj) {
                return y.G4(gVar, obj);
            }
        });
        final h hVar = h.e;
        Observable map2 = map.map(new Function() { // from class: k7.w
            public final Object apply(Object obj) {
                return y.H4(hVar, obj);
            }
        });
        final i iVar = new i(str);
        Observable observableSubscribeOn = map2.map(new Function() { // from class: k7.x
            public final Object apply(Object obj) {
                return y.D4(iVar, obj);
            }
        }).subscribeOn(Schedulers.io());
        final j jVar = new j(str);
        Consumer consumer = new Consumer() { // from class: k7.n
            public final void accept(Object obj) {
                y.E4(jVar, obj);
            }
        };
        final k kVar = new k();
        this.f210g = observableSubscribeOn.subscribe(consumer, new Consumer() { // from class: k7.o
            public final void accept(Object obj) {
                y.F4(kVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList D4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList G4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList H4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    private final cb.y a4() {
        return (cb.y) this.f211h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean c4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"CheckResult"})
    private final void j4(Match match) {
        Observable observableJust = Observable.just(new k7.l());
        final d dVar = new d(match);
        Observable map = observableJust.map(new Function() { // from class: k7.m
            public final Object apply(Object obj) {
                return y.k4(dVar, obj);
            }
        });
        final e eVar = new e(match);
        Consumer consumer = new Consumer() { // from class: k7.p
            public final void accept(Object obj) {
                y.l4(eVar, obj);
            }
        };
        final f fVar = new f();
        map.subscribe(consumer, new Consumer() { // from class: k7.q
            public final void accept(Object obj) {
                y.n4(fVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k7.l k4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (k7.l) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p4(k7.l lVar, Match match) {
        if (eb.e0.a.J()) {
            this.b.t3();
            return;
        }
        if (match.isGameEnd()) {
            u4(match);
            return;
        }
        if (!match.findFirstChannel()) {
            if (this.d.contains(match.getMatchName()) && match.isGameOnGoing()) {
                this.b.H3();
                return;
            } else {
                this.b.z3();
                return;
            }
        }
        if (match.isGameOnGoing()) {
            if (this.d.contains(match.getMatchName())) {
                this.b.H3();
                return;
            } else {
                z4(match);
                return;
            }
        }
        Long lN = m2.d.n(match.getGameTime(), "yyyy-MM-dd HH:mm");
        if ((lN.longValue() - System.currentTimeMillis()) / 1000 < 60) {
            z4(match);
        } else {
            this.b.E2(lN.longValue() / 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v4(y this$0, Match match, MatchChannel matchChannel) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(match, "$match");
        if (this$0.Z3(match)) {
            return "";
        }
        this$0.a4().b(matchChannel.getChannelCode(), g7.f.a.o(), match.getGameId());
        return "";
    }

    public void A2(String errCode, String str) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.b.w1();
        this.b.h3();
    }

    @Override // i7.j
    @SuppressLint({"CheckResult"})
    public void G0() {
        Match match = this.e;
        if (match != null) {
            kotlin.jvm.internal.k.c(match);
            if (match.findFirstChannel()) {
                Match match2 = this.e;
                kotlin.jvm.internal.k.c(match2);
                if (match2.compareToGameTime()) {
                    Match match3 = this.e;
                    kotlin.jvm.internal.k.c(match3);
                    Observable observableJust = Observable.just(match3);
                    final a aVar = a.e;
                    Observable map = observableJust.map(new Function() { // from class: k7.r
                        public final Object apply(Object obj) {
                            return y.c4(aVar, obj);
                        }
                    });
                    kotlin.jvm.internal.k.e(map, "just(mMatch!!)\n         …scribed\n                }");
                    Observable observableCompose = wa.b.a(map, this.a.N3()).compose(v2.f.b());
                    final b bVar = new b();
                    Consumer consumer = new Consumer() { // from class: k7.s
                        public final void accept(Object obj) {
                            y.d4(bVar, obj);
                        }
                    };
                    final c cVar = c.e;
                    observableCompose.subscribe(consumer, new Consumer() { // from class: k7.t
                        public final void accept(Object obj) {
                            y.f4(cVar, obj);
                        }
                    });
                }
            }
        }
    }

    public void L1(List<Match> list, String date, String matchId) {
        kotlin.jvm.internal.k.f(date, "date");
        kotlin.jvm.internal.k.f(matchId, "matchId");
        if (wa.b.d(list)) {
            this.b.f1();
            this.b.a3();
            return;
        }
        Match match = list != null ? list.get(0) : null;
        this.e = match;
        if (match != null) {
            String gameTime = match.getGameTime();
            match.setGameTime(String.valueOf(gameTime != null ? eb.d0.a.f(gameTime, "yyyy-MM-dd HH:mm") : null));
        }
        if (match != null) {
            j4(match);
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void S4(String errCode, String date, String matchId) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        kotlin.jvm.internal.k.f(date, "date");
        kotlin.jvm.internal.k.f(matchId, "matchId");
        this.b.f1();
        this.b.a3();
    }

    @Override // i7.j
    public void W1() {
        this.b.c();
        String stringExtra = this.a.getIntent().getStringExtra("extra_game_id");
        String stringExtra2 = this.a.getIntent().getStringExtra("extra_date");
        if (stringExtra2 != null) {
            this.f.c("all", stringExtra2, "", stringExtra);
        }
    }

    public void W4(EpgData epgData, String str) {
        if (epgData == null || wa.b.d(epgData.getProgramList())) {
            this.b.w1();
            this.b.h3();
            return;
        }
        List programList = epgData.getProgramList();
        kotlin.jvm.internal.k.c(programList);
        String channelCode = epgData.getChannelCode();
        kotlin.jvm.internal.k.c(channelCode);
        B4(programList, channelCode);
    }

    @Override // i7.j
    public void b1() {
        z4(this.e);
    }

    public final i7.k b4() {
        return this.b;
    }

    public final void z4(Match match) {
        MatchChannel firstChannel = match != null ? match.getFirstChannel() : null;
        if (firstChannel != null && wa.b.f(firstChannel.getChannelCode()) && wa.b.f(firstChannel.getChannelName())) {
            this.b.t2(firstChannel.getChannelCode());
        } else {
            this.b.z3();
        }
    }

    private final boolean Y3(ArrayList<EpgProgram> arrayList, MatchChannel matchChannel, String str) {
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            for (EpgProgram epgProgram : arrayList) {
                if (kotlin.jvm.internal.k.a(matchChannel.getEpgName(), epgProgram.getProgramName())) {
                    arrayList2.add(epgProgram);
                    z = true;
                } else if (z) {
                    break;
                }
            }
            if (z) {
                g7.f fVar = g7.f.a;
                List<Channel> listJ = fVar.j(fVar.o());
                if (listJ == null) {
                    return false;
                }
                for (Channel channel : listJ) {
                    if (kotlin.jvm.internal.k.a(channel.getChannelCode(), matchChannel.getChannelCode())) {
                        c2.a aVar = c2.P0;
                        aVar.c(channel);
                        aVar.d(arrayList2);
                        i7.k.a.a(this.b, null, 1, null);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Z3(Match match) {
        boolean z;
        String currDay;
        MatchChannel firstChannel = match.getFirstChannel();
        if (firstChannel == null) {
            return false;
        }
        String gameId = match.getGameId();
        g7.v vVar = g7.v.a;
        ArrayList<EpgProgram> arrayListL = vVar.L(firstChannel.getChannelCode());
        if (wa.b.d(arrayListL)) {
            return false;
        }
        if (match.getGameTime().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            currDay = (String) me.l.T(match.getGameTime(), new String[]{" "}, false, 0, 6, null).get(0);
        } else {
            currDay = m2.d.f("yyyy-MM-dd");
        }
        eb.d0 d0Var = eb.d0.a;
        kotlin.jvm.internal.k.e(currDay, "currDay");
        String strE = d0Var.e(currDay, 1, "yyyy-MM-dd");
        if (!Y3(vVar.O(new EpgDate("", currDay), arrayListL), firstChannel, gameId) && !Y3(vVar.O(new EpgDate("", strE), arrayListL), firstChannel, gameId)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o4(k7.l lVar, Match match) {
        boolean z;
        if (match.findFirstChannel() && match.compareToGameTime()) {
            z = true;
        } else {
            z = false;
        }
        lVar.s(z);
        lVar.t(g7.c0.a.l(match));
        Match match2 = this.e;
        if (match2 != null) {
            match2.setSubscribed(lVar.k());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q4(k7.l lVar, Match match) {
        Team team_a = match.getTeam_a();
        String teamLogo = team_a.getTeamLogo();
        String str = "";
        if (teamLogo == null) {
            teamLogo = "";
        }
        lVar.u(teamLogo);
        lVar.v(team_a.getTeamName());
        Team team_b = match.getTeam_b();
        String teamLogo2 = team_b.getTeamLogo();
        if (teamLogo2 == null) {
            teamLogo2 = "";
        }
        lVar.n(teamLogo2);
        lVar.o(team_b.getTeamName());
        String matchName = match.getMatchName();
        if (matchName != null) {
            str = matchName;
        }
        lVar.q(str);
        lVar.m(match.isGameOnGoing());
        lVar.l(match.isGameEnd());
        String gameTime = match.getGameTime();
        if (match.isGameEnd()) {
            lVar.r(match.getScore());
            StringBuilder sb = new StringBuilder();
            String strSubstring = gameTime.substring(0, 4);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append('/');
            String strSubstring2 = gameTime.substring(5, 7);
            kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring2);
            sb.append('/');
            String strSubstring3 = gameTime.substring(8, 10);
            kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring3);
            sb.append(' ');
            String strSubstring4 = gameTime.substring(11);
            kotlin.jvm.internal.k.e(strSubstring4, "this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring4);
            lVar.p(sb.toString());
            return;
        }
        String strSubstring5 = match.getGameTime().substring(11);
        kotlin.jvm.internal.k.e(strSubstring5, "this as java.lang.String).substring(startIndex)");
        lVar.r(strSubstring5);
        StringBuilder sb2 = new StringBuilder();
        String strSubstring6 = gameTime.substring(0, 4);
        kotlin.jvm.internal.k.e(strSubstring6, "this as java.lang.String…ing(startIndex, endIndex)");
        sb2.append(strSubstring6);
        sb2.append('/');
        String strSubstring7 = gameTime.substring(5, 7);
        kotlin.jvm.internal.k.e(strSubstring7, "this as java.lang.String…ing(startIndex, endIndex)");
        sb2.append(strSubstring7);
        sb2.append('/');
        String strSubstring8 = gameTime.substring(8, 10);
        kotlin.jvm.internal.k.e(strSubstring8, "this as java.lang.String…ing(startIndex, endIndex)");
        sb2.append(strSubstring8);
        lVar.p(sb2.toString());
    }

    private final void u4(final Match match) {
        final MatchChannel firstChannel = match.getFirstChannel();
        if (wa.b.f(match.getPlayBackUrl())) {
            this.b.B3(match.getPlayBackUrl());
        } else if (firstChannel == null) {
            this.b.h3();
        } else {
            this.b.L3();
            Observable.fromCallable(new Callable() { // from class: k7.u
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return y.v4(this.a, match, firstChannel);
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }
    }
}
