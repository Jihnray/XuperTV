package l7;

import android.content.Context;
import com.live.bean.InfoBarBean;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.entity.RangerPlayTag;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import core.request.result.LiveAddress;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v3 implements j7.o {
    private e9.c a;
    private j7.p b;
    private final String c;
    private Disposable d;
    private String e;
    private Channel f;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ArrayList<Media>, td.t> {
        final /* synthetic */ kotlin.jvm.internal.s f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Channel f257g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.s sVar, Channel channel) {
            super(1);
            this.f = sVar;
            this.f257g = channel;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<Media> mediaList) {
            if (mediaList.isEmpty()) {
                if (this.f.a) {
                    v3.this.H().y(21);
                }
            } else {
                String channelCode = this.f257g.getChannelCode();
                String value = RangerPlayTag.LIVE.getValue();
                String name = this.f257g.getName();
                kotlin.jvm.internal.k.e(mediaList, "mediaList");
                v3.this.H().J(new Program(channelCode, value, name, "-1", "match", "user", mediaList, mediaList.get(0).getName(), 0L), this.f257g.getChannelCode());
            }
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

    static final class c extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        final /* synthetic */ Channel e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Channel channel) {
            super(1);
            this.e = channel;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final InfoBarBean invoke(InfoBarBean it) {
            kotlin.jvm.internal.k.f(it, "it");
            String quality = this.e.getQuality();
            String str = "HD";
            if (quality != null) {
                switch (quality.hashCode()) {
                    case 49:
                        quality.equals("1");
                        break;
                    case 50:
                        if (quality.equals("2")) {
                            str = "HD+";
                        }
                        break;
                    case 51:
                        if (quality.equals("3")) {
                            str = "UHD";
                        }
                        break;
                }
            }
            it.setVideoQuality(str);
            return it;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        final /* synthetic */ InfoBarBean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InfoBarBean infoBarBean) {
            super(1);
            this.e = infoBarBean;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final InfoBarBean invoke(InfoBarBean it) {
            kotlin.jvm.internal.k.f(it, "it");
            it.getInfoBarEpgs().clear();
            it.getInfoBarEpgs().addAll(g7.v.a.Y(this.e.getChannelCode()));
            return it;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        public static final e e = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final InfoBarBean invoke(InfoBarBean it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (wa.b.d(it.getInfoBarEpgs())) {
                return it;
            }
            long j2 = m2.d.j(((EpgProgram) it.getInfoBarEpgs().get(0)).getStartTime(), "yyyyMMddHHmmss");
            long j8 = m2.d.j(((EpgProgram) it.getInfoBarEpgs().get(0)).getEndTime(), "yyyyMMddHHmmss");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j2 <= jCurrentTimeMillis) {
                it.setProcess((int) ((((long) 100) * (jCurrentTimeMillis - j2)) / (j8 - j2)));
            }
            return it;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, td.t> {
        final /* synthetic */ s7.r e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(s7.r rVar) {
            super(1);
            this.e = rVar;
        }

        public final void b(InfoBarBean it) {
            s7.r rVar = this.e;
            if (rVar != null) {
                kotlin.jvm.internal.k.e(it, "it");
                rVar.d(it);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((InfoBarBean) obj);
            return td.t.a;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        final /* synthetic */ s7.r e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(s7.r rVar) {
            super(1);
            this.e = rVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            s7.r rVar = this.e;
            if (rVar != null) {
                rVar.b();
            }
            th.printStackTrace();
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Long, Boolean> {
        public static final h e = new h();

        h() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Long it) {
            kotlin.jvm.internal.k.f(it, "it");
            return Boolean.valueOf(eb.z.a.n());
        }
    }

    public static final class i implements Observer<Long> {
        public void onError(Throwable e) {
            kotlin.jvm.internal.k.f(e, "e");
        }

        i() {
        }

        public void a(long j2) {
            Disposable disposable = v3.this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            v3.this.u();
        }

        public void onComplete() {
            eb.p.a.b(32600);
            eb.z.a.p(true);
            v3.this.u();
        }

        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            a(((Number) obj).longValue());
        }

        public void onSubscribe(Disposable d) {
            kotlin.jvm.internal.k.f(d, "d");
            v3.this.d = d;
        }
    }

    private final boolean K(Channel channel) {
        String supportVideoType;
        if (channel != null) {
            String supportVideoType2 = channel.getSupportVideoType();
            if (supportVideoType2 == null || supportVideoType2.length() == 0) {
                supportVideoType = "";
            } else {
                supportVideoType = channel.getSupportVideoType();
                kotlin.jvm.internal.k.c(supportVideoType);
            }
            if (m2.c.n()) {
                k9.d dVar = k9.d.a;
                if (me.l.h(dVar.u(), supportVideoType, true) || me.l.t(channel.getName(), dVar.z0(), false, 2, null)) {
                    d0();
                    return true;
                }
            }
        }
        return false;
    }

    public void q0() {
    }

    public v3(e9.c fragment, j7.p view) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = fragment;
        this.b = view;
        this.c = v3.class.getSimpleName();
        this.e = "";
    }

    private final void A(final Channel channel) {
        eb.z zVar = eb.z.a;
        eb.z.a aVar = eb.z.a.b;
        List listI = zVar.i(aVar);
        final List listJ = zVar.j(aVar);
        if ((listI == null || listI.isEmpty()) || wa.b.d(channel.getLiveAddressList())) {
            return;
        }
        if (listJ == null || listJ.isEmpty()) {
            return;
        }
        final kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        String quality = channel.getQuality();
        uVar.a = quality != null ? Integer.parseInt(quality) : 1;
        final kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: l7.s3
            public final void subscribe(ObservableEmitter observableEmitter) {
                v3.D(channel, this, uVar, sVar, listJ, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create<ArrayList<Media>>…Next(mediaList)\n        }");
        Observable observableCompose = wa.b.a(observableCreate, this.a.N3()).compose(v2.f.a());
        final a aVar2 = new a(sVar, channel);
        Consumer consumer = new Consumer() { // from class: l7.t3
            public final void accept(Object obj) {
                v3.E(aVar2, obj);
            }
        };
        final b bVar = b.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.u3
            public final void accept(Object obj) {
                v3.C(bVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(Channel playChannel, v3 this$0, kotlin.jvm.internal.u defaultQuality, kotlin.jvm.internal.s isHadTagEquals, List cdnTagList, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(playChannel, "$playChannel");
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(defaultQuality, "$defaultQuality");
        kotlin.jvm.internal.k.f(isHadTagEquals, "$isHadTagEquals");
        kotlin.jvm.internal.k.f(cdnTagList, "$cdnTagList");
        kotlin.jvm.internal.k.f(it, "it");
        ArrayList arrayList = new ArrayList();
        List<LiveAddress> liveAddressList = playChannel.getLiveAddressList();
        if (liveAddressList != null) {
            for (LiveAddress liveAddress : liveAddressList) {
                int i8 = defaultQuality.a;
                String quality = liveAddress.getQuality();
                if (i8 == (quality != null ? Integer.parseInt(quality) : 1)) {
                    if (!isHadTagEquals.a && cdnTagList.contains(liveAddress.getTag())) {
                        isHadTagEquals.a = true;
                    }
                    if (wa.b.f(liveAddress.getPlayCode()) && cdnTagList.contains(liveAddress.getTag())) {
                        String quality2 = liveAddress.getQuality();
                        int i9 = quality2 != null ? Integer.parseInt(quality2) : 1;
                        String license = liveAddress.getLicense();
                        if (wa.b.f(license)) {
                            String playCode = liveAddress.getPlayCode();
                            kotlin.jvm.internal.k.c(playCode);
                            String strB = ca.g1.a.b(i9);
                            String supportVideoType = playChannel.getSupportVideoType();
                            String str = supportVideoType == null ? "" : supportVideoType;
                            String aVFormat = liveAddress.getAVFormat();
                            arrayList.add(new Media(playCode, license, "", strB, str, aVFormat == null ? "" : aVFormat, ""));
                        }
                    }
                }
            }
        }
        it.onNext(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean P(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean U(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean X(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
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

    private final void d0() {
        androidx.fragment.app.e eVarZ6 = this.a.z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a.F5((com.module.basemvp.a) eVarZ6, "100001", false, null, null, null, null, null, 126, null);
    }

    private final void e0() {
        androidx.fragment.app.e eVarZ6 = this.a.z6();
        boolean z = false;
        if (eVarZ6 != null && !eVarZ6.isFinishing()) {
            z = true;
        }
        if (z) {
            int iA = eb.p.a.a();
            if (iA == 0) {
                iA = 20900;
            }
            this.b.y(5);
            ca.x xVar = ca.x.a;
            Context contextK8 = this.a.K8();
            kotlin.jvm.internal.k.e(contextK8, "fragment.requireContext()");
            z0.c.a.f("", "", w2.a.a.d(), "match", "", xVar.d(contextK8, 5), String.valueOf(iA), "/getSlbInfo");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    private final void k0() {
        Channel channel;
        Channel channelZ = z(this.e);
        this.f = channelZ;
        if (K(channelZ) || (channel = this.f) == null) {
            return;
        }
        A(channel);
    }

    private final void w() {
        Disposable disposable;
        Disposable disposable2 = this.d;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (!z || (disposable = this.d) == null) {
            return;
        }
        disposable.dispose();
    }

    private final Channel z(String str) {
        g7.f fVar = g7.f.a;
        List<Channel> listG = fVar.g(fVar.o());
        if (wa.b.d(listG)) {
            return null;
        }
        for (Channel channel : listG) {
            if (kotlin.jvm.internal.k.a(str, channel.getChannelCode())) {
                return channel;
            }
        }
        return null;
    }

    @Override // j7.o
    public void C1(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.e = channelCode;
        if (eb.z.a.n()) {
            u();
        } else {
            f0();
        }
    }

    public final j7.p H() {
        return this.b;
    }

    @Override // j7.o
    public Channel I() {
        return this.f;
    }

    @Override // j7.o
    public void i(s7.r rVar) {
        Channel channel = this.f;
        if (channel == null) {
            if (rVar != null) {
                rVar.b();
            }
        } else {
            String strA = q7.a.a(channel);
            if (strA == null) {
                strA = "";
            }
            M(rVar, new InfoBarBean("0", strA, channel.getChannelCode(), ca.q0.a.i(channel.getPosterList(), ca.q0.a.d), channel.isFav(), channel.isLock(), 0, null, null, null, channel.getSupportVideoType(), 960, null), channel);
        }
    }

    public final void u() {
        if (!eb.z.a.m(eb.z.a.b)) {
            e0();
        } else {
            k0();
            this.b.i5();
        }
    }

    private final void M(s7.r rVar, InfoBarBean infoBarBean, Channel channel) {
        Observable observableJust = Observable.just(infoBarBean);
        final c cVar = new c(channel);
        Observable map = observableJust.map(new Function() { // from class: l7.n3
            public final Object apply(Object obj) {
                return v3.P(cVar, obj);
            }
        });
        final d dVar = new d(infoBarBean);
        Observable map2 = map.map(new Function() { // from class: l7.o3
            public final Object apply(Object obj) {
                return v3.U(dVar, obj);
            }
        });
        final e eVar = e.e;
        Observable observableCompose = map2.map(new Function() { // from class: l7.p3
            public final Object apply(Object obj) {
                return v3.X(eVar, obj);
            }
        }).compose(v2.f.b());
        final f fVar = new f(rVar);
        Consumer consumer = new Consumer() { // from class: l7.q3
            public final void accept(Object obj) {
                v3.Y(fVar, obj);
            }
        };
        final g gVar = new g(rVar);
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.r3
            public final void accept(Object obj) {
                v3.Z(gVar, obj);
            }
        });
    }

    private final void f0() {
        w();
        Observable observableIntervalRange = Observable.intervalRange(0L, 45L, 0L, 2L, TimeUnit.SECONDS);
        final h hVar = h.e;
        Observable observableFilter = observableIntervalRange.filter(new Predicate() { // from class: l7.m3
            public final boolean test(Object obj) {
                return v3.g0(hVar, obj);
            }
        });
        kotlin.jvm.internal.k.e(observableFilter, "intervalRange(0, 45, 0, …bFinish\n                }");
        wa.b.a(observableFilter, this.a.N3()).compose(v2.f.a()).subscribe(new i());
    }

    public void h2() {
        w();
    }
}
