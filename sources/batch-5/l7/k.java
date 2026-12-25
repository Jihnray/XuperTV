package l7;

import android.content.Context;
import com.live.R;
import com.module.event.GetLiveFavoriteSucEvent;
import com.module.event.LockChannelEvent;
import com.module.event.ToStartPlayEvent;
import com.request.bean.ChannelEpg;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import core.request.result.FavIdDataItem;
import core.request.result.FavoriteList;
import core.request.result.GetFavoritesResultData;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k implements j7.a, g7.k<HashMap<String, ChannelEpg>>, va.g0, va.w0, va.x0 {
    private g9.d<j7.a> a;
    private j7.b b;
    private final String c;
    private int d;
    private int e;
    private boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<Channel> f250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Boolean> f252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final td.f f253j;
    private final td.f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final td.f f254l;

    static final class a extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (k.this.f) {
                return it;
            }
            g7.w.a.f(it);
            return it;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        public static final b e = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.f.a.k0(it);
            return it;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            for (Channel channel : it) {
                channel.setShowChannelName(q7.a.a(channel));
                ca.q0.a.h(channel);
            }
            return it;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {

        /* synthetic */ class a extends kotlin.jvm.internal.j implements ee.a<List<? extends Channel>> {
            a(Object obj) {
                super(0, obj, k.class, "getOriginPlayList", "getOriginPlayList()Ljava/util/List;", 0);
            }

            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public final List<Channel> invoke() {
                return ((k) this.receiver).a4();
            }
        }

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (!wa.b.d(it)) {
                if (g7.f.a.g0(k9.b.b("last_sort", 0), it, new a(k.this))) {
                    return it;
                }
            }
            return new ArrayList();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, td.t> {
        final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z) {
            super(1);
            this.f = z;
        }

        public final void b(List<Channel> list) {
            k.this.f250g.clear();
            k.this.f250g.addAll(list);
            if (!wa.b.d(list)) {
                j7.b bVarB4 = k.this.b4();
                kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.Channel>{ kotlin.collections.TypeAliasesKt.ArrayList<core.request.result.Channel> }");
                bVarB4.x5((ArrayList) list, this.f);
            } else if (k.this.f) {
                j7.b bVarB5 = k.this.b4();
                kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.Channel>{ kotlin.collections.TypeAliasesKt.ArrayList<core.request.result.Channel> }");
                j7.b.a.a(bVarB5, (ArrayList) list, false, 2, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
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

    static final class g extends kotlin.jvm.internal.l implements ee.a<cb.c> {
        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.c invoke() {
            return new cb.c(k.this);
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.a<cb.n0> {
        h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.n0 invoke() {
            return new cb.n0(k.this);
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.a<cb.g1> {
        i() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.g1 invoke() {
            return new cb.g1(k.this);
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<Integer, ArrayList<Channel>> {
        final /* synthetic */ kotlin.jvm.internal.w<String> f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.u f255g;

        /* synthetic */ class a extends kotlin.jvm.internal.j implements ee.a<List<? extends Channel>> {
            a(Object obj) {
                super(0, obj, k.class, "getOriginPlayList", "getOriginPlayList()Ljava/util/List;", 0);
            }

            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public final List<Channel> invoke() {
                return ((k) this.receiver).a4();
            }
        }

        /* synthetic */ class b extends kotlin.jvm.internal.j implements ee.l<Integer, td.t> {
            b(Object obj) {
                super(1, obj, k.class, "updateCurChannelIndex", "updateCurChannelIndex(I)V", 0);
            }

            public final void d(int i8) {
                ((k) this.receiver).z4(i8);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                d(((Number) obj).intValue());
                return td.t.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(kotlin.jvm.internal.w<String> wVar, kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = wVar;
            this.f255g = uVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<Channel> invoke(Integer it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (!g7.f.a.f0((it.intValue() + 1) % 3, "", k.this.f250g, new a(k.this), new b(k.this))) {
                return new ArrayList<>();
            }
            k.this.v4(it.intValue());
            if (this.f.a.length() > 0) {
                int size = k.this.f250g.size();
                for (int i8 = 0; i8 < size; i8++) {
                    if (kotlin.jvm.internal.k.a(((Channel) k.this.f250g.get(i8)).getChannelCode(), this.f.a)) {
                        this.f255g.a = i8;
                        break;
                    }
                }
            }
            return k.this.f250g;
        }
    }

    /* JADX INFO: renamed from: l7.k$k, reason: collision with other inner class name */
    static final class C0038k extends kotlin.jvm.internal.l implements ee.l<ArrayList<Channel>, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f256g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0038k(kotlin.jvm.internal.u uVar, int i8) {
            super(1);
            this.f = uVar;
            this.f256g = i8;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<Channel> it) {
            if (wa.b.d(it)) {
                return;
            }
            j7.b bVarB4 = k.this.b4();
            kotlin.jvm.internal.k.e(it, "it");
            j7.b.a.a(bVarB4, it, false, 2, null);
            k.this.b4().H3(this.f.a);
            int i8 = (this.f256g + 1) % 3;
            k9.b.d("last_sort", i8);
            k.this.b4().Z1(i8);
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

    static final class m extends kotlin.jvm.internal.l implements ee.a<List<? extends Channel>> {
        public static final m e = new m();

        m() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke() {
            g7.f fVar = g7.f.a;
            if (fVar.s() == -1) {
                return g7.w.a.d();
            }
            if (fVar.s() != fVar.q()) {
                return fVar.j(fVar.s());
            }
            ArrayList<Channel> arrayList = new ArrayList<>();
            fVar.k(arrayList);
            return arrayList;
        }
    }

    static final class n extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        public static final n e = new n();

        n() {
            super(1);
        }

        public final void b(int i8) {
            g7.f.a.c0(i8);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return td.t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z4(int i8) {
    }

    public void h2() {
    }

    public void q0() {
    }

    public k(g9.d<j7.a> frag, j7.b view) {
        kotlin.jvm.internal.k.f(frag, "frag");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = frag;
        this.b = view;
        this.c = k.class.getSimpleName();
        this.d = -1;
        this.e = -1;
        this.f250g = new ArrayList<>();
        this.f251h = -1;
        this.f252i = new LinkedHashMap();
        this.f253j = td.g.a(new h());
        this.k = td.g.a(new g());
        this.f254l = td.g.a(new i());
    }

    private final cb.c W3() {
        return (cb.c) this.k.getValue();
    }

    private final cb.n0 Y3() {
        return (cb.n0) this.f253j.getValue();
    }

    private final cb.g1 Z3() {
        return (cb.g1) this.f254l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Channel> a4() {
        return this.f ? g7.w.a.d() : g7.f.a.j(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c4(k this$0, int i8, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(it, "it");
        it.onNext(this$0.f ? g7.w.a.d() : g7.f.a.g(i8));
        it.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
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
    public static final void p4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList q4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v4(int i8) {
        g7.f fVar = g7.f.a;
        fVar.f0((i8 + 1) % 3, "", fVar.x(), m.e, n.e);
        fVar.z();
    }

    private final void w1() {
        g7.w wVar = g7.w.a;
        if (wVar.e() == 2) {
            wVar.j(3);
            cb.n0.c(Y3(), "live", false, 2, null);
        }
    }

    public void C(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        g7.w.a.j(2);
    }

    public void I4(String errCode, String channelCode) {
        String string;
        kotlin.jvm.internal.k.f(errCode, "errCode");
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f252i.put(channelCode, Boolean.FALSE);
        if (!kotlin.jvm.internal.k.a(errCode, "portal100061")) {
            Context contextG6 = this.a.G6();
            Context contextG7 = this.a.G6();
            if (contextG7 == null || (string = contextG7.getString(R.string.favorite_failed)) == null) {
                string = "";
            }
            ca.s1.i(contextG6, string, new int[0]);
            return;
        }
        Context contextG8 = this.a.G6();
        if (contextG8 != null) {
            ca.s1.i(contextG8, contextG8.getString(com.module.R.string.error_code_user_type) + "11" + contextG8.getString(com.module.R.string.user_ef11), new int[0]);
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.String] */
    @Override // j7.a
    public void J0(int i8) {
        if (wa.b.d(this.f250g)) {
            return;
        }
        kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        wVar.a = "";
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        g9.d<j7.a> dVar = this.a;
        kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveChannelFrag");
        int iQa = ((p7.k0) dVar).qa();
        uVar.a = iQa;
        if (iQa > -1) {
            wVar.a = this.f250g.get(iQa).getChannelCode();
        }
        int iB = k9.b.b("last_sort", 0);
        Observable observableJust = Observable.just(Integer.valueOf(iB));
        final j jVar = new j(wVar, uVar);
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.h
            public final Object apply(Object obj) {
                return k.q4(jVar, obj);
            }
        }).compose(v2.f.b());
        final C0038k c0038k = new C0038k(uVar, iB);
        Consumer consumer = new Consumer() { // from class: l7.i
            public final void accept(Object obj) {
                k.u4(c0038k, obj);
            }
        };
        final l lVar = l.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.j
            public final void accept(Object obj) {
                k.p4(lVar, obj);
            }
        });
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void P1(String errCode, String channelCode) {
        String string;
        kotlin.jvm.internal.k.f(errCode, "errCode");
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f252i.put(channelCode, Boolean.FALSE);
        Context contextG6 = this.a.G6();
        Context contextG7 = this.a.G6();
        if (contextG7 == null || (string = contextG7.getString(R.string.rm_favorite_failed)) == null) {
            string = "";
        }
        ca.s1.i(contextG6, string, new int[0]);
    }

    @Override // j7.a
    public boolean V1(int i8) {
        Channel channel;
        List mosaicChannes;
        return wa.b.g(this.f250g) && (channel = (Channel) ud.j.C(this.f250g, i8)) != null && (mosaicChannes = channel.getMosaicChannes()) != null && mosaicChannes.size() == 4;
    }

    public final j7.b b4() {
        return this.b;
    }

    @Override // j7.a
    public void c3() {
        g7.v.a.B0(this);
    }

    public void f6(Channel channel, int i8) {
        kotlin.jvm.internal.k.f(channel, "channel");
        this.f252i.put(channel.getChannelCode(), Boolean.FALSE);
        channel.setFav(false);
        g7.w.a.b(channel.getChannelCode());
        if (!kotlin.jvm.internal.k.a(channel, ud.j.C(this.f250g, i8))) {
            int size = this.f250g.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    i8 = -1;
                    break;
                } else {
                    if (kotlin.jvm.internal.k.a(this.f250g.get(i9).getChannelCode(), channel.getChannelCode())) {
                        i8 = i9;
                        break;
                    }
                    i9++;
                }
            }
        }
        if (i8 == -1) {
            return;
        }
        if (!this.f) {
            this.b.g2(i8, false);
        } else {
            this.f250g.remove(i8);
            this.b.D2(this.f250g);
        }
    }

    public void g0(GetFavoritesResultData getFavoritesResultData) {
        g7.w wVar = g7.w.a;
        wVar.j(1);
        wVar.i(getFavoritesResultData != null ? getFavoritesResultData.getFavoriteList() : null);
        re.c.d().m(new GetLiveFavoriteSucEvent());
    }

    @Override // j7.a
    public void h3(int i8, String parentType) {
        kotlin.jvm.internal.k.f(parentType, "parentType");
        if (!(!this.f250g.isEmpty()) || i8 >= this.f250g.size()) {
            return;
        }
        Channel channel = this.f250g.get(i8);
        kotlin.jvm.internal.k.e(channel, "mCurChannels[position]");
        Channel channel2 = channel;
        g7.f fVar = g7.f.a;
        if (g7.f.F(fVar, channel2.getChannelCode(), false, 2, null)) {
            int iS = fVar.s();
            int i9 = this.e;
            if ((iS == i9 || i9 != fVar.q()) && !g7.j.d(g7.j.a, channel2, null, null, 4, null)) {
                return;
            }
        }
        fVar.L();
        fVar.d0(this.f250g);
        fVar.c0(i8);
        fVar.Y(this.f251h);
        if (this.f) {
            fVar.X(-1);
        } else {
            fVar.X(this.e);
        }
        if (fVar.D()) {
            Channel channelV = fVar.v();
            ca.p1.a.y(channelV != null ? channelV.getChannelCode() : null);
        }
        re.c.d().m(new ToStartPlayEvent(parentType));
    }

    public void i2(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f252i.put(channelCode, Boolean.TRUE);
    }

    public void k6(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f252i.put(channelCode, Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036 */
    @Override // j7.a
    public void m0(final int i8, boolean z, int i9, int i10, boolean z2, boolean z3) {
        if (z) {
            this.d = i8;
        } else {
            this.d = -1;
        }
        w1();
        if ((i9 == 2 && z2) || ((i9 == 3 && i8 == this.d) || (i9 == 4 && i10 == i8))) {
            this.f251h = i9;
            this.e = i8;
            this.f = z2;
            if (i9 == 4) {
                ChildColumn childColumnM = g7.f.a.m();
                boolean z5 = false;
                if (childColumnM != null && i8 == childColumnM.getId()) {
                    z5 = true;
                }
                if (!z5) {
                    this.b.E2();
                }
            } else {
                this.b.E2();
            }
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: l7.a
                public final void subscribe(ObservableEmitter observableEmitter) {
                    k.c4(this.a, i8, observableEmitter);
                }
            });
            final a aVar = new a();
            Observable map = observableCreate.map(new Function() { // from class: l7.b
                public final Object apply(Object obj) {
                    return k.d4(aVar, obj);
                }
            });
            final b bVar = b.e;
            Observable map2 = map.map(new Function() { // from class: l7.c
                public final Object apply(Object obj) {
                    return k.f4(bVar, obj);
                }
            });
            final c cVar = c.e;
            Observable map3 = map2.map(new Function() { // from class: l7.d
                public final Object apply(Object obj) {
                    return k.j4(cVar, obj);
                }
            });
            final d dVar = new d();
            Observable observableCompose = map3.map(new Function() { // from class: l7.e
                public final Object apply(Object obj) {
                    return k.k4(dVar, obj);
                }
            }).compose(v2.f.b());
            final e eVar = new e(z3);
            Consumer consumer = new Consumer() { // from class: l7.f
                public final void accept(Object obj) {
                    k.l4(eVar, obj);
                }
            };
            final f fVar = f.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: l7.g
                public final void accept(Object obj) {
                    k.n4(fVar, obj);
                }
            });
        }
    }

    public void m1(List<FavIdDataItem> favId, Channel channel, int i8) {
        kotlin.jvm.internal.k.f(favId, "favId");
        kotlin.jvm.internal.k.f(channel, "channel");
        this.f252i.put(channel.getChannelCode(), Boolean.FALSE);
        ca.p1.a.d(ca.p1.b.a.a(), channel.getChannelCode(), channel.getName(), 0L);
        channel.setFav(true);
        if (!kotlin.jvm.internal.k.a(channel, ud.j.C(this.f250g, i8))) {
            int size = this.f250g.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    i8 = -1;
                    break;
                } else {
                    if (kotlin.jvm.internal.k.a(this.f250g.get(i9).getChannelCode(), channel.getChannelCode())) {
                        i8 = i9;
                        break;
                    }
                    i9++;
                }
            }
        }
        if (i8 == -1) {
            return;
        }
        this.b.g2(i8, true);
        g7.w.a.a((FavIdDataItem) ud.j.C(favId, 0), channel.getSupportVideoType());
    }

    @Override // g7.k
    /* JADX INFO: renamed from: o4, reason: from bridge method before code generation */
    public void I0(HashMap<String, ChannelEpg> t) {
        kotlin.jvm.internal.k.f(t, "t");
        this.b.c6(t);
    }

    @Override // j7.a
    public void r2() {
        g7.v vVar = g7.v.a;
        vVar.B0(this);
        vVar.f0(this);
    }

    @Override // j7.a
    public void x3(int i8, boolean z) {
        if (wa.b.d(this.f250g)) {
            return;
        }
        Channel channel = this.f250g.get(i8);
        kotlin.jvm.internal.k.e(channel, "mCurChannels[selectedPos]");
        channel.setLock(z);
        this.b.L2(i8, z);
    }

    @Override // j7.a
    public Channel z1(int i8) {
        if (wa.b.d(this.f250g) || i8 < 0 || i8 > this.f250g.size() - 1) {
            return null;
        }
        return this.f250g.get(i8);
    }

    @Override // j7.a
    public void I2(int i8) {
        if (V1(i8) || wa.b.d(this.f250g) || i8 == -1) {
            return;
        }
        Channel channel = this.f250g.get(i8);
        kotlin.jvm.internal.k.e(channel, "mCurChannels[selectedPos]");
        re.c.d().m(new LockChannelEvent(channel));
    }

    @Override // j7.a
    public void w2(int i8) {
        if (!V1(i8) && !wa.b.d(this.f250g) && i8 >= 0 && i8 < this.f250g.size()) {
            Channel channel = this.f250g.get(i8);
            kotlin.jvm.internal.k.e(channel, "mCurChannels[selectedPos]");
            Channel channel2 = channel;
            if (kotlin.jvm.internal.k.a("1", channel2.getRestricted()) || kotlin.jvm.internal.k.a(this.f252i.get(channel2.getChannelCode()), Boolean.TRUE)) {
                return;
            }
            FavoriteList favoriteListC = g7.w.a.c(channel2);
            if (favoriteListC != null) {
                cb.g1 g1VarZ3 = Z3();
                String contentId = favoriteListC.getContentId();
                if (contentId == null) {
                    contentId = "";
                }
                g1VarZ3.b("2", contentId, channel2, i8);
                return;
            }
            W3().b("2", channel2, i8);
        }
    }
}
