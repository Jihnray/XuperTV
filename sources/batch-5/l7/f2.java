package l7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import com.live.R;
import com.live.bean.InfoBarBean;
import com.live.db.ChannelList;
import com.live.db.PlayBackDao;
import com.live.db.PlaybackPositionModel;
import com.module.event.GetLiveFavoriteSucEvent;
import com.module.event.LockMonitorEvent;
import com.module.event.UpdatePlayIndexItemEvent;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.entity.RangerPlayTag;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import core.request.result.FavIdDataItem;
import core.request.result.FavoriteList;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.GetFavoritesResultData;
import core.request.result.LicenseBTVData;
import core.request.result.LiveAddress;
import core.request.result.StartPlayBTVResult;
import core.request.result.StartPlayBTVResultData;
import core.request.result.StartPlayBTVResultLicenseList;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f2 implements j7.e, va.l1, va.w0, va.x0, va.g0 {
    private e9.d<j7.e> a;
    private j7.f b;
    private final String c;
    private String d;
    private ChannelList e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Channel f243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Disposable f245j;
    private cb.k2 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private EpgProgram f246l;
    private String m;
    private final td.f n;
    private final td.f o;
    private final td.f p;
    private final td.f q;
    private s7.r r;

    public static final class a implements g7.g {
        final /* synthetic */ Channel b;

        a(Channel channel) {
            this.b = channel;
        }

        @Override // g7.g
        public void F() {
            f2.this.q5().F();
        }

        @Override // g7.g
        public void G() {
            j7.f.a.a(f2.this.q5(), false, 1, null);
        }

        @Override // g7.g
        public void H() {
            f2.this.q5().E0(this.b);
        }

        @Override // g7.g
        public void I() {
            f2.this.q5().I5(this.b);
        }
    }

    static final class a0 extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final a0 e = new a0();

        a0() {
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

    static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        b() {
            super(1);
        }

        public final void b(Integer num) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
        }
    }

    static final class b0 extends kotlin.jvm.internal.l implements ee.l<Channel, ChannelList> {
        b0() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ChannelList invoke(Channel it) {
            ChannelList channelList;
            ChannelList channelList2;
            kotlin.jvm.internal.k.f(it, "it");
            f2.this.e = g7.j.a.n(it.getChannelCode());
            if (f2.this.e == null) {
                f2.this.e = new ChannelList();
            }
            ChannelList channelList3 = f2.this.e;
            if (channelList3 != null) {
                channelList3.setChannelCode(it.getChannelCode());
            }
            ChannelList channelList4 = f2.this.e;
            if (wa.b.c(channelList4 != null ? channelList4.getLocked_start_time() : null) && (channelList2 = f2.this.e) != null) {
                channelList2.setLocked_start_time("00:00");
            }
            ChannelList channelList5 = f2.this.e;
            if (wa.b.c(channelList5 != null ? channelList5.getLocked_end_time() : null) && (channelList = f2.this.e) != null) {
                channelList.setLocked_end_time("23:59");
            }
            ChannelList channelList6 = f2.this.e;
            kotlin.jvm.internal.k.c(channelList6);
            return channelList6;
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

    static final class c0 extends kotlin.jvm.internal.l implements ee.l<ChannelList, td.t> {
        c0() {
            super(1);
        }

        public final void b(ChannelList channelList) {
            f2.this.q5().a5(channelList.getLocked_start_time(), channelList.getLocked_end_time());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ChannelList) obj);
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<ArrayList<Media>, td.t> {
        final /* synthetic */ Channel f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.s f247g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f248h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Channel channel, kotlin.jvm.internal.s sVar, String str) {
            super(1);
            this.f = channel;
            this.f247g = sVar;
            this.f248h = str;
        }

        public final void b(ArrayList<Media> mediaList) {
            f2.this.q5().k3(this.f.getChannelCode());
            if (mediaList.isEmpty()) {
                if (!this.f247g.a) {
                    f2.this.v6();
                    return;
                }
                e9.d<j7.e> dVarU4 = f2.this.U4();
                kotlin.jvm.internal.k.d(dVarU4, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
                p7.s1.vb((p7.s1) dVarU4, 10021, false, "", "apk", "live", this.f.getChannelCode(), this.f.getName(), "", "", null, 512, null);
                return;
            }
            String channelCode = this.f.getChannelCode();
            String value = RangerPlayTag.LIVE.getValue();
            String name = this.f.getName();
            String str = this.f248h;
            kotlin.jvm.internal.k.e(mediaList, "mediaList");
            f2.this.q5().J(new Program(channelCode, value, name, "-1", str, "user", mediaList, mediaList.get(0).getName(), 0L), this.f.getChannelCode());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class d0 extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d0 e = new d0();

        d0() {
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

    static final class e0 extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        e0() {
            super(1);
        }

        public final void b(Integer num) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Integer, ArrayList<Drawable>> {
        f() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<Drawable> invoke(Integer it) {
            kotlin.jvm.internal.k.f(it, "it");
            ArrayList<Drawable> arrayList = new ArrayList<>(it.intValue());
            Drawable drawableF = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.ic_info_menu);
            kotlin.jvm.internal.k.c(drawableF);
            arrayList.add(drawableF);
            Drawable drawableF2 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.ic_info_left_and_right);
            kotlin.jvm.internal.k.c(drawableF2);
            arrayList.add(drawableF2);
            Drawable drawableF3 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_pip);
            kotlin.jvm.internal.k.c(drawableF3);
            arrayList.add(drawableF3);
            Drawable drawableF4 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_hd);
            kotlin.jvm.internal.k.c(drawableF4);
            arrayList.add(drawableF4);
            Drawable drawableF5 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_back);
            kotlin.jvm.internal.k.c(drawableF5);
            arrayList.add(drawableF5);
            Drawable drawableF6 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_ratio);
            kotlin.jvm.internal.k.c(drawableF6);
            arrayList.add(drawableF6);
            Drawable drawableF7 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_fav);
            kotlin.jvm.internal.k.c(drawableF7);
            arrayList.add(drawableF7);
            Drawable drawableF8 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_switch_player);
            kotlin.jvm.internal.k.c(drawableF8);
            arrayList.add(drawableF8);
            Drawable drawableF9 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_lock);
            kotlin.jvm.internal.k.c(drawableF9);
            arrayList.add(drawableF9);
            Drawable drawableF10 = androidx.core.content.a.f(f2.this.U4().K8(), R.drawable.selector_info_btn_feedback);
            kotlin.jvm.internal.k.c(drawableF10);
            arrayList.add(drawableF10);
            return arrayList;
        }
    }

    static final class f0 extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final f0 e = new f0();

        f0() {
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

    static final class g extends kotlin.jvm.internal.l implements ee.l<ArrayList<Drawable>, ArrayList<Drawable>> {
        g() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<Drawable> invoke(ArrayList<Drawable> it) {
            kotlin.jvm.internal.k.f(it, "it");
            it.get(0).setBounds(0, 0, AutoSizeUtils.dp2px(f2.this.U4().K8(), 29.0f), AutoSizeUtils.dp2px(f2.this.U4().K8(), 15.0f));
            it.get(1).setBounds(0, 0, AutoSizeUtils.dp2px(f2.this.U4().K8(), 39.0f), AutoSizeUtils.dp2px(f2.this.U4().K8(), 18.0f));
            int iDp2px = AutoSizeUtils.dp2px(f2.this.U4().K8(), 28.0f);
            int size = it.size();
            for (int i8 = 2; i8 < size; i8++) {
                it.get(i8).setBounds(0, 0, iDp2px, iDp2px);
            }
            return it;
        }
    }

    static final class g0 extends kotlin.jvm.internal.l implements ee.l<Long, Boolean> {
        public static final g0 e = new g0();

        g0() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Long it) {
            kotlin.jvm.internal.k.f(it, "it");
            return Boolean.valueOf(eb.z.a.n());
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<ArrayList<Drawable>, td.t> {
        h() {
            super(1);
        }

        public final void b(ArrayList<Drawable> it) {
            j7.f fVarQ5 = f2.this.q5();
            kotlin.jvm.internal.k.e(it, "it");
            fVarQ5.C3(it);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    public static final class h0 implements Observer<Long> {
        final /* synthetic */ boolean b;

        public void onError(Throwable e) {
            kotlin.jvm.internal.k.f(e, "e");
        }

        h0(boolean z) {
            this.b = z;
        }

        public void a(long j2) {
            Disposable disposable = f2.this.f245j;
            if (disposable != null) {
                disposable.dispose();
            }
            f2.this.H4(this.b);
        }

        public void onComplete() {
            eb.p.a.b(32600);
            eb.z.a.p(true);
            f2.this.H4(this.b);
        }

        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            a(((Number) obj).longValue());
        }

        public void onSubscribe(Disposable d) {
            kotlin.jvm.internal.k.f(d, "d");
            f2.this.f245j = d;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final i e = new i();

        i() {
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

    static final class j extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        final /* synthetic */ Channel e;
        final /* synthetic */ f2 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Channel channel, f2 f2Var) {
            super(1);
            this.e = channel;
            this.f = f2Var;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final InfoBarBean invoke(InfoBarBean it) {
            String quality;
            kotlin.jvm.internal.k.f(it, "it");
            g7.f.a.N(this.e, it.getDefinitions(), eb.z.a.i(eb.z.a.b), this.f.s5());
            if (wa.b.f(this.f.f242g) && kotlin.jvm.internal.k.a(it.getChannelCode(), this.f.f242g)) {
                quality = this.f.f;
            } else {
                this.f.f242g = "";
                quality = this.e.getQuality();
            }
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

    static final class k extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        final /* synthetic */ InfoBarBean e;
        final /* synthetic */ Channel f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(InfoBarBean infoBarBean, Channel channel) {
            super(1);
            this.e = infoBarBean;
            this.f = channel;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final InfoBarBean invoke(InfoBarBean it) {
            kotlin.jvm.internal.k.f(it, "it");
            this.e.setFaved(g7.w.a.g(this.f.getChannelCode()));
            return it;
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        final /* synthetic */ Channel e;
        final /* synthetic */ InfoBarBean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Channel channel, InfoBarBean infoBarBean) {
            super(1);
            this.e = channel;
            this.f = infoBarBean;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final InfoBarBean invoke(InfoBarBean it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (g7.j.a.n(this.e.getChannelCode()) != null) {
                this.f.setLocked(true);
            }
            return it;
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        final /* synthetic */ InfoBarBean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(InfoBarBean infoBarBean) {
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

    static final class n extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, InfoBarBean> {
        public static final n e = new n();

        n() {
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

    static final class o extends kotlin.jvm.internal.l implements ee.l<InfoBarBean, td.t> {
        final /* synthetic */ Channel e;
        final /* synthetic */ s7.r f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(Channel channel, s7.r rVar) {
            super(1);
            this.e = channel;
            this.f = rVar;
        }

        public final void b(InfoBarBean it) {
            this.e.setFav(it.getFaved());
            this.e.setLock(it.getLocked());
            s7.r rVar = this.f;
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

    static final class p extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        final /* synthetic */ s7.r e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(s7.r rVar) {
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

    static final class q extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        public static final q e = new q();

        q() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.w.a.f(it);
            return it;
        }
    }

    static final class r extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        public static final r e = new r();

        r() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            g7.f.a.k0(it);
            return it;
        }
    }

    static final class s extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        final /* synthetic */ int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List<Channel> f249g;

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

        static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
            public static final b e = new b();

            b() {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(int i8, List<Channel> list) {
            super(1);
            this.f = i8;
            this.f249g = list;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (!wa.b.d(it)) {
                l2.a aVar = l2.a.a;
                Context contextG6 = f2.this.U4().G6();
                kotlin.jvm.internal.k.c(contextG6);
                String str = (String) aVar.a(contextG6, "live_last_channel_code", it.get(0).getChannelCode());
                int iB = k9.b.b("last_sort", 0);
                g7.f fVar = g7.f.a;
                if (fVar.f0(iB, str, it, new a(this.f249g), b.e)) {
                    fVar.X(this.f);
                    return it;
                }
            }
            return new ArrayList();
        }
    }

    static final class t extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, td.t> {
        t() {
            super(1);
        }

        public final void b(List<Channel> it) {
            g7.f fVar = g7.f.a;
            kotlin.jvm.internal.k.e(it, "it");
            fVar.d0(it);
            e9.d<j7.e> dVarU4 = f2.this.U4();
            kotlin.jvm.internal.k.d(dVarU4, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            if (kotlin.jvm.internal.k.a(((p7.s1) dVarU4).ua(), "HomeLive")) {
                Fragment fragmentT6 = f2.this.U4().T6();
                kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.HomeLiveFragment");
                ((p7.t) fragmentT6).W2();
            }
            f2.this.c6();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
            return td.t.a;
        }
    }

    static final class u extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final u e = new u();

        u() {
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

    static final class v extends kotlin.jvm.internal.l implements ee.a<cb.c> {
        v() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.c invoke() {
            return new cb.c(f2.this);
        }
    }

    static final class w extends kotlin.jvm.internal.l implements ee.a<PlayBackDao> {
        public static final w e = new w();

        w() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final PlayBackDao invoke() {
            return new PlayBackDao();
        }
    }

    static final class x extends kotlin.jvm.internal.l implements ee.a<cb.n0> {
        x() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.n0 invoke() {
            return new cb.n0(f2.this);
        }
    }

    static final class y extends kotlin.jvm.internal.l implements ee.a<cb.g1> {
        y() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.g1 invoke() {
            return new cb.g1(f2.this);
        }
    }

    static final class z extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        final /* synthetic */ ee.l<Integer, td.t> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        z(ee.l<? super Integer, td.t> lVar) {
            super(1);
            this.e = lVar;
        }

        public final void b(Integer it) {
            ee.l<Integer, td.t> lVar = this.e;
            kotlin.jvm.internal.k.e(it, "it");
            lVar.invoke(it);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
        }
    }

    private final boolean r5(Channel channel) {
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
                    u6();
                    return true;
                }
            }
        }
        return false;
    }

    public final void H4(boolean z2) {
        if (!z2) {
            if (eb.z.a.m(eb.z.a.d)) {
                C6();
                return;
            } else {
                x6(this, false, 1, null);
                return;
            }
        }
        if (!eb.z.a.m(eb.z.a.b)) {
            w6(true);
        } else {
            B6();
            this.b.b3();
        }
    }

    @Override // j7.e
    public void J(int i8) {
        if (i8 == -1) {
            return;
        }
        List<Channel> listG = g7.f.a.g(i8);
        Observable observableJust = Observable.just(listG);
        final q qVar = q.e;
        Observable map = observableJust.map(new Function() { // from class: l7.m1
            public final Object apply(Object obj) {
                return f2.W5(qVar, obj);
            }
        });
        final r rVar = r.e;
        Observable map2 = map.map(new Function() { // from class: l7.n1
            public final Object apply(Object obj) {
                return f2.X5(rVar, obj);
            }
        });
        final s sVar = new s(i8, listG);
        Observable observableCompose = map2.map(new Function() { // from class: l7.o1
            public final Object apply(Object obj) {
                return f2.Y5(sVar, obj);
            }
        }).compose(v2.f.b());
        final t tVar = new t();
        Consumer consumer = new Consumer() { // from class: l7.p1
            public final void accept(Object obj) {
                f2.Z5(tVar, obj);
            }
        };
        final u uVar = u.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.q1
            public final void accept(Object obj) {
                f2.b6(uVar, obj);
            }
        });
    }

    @Override // j7.e
    @SuppressLint({"CheckResult"})
    public void L() {
        Observable map = Observable.just(7).map(new z0(new f()));
        final g gVar = new g();
        Observable observableCompose = map.map(new Function() { // from class: l7.k1
            public final Object apply(Object obj) {
                return f2.x5(gVar, obj);
            }
        }).compose(v2.f.b());
        final h hVar = new h();
        observableCompose.subscribe(new Consumer() { // from class: l7.v1
            public final void accept(Object obj) {
                f2.A5(hVar, obj);
            }
        }, new y1(i.e));
    }

    public void q0() {
    }

    public f2(e9.d<j7.e> frag, j7.f view) {
        kotlin.jvm.internal.k.f(frag, "frag");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = frag;
        this.b = view;
        this.c = f2.class.getSimpleName();
        this.d = "";
        this.f = "1";
        this.f242g = "";
        this.m = "";
        this.n = td.g.a(w.e);
        this.o = td.g.a(new v());
        this.p = td.g.a(new y());
        this.q = td.g.a(new x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void C6() {
        this.b.O();
        g7.v vVar = g7.v.a;
        Channel channelH = vVar.H();
        int iJ = vVar.J();
        String strI = vVar.I();
        e9.d<j7.e> dVar = this.a;
        kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        EpgProgram epgProgramZ4 = ((p7.s1) dVar).z4();
        this.f246l = epgProgramZ4;
        if (epgProgramZ4 != null) {
            kotlin.jvm.internal.k.c(epgProgramZ4);
            String contentId = epgProgramZ4.getContentId();
            if ((contentId == null || contentId.length() == 0) || iJ == -1 || channelH == null || J4(channelH)) {
                return;
            }
            EpgProgram epgProgram = this.f246l;
            kotlin.jvm.internal.k.c(epgProgram);
            String contentId2 = epgProgram.getContentId();
            kotlin.jvm.internal.k.c(contentId2);
            y6(strI, iJ, contentId2);
        }
    }

    private final void D6(String str) {
        eb.z zVar = eb.z.a;
        eb.z.a aVar = eb.z.a.b;
        List listJ = zVar.j(aVar);
        boolean z2 = false;
        if (!zVar.m(aVar) || listJ.isEmpty()) {
            x6(this, false, 1, null);
            return;
        }
        Channel channel = this.f243h;
        if (channel != null) {
            this.b.q1();
            this.b.d4();
            this.b.M2();
            List<LiveAddress> liveAddressList = channel.getLiveAddressList();
            if (liveAddressList != null) {
                for (LiveAddress liveAddress : liveAddressList) {
                    if (kotlin.jvm.internal.k.a(liveAddress.getQuality(), str) && listJ.contains(liveAddress.getTag())) {
                        z2 = true;
                    }
                }
            }
            if (!z2) {
                v6();
                return;
            }
            this.f242g = channel.getChannelCode();
            kotlin.jvm.internal.k.c(str);
            this.f = str;
            this.b.R1(this.f242g, str);
        }
    }

    private final void E6(String str, boolean z2) {
        ArrayList<Channel> arrayListX = g7.f.a.x();
        if (wa.b.d(arrayListX) || wa.b.c(str)) {
            return;
        }
        for (Channel channel : arrayListX) {
            if (kotlin.jvm.internal.k.a(channel.getChannelCode(), str)) {
                channel.setLock(z2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean F5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
    }

    private final void F6() {
        e9.d<j7.e> dVar = this.a;
        kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        if (kotlin.jvm.internal.k.a(((p7.s1) dVar).ua(), "NewVoiceLive")) {
            e9.d<j7.e> dVar2 = this.a;
            kotlin.jvm.internal.k.d(dVar2, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            this.d = ((p7.s1) dVar2).wa();
            return;
        }
        p7.s1.a aVar = p7.s1.l1;
        if (aVar.a()) {
            this.d = "search";
            aVar.c(false);
        } else {
            String lowerCase = g7.f.a.l().toLowerCase();
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            this.d = lowerCase;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean G5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean I5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
    }

    private final boolean J4(Channel channel) {
        return g7.j.d(g7.j.a, channel, new a(channel), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean J5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N4(String contentId, f2 this$0, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(contentId, "$contentId");
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(it, "it");
        PlaybackPositionModel playbackPositionModel = new PlaybackPositionModel();
        playbackPositionModel.setCode(contentId);
        this$0.a5().delete(playbackPositionModel);
        it.onNext(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfoBarBean N5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (InfoBarBean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    private final cb.c X4() {
        return (cb.c) this.o.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List X5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Y5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final PlayBackDao a5() {
        return (PlayBackDao) this.n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final cb.n0 c5() {
        return (cb.n0) this.q.getValue();
    }

    private final void d6() {
        this.m = "";
        if (eb.z.a.n()) {
            H4(false);
        } else {
            z6(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e6(f2 this$0, String str, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(it, "it");
        PlaybackPositionModel playbackPositionModelQuery = this$0.a5().query(str);
        if (playbackPositionModelQuery == null || Integer.parseInt(playbackPositionModelQuery.getPosition()) <= 0) {
            it.onNext(0);
        } else {
            it.onNext(Integer.valueOf(Integer.parseInt(playbackPositionModelQuery.getPosition())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final cb.g1 h5() {
        return (cb.g1) this.p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final List<Media> i5(StartPlayBTVResult startPlayBTVResult, List<String> list) {
        ArrayList arrayList = new ArrayList();
        StartPlayBTVResultData data = startPlayBTVResult.getData();
        kotlin.jvm.internal.k.c(data);
        List totalPlayUrlList = data.getTotalPlayUrlList();
        kotlin.jvm.internal.k.c(totalPlayUrlList);
        Iterator it = totalPlayUrlList.iterator();
        while (it.hasNext()) {
            List<LicenseBTVData> licenseList = ((StartPlayBTVResultLicenseList) it.next()).getLicenseList();
            if (!(licenseList == null || licenseList.isEmpty())) {
                for (LicenseBTVData licenseBTVData : licenseList) {
                    if (!wa.b.c(licenseBTVData.getLicense())) {
                        this.m = ca.r0.b.a().b(licenseBTVData.getLicense(), "media_code");
                        if (list.contains(licenseBTVData.getTag())) {
                            arrayList.add(new Media(this.m, licenseBTVData.getLicense(), "", "", "", "", ""));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final void j5(final Channel channel, String str) {
        eb.z zVar = eb.z.a;
        eb.z.a aVar = eb.z.a.b;
        List listI = zVar.i(aVar);
        final List listJ = zVar.j(aVar);
        if (!(listI == null || listI.isEmpty()) && !wa.b.d(channel.getLiveAddressList())) {
            if (!(listJ == null || listJ.isEmpty())) {
                this.b.f1(channel);
                final kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
                String quality = channel.getQuality();
                uVar.a = quality != null ? Integer.parseInt(quality) : 1;
                final kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: l7.f1
                    public final void subscribe(ObservableEmitter observableEmitter) {
                        f2.l5(channel, this, uVar, sVar, listJ, observableEmitter);
                    }
                });
                kotlin.jvm.internal.k.e(observableCreate, "create<ArrayList<Media>>…Next(mediaList)\n        }");
                Observable observableCompose = wa.b.a(observableCreate, this.a.N3()).compose(v2.f.a());
                final d dVar = new d(channel, sVar, str);
                Consumer consumer = new Consumer() { // from class: l7.g1
                    public final void accept(Object obj) {
                        f2.n5(dVar, obj);
                    }
                };
                final e eVar = e.e;
                observableCompose.subscribe(consumer, new Consumer() { // from class: l7.h1
                    public final void accept(Object obj) {
                        f2.p5(eVar, obj);
                    }
                });
                return;
            }
        }
        this.b.Z0(false);
        e9.d<j7.e> dVar2 = this.a;
        kotlin.jvm.internal.k.d(dVar2, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        ca.x xVar = ca.x.a;
        Context contextK8 = this.a.K8();
        kotlin.jvm.internal.k.e(contextK8, "frag.requireContext()");
        p7.s1.vb((p7.s1) dVar2, 10024, false, ca.x.c(xVar, contextK8, "10024", false, 4, null), "apk", "live", channel.getChannelCode(), channel.getName(), "", "", null, 512, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(Channel playChannel, f2 this$0, kotlin.jvm.internal.u defaultQuality, kotlin.jvm.internal.s isHadTagEquals, List cdnTagList, ObservableEmitter it) {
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
    public static final ChannelList l6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ChannelList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o6(f2 this$0, String contentId, int i8, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(contentId, "$contentId");
        kotlin.jvm.internal.k.f(it, "it");
        this$0.a5().insert(new PlaybackPositionModel(contentId, String.valueOf(i8)));
        it.onNext(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t6(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void u6() {
        String name;
        String channelCode;
        androidx.fragment.app.e eVarZ6 = this.a.z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a aVar = (com.module.basemvp.a) eVarZ6;
        Channel channel = this.f243h;
        String str = (channel == null || (channelCode = channel.getChannelCode()) == null) ? "" : channelCode;
        Channel channel2 = this.f243h;
        aVar.D5("100001", false, "apk", "live", str, (channel2 == null || (name = channel2.getName()) == null) ? "" : name, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList v5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    private final void w6(boolean z2) {
        androidx.fragment.app.e eVarZ6 = this.a.z6();
        boolean z3 = false;
        if (eVarZ6 != null && !eVarZ6.isFinishing()) {
            z3 = true;
        }
        if (z3) {
            int iA = eb.p.a.a();
            int i8 = iA == 0 ? 20900 : iA;
            e9.d<j7.e> dVar = this.a;
            kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            ca.x xVar = ca.x.a;
            Context contextK8 = this.a.K8();
            kotlin.jvm.internal.k.e(contextK8, "frag.requireContext()");
            p7.s1.vb((p7.s1) dVar, i8, true, ca.x.c(xVar, contextK8, String.valueOf(i8), false, 4, null), "/getSlbInfo", "live", "", "", w2.a.a.d(), "", null, 512, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList x5(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    static /* synthetic */ void x6(f2 f2Var, boolean z2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z2 = false;
        }
        f2Var.w6(z2);
    }

    private final void y6(String str, int i8, String str2) {
        if (this.k == null) {
            this.k = new cb.k2(this);
        }
        cb.k2 k2Var = this.k;
        if (k2Var != null) {
            k2Var.b("0", i8, str, str2);
        }
    }

    private final void z6(boolean z2) {
        Disposable disposable;
        Disposable disposable2 = this.f245j;
        if (disposable2 != null) {
            kotlin.jvm.internal.k.c(disposable2);
            if (!disposable2.isDisposed() && (disposable = this.f245j) != null) {
                disposable.dispose();
            }
        }
        Observable observableFilter = Observable.intervalRange(0L, 45L, 0L, 2L, TimeUnit.SECONDS).filter(new z1(g0.e));
        kotlin.jvm.internal.k.e(observableFilter, "intervalRange(0, 45, 0, …bFinish\n                }");
        wa.b.a(observableFilter, this.a.N3()).compose(v2.f.a()).subscribe(new h0(z2));
    }

    @Override // j7.e
    public void B2(int i8, String quality) {
        kotlin.jvm.internal.k.f(quality, "quality");
        int iHashCode = quality.hashCode();
        String str = "1";
        if (iHashCode == 2300) {
            quality.equals("HD");
        } else if (iHashCode != 71343) {
            if (iHashCode == 83985 && quality.equals("UHD")) {
                str = "3";
            }
        } else if (quality.equals("HD+")) {
            str = "2";
        }
        D6(str);
    }

    public void B6() {
        Channel channel;
        k9.a.a.e(false);
        j7.f.a.a(this.b, false, 1, null);
        Channel channelV = g7.f.a.v();
        this.f243h = channelV;
        if (r5(channelV) || (channel = this.f243h) == null) {
            return;
        }
        String quality = channel.getQuality();
        if (quality == null) {
            quality = "1";
        }
        this.f = quality;
        if (!J4(channel)) {
            j5(channel, this.d);
        }
        this.b.B3(channel.getName());
    }

    public void C(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        g7.w.a.j(2);
    }

    @Override // j7.e
    public void D0(int i8) {
        g7.f fVar = g7.f.a;
        ArrayList<Channel> arrayListX = fVar.x();
        if (wa.b.d(arrayListX) || k9.a.a.b()) {
            return;
        }
        fVar.c0(((fVar.w() + i8) + arrayListX.size()) % arrayListX.size());
    }

    @Override // j7.e
    public void E0() {
        g7.j jVar = g7.j.a;
        ChannelList channelList = this.e;
        String channelCode = channelList != null ? channelList.getChannelCode() : null;
        kotlin.jvm.internal.k.c(channelCode);
        if (!jVar.h(channelCode)) {
            this.b.v5(R.string.pwd_time_unlocked_error, R.color.color_ef303b);
            return;
        }
        re.c.d().m(new LockMonitorEvent(this.e, false));
        ChannelList channelList2 = this.e;
        E6(channelList2 != null ? channelList2.getChannelCode() : null, false);
        this.b.v5(R.string.pwd_time_unlocked, R.color.color_31793a);
        this.b.o6(false);
    }

    @Override // j7.e
    public Channel H0() {
        return g7.f.a.v();
    }

    @Override // j7.e
    public void H2() {
        this.b.d4();
        c6();
    }

    public void I4(String errCode, String channelCode) {
        String string;
        kotlin.jvm.internal.k.f(errCode, "errCode");
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f244i = false;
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

    @Override // j7.e
    public void J2() {
        g7.j jVar = g7.j.a;
        ChannelList channelList = this.e;
        if (jVar.n(channelList != null ? channelList.getChannelCode() : null) != null) {
            this.b.f4();
        } else {
            this.b.v5(R.string.no_lock, R.color.color_31793a);
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void P1(String errCode, String channelCode) {
        String string;
        kotlin.jvm.internal.k.f(errCode, "errCode");
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f244i = false;
        Context contextG6 = this.a.G6();
        Context contextG7 = this.a.G6();
        if (contextG7 == null || (string = contextG7.getString(R.string.rm_favorite_failed)) == null) {
            string = "";
        }
        ca.s1.i(contextG6, string, new int[0]);
    }

    public void Q5(StartPlayBTVResult result) {
        List totalPlayUrlList;
        kotlin.jvm.internal.k.f(result, "result");
        StartPlayBTVResultData data = result.getData();
        if ((data == null || (totalPlayUrlList = data.getTotalPlayUrlList()) == null) ? true : totalPlayUrlList.isEmpty()) {
            this.m = "";
            this.b.o3();
            v6();
            return;
        }
        List listJ = eb.z.a.j(eb.z.a.d);
        if (listJ.isEmpty()) {
            e9.d<j7.e> dVar = this.a;
            kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            p7.s1.ib((p7.s1) dVar, "20900", false, 2, null);
            return;
        }
        List<Media> listI5 = i5(result, listJ);
        if (listI5.size() != 0) {
            this.b.J2(listI5, this.d);
            return;
        }
        androidx.fragment.app.e eVarZ6 = this.a.z6();
        if ((eVarZ6 == null || eVarZ6.isFinishing()) ? false : true) {
            int iA = eb.p.a.a();
            int i8 = iA == 0 ? 20900 : iA;
            e9.d<j7.e> dVar2 = this.a;
            kotlin.jvm.internal.k.d(dVar2, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            ca.x xVar = ca.x.a;
            Context contextK8 = this.a.K8();
            kotlin.jvm.internal.k.e(contextK8, "frag.requireContext()");
            p7.s1.vb((p7.s1) dVar2, i8, true, ca.x.c(xVar, contextK8, String.valueOf(i8), false, 4, null), "/getSlbInfo", "live", "", "", w2.a.a.d(), "", null, 512, null);
        }
    }

    @Override // j7.e
    public void T1(s7.r rVar) {
        Channel channelV;
        if (this.f244i || (channelV = g7.f.a.v()) == null || kotlin.jvm.internal.k.a("1", channelV.getRestricted())) {
            return;
        }
        this.r = rVar;
        FavoriteList favoriteListC = g7.w.a.c(channelV);
        if (favoriteListC == null) {
            X4().b("2", channelV, 0);
            return;
        }
        cb.g1 g1VarH5 = h5();
        String contentId = favoriteListC.getContentId();
        if (contentId == null) {
            contentId = "";
        }
        g1VarH5.b("2", contentId, channelV, 0);
    }

    public void U2(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        e9.d<j7.e> dVar = this.a;
        kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        p7.s1.ib((p7.s1) dVar, errCode, false, 2, null);
    }

    public final e9.d<j7.e> U4() {
        return this.a;
    }

    @Override // j7.e
    public void a1(Channel channel, boolean z2) {
        kotlin.jvm.internal.k.f(channel, "channel");
        if (!z2) {
            k9.a.a.e(false);
            j5(channel, this.d);
            return;
        }
        g7.v vVar = g7.v.a;
        int iJ = vVar.J();
        String strI = vVar.I();
        EpgProgram epgProgram = this.f246l;
        if (epgProgram != null) {
            String contentId = epgProgram.getContentId();
            kotlin.jvm.internal.k.c(contentId);
            y6(strI, iJ, contentId);
        }
    }

    @Override // j7.e
    public void a3(final String contentId) {
        kotlin.jvm.internal.k.f(contentId, "contentId");
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: l7.u1
            public final void subscribe(ObservableEmitter observableEmitter) {
                f2.N4(contentId, this, observableEmitter);
            }
        }).compose(v2.f.b());
        final b bVar = new b();
        observableCompose.subscribe(new Consumer() { // from class: l7.w1
            public final void accept(Object obj) {
                f2.P4(bVar, obj);
            }
        }, new x1(c.e));
    }

    public void f6(Channel channel, int i8) {
        kotlin.jvm.internal.k.f(channel, "channel");
        this.f244i = false;
        channel.setFav(false);
        g7.w.a.b(channel.getChannelCode());
        s7.r rVar = this.r;
        if (rVar != null) {
            rVar.e(false);
        }
    }

    @Override // j7.e
    public void g(final String contentId, final int i8) {
        kotlin.jvm.internal.k.f(contentId, "contentId");
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: l7.r1
            public final void subscribe(ObservableEmitter observableEmitter) {
                f2.o6(this.a, contentId, i8, observableEmitter);
            }
        }).compose(v2.f.b());
        final e0 e0Var = new e0();
        Consumer consumer = new Consumer() { // from class: l7.s1
            public final void accept(Object obj) {
                f2.q6(e0Var, obj);
            }
        };
        final f0 f0Var = f0.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.t1
            public final void accept(Object obj) {
                f2.t6(f0Var, obj);
            }
        });
    }

    public void g0(GetFavoritesResultData getFavoritesResultData) {
        g7.w wVar = g7.w.a;
        wVar.j(1);
        wVar.i(getFavoritesResultData != null ? getFavoritesResultData.getFavoriteList() : null);
        re.c.d().m(new GetLiveFavoriteSucEvent());
    }

    @Override // j7.e
    public void h0(String str, String str2) {
        if (wa.b.c(j9.e.a.b())) {
            this.b.J5();
            return;
        }
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0) && m2.d.k(str) && m2.d.k(str2)) {
                kotlin.jvm.internal.k.c(str);
                kotlin.jvm.internal.k.c(str2);
                if (str.compareTo(str2) <= 0) {
                    g7.j jVar = g7.j.a;
                    ChannelList channelList = this.e;
                    if (jVar.n(channelList != null ? channelList.getChannelCode() : null) != null) {
                        ChannelList channelList2 = this.e;
                        if (kotlin.jvm.internal.k.a(channelList2 != null ? channelList2.getLocked_start_time() : null, str)) {
                            ChannelList channelList3 = this.e;
                            if (kotlin.jvm.internal.k.a(channelList3 != null ? channelList3.getLocked_end_time() : null, str2)) {
                                this.b.v5(R.string.pwd_time_suc, R.color.color_31793a);
                                this.b.o6(true);
                                return;
                            }
                        }
                        this.b.x3(str, str2);
                        return;
                    }
                    ChannelList channelList4 = this.e;
                    if (channelList4 != null) {
                        channelList4.setLocked_start_time(str);
                    }
                    ChannelList channelList5 = this.e;
                    if (channelList5 != null) {
                        channelList5.setLocked_end_time(str2);
                    }
                    ChannelList channelList6 = this.e;
                    if (channelList6 != null) {
                        String strI = m2.d.i();
                        kotlin.jvm.internal.k.e(strI, "getCurrentTimeZone2()");
                        channelList6.setLocked_time_zone(strI);
                    }
                    if (!jVar.i(this.e)) {
                        this.b.v5(R.string.pwd_time_error, R.color.color_ef303b);
                        return;
                    }
                    re.c.d().m(new LockMonitorEvent(this.e, true));
                    ChannelList channelList7 = this.e;
                    E6(channelList7 != null ? channelList7.getChannelCode() : null, true);
                    this.b.o6(true);
                    this.b.v5(R.string.pwd_time_suc, R.color.color_31793a);
                    return;
                }
            }
        }
        this.b.v5(R.string.pwd_time_input_error, R.color.color_ef303b);
    }

    public void h2() {
        g7.j.g(g7.j.a, null, 1, null);
    }

    @Override // j7.e
    public void i(s7.r rVar) {
        g7.f fVar = g7.f.a;
        if (wa.b.d(fVar.x())) {
            if (rVar != null) {
                rVar.b();
                return;
            }
            return;
        }
        Channel channelV = fVar.v();
        String strValueOf = String.valueOf(fVar.w() + 1);
        if (channelV != null) {
            String strA = q7.a.a(channelV);
            if (strA == null) {
                strA = "";
            }
            D5(rVar, new InfoBarBean(strValueOf, strA, channelV.getChannelCode(), ca.q0.a.i(channelV.getPosterList(), ca.q0.a.d), channelV.isFav(), channelV.isLock(), 0, null, null, null, channelV.getSupportVideoType(), 960, null), channelV);
        }
    }

    public void i2(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f244i = true;
    }

    @Override // j7.e
    public boolean j2(Channel channel) {
        if (channel == null) {
            return false;
        }
        Observable observableJust = Observable.just(channel);
        final b0 b0Var = new b0();
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.c1
            public final Object apply(Object obj) {
                return f2.l6(b0Var, obj);
            }
        }).compose(v2.f.b());
        final c0 c0Var = new c0();
        Consumer consumer = new Consumer() { // from class: l7.d1
            public final void accept(Object obj) {
                f2.m6(c0Var, obj);
            }
        };
        final d0 d0Var = d0.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.e1
            public final void accept(Object obj) {
                f2.n6(d0Var, obj);
            }
        });
        return true;
    }

    public void k6(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        this.f244i = true;
    }

    public void m1(List<FavIdDataItem> favId, Channel channel, int i8) {
        kotlin.jvm.internal.k.f(favId, "favId");
        kotlin.jvm.internal.k.f(channel, "channel");
        this.f244i = false;
        ca.p1.a.d(ca.p1.b.a.a(), channel.getChannelCode(), channel.getName(), 0L);
        channel.setFav(true);
        g7.w.a.a((FavIdDataItem) ud.j.C(favId, 0), channel.getSupportVideoType());
        s7.r rVar = this.r;
        if (rVar != null) {
            rVar.e(true);
        }
    }

    @Override // j7.e
    public void q(final String str, ee.l<? super Integer, td.t> callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: l7.i1
            public final void subscribe(ObservableEmitter observableEmitter) {
                f2.e6(this.a, str, observableEmitter);
            }
        }).compose(v2.f.b());
        final z zVar = new z(callback);
        Consumer consumer = new Consumer() { // from class: l7.j1
            public final void accept(Object obj) {
                f2.g6(zVar, obj);
            }
        };
        final a0 a0Var = a0.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.l1
            public final void accept(Object obj) {
                f2.h6(a0Var, obj);
            }
        });
    }

    public final j7.f q5() {
        return this.b;
    }

    @Override // j7.e
    public void s2(ChannelList lockedChannel, boolean z2) {
        kotlin.jvm.internal.k.f(lockedChannel, "lockedChannel");
        String channelCode = lockedChannel.getChannelCode();
        Channel channel = this.f243h;
        if (kotlin.jvm.internal.k.a(channelCode, channel != null ? channel.getChannelCode() : null)) {
            if (z2) {
                g7.j.p(g7.j.a, lockedChannel, null, null, 4, null);
            } else {
                g7.j.g(g7.j.a, null, 1, null);
            }
        }
    }

    public final boolean s5() {
        g7.f fVar = g7.f.a;
        return fVar.s() == fVar.q() && fVar.q() != -1;
    }

    @Override // j7.e
    public void t0(String startTime, String endTime) {
        kotlin.jvm.internal.k.f(startTime, "startTime");
        kotlin.jvm.internal.k.f(endTime, "endTime");
        ChannelList channelList = this.e;
        if (channelList != null) {
            channelList.setLocked_start_time(startTime);
        }
        ChannelList channelList2 = this.e;
        if (channelList2 != null) {
            channelList2.setLocked_end_time(endTime);
        }
        ChannelList channelList3 = this.e;
        if (channelList3 != null) {
            String strI = m2.d.i();
            kotlin.jvm.internal.k.e(strI, "getCurrentTimeZone2()");
            channelList3.setLocked_time_zone(strI);
        }
        if (!g7.j.a.i(this.e)) {
            this.b.v5(R.string.pwd_time_change_error, R.color.color_ef303b);
            return;
        }
        re.c.d().m(new LockMonitorEvent(this.e, true));
        this.b.o6(true);
        this.b.v5(R.string.pwd_time_change_suc, R.color.color_31793a);
    }

    public void v6() {
        String name;
        String channelCode;
        GetAuthInfoResultData data;
        GetAuthInfoResultData data2;
        if (!eb.e0.a.O()) {
            e9.d<j7.e> dVar = this.a;
            kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            p7.s1 s1Var = (p7.s1) dVar;
            ca.x xVar = ca.x.a;
            Context contextK8 = this.a.K8();
            kotlin.jvm.internal.k.e(contextK8, "frag.requireContext()");
            String strC = ca.x.c(xVar, contextK8, "10024", false, 4, null);
            Channel channel = this.f243h;
            String str = (channel == null || (channelCode = channel.getChannelCode()) == null) ? "" : channelCode;
            Channel channel2 = this.f243h;
            p7.s1.vb(s1Var, 10024, false, strC, "apk", "live", str, (channel2 == null || (name = channel2.getName()) == null) ? "" : name, "", "", null, 512, null);
            return;
        }
        ab.a aVar = ab.a.a;
        GetAuthInfoResult getAuthInfoResultG = aVar.g();
        String showType = null;
        if (kotlin.jvm.internal.k.a((getAuthInfoResultG == null || (data2 = getAuthInfoResultG.getData()) == null) ? null : data2.getRenewFlag(), "2")) {
            j7.f fVar = this.b;
            String string = this.a.a7().getString(R.string.play_not_vip);
            kotlin.jvm.internal.k.e(string, "frag.resources.getString(R.string.play_not_vip)");
            fVar.G0(string);
            return;
        }
        GetAuthInfoResult getAuthInfoResultG2 = aVar.g();
        if (getAuthInfoResultG2 != null && (data = getAuthInfoResultG2.getData()) != null) {
            showType = data.getShowType();
        }
        if (kotlin.jvm.internal.k.a(showType, "1")) {
            j7.f fVar2 = this.b;
            String string2 = this.a.a7().getString(R.string.play_not_vip_noflag);
            kotlin.jvm.internal.k.e(string2, "frag.resources.getString…ring.play_not_vip_noflag)");
            fVar2.G0(string2);
        }
    }

    @Override // j7.e
    public void w1() {
        g7.w wVar = g7.w.a;
        if (wVar.e() == 2) {
            wVar.j(3);
            cb.n0.c(c5(), "live", false, 2, null);
        }
    }

    @Override // j7.e
    public void y2(s7.r rVar) {
        if (!g7.f.a.f()) {
            this.b.O0(R.string.no_history_channel);
        } else {
            H2();
            i(rVar);
        }
    }

    private final void D5(s7.r rVar, InfoBarBean infoBarBean, Channel channel) {
        Observable observableJust = Observable.just(infoBarBean);
        final j jVar = new j(channel, this);
        Observable map = observableJust.map(new Function() { // from class: l7.a2
            public final Object apply(Object obj) {
                return f2.F5(jVar, obj);
            }
        });
        final k kVar = new k(infoBarBean, channel);
        Observable map2 = map.map(new Function() { // from class: l7.b2
            public final Object apply(Object obj) {
                return f2.G5(kVar, obj);
            }
        });
        final l lVar = new l(channel, infoBarBean);
        Observable map3 = map2.map(new Function() { // from class: l7.c2
            public final Object apply(Object obj) {
                return f2.I5(lVar, obj);
            }
        });
        final m mVar = new m(infoBarBean);
        Observable map4 = map3.map(new Function() { // from class: l7.d2
            public final Object apply(Object obj) {
                return f2.J5(mVar, obj);
            }
        });
        final n nVar = n.e;
        Observable observableCompose = map4.map(new Function() { // from class: l7.e2
            public final Object apply(Object obj) {
                return f2.N5(nVar, obj);
            }
        }).compose(v2.f.b());
        final o oVar = new o(channel, rVar);
        Consumer consumer = new Consumer() { // from class: l7.a1
            public final void accept(Object obj) {
                f2.P5(oVar, obj);
            }
        };
        final p pVar = new p(rVar);
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.b1
            public final void accept(Object obj) {
                f2.U5(pVar, obj);
            }
        });
    }

    public final void c6() {
        F6();
        re.c.d().m(new UpdatePlayIndexItemEvent());
        this.b.q1();
        g7.f fVar = g7.f.a;
        if (fVar.C() && fVar.G()) {
            return;
        }
        if (eb.z.a.n()) {
            H4(true);
        } else {
            z6(true);
        }
    }

    @Override // j7.e
    public void v() {
        d6();
    }
}
