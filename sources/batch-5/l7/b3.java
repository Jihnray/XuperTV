package l7;

import com.live.bean.ReserveDate;
import com.live.db.ReservationList;
import com.module.event.HideContentFragmentEvent;
import com.module.event.ToStartPlayEvent;
import core.request.result.Channel;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b3 implements j7.g {
    private g9.d<j7.g> a;
    private j7.h b;
    private final String c;
    private ArrayList<ReservationList> d;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ReservationList, ReservationList> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ReservationList invoke(ReservationList it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.v.a.z(it);
            return it;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<ReservationList, td.t> {
        b() {
            super(1);
        }

        public final void b(ReservationList reservationList) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ReservationList) obj);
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

    static final class d extends kotlin.jvm.internal.l implements ee.l<String, Boolean> {
        public static final d e = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(String it) {
            kotlin.jvm.internal.k.f(it, "it");
            return Boolean.valueOf(g7.v.a.A(it));
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        e() {
            super(1);
        }

        public final void b(Boolean it) {
            kotlin.jvm.internal.k.e(it, "it");
            if (it.booleanValue()) {
                b3.this.v0().U5();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final f e = new f();

        f() {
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

    static final class g extends kotlin.jvm.internal.l implements ee.l<ReservationList, ReservationList> {
        final /* synthetic */ ReservationList f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ReservationList reservationList) {
            super(1);
            this.f = reservationList;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ReservationList invoke(ReservationList it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (b3.this.s0(this.f)) {
                b3.this.d.remove(this.f);
                this.f.setRestore(1);
                this.f.setReserve(true);
            } else {
                b3.this.d.add(this.f);
                this.f.setRestore(0);
                this.f.setReserve(false);
            }
            return it;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<ReservationList, ReservationList> {
        final /* synthetic */ ReservationList e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ReservationList reservationList) {
            super(1);
            this.e = reservationList;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ReservationList invoke(ReservationList it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.v.a.C0(this.e);
            return it;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<ReservationList, td.t> {
        i() {
            super(1);
        }

        public final void b(ReservationList reservationList) {
            b3.this.v0().u2();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ReservationList) obj);
            return td.t.a;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final j e = new j();

        j() {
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

    static final class k extends kotlin.jvm.internal.l implements ee.l<Long, ArrayList<ReserveDate>> {
        public static final k e = new k();

        k() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<ReserveDate> invoke(Long nowTime) {
            kotlin.jvm.internal.k.f(nowTime, "nowTime");
            return g7.v.a.d0(nowTime.longValue());
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<ArrayList<ReserveDate>, td.t> {
        l() {
            super(1);
        }

        public final void b(ArrayList<ReserveDate> it) {
            j7.h hVarV0 = b3.this.v0();
            kotlin.jvm.internal.k.e(it, "it");
            hVarV0.D0(it);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final m e = new m();

        m() {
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

    static final class n extends kotlin.jvm.internal.l implements ee.l<String, ArrayList<ReservationList>> {
        public static final n e = new n();

        n() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<ReservationList> invoke(String it) {
            kotlin.jvm.internal.k.f(it, "it");
            return g7.v.a.e0(it);
        }
    }

    static final class o extends kotlin.jvm.internal.l implements ee.l<ArrayList<ReservationList>, ArrayList<ReservationList>> {
        o() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<ReservationList> invoke(ArrayList<ReservationList> it) {
            kotlin.jvm.internal.k.f(it, "it");
            b3 b3Var = b3.this;
            for (ReservationList reservationList : it) {
                if (b3Var.s0(reservationList)) {
                    reservationList.setRestore(0);
                    reservationList.setReserve(false);
                }
            }
            return it;
        }
    }

    static final class p extends kotlin.jvm.internal.l implements ee.l<ArrayList<ReservationList>, td.t> {
        p() {
            super(1);
        }

        public final void b(ArrayList<ReservationList> it) {
            j7.h hVarV0 = b3.this.v0();
            kotlin.jvm.internal.k.e(it, "it");
            hVarV0.E4(it);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class q extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final q e = new q();

        q() {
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

    static final class r extends kotlin.jvm.internal.l implements ee.l<String, Boolean> {
        public static final r e = new r();

        static final class a extends kotlin.jvm.internal.l implements ee.a<List<? extends Channel>> {
            final /* synthetic */ List<Channel> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(List<Channel> list) {
                super(0);
                this.e = list;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final List<Channel> invoke() {
                return this.e;
            }
        }

        r() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(String it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.f fVar = g7.f.a;
            List<Channel> listG = fVar.g(fVar.o());
            if (wa.b.d(listG)) {
                return Boolean.FALSE;
            }
            int i8 = 0;
            fVar.g0(k9.b.b("last_sort", 0), listG, new a(listG));
            int size = listG.size();
            while (true) {
                if (i8 >= size) {
                    i8 = -1;
                    break;
                }
                if (kotlin.jvm.internal.k.a(listG.get(i8).getChannelCode(), it)) {
                    break;
                }
                i8++;
            }
            if (i8 == -1) {
                return Boolean.FALSE;
            }
            g7.f fVar2 = g7.f.a;
            fVar2.L();
            fVar2.d0(listG);
            fVar2.c0(i8);
            return Boolean.TRUE;
        }
    }

    static final class s extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        s() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }

        public final void b(Boolean bool) {
            re.c.d().m(new HideContentFragmentEvent());
            re.c cVarD = re.c.d();
            g9.d<j7.g> dVarU0 = b3.this.u0();
            kotlin.jvm.internal.k.d(dVarU0, "null cannot be cast to non-null type com.live.ui.fragment.LiveReserveFragment");
            cVarD.m(new ToStartPlayEvent(((p7.z1) dVarU0).N9()));
        }
    }

    static final class t extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final t e = new t();

        t() {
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

    public b3(g9.d<j7.g> fragment, j7.h view) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = fragment;
        this.b = view;
        this.c = b3.class.getSimpleName();
        this.d = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList I0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList K0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Q0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReservationList X(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ReservationList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(b3 this$0) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        this$0.d.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReservationList n0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ReservationList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReservationList o0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ReservationList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s0(ReservationList reservationList) {
        boolean z = false;
        for (ReservationList reservationList2 : this.d) {
            if (kotlin.jvm.internal.k.a(reservationList2.getChannelCode(), reservationList.getChannelCode()) && kotlin.jvm.internal.k.a(reservationList2.getContent(), reservationList.getContent()) && kotlin.jvm.internal.k.a(reservationList2.getDate(), reservationList.getDate()) && kotlin.jvm.internal.k.a(reservationList2.getTime(), reservationList.getTime())) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList y0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    @Override // j7.g
    public void e3() {
        Observable observableFromIterable = Observable.fromIterable(this.d);
        final a aVar = a.e;
        Observable observableCompose = observableFromIterable.map(new Function() { // from class: l7.g2
            public final Object apply(Object obj) {
                return b3.X(aVar, obj);
            }
        }).compose(v2.f.b());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: l7.r2
            public final void accept(Object obj) {
                b3.Y(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.t2
            public final void accept(Object obj) {
                b3.Z(cVar, obj);
            }
        }, new Action() { // from class: l7.u2
            public final void run() {
                b3.d0(this.a);
            }
        });
    }

    @Override // j7.g
    public void m3(ReservationList reservationList) {
        if (reservationList == null) {
            return;
        }
        if (reservationList.isPlaying()) {
            if (g7.f.F(g7.f.a, reservationList.getChannelCode(), false, 2, null)) {
                return;
            }
            P0(reservationList);
            return;
        }
        Observable observableJust = Observable.just(reservationList);
        final g gVar = new g(reservationList);
        Observable map = observableJust.map(new Function() { // from class: l7.i2
            public final Object apply(Object obj) {
                return b3.n0(gVar, obj);
            }
        });
        final h hVar = new h(reservationList);
        Observable observableCompose = map.map(new Function() { // from class: l7.j2
            public final Object apply(Object obj) {
                return b3.o0(hVar, obj);
            }
        }).compose(v2.f.b());
        final i iVar = new i();
        Consumer consumer = new Consumer() { // from class: l7.k2
            public final void accept(Object obj) {
                b3.p0(iVar, obj);
            }
        };
        final j jVar = j.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.l2
            public final void accept(Object obj) {
                b3.k0(jVar, obj);
            }
        });
    }

    public final g9.d<j7.g> u0() {
        return this.a;
    }

    public final j7.h v0() {
        return this.b;
    }

    private final void P0(ReservationList reservationList) {
        Observable observableJust = Observable.just(reservationList.getChannelCode());
        final r rVar = r.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.m2
            public final Object apply(Object obj) {
                return b3.Q0(rVar, obj);
            }
        }).compose(v2.f.b());
        final s sVar = new s();
        Consumer consumer = new Consumer() { // from class: l7.n2
            public final void accept(Object obj) {
                b3.S0(sVar, obj);
            }
        };
        final t tVar = t.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.o2
            public final void accept(Object obj) {
                b3.T0(tVar, obj);
            }
        });
    }

    @Override // j7.g
    public void D2(String str) {
        if (wa.b.c(str)) {
            return;
        }
        Observable observableJust = Observable.just(str);
        final n nVar = n.e;
        Observable map = observableJust.map(new Function() { // from class: l7.v2
            public final Object apply(Object obj) {
                return b3.I0(nVar, obj);
            }
        });
        final o oVar = new o();
        map.map(new Function() { // from class: l7.w2
            public final Object apply(Object obj) {
                return b3.K0(oVar, obj);
            }
        }).compose(v2.f.b()).subscribe(new x2(new p()), new y2(q.e));
    }

    @Override // j7.g
    public void O1(String str) {
        if (wa.b.c(str)) {
            return;
        }
        kotlin.jvm.internal.k.c(str);
        Observable observableJust = Observable.just(str);
        final d dVar = d.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.p2
            public final Object apply(Object obj) {
                return b3.e0(dVar, obj);
            }
        }).compose(v2.f.b());
        final e eVar = new e();
        Consumer consumer = new Consumer() { // from class: l7.q2
            public final void accept(Object obj) {
                b3.f0(eVar, obj);
            }
        };
        final f fVar = f.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.s2
            public final void accept(Object obj) {
                b3.g0(fVar, obj);
            }
        });
    }

    @Override // j7.g
    public void W() {
        Observable observableCompose = Observable.just(Long.valueOf(System.currentTimeMillis())).map(new z2(k.e)).compose(v2.f.b());
        final l lVar = new l();
        Consumer consumer = new Consumer() { // from class: l7.a3
            public final void accept(Object obj) {
                b3.A0(lVar, obj);
            }
        };
        final m mVar = m.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.h2
            public final void accept(Object obj) {
                b3.C0(mVar, obj);
            }
        });
    }

    public void q0() {
        W();
    }
}
