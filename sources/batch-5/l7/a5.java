package l7;

import android.annotation.SuppressLint;
import com.live.bean.NotifyChannel;
import com.live.db.ReservationList;
import com.module.event.HideContentFragmentEvent;
import com.module.event.ShowLiveInfoBarEvent;
import com.module.event.ToStartPlayEvent;
import com.request.bean.ChannelEpg;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a5 implements h9.a, g7.d0, g7.k<HashMap<String, ChannelEpg>> {
    private e9.a a;
    private j7.v b;
    private final String c;
    private int d;
    private Disposable e;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f241g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2) {
            super(1);
            this.f = str;
            this.f241g = str2;
        }

        public final void b(Long it) {
            j7.v vVarF0 = a5.this.f0();
            kotlin.jvm.internal.k.e(it, "it");
            vVarF0.D5(((long) 60) - it.longValue(), this.f, this.f241g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b e = new b();

        b() {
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

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, NotifyChannel> {
        final /* synthetic */ ArrayList<Channel> e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ArrayList<Channel> arrayList, String str) {
            super(1);
            this.e = arrayList;
            this.f = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final NotifyChannel invoke(String it) {
            kotlin.jvm.internal.k.f(it, "it");
            ArrayList<Channel> arrayList = this.e;
            String str = this.f;
            int i8 = 0;
            int i9 = -1;
            for (Object obj : arrayList) {
                int i10 = i8 + 1;
                if (i8 < 0) {
                    ud.j.l();
                }
                Channel channel = (Channel) obj;
                if (-1 == -1 && kotlin.jvm.internal.k.a(str, channel.getChannelCode())) {
                    i9 = i8;
                    break;
                }
                i8 = i10;
            }
            ArrayList<Channel> arrayList2 = this.e;
            av.e.f("a5_x_done", i9, arrayList2.size());
            return new NotifyChannel(i9, arrayList2);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, td.t> {
        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<EpgProgram> arrayList) {
            if (wa.b.d(arrayList)) {
                return;
            }
            j7.v vVarF0 = a5.this.f0();
            String programName = arrayList.get(0).getProgramName();
            if (programName == null) {
                programName = "";
            }
            vVarF0.C1(programName, arrayList.get(0).getStart() + '-' + arrayList.get(0).getStop());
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

    static final class f extends kotlin.jvm.internal.l implements ee.l<String, Boolean> {
        public static final f e = new f();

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

        f() {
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

    static final class g extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ boolean e;
        final /* synthetic */ a5 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(boolean z, a5 a5Var) {
            super(1);
            this.e = z;
            this.f = a5Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }

        public final void b(Boolean bool) {
            re.c.d().m(new ToStartPlayEvent("HomeLive"));
            if (this.e) {
                re.c.d().m(new HideContentFragmentEvent());
                re.c.d().m(new ShowLiveInfoBarEvent());
            }
            g7.f fVar = g7.f.a;
            fVar.X(fVar.o());
            this.f.f0().W2();
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final h e = new h();

        h() {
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

    static final class i extends kotlin.jvm.internal.l implements ee.l<ArrayList<Channel>, ObservableSource<? extends ArrayList<Channel>>> {
        i() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends ArrayList<Channel>> invoke(ArrayList<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            return a5.this.Z(it);
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<ArrayList<Channel>, ObservableSource<? extends NotifyChannel>> {
        j() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends NotifyChannel> invoke(ArrayList<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            return a5.this.X(it);
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<NotifyChannel, td.t> {
        k() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((NotifyChannel) obj);
            return td.t.a;
        }

        public final void b(NotifyChannel it) {
            if (it.getPlayIndex() == -1) {
                j7.v vVarF0 = a5.this.f0();
                kotlin.jvm.internal.k.e(it, "it");
                vVarF0.Y1(it);
            } else {
                j7.v vVarF1 = a5.this.f0();
                kotlin.jvm.internal.k.e(it, "it");
                vVarF1.v4(it);
            }
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final l e = new l();

        l() {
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

    public a5(e9.a activity, j7.v view) {
        kotlin.jvm.internal.k.f(activity, "activity");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = activity;
        this.b = view;
        this.c = a5.class.getSimpleName();
        this.d = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean C0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource L0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ObservableSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource M0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ObservableSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotifyChannel Y(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (NotifyChannel) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Observable<ArrayList<Channel>> Z(ArrayList<Channel> arrayList) {
        int iA = k9.b.a("last_sort");
        if (av.e.m(this, iA, arrayList)) {
            Observable<ArrayList<Channel>> observableNever = Observable.never();
            kotlin.jvm.internal.k.e(observableNever, "never()");
            return observableNever;
        }
        g7.f fVar = g7.f.a;
        if (!fVar.G()) {
            this.d = iA;
        }
        if (iA == 0) {
            arrayList.clear();
            arrayList.addAll(fVar.i());
        } else if (iA == 1) {
            ud.j.n(arrayList, new y4());
        } else if (iA == 2) {
            ud.j.n(arrayList, new z4());
        }
        Observable<ArrayList<Channel>> observableJust = Observable.just(arrayList);
        kotlin.jvm.internal.k.e(observableJust, "just(channelList)");
        return observableJust;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(ObservableEmitter it) {
        kotlin.jvm.internal.k.f(it, "it");
        g7.v vVar = g7.v.a;
        Channel channelV = g7.f.a.v();
        it.onNext(vVar.Y(channelV != null ? channelV.getChannelCode() : null));
        it.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void H() {
        Disposable disposable = this.e;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.e = null;
    }

    public void K() {
        g7.v.a.v();
    }

    @SuppressLint({"CheckResult"})
    public void K0(ArrayList<Channel> channelList) {
        kotlin.jvm.internal.k.f(channelList, "channelList");
        if (wa.b.d(channelList)) {
            return;
        }
        Observable observableJust = Observable.just(channelList);
        final i iVar = new i();
        Observable observableFlatMap = observableJust.flatMap(new Function() { // from class: l7.t4
            public final Object apply(Object obj) {
                return a5.L0(iVar, obj);
            }
        });
        final j jVar = new j();
        Observable observableCompose = observableFlatMap.flatMap(new Function() { // from class: l7.u4
            public final Object apply(Object obj) {
                return a5.M0(jVar, obj);
            }
        }).compose(v2.f.a());
        final k kVar = new k();
        observableCompose.subscribe(new Consumer() { // from class: l7.v4
            public final void accept(Object obj) {
                a5.P0(kVar, obj);
            }
        }, new w4(l.e));
    }

    @Override // g7.d0
    public void a(ReservationList reserve) {
        kotlin.jvm.internal.k.f(reserve, "reserve");
        this.b.b1(reserve);
    }

    public final j7.v f0() {
        return this.b;
    }

    public void g0() {
        g7.v.a.X(this);
    }

    public void k0() {
        g7.v vVar = g7.v.a;
        if (!vVar.U()) {
            vVar.B0(this);
            vVar.f0(this);
            return;
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: l7.l4
            public final void subscribe(ObservableEmitter observableEmitter) {
                a5.n0(observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create<ArrayList<EpgProg…it.onComplete()\n        }");
        Observable observableCompose = wa.b.a(observableCreate, this.a.N3()).compose(v2.f.b());
        final d dVar = new d();
        Consumer consumer = new Consumer() { // from class: l7.r4
            public final void accept(Object obj) {
                a5.o0(dVar, obj);
            }
        };
        final e eVar = e.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.s4
            public final void accept(Object obj) {
                a5.p0(eVar, obj);
            }
        });
    }

    public void s0(int i8) {
        List<Channel> listJ = g7.f.a.j(i8);
        if (wa.b.d(listJ)) {
            return;
        }
        kotlin.jvm.internal.k.c(listJ);
        ArrayList<Channel> arrayList = new ArrayList<>(listJ.size());
        arrayList.addAll(listJ);
        this.b.I3(arrayList);
    }

    @Override // g7.k
    /* JADX INFO: renamed from: u0, reason: from bridge method before code generation */
    public void I0(HashMap<String, ChannelEpg> t) {
        kotlin.jvm.internal.k.f(t, "t");
        k0();
    }

    public void v0(ReservationList reserve, boolean z) {
        kotlin.jvm.internal.k.f(reserve, "reserve");
        if (g7.f.F(g7.f.a, reserve.getChannelCode(), false, 2, null)) {
            return;
        }
        Observable observableJust = Observable.just(reserve.getChannelCode());
        final f fVar = f.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.m4
            public final Object apply(Object obj) {
                return a5.C0(fVar, obj);
            }
        }).compose(v2.f.b());
        final g gVar = new g(z, this);
        Consumer consumer = new Consumer() { // from class: l7.n4
            public final void accept(Object obj) {
                a5.y0(gVar, obj);
            }
        };
        final h hVar = h.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.o4
            public final void accept(Object obj) {
                a5.A0(hVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Observable<NotifyChannel> X(ArrayList<Channel> arrayList) {
        if (wa.b.d(arrayList)) {
            Observable<NotifyChannel> observableNever = Observable.never();
            kotlin.jvm.internal.k.e(observableNever, "never()");
            return observableNever;
        }
        String str = (String) l2.a.a.a(this.a, "live_last_channel_code", arrayList.get(0).getChannelCode());
        Observable<NotifyChannel> map = Observable.just(str).map(new x4(new c(arrayList, str)));
        kotlin.jvm.internal.k.e(map, "channelList: ArrayList<C…elList)\n                }");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d0(Channel channel, Channel channel2) {
        return me.l.e(channel.getName(), channel2.getName(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e0(Channel channel, Channel channel2) {
        return me.l.e(channel2.getName(), channel.getName(), true);
    }

    public void M(String str, String str2) {
        H();
        Observable observableCompose = Observable.interval(1L, 1L, TimeUnit.SECONDS).take(61L).compose(v2.f.b());
        final a aVar = new a(str, str2);
        Consumer consumer = new Consumer() { // from class: l7.p4
            public final void accept(Object obj) {
                a5.P(aVar, obj);
            }
        };
        final b bVar = b.e;
        this.e = observableCompose.subscribe(consumer, new Consumer() { // from class: l7.q4
            public final void accept(Object obj) {
                a5.U(bVar, obj);
            }
        });
    }

    public void q0() {
        g0();
    }
}
