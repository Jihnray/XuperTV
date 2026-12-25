package cb;

import core.request.result.FootballMatchResult;
import core.request.result.Match;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f extends j<va.g> {
    private Disposable b;

    static final class a extends kotlin.jvm.internal.l implements ee.l<FootballMatchResult, FootballMatchResult> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final FootballMatchResult invoke(FootballMatchResult footballMatchResult) {
            kotlin.jvm.internal.k.f(footballMatchResult, "it");
            List<Match> teamList = footballMatchResult.getData().getTeamList();
            if (teamList != null) {
                for (Match match : teamList) {
                    match.setGameTime(eb.d0.a.f(match.getGameTime(), "yyyy-MM-dd HH:mm"));
                }
            }
            return footballMatchResult;
        }
    }

    public static final class b extends ya.a<FootballMatchResult> {
        final /* synthetic */ int c;

        b(int i) {
            this.c = i;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(FootballMatchResult footballMatchResult) {
            kotlin.jvm.internal.k.f(footballMatchResult, "t");
            super.onNext(footballMatchResult);
            f.this.a().z5(footballMatchResult.getData().getTeamList(), this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            f.this.a().e1(wa.a.a(th, "eb2", "500", "500"), this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            f.this.b = disposable;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(va.g gVar) {
        super(gVar);
        kotlin.jvm.internal.k.f(gVar, "view");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FootballMatchResult e(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (FootballMatchResult) lVar.invoke(obj);
    }

    public final void d(String str, String str2, int i) {
        Disposable disposable;
        kotlin.jvm.internal.k.f(str, "match");
        kotlin.jvm.internal.k.f(str2, "gameId");
        Disposable disposable2 = this.b;
        if (!(disposable2 != null ? disposable2.isDisposed() : true) && (disposable = this.b) != null) {
            disposable.dispose();
        }
        Observable observableX = db.f.f.a().x(str, str2, i);
        final a aVar = a.e;
        Observable map = observableX.map(new Function() { // from class: cb.e
            public final Object apply(Object obj) {
                return f.e(aVar, obj);
            }
        });
        kotlin.jvm.internal.k.e(map, "PortalHelper.get()\n     …@map it\n                }");
        wa.b.a(map, a().N3()).subscribe(new b(i));
    }
}
