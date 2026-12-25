package l7;

import android.content.Context;
import com.live.db.PlayBackDao;
import com.live.db.PlaybackPositionModel;
import com.titan.ranger.bean.Media;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import core.request.result.LicenseBTVData;
import core.request.result.StartPlayBTVResult;
import core.request.result.StartPlayBTVResultData;
import core.request.result.StartPlayBTVResultLicenseList;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j3 implements j7.i, va.l1 {
    private e9.c a;
    private j7.j b;
    private final String c;
    private Disposable d;
    private cb.k2 e;
    private final td.f f;

    static final class a extends kotlin.jvm.internal.l implements ee.a<PlayBackDao> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final PlayBackDao invoke() {
            return new PlayBackDao();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        final /* synthetic */ ee.l<Integer, td.t> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(ee.l<? super Integer, td.t> lVar) {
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

    static final class d extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        d() {
            super(1);
        }

        public final void b(Integer num) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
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

    static final class f extends kotlin.jvm.internal.l implements ee.l<Long, Boolean> {
        public static final f e = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Long it) {
            kotlin.jvm.internal.k.f(it, "it");
            return Boolean.valueOf(eb.z.a.n());
        }
    }

    public static final class g implements Observer<Long> {
        public void onError(Throwable e) {
            kotlin.jvm.internal.k.f(e, "e");
        }

        g() {
        }

        public void a(long j2) {
            Disposable disposable = j3.this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            j3.this.J3();
        }

        public void onComplete() {
            eb.p.a.b(32600);
            eb.z.a.p(true);
            j3.this.J3();
        }

        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            a(((Number) obj).longValue());
        }

        public void onSubscribe(Disposable d) {
            kotlin.jvm.internal.k.f(d, "d");
            j3.this.d = d;
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public j3(e9.c fragment, j7.j view) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = fragment;
        this.b = view;
        this.c = j3.class.getSimpleName();
        this.f = td.g.a(a.e);
    }

    private final void L3() {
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

    private final PlayBackDao O3() {
        return (PlayBackDao) this.f.getValue();
    }

    private final List<Media> P3(StartPlayBTVResult startPlayBTVResult, List<String> list) {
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
                        String strB = ca.r0.b.a().b(licenseBTVData.getLicense(), "media_code");
                        if (list.contains(licenseBTVData.getTag())) {
                            arrayList.add(new Media(strB, licenseBTVData.getLicense(), "", "", "", "", ""));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(j3 this$0, String str, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(it, "it");
        PlaybackPositionModel playbackPositionModelQuery = this$0.O3().query(str);
        if (playbackPositionModelQuery == null || Integer.parseInt(playbackPositionModelQuery.getPosition()) <= 0) {
            it.onNext(0);
        } else {
            it.onNext(Integer.valueOf(Integer.parseInt(playbackPositionModelQuery.getPosition())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W3(j3 this$0, String contentId, int i8, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(contentId, "$contentId");
        kotlin.jvm.internal.k.f(it, "it");
        this$0.O3().insert(new PlaybackPositionModel(contentId, String.valueOf(i8)));
        it.onNext(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z3(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void a4() {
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

    private final void b4(String str, int i8, String str2) {
        if (this.e == null) {
            this.e = new cb.k2(this);
        }
        cb.k2 k2Var = this.e;
        if (k2Var != null) {
            k2Var.b("0", i8, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d4(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    private final void f4() {
        this.b.O();
        Channel channelA = p7.c2.P0.a();
        int iO = g7.f.a.o();
        EpgProgram epgProgramZ4 = this.b.z4();
        if (epgProgramZ4 != null) {
            String contentId = epgProgramZ4.getContentId();
            if ((contentId == null || contentId.length() == 0) || iO == -1 || channelA == null) {
                return;
            }
            String channelCode = channelA.getChannelCode();
            String contentId2 = epgProgramZ4.getContentId();
            kotlin.jvm.internal.k.c(contentId2);
            b4(channelCode, iO, contentId2);
        }
    }

    public final void J3() {
        if (eb.z.a.m(eb.z.a.d)) {
            f4();
        } else {
            a4();
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void Q5(StartPlayBTVResult result) {
        List totalPlayUrlList;
        kotlin.jvm.internal.k.f(result, "result");
        StartPlayBTVResultData data = result.getData();
        boolean z = true;
        if ((data == null || (totalPlayUrlList = data.getTotalPlayUrlList()) == null) ? true : totalPlayUrlList.isEmpty()) {
            j7.j.a.a(this.b, "portal100041", false, 2, null);
            return;
        }
        List listJ = eb.z.a.j(eb.z.a.d);
        if (listJ != null && !listJ.isEmpty()) {
            z = false;
        }
        if (z) {
            j7.j.a.a(this.b, "20900", false, 2, null);
            return;
        }
        List<Media> listP3 = P3(result, listJ);
        if (listP3.size() == 0) {
            j7.j.a.a(this.b, "20900", false, 2, null);
        } else {
            this.b.n3(listP3);
        }
    }

    public void U2(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        j7.j.a.a(this.b, errCode, false, 2, null);
    }

    @Override // j7.i
    public void g(final String contentId, final int i8) {
        kotlin.jvm.internal.k.f(contentId, "contentId");
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: l7.c3
            public final void subscribe(ObservableEmitter observableEmitter) {
                j3.W3(this.a, contentId, i8, observableEmitter);
            }
        }).compose(v2.f.b());
        final d dVar = new d();
        Consumer consumer = new Consumer() { // from class: l7.d3
            public final void accept(Object obj) {
                j3.Y3(dVar, obj);
            }
        };
        final e eVar = e.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.e3
            public final void accept(Object obj) {
                j3.Z3(eVar, obj);
            }
        });
    }

    @Override // j7.i
    public void q(final String str, ee.l<? super Integer, td.t> callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: l7.g3
            public final void subscribe(ObservableEmitter observableEmitter) {
                j3.Q3(this.a, str, observableEmitter);
            }
        }).compose(v2.f.b());
        final b bVar = new b(callback);
        Consumer consumer = new Consumer() { // from class: l7.h3
            public final void accept(Object obj) {
                j3.S3(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l7.i3
            public final void accept(Object obj) {
                j3.U3(cVar, obj);
            }
        });
    }

    @Override // j7.i
    public void v() {
        if (eb.z.a.n()) {
            J3();
        } else {
            c4();
        }
    }

    private final void c4() {
        L3();
        Observable observableIntervalRange = Observable.intervalRange(0L, 45L, 0L, 2L, TimeUnit.SECONDS);
        final f fVar = f.e;
        Observable observableFilter = observableIntervalRange.filter(new Predicate() { // from class: l7.f3
            public final boolean test(Object obj) {
                return j3.d4(fVar, obj);
            }
        });
        kotlin.jvm.internal.k.e(observableFilter, "intervalRange(0, 45, 0, …bFinish\n                }");
        wa.b.a(observableFilter, this.a.N3()).compose(v2.f.a()).subscribe(new g());
    }
}
