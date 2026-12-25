package l7;

import android.annotation.SuppressLint;
import core.request.result.Match;
import core.request.result.MatchPromotion;
import core.request.result.MatchScoreBoardData;
import core.request.result.MatchScoreGroup;
import core.request.result.MatchScoreTeam;
import core.request.result.Team;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z3 implements j7.q, va.z0 {
    private g9.d<j7.q> a;
    private j7.r b;
    private final cb.n1 c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<MatchPromotion, f7.c0> {
        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f7.c0 invoke(MatchPromotion matchPromotion) {
            kotlin.jvm.internal.k.f(matchPromotion, "it");
            z3.this.I3(matchPromotion);
            z3.this.Z3(matchPromotion);
            ArrayList arrayList = new ArrayList();
            int iJ3 = z3.this.J3(matchPromotion, 0) - 1;
            int iL3 = z3.this.L3(iJ3);
            z3.this.P3(matchPromotion, arrayList);
            return new f7.c0(4, 0, BuildConfig.FLAVOR, null, new f7.d0(matchPromotion, arrayList, iJ3, iL3));
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<f7.c0, td.t> {
        b() {
            super(1);
        }

        public final void b(f7.c0 c0Var) {
            j7.r rVarO3 = z3.this.O3();
            kotlin.jvm.internal.k.e(c0Var, "it");
            rVarO3.T(c0Var);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((f7.c0) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final int L3(int i) {
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            i2 *= 2;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0082 */
    /* JADX WARN: Code duplicated, block: B:40:0x008c */
    public void e5(MatchScoreBoardData matchScoreBoardData) {
        boolean z;
        if (wa.b.d(matchScoreBoardData != null ? matchScoreBoardData.getTeamList() : null)) {
            if (wa.b.d(matchScoreBoardData != null ? matchScoreBoardData.getGroupList() : null)) {
                if ((matchScoreBoardData != null ? matchScoreBoardData.getPromotionList() : null) != null) {
                    this.b.b();
                    this.b.l0();
                    return;
                }
            }
        }
        boolean z2 = true;
        if (kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "1") && wa.b.g(matchScoreBoardData.getTeamList())) {
            this.b.b();
            ArrayList teamList = matchScoreBoardData.getTeamList();
            kotlin.jvm.internal.k.c(teamList);
            a4(matchScoreBoardData, teamList);
            z = true;
        } else {
            z = false;
        }
        if (!kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "2")) {
            if (kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "3")) {
                if (wa.b.g(matchScoreBoardData.getGroupList())) {
                    this.b.b();
                    ArrayList groupList = matchScoreBoardData.getGroupList();
                    kotlin.jvm.internal.k.c(groupList);
                    Q3(groupList);
                    z = true;
                }
            }
        } else if (wa.b.g(matchScoreBoardData.getGroupList())) {
            this.b.b();
            ArrayList groupList2 = matchScoreBoardData.getGroupList();
            kotlin.jvm.internal.k.c(groupList2);
            Q3(groupList2);
            z = true;
        }
        if (!kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "3") || matchScoreBoardData.getPromotionList() == null) {
            z2 = z;
        } else {
            this.b.b();
            MatchPromotion promotionList = matchScoreBoardData.getPromotionList();
            kotlin.jvm.internal.k.c(promotionList);
            S3(promotionList);
        }
        if (z2) {
            return;
        }
        this.b.b();
        this.b.l0();
    }

    public void h2() {
    }

    public z3(g9.d<j7.q> dVar, j7.r rVar) {
        kotlin.jvm.internal.k.f(dVar, "frag");
        kotlin.jvm.internal.k.f(rVar, "view");
        this.a = dVar;
        this.b = rVar;
        this.c = new cb.n1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I3(MatchPromotion matchPromotion) {
        if (matchPromotion == null) {
            return;
        }
        if (matchPromotion.getLeft() == null && matchPromotion.getRight() == null) {
            matchPromotion.setLeft(new MatchPromotion(matchPromotion.getScore(), matchPromotion.getLeftName(), BuildConfig.FLAVOR, matchPromotion.getLeftLogo(), BuildConfig.FLAVOR, null, null));
            matchPromotion.setRight(new MatchPromotion(matchPromotion.getScore(), BuildConfig.FLAVOR, matchPromotion.getRightName(), BuildConfig.FLAVOR, matchPromotion.getRightLogo(), null, null));
        } else {
            I3(matchPromotion.getLeft());
            I3(matchPromotion.getRight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int J3(MatchPromotion matchPromotion, int i) {
        if (matchPromotion == null) {
            return i;
        }
        return matchPromotion.getLeft() == null ? i + 1 : J3(matchPromotion.getLeft(), i + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P3(MatchPromotion matchPromotion, ArrayList<MatchPromotion> arrayList) {
        MatchPromotion right;
        MatchPromotion left;
        if (matchPromotion != null && matchPromotion.getLeft() == null && matchPromotion.getRight() == null) {
            arrayList.add(matchPromotion);
        }
        if (matchPromotion != null && (left = matchPromotion.getLeft()) != null) {
            P3(left, arrayList);
        }
        if (matchPromotion == null || (right = matchPromotion.getRight()) == null) {
            return;
        }
        P3(right, arrayList);
    }

    private final void Q3(ArrayList<MatchScoreGroup> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            MatchScoreGroup matchScoreGroup = (MatchScoreGroup) obj;
            if (i != 0) {
                arrayList2.add(new f7.c0(3, 0, BuildConfig.FLAVOR, null, null));
            }
            arrayList2.add(new f7.c0(0, 0, matchScoreGroup.getGroupName(), null, null));
            int i3 = 0;
            for (Object obj2 : matchScoreGroup.getTeamList()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    ud.j.l();
                }
                MatchScoreTeam matchScoreTeam = (MatchScoreTeam) obj2;
                if (kotlin.jvm.internal.k.a(matchScoreTeam.isLight(), "1")) {
                    arrayList2.add(new f7.c0(2, i4, BuildConfig.FLAVOR, matchScoreTeam, null));
                } else {
                    arrayList2.add(new f7.c0(1, i4, BuildConfig.FLAVOR, matchScoreTeam, null));
                }
                i3 = i4;
            }
            i = i2;
        }
        this.b.L(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f7.c0 U3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (f7.c0) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z3(MatchPromotion matchPromotion) {
        if (matchPromotion == null) {
            return;
        }
        if (wa.b.c(matchPromotion.getScore())) {
            matchPromotion.setLeftScore("-1");
            matchPromotion.setRightScore("-1");
        } else {
            String score = matchPromotion.getScore();
            List listT = score != null ? me.v.T(score, new String[]{"-"}, false, 0, 6, null) : null;
            if ((listT != null ? listT.size() : 0) >= 2) {
                kotlin.jvm.internal.k.c(listT);
                matchPromotion.setLeftScore((String) listT.get(0));
                matchPromotion.setRightScore((String) listT.get(1));
            } else {
                matchPromotion.setLeftScore("-1");
                matchPromotion.setRightScore("-1");
            }
        }
        Z3(matchPromotion.getLeft());
        Z3(matchPromotion.getRight());
    }

    private final void a4(MatchScoreBoardData matchScoreBoardData, ArrayList<MatchScoreTeam> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f7.c0(0, 0, matchScoreBoardData.getSeasonNum() + ' ' + matchScoreBoardData.getMatchName(), null, null));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            MatchScoreTeam matchScoreTeam = (MatchScoreTeam) obj;
            if (kotlin.jvm.internal.k.a(matchScoreTeam.isLight(), "1")) {
                arrayList2.add(new f7.c0(2, i2, BuildConfig.FLAVOR, matchScoreTeam, null));
            } else {
                arrayList2.add(new f7.c0(1, i2, BuildConfig.FLAVOR, matchScoreTeam, null));
            }
            i = i2;
        }
        this.b.L(arrayList2);
    }

    public void C5(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.b();
        this.b.l0();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public final j7.r O3() {
        return this.b;
    }

    public void q0() {
        String matchName;
        String teamName;
        Team team_b;
        String teamName2;
        Team team_a;
        Match matchF = this.b.f();
        String str = BuildConfig.FLAVOR;
        if (matchF == null || (matchName = matchF.getMatchName()) == null) {
            matchName = BuildConfig.FLAVOR;
        }
        if (matchF == null || (team_a = matchF.getTeam_a()) == null || (teamName = team_a.getTeamName()) == null) {
            teamName = BuildConfig.FLAVOR;
        }
        if (matchF != null && (team_b = matchF.getTeam_b()) != null && (teamName2 = team_b.getTeamName()) != null) {
            str = teamName2;
        }
        if (wa.b.c(matchName) || wa.b.c(teamName) || wa.b.c(str)) {
            this.b.l0();
        } else {
            this.b.a();
            this.c.c(matchName, teamName, str);
        }
    }

    @SuppressLint({"CheckResult"})
    private final void S3(MatchPromotion matchPromotion) {
        Observable map = Observable.just(matchPromotion).map(new w3(new a()));
        kotlin.jvm.internal.k.e(map, "@SuppressLint(\"CheckResu…\n                })\n    }");
        Observable observableCompose = wa.b.a(map, N3()).compose(v2.f.b());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: l7.x3
            public final void accept(Object obj) {
                z3.W3(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.y3
            public final void accept(Object obj) {
                z3.Y3(cVar, obj);
            }
        });
    }
}
