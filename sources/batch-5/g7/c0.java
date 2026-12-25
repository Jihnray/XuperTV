package g7;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.live.db.LiveReserveDao;
import com.live.db.ReserveChannel;
import com.live.db.ReserveMatch;
import com.live.db.ReserveTeam;
import core.request.result.Match;
import core.request.result.MatchChannel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c0 {
    public static final c0 a;
    private static final String b;
    private static boolean c;
    private static Activity d;
    private static Disposable e;
    private static LinkedList<String> f;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ReserveMatch, ObservableSource<? extends ReserveMatch>> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends ReserveMatch> invoke(ReserveMatch it) {
            kotlin.jvm.internal.k.f(it, "it");
            long jLongValue = ((m2.d.n(it.getGameTime(), "yyyy-MM-dd HH:mm").longValue() - System.currentTimeMillis()) - 600000) / ((long) 1000);
            if (jLongValue <= 0) {
                jLongValue = 0;
            }
            return Observable.just(it).delay(jLongValue, TimeUnit.SECONDS);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<ReserveMatch, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ReserveMatch) obj);
            return td.t.a;
        }

        public final void b(ReserveMatch reserveMatch) {
            Activity activity = c0.d;
            if (activity != null) {
                o7.c.a aVar = o7.c.F0;
                kotlin.jvm.internal.k.e(reserveMatch, "reserveMatch");
                aVar.a(activity, reserveMatch);
            }
            c0 c0Var = c0.a;
            c0Var.s(reserveMatch.getGameId());
            c0Var.m();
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

    public static final class d implements Application.ActivityLifecycleCallbacks {
        d() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            kotlin.jvm.internal.k.f(activity, "activity");
            kotlin.jvm.internal.k.f(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            c0.a.j();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            c0.d = activity;
            c0.a.m();
        }
    }

    private c0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r() {
    }

    static {
        c0 c0Var = new c0();
        a = c0Var;
        b = c0Var.getClass().getSimpleName();
        c = true;
        f = new LinkedList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Disposable disposable = e;
        boolean z = false;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        }
        if (z) {
            Disposable disposable2 = e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            e = null;
        }
    }

    private final void k() {
        if (c) {
            LiveReserveDao.INSTANCE.deleteReserveMatchByPastTime(m2.d.h("yyyy-MM-dd HH:mm"));
            c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ObservableEmitter emitter) {
        kotlin.jvm.internal.k.f(emitter, "emitter");
        a.k();
        List<ReserveMatch> listQueryReserveMatchRecently = LiveReserveDao.INSTANCE.queryReserveMatchRecently(m2.d.h("yyyy-MM-dd HH:mm"));
        if (wa.b.g(listQueryReserveMatchRecently)) {
            for (ReserveMatch reserveMatch : listQueryReserveMatchRecently) {
                if (!f.contains(reserveMatch.getGameId())) {
                    emitter.onNext(reserveMatch);
                    break;
                }
            }
        }
        emitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource o(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ObservableSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ReserveMatch v(Match match) {
        ReserveMatch reserveMatch = new ReserveMatch();
        reserveMatch.setGameId(match.getGameId());
        reserveMatch.setGameTime(match.getGameTime());
        reserveMatch.setMatchId(match.getMatchId());
        reserveMatch.setMatchName(match.getMatchName());
        reserveMatch.setMatchAlias(match.getMatchAlias());
        ReserveTeam reserveTeam = new ReserveTeam();
        reserveTeam.setGid(match.getGameId());
        reserveTeam.setTeamId(match.getTeam_b().getTeamId());
        reserveTeam.setName(match.getTeam_b().getTeamName());
        reserveTeam.setAlias(match.getTeam_b().getTeamAlias());
        String teamLogo = match.getTeam_b().getTeamLogo();
        if (teamLogo == null) {
            teamLogo = "";
        }
        reserveTeam.setLogo(teamLogo);
        reserveMatch.setHomeTeam(reserveTeam);
        ReserveTeam reserveTeam2 = new ReserveTeam();
        reserveTeam2.setGid(match.getGameId());
        reserveTeam2.setTeamId(match.getTeam_a().getTeamId());
        reserveTeam2.setName(match.getTeam_a().getTeamName());
        reserveTeam2.setAlias(match.getTeam_a().getTeamAlias());
        String teamLogo2 = match.getTeam_a().getTeamLogo();
        reserveTeam2.setLogo(teamLogo2 != null ? teamLogo2 : "");
        reserveMatch.setVisitTeam(reserveTeam2);
        ArrayList arrayList = new ArrayList();
        ArrayList<MatchChannel> channelInfoList = match.getChannelInfoList();
        if (channelInfoList != null) {
            for (MatchChannel matchChannel : channelInfoList) {
                ReserveChannel reserveChannel = new ReserveChannel();
                reserveChannel.setGid(match.getGameId());
                reserveChannel.setCode(matchChannel.getChannelCode());
                reserveChannel.setName(matchChannel.getChannelName());
                arrayList.add(reserveChannel);
            }
        }
        reserveMatch.setChannels(arrayList);
        return reserveMatch;
    }

    private final void w(boolean z, String str) {
        f.remove(str);
        m();
    }

    public final boolean l(Match match) {
        kotlin.jvm.internal.k.f(match, "match");
        return LiveReserveDao.INSTANCE.findReserveMatch(match.getGameId());
    }

    public final void s(String gameId) {
        kotlin.jvm.internal.k.f(gameId, "gameId");
        f.add(gameId);
    }

    public final void t(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        d = activity;
        activity.getApplication().registerActivityLifecycleCallbacks(new d());
        m();
    }

    public final void u(Match match) {
        kotlin.jvm.internal.k.f(match, "match");
        if (LiveReserveDao.INSTANCE.insertReserveMatch(v(match))) {
            w(true, match.getGameId());
        }
    }

    public final void x(Match match) {
        kotlin.jvm.internal.k.f(match, "match");
        if (LiveReserveDao.INSTANCE.deleteReserveMatch(match.getGameId())) {
            w(false, match.getGameId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        j();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: g7.x
            public final void subscribe(ObservableEmitter observableEmitter) {
                c0.n(observableEmitter);
            }
        });
        final a aVar = a.e;
        Observable observableCompose = observableCreate.flatMap(new Function() { // from class: g7.y
            public final Object apply(Object obj) {
                return c0.o(aVar, obj);
            }
        }).compose(v2.f.b());
        final b bVar = b.e;
        Consumer consumer = new Consumer() { // from class: g7.z
            public final void accept(Object obj) {
                c0.p(bVar, obj);
            }
        };
        final c cVar = c.e;
        e = observableCompose.subscribe(consumer, new Consumer() { // from class: g7.a0
            public final void accept(Object obj) {
                c0.q(cVar, obj);
            }
        }, new Action() { // from class: g7.b0
            public final void run() {
                c0.r();
            }
        });
    }
}
