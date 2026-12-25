package l7;

import android.annotation.SuppressLint;
import androidx.fragment.app.Fragment;
import com.module.event.HideContentFragmentEvent;
import com.module.event.ToStartPlayEvent;
import core.request.result.Channel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k4 implements h9.a {
    private e9.c a;
    private j7.u b;
    private final String c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ArrayList<Channel>, ArrayList<Channel>> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<Channel> invoke(ArrayList<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.f.a.k(it);
            return it;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<ArrayList<Channel>, td.t> {
        b() {
            super(1);
        }

        public final void b(ArrayList<Channel> arrayList) {
            k4.this.s().z3();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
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

        static final class a extends kotlin.jvm.internal.l implements ee.a<List<? extends Channel>> {
            public static final a e = new a();

            a() {
                super(0);
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final List<Channel> invoke() {
                g7.f fVar = g7.f.a;
                return fVar.g(fVar.o());
            }
        }

        static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
            final /* synthetic */ kotlin.jvm.internal.u e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(kotlin.jvm.internal.u uVar) {
                super(1);
                this.e = uVar;
            }

            public final void b(int i8) {
                this.e.a = i8;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b(((Number) obj).intValue());
                return td.t.a;
            }
        }

        d() {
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
            kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
            uVar.a = -1;
            fVar.f0(k9.b.b("last_sort", 0), it, listG, a.e, new b(uVar));
            if (uVar.a == -1) {
                return Boolean.FALSE;
            }
            fVar.L();
            fVar.d0(listG);
            fVar.c0(uVar.a);
            return Boolean.TRUE;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        e() {
            super(1);
        }

        public final void b(Boolean bool) {
            p7.s1.l1.c(true);
            re.c.d().m(new HideContentFragmentEvent());
            re.c cVarD = re.c.d();
            e9.c cVarR = k4.this.r();
            kotlin.jvm.internal.k.d(cVarR, "null cannot be cast to non-null type com.live.ui.fragment.SearchLiveFragment");
            Fragment fragmentT6 = ((p7.x2) cVarR).T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            cVarD.m(new ToStartPlayEvent(((p7.e1) fragmentT6).Ga()));
            g7.f fVar = g7.f.a;
            fVar.X(fVar.o());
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

    static final class g extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        g() {
            super(1);
        }

        public final void b(Boolean bool) {
            p7.s1.l1.c(true);
            re.c.d().m(new HideContentFragmentEvent());
            re.c cVarD = re.c.d();
            e9.c cVarR = k4.this.r();
            kotlin.jvm.internal.k.d(cVarR, "null cannot be cast to non-null type com.live.ui.fragment.SearchLiveFragment");
            Fragment fragmentT6 = ((p7.x2) cVarR).T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            cVarD.m(new ToStartPlayEvent(((p7.e1) fragmentT6).Ga()));
            g7.f fVar = g7.f.a;
            fVar.X(fVar.q());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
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

    public void h2() {
    }

    public k4(e9.c fragment, j7.u view) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = fragment;
        this.b = view;
        this.c = k4.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void K(final ArrayList<Channel> arrayList, final Channel channel) {
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: l7.h4
            public final void subscribe(ObservableEmitter observableEmitter) {
                k4.M(arrayList, channel, observableEmitter);
            }
        }).compose(v2.f.b());
        final g gVar = new g();
        Consumer consumer = new Consumer() { // from class: l7.i4
            public final void accept(Object obj) {
                k4.P(gVar, obj);
            }
        };
        final h hVar = h.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.j4
            public final void accept(Object obj) {
                k4.U(hVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(ArrayList freeChannels, Channel channel, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(freeChannels, "$freeChannels");
        kotlin.jvm.internal.k.f(channel, "$channel");
        kotlin.jvm.internal.k.f(it, "it");
        int size = freeChannels.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (kotlin.jvm.internal.k.a(((Channel) freeChannels.get(i8)).getChannelCode(), channel.getChannelCode())) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 != -1) {
            g7.f fVar = g7.f.a;
            fVar.L();
            fVar.d0(freeChannels);
            fVar.c0(i8);
            it.onNext(Boolean.TRUE);
        } else {
            it.onNext(Boolean.FALSE);
        }
        it.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"CheckResult"})
    private final void u() {
        Observable observableJust = Observable.just(this.b.B4());
        final a aVar = a.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.b4
            public final Object apply(Object obj) {
                return k4.w(aVar, obj);
            }
        }).compose(v2.f.b());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: l7.c4
            public final void accept(Object obj) {
                k4.z(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.d4
            public final void accept(Object obj) {
                k4.A(cVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList w(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void X(boolean z, ArrayList<Channel> freeChannels, Channel channel) {
        kotlin.jvm.internal.k.f(freeChannels, "freeChannels");
        kotlin.jvm.internal.k.f(channel, "channel");
        if (g7.f.F(g7.f.a, channel.getChannelCode(), false, 2, null)) {
            return;
        }
        if (z) {
            K(freeChannels, channel);
        } else {
            C(channel);
        }
    }

    public final e9.c r() {
        return this.a;
    }

    public final j7.u s() {
        return this.b;
    }

    private final void C(Channel channel) {
        Observable observableJust = Observable.just(channel.getChannelCode());
        final d dVar = d.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.e4
            public final Object apply(Object obj) {
                return k4.D(dVar, obj);
            }
        }).compose(v2.f.b());
        final e eVar = new e();
        Consumer consumer = new Consumer() { // from class: l7.f4
            public final void accept(Object obj) {
                k4.E(eVar, obj);
            }
        };
        final f fVar = f.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.g4
            public final void accept(Object obj) {
                k4.H(fVar, obj);
            }
        });
    }

    public void q0() {
        u();
    }
}
