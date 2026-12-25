package k7;

import android.annotation.SuppressLint;
import cb.h2;
import cb.n1;
import core.request.result.MatchPromotion;
import core.request.result.MatchScoreBoardData;
import core.request.result.MatchScoreGroup;
import core.request.result.MatchScoreTeam;
import core.request.result.ShelveMatchList;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import va.j1;
import va.z0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c0 implements i7.l, j1, z0 {
    private e9.a a;
    private i7.m b;
    private final td.f c;
    private final n1 d;

    static final class a extends kotlin.jvm.internal.l implements ee.a<h2> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final h2 invoke() {
            return new h2(c0.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<MatchPromotion, f7.c0> {
        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f7.c0 invoke(MatchPromotion it) {
            kotlin.jvm.internal.k.f(it, "it");
            c0.this.I3(it);
            c0.this.b4(it);
            ArrayList arrayList = new ArrayList();
            int iJ3 = c0.this.J3(it, 0) - 1;
            int iL3 = c0.this.L3(iJ3);
            c0.this.S3(it, arrayList);
            return new f7.c0(4, 0, "", null, new f7.d0(it, arrayList, iJ3, iL3));
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<f7.c0, td.t> {
        c() {
            super(1);
        }

        public final void b(f7.c0 it) {
            i7.m mVarQ3 = c0.this.Q3();
            kotlin.jvm.internal.k.e(it, "it");
            mVarQ3.T(it);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((f7.c0) obj);
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d e = new d();

        d() {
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
    public final int L3(int i8) {
        int i9 = 1;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 *= 2;
        }
        return i9;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0083 */
    /* JADX WARN: Code duplicated, block: B:40:0x008d */
    public void e5(MatchScoreBoardData matchScoreBoardData) {
        boolean z;
        if (wa.b.d(matchScoreBoardData != null ? matchScoreBoardData.getTeamList() : null)) {
            if (wa.b.d(matchScoreBoardData != null ? matchScoreBoardData.getGroupList() : null)) {
                if ((matchScoreBoardData != null ? matchScoreBoardData.getPromotionList() : null) != null) {
                    this.b.c0(false);
                    this.b.x();
                    return;
                }
            }
        }
        boolean z2 = true;
        if (kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "1") && wa.b.g(matchScoreBoardData.getTeamList())) {
            this.b.c0(false);
            ArrayList teamList = matchScoreBoardData.getTeamList();
            kotlin.jvm.internal.k.c(teamList);
            c4(matchScoreBoardData, teamList);
            z = true;
        } else {
            z = false;
        }
        if (!kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "2")) {
            if (kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "3")) {
                if (wa.b.g(matchScoreBoardData.getGroupList())) {
                    this.b.c0(false);
                    ArrayList groupList = matchScoreBoardData.getGroupList();
                    kotlin.jvm.internal.k.c(groupList);
                    U3(groupList);
                    z = true;
                }
            }
        } else if (wa.b.g(matchScoreBoardData.getGroupList())) {
            this.b.c0(false);
            ArrayList groupList2 = matchScoreBoardData.getGroupList();
            kotlin.jvm.internal.k.c(groupList2);
            U3(groupList2);
            z = true;
        }
        if (!kotlin.jvm.internal.k.a(matchScoreBoardData != null ? matchScoreBoardData.getType() : null, "3") || matchScoreBoardData.getPromotionList() == null) {
            z2 = z;
        } else {
            this.b.c0(false);
            MatchPromotion promotionList = matchScoreBoardData.getPromotionList();
            kotlin.jvm.internal.k.c(promotionList);
            W3(promotionList);
        }
        if (z2) {
            return;
        }
        this.b.c0(false);
        this.b.x();
    }

    public void h2() {
    }

    public c0(e9.a act, i7.m view) {
        kotlin.jvm.internal.k.f(act, "act");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = act;
        this.b = view;
        this.c = td.g.a(new a());
        this.d = new n1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I3(MatchPromotion matchPromotion) {
        if (matchPromotion == null) {
            return;
        }
        if (matchPromotion.getLeft() == null && matchPromotion.getRight() == null) {
            matchPromotion.setLeft(new MatchPromotion(matchPromotion.getScore(), matchPromotion.getLeftName(), "", matchPromotion.getLeftLogo(), "", null, null));
            matchPromotion.setRight(new MatchPromotion(matchPromotion.getScore(), "", matchPromotion.getRightName(), "", matchPromotion.getRightLogo(), null, null));
        } else {
            I3(matchPromotion.getLeft());
            I3(matchPromotion.getRight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int J3(MatchPromotion matchPromotion, int i8) {
        if (matchPromotion == null) {
            return i8;
        }
        return matchPromotion.getLeft() == null ? i8 + 1 : J3(matchPromotion.getLeft(), i8 + 1);
    }

    private final h2 O3() {
        return (h2) this.c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S3(MatchPromotion matchPromotion, ArrayList<MatchPromotion> arrayList) {
        MatchPromotion right;
        MatchPromotion left;
        if (matchPromotion != null && matchPromotion.getLeft() == null && matchPromotion.getRight() == null) {
            arrayList.add(matchPromotion);
        }
        if (matchPromotion != null && (left = matchPromotion.getLeft()) != null) {
            S3(left, arrayList);
        }
        if (matchPromotion == null || (right = matchPromotion.getRight()) == null) {
            return;
        }
        S3(right, arrayList);
    }

    private final void U3(ArrayList<MatchScoreGroup> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int i8 = 0;
        for (Object obj : arrayList) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                ud.j.l();
            }
            MatchScoreGroup matchScoreGroup = (MatchScoreGroup) obj;
            if (i8 != 0) {
                arrayList2.add(new f7.c0(3, 0, "", null, null));
            }
            arrayList2.add(new f7.c0(0, 0, matchScoreGroup.getGroupName(), null, null));
            int i10 = 0;
            for (Object obj2 : matchScoreGroup.getTeamList()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    ud.j.l();
                }
                arrayList2.add(new f7.c0(1, i11, "", (MatchScoreTeam) obj2, null));
                i10 = i11;
            }
            i8 = i9;
        }
        this.b.L(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f7.c0 Y3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (f7.c0) tmp0.invoke(obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void b4(MatchPromotion matchPromotion) {
        if (matchPromotion == null) {
            return;
        }
        if (wa.b.c(matchPromotion.getScore())) {
            matchPromotion.setLeftScore("-1");
            matchPromotion.setRightScore("-1");
        } else {
            String score = matchPromotion.getScore();
            List listT = score != null ? me.l.T(score, new String[]{"-"}, false, 0, 6, null) : null;
            if ((listT != null ? listT.size() : 0) >= 2) {
                kotlin.jvm.internal.k.c(listT);
                matchPromotion.setLeftScore((String) listT.get(0));
                matchPromotion.setRightScore((String) listT.get(1));
            } else {
                matchPromotion.setLeftScore("-1");
                matchPromotion.setRightScore("-1");
            }
        }
        b4(matchPromotion.getLeft());
        b4(matchPromotion.getRight());
    }

    private final void c4(MatchScoreBoardData matchScoreBoardData, ArrayList<MatchScoreTeam> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f7.c0(0, 0, matchScoreBoardData.getSeasonNum() + ' ' + matchScoreBoardData.getMatchName(), null, null));
        int i8 = 0;
        for (Object obj : arrayList) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                ud.j.l();
            }
            arrayList2.add(new f7.c0(1, i9, "", (MatchScoreTeam) obj, null));
            i8 = i9;
        }
        this.b.L(arrayList2);
    }

    public void C5(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.b.c0(false);
        this.b.x();
    }

    public void M5(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.b.c0(false);
        this.b.y();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void P3() {
        this.b.c0(true);
        O3().b();
    }

    public final i7.m Q3() {
        return this.b;
    }

    public void R5(ShelveMatchList shelveMatchList) {
        List matchList;
        int size = 0;
        this.b.c0(false);
        if (shelveMatchList != null && (matchList = shelveMatchList.getMatchList()) != null) {
            size = matchList.size();
        }
        if (size <= 0) {
            this.b.x();
            return;
        }
        i7.m mVar = this.b;
        kotlin.jvm.internal.k.c(shelveMatchList);
        List matchList2 = shelveMatchList.getMatchList();
        kotlin.jvm.internal.k.c(matchList2);
        mVar.N(matchList2);
    }

    @Override // i7.l
    public void f1(String matchName) {
        kotlin.jvm.internal.k.f(matchName, "matchName");
        this.b.G0();
        this.b.c0(true);
        this.d.c(matchName, "", "");
    }

    @SuppressLint({"CheckResult"})
    private final void W3(MatchPromotion matchPromotion) {
        Observable observableJust = Observable.just(matchPromotion);
        final b bVar = new b();
        Observable map = observableJust.map(new Function() { // from class: k7.z
            public final Object apply(Object obj) {
                return c0.Y3(bVar, obj);
            }
        });
        kotlin.jvm.internal.k.e(map, "@SuppressLint(\"CheckResu…\n                })\n    }");
        Observable observableCompose = wa.b.a(map, N3()).compose(v2.f.a());
        final c cVar = new c();
        Consumer consumer = new Consumer() { // from class: k7.a0
            public final void accept(Object obj) {
                c0.Z3(cVar, obj);
            }
        };
        final d dVar = d.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: k7.b0
            public final void accept(Object obj) {
                c0.a4(dVar, obj);
            }
        });
    }

    public void q0() {
        P3();
    }
}
