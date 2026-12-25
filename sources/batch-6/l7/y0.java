package l7;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.live.R;
import com.live.bean.EpgDate;
import com.live.db.ReservationList;
import com.module.event.PlaySelectedChannelListEvent;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import core.request.result.EpgData;
import core.request.result.EpgProgram;
import core.request.result.GetColumnContentsResultData;
import core.request.result.GetLiveDataResult;
import core.request.result.GetLiveDataResultData;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y0 implements j7.c, va.j0, va.v {
    private g9.d<j7.c> a;
    private j7.d b;
    private final String c;
    private final int d;
    private EpgDate e;
    private Channel f;
    private cb.r0 g;
    private cb.y h;
    private Disposable i;
    private Disposable j;
    private Disposable k;
    private Disposable l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final td.f f5m;

    static final class a extends kotlin.jvm.internal.l implements ee.l<EpgProgram, EpgProgram> {
        final /* synthetic */ EpgProgram f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(EpgProgram epgProgram) {
            super(1);
            this.f = epgProgram;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final EpgProgram invoke(EpgProgram epgProgram) {
            kotlin.jvm.internal.k.f(epgProgram, "it");
            g7.v.a.C(y0.this.f, this.f);
            epgProgram.setFlag(0);
            return epgProgram;
        }
    }

    static final class a0 extends kotlin.jvm.internal.l implements ee.l<ArrayList<ChildColumn>, td.t> {
        a0() {
            super(1);
        }

        public final void b(ArrayList<ChildColumn> arrayList) {
            j7.d dVarQ5 = y0.this.q5();
            kotlin.jvm.internal.k.e(arrayList, "it");
            dVarQ5.N5(arrayList);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<EpgProgram, td.t> {
        b() {
            super(1);
        }

        public final void b(EpgProgram epgProgram) {
            y0.this.q5().x0();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((EpgProgram) obj);
            return td.t.a;
        }
    }

    static final class b0 extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b0 e = new b0();

        b0() {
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

    static final class c0 extends kotlin.jvm.internal.l implements ee.l<EpgProgram, EpgProgram> {
        final /* synthetic */ ReservationList e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(ReservationList reservationList) {
            super(1);
            this.e = reservationList;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final EpgProgram invoke(EpgProgram epgProgram) {
            kotlin.jvm.internal.k.f(epgProgram, "it");
            g7.v.a.B(this.e);
            return epgProgram;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<ArrayList<ReservationList>, ArrayList<ReservationList>> {
        final /* synthetic */ EpgProgram e;
        final /* synthetic */ y0 f;
        final /* synthetic */ EpgDate g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(EpgProgram epgProgram, y0 y0Var, EpgDate epgDate) {
            super(1);
            this.e = epgProgram;
            this.f = y0Var;
            this.g = epgDate;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<ReservationList> invoke(ArrayList<ReservationList> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "it");
            if (wa.b.d(arrayList)) {
                this.e.setFlag(1);
                g7.v.a.S(this.f.f, this.g, this.e);
                ca.p1 p1Var = ca.p1.a;
                String strB = ca.p1.b.a.b();
                String programName = this.e.getProgramName();
                if (programName == null) {
                    programName = BuildConfig.FLAVOR;
                }
                p1Var.e(strB, programName);
            }
            return arrayList;
        }
    }

    static final class d0 extends kotlin.jvm.internal.l implements ee.l<EpgProgram, EpgProgram> {
        final /* synthetic */ EpgDate f;
        final /* synthetic */ EpgProgram g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d0(EpgDate epgDate, EpgProgram epgProgram) {
            super(1);
            this.f = epgDate;
            this.g = epgProgram;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final EpgProgram invoke(EpgProgram epgProgram) {
            kotlin.jvm.internal.k.f(epgProgram, "it");
            g7.v.a.S(y0.this.f, this.f, this.g);
            ca.p1 p1Var = ca.p1.a;
            String strB = ca.p1.b.a.b();
            String programName = this.g.getProgramName();
            if (programName == null) {
                programName = BuildConfig.FLAVOR;
            }
            p1Var.e(strB, programName);
            epgProgram.setFlag(1);
            return epgProgram;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<ArrayList<ReservationList>, td.t> {
        final /* synthetic */ EpgDate f;
        final /* synthetic */ EpgProgram g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(EpgDate epgDate, EpgProgram epgProgram) {
            super(1);
            this.f = epgDate;
            this.g = epgProgram;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<ReservationList> arrayList) {
            if (wa.b.d(arrayList)) {
                y0.this.q5().x0();
                return;
            }
            if (y0.this.f == null) {
                return;
            }
            j7.d dVarQ5 = y0.this.q5();
            Channel channel = y0.this.f;
            kotlin.jvm.internal.k.c(channel);
            EpgDate epgDate = this.f;
            EpgProgram epgProgram = this.g;
            ReservationList reservationList = arrayList.get(0);
            kotlin.jvm.internal.k.e(reservationList, "it[0]");
            dVarQ5.A5(channel, epgDate, epgProgram, reservationList);
        }
    }

    static final class e0 extends kotlin.jvm.internal.l implements ee.l<EpgProgram, td.t> {
        e0() {
            super(1);
        }

        public final void b(EpgProgram epgProgram) {
            y0.this.q5().x0();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((EpgProgram) obj);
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

    static final class g extends kotlin.jvm.internal.l implements ee.l<List<? extends EpgProgram>, ArrayList<EpgProgram>> {
        public static final g e = new g();

        g() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(List<EpgProgram> list) {
            kotlin.jvm.internal.k.f(list, "it");
            return g7.v.a.q(list);
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, ArrayList<EpgProgram>> {
        public static final h e = new h();

        h() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(ArrayList<EpgProgram> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "it");
            g7.v.a.t0(arrayList);
            return arrayList;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, ArrayList<EpgProgram>> {
        i() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(ArrayList<EpgProgram> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "it");
            g7.v vVar = g7.v.a;
            Channel channel = y0.this.f;
            vVar.a0(arrayList, channel != null ? channel.getChannelCode() : null);
            return arrayList;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, td.t> {
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str) {
            super(1);
            this.f = str;
        }

        public final void b(ArrayList<EpgProgram> arrayList) {
            g7.v vVar = g7.v.a;
            String str = this.f;
            kotlin.jvm.internal.k.e(arrayList, "it");
            vVar.p0(str, arrayList);
            y0.this.J5();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final k e = new k();

        k() {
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

    static final class l extends kotlin.jvm.internal.l implements ee.a<Handler> {
        public static final l e = new l();

        l() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<EpgDate, ArrayList<EpgProgram>> {
        m() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(EpgDate epgDate) {
            kotlin.jvm.internal.k.f(epgDate, "it");
            g7.v vVar = g7.v.a;
            Channel channel = y0.this.f;
            ArrayList<EpgProgram> arrayListN = vVar.N(channel != null ? channel.getChannelCode() : null, epgDate);
            Channel channel2 = y0.this.f;
            vVar.a0(arrayListN, channel2 != null ? channel2.getChannelCode() : null);
            return arrayListN;
        }
    }

    static final class n extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, td.t> {
        n() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<EpgProgram> arrayList) {
            if (wa.b.d(arrayList)) {
                y0.this.q5().t3();
                return;
            }
            j7.d dVarQ5 = y0.this.q5();
            kotlin.jvm.internal.k.e(arrayList, "it");
            dVarQ5.p4(arrayList);
        }
    }

    static final class o extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final o e = new o();

        o() {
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

    static final class p extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, td.t> {
        p() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<EpgProgram> arrayList) {
            if (wa.b.d(arrayList)) {
                y0.this.q5().t3();
                return;
            }
            j7.d dVarQ5 = y0.this.q5();
            kotlin.jvm.internal.k.e(arrayList, "it");
            dVarQ5.p4(arrayList);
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

    static final class r extends kotlin.jvm.internal.l implements ee.l<EpgDate, ArrayList<EpgProgram>> {
        r() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(EpgDate epgDate) {
            kotlin.jvm.internal.k.f(epgDate, "it");
            g7.v vVar = g7.v.a;
            Channel channel = y0.this.f;
            ArrayList<EpgProgram> arrayListN = vVar.N(channel != null ? channel.getChannelCode() : null, epgDate);
            Channel channel2 = y0.this.f;
            vVar.a0(arrayListN, channel2 != null ? channel2.getChannelCode() : null);
            return arrayListN;
        }
    }

    static final class s extends kotlin.jvm.internal.l implements ee.l<EpgDate, ArrayList<EpgProgram>> {
        s() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(EpgDate epgDate) {
            kotlin.jvm.internal.k.f(epgDate, "it");
            g7.v vVar = g7.v.a;
            Channel channel = y0.this.f;
            return vVar.O(epgDate, vVar.L(channel != null ? channel.getChannelCode() : null));
        }
    }

    static final class t extends kotlin.jvm.internal.l implements ee.l<Boolean, ArrayList<EpgDate>> {
        t() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgDate> invoke(Boolean bool) {
            kotlin.jvm.internal.k.f(bool, "it");
            ArrayList<EpgDate> arrayListZ = g7.v.a.Z(System.currentTimeMillis(), bool.booleanValue());
            if (bool.booleanValue()) {
                EpgDate epgDate = arrayListZ.get(6);
                String string = y0.this.i5().a7().getString(R.string.today);
                kotlin.jvm.internal.k.e(string, "frag.resources.getString(R.string.today)");
                epgDate.setMonthInfo(string);
            } else {
                EpgDate epgDate2 = arrayListZ.get(0);
                String string2 = y0.this.i5().a7().getString(R.string.today);
                kotlin.jvm.internal.k.e(string2, "frag.resources.getString(R.string.today)");
                epgDate2.setMonthInfo(string2);
            }
            return arrayListZ;
        }
    }

    static final class u extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgDate>, td.t> {
        final /* synthetic */ boolean e;
        final /* synthetic */ s7.s f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(boolean z, s7.s sVar) {
            super(1);
            this.e = z;
            this.f = sVar;
        }

        public final void b(ArrayList<EpgDate> arrayList) {
            if (this.e) {
                s7.s sVar = this.f;
                if (sVar != null) {
                    kotlin.jvm.internal.k.e(arrayList, "it");
                    sVar.a(arrayList, 6);
                    return;
                }
                return;
            }
            s7.s sVar2 = this.f;
            if (sVar2 != null) {
                kotlin.jvm.internal.k.e(arrayList, "it");
                sVar2.a(arrayList, 0);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class v extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final v e = new v();

        v() {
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

    static final class w extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, td.t> {
        final /* synthetic */ boolean f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(boolean z, int i) {
            super(1);
            this.f = z;
            this.g = i;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<EpgProgram> arrayList) {
            if (wa.b.d(arrayList)) {
                y0.this.q5().r1(this.f);
                return;
            }
            j7.d dVarQ5 = y0.this.q5();
            kotlin.jvm.internal.k.e(arrayList, "it");
            dVarQ5.B0(arrayList, this.g);
        }
    }

    static final class x extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final x e = new x();

        x() {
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

    static final class y extends kotlin.jvm.internal.l implements ee.l<EpgDate, ArrayList<EpgProgram>> {
        y() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(EpgDate epgDate) {
            kotlin.jvm.internal.k.f(epgDate, "it");
            g7.v vVar = g7.v.a;
            Channel channel = y0.this.f;
            ArrayList<EpgProgram> arrayListN = vVar.N(channel != null ? channel.getChannelCode() : null, epgDate);
            Channel channel2 = y0.this.f;
            vVar.a0(arrayListN, channel2 != null ? channel2.getChannelCode() : null);
            return arrayListN;
        }
    }

    static final class z extends kotlin.jvm.internal.l implements ee.l<EpgDate, ArrayList<EpgProgram>> {
        z() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<EpgProgram> invoke(EpgDate epgDate) {
            kotlin.jvm.internal.k.f(epgDate, "it");
            g7.v vVar = g7.v.a;
            Channel channel = y0.this.f;
            return vVar.O(epgDate, vVar.L(channel != null ? channel.getChannelCode() : null));
        }
    }

    public void l0(int i2) {
        if (av.e.l(this, i2)) {
            v2.g.c("load live data", new u0(i2, this), av.e.n(i2));
        }
    }

    public void q0() {
        g9.d<j7.c> dVar = this.a;
        if (dVar instanceof p7.e1) {
            p7.e1 e1Var = (p7.e1) dVar;
            av.e.j(e1Var.G6(), e1Var.Ga(), this);
        }
    }

    public void x4(String str, int i2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        av.e.h(this, i2);
    }

    public y0(g9.d<j7.c> dVar, j7.d dVar2) {
        kotlin.jvm.internal.k.f(dVar, "frag");
        kotlin.jvm.internal.k.f(dVar2, "view");
        this.a = dVar;
        this.b = dVar2;
        this.c = y0.class.getSimpleName();
        this.d = 600000;
        this.g = new cb.r0(this, null, 2, null);
        this.h = new cb.y(this);
        this.f5m = td.g.a(l.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList A5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList B5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    private final void D5() {
        Observable observableJust = Observable.just(this.e);
        final m mVar = new m();
        Observable observableCompose = observableJust.map(new Function() { // from class: l7.x
            public final Object apply(Object obj) {
                return y0.F5(mVar, obj);
            }
        }).compose(v2.f.b());
        final n nVar = new n();
        Consumer consumer = new Consumer() { // from class: l7.y
            public final void accept(Object obj) {
                y0.G5(nVar, obj);
            }
        };
        final o oVar = o.e;
        this.j = observableCompose.subscribe(consumer, new Consumer() { // from class: l7.z
            public final void accept(Object obj) {
                y0.I5(oVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList F5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J5() {
        EpgDate epgDate = this.e;
        if (epgDate == null) {
            this.b.t3();
        } else {
            this.i = Observable.zip(Observable.just(this.e).map(new l7.s(new s())), Observable.just(epgDate).map(new l7.r(new r())), new l7.t()).compose(v2.f.b()).subscribe(new l7.u(new p()), new l7.v(q.e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EpgProgram N4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (EpgProgram) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList N5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList P5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U4(EpgDate epgDate, EpgProgram epgProgram, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(epgDate, "$epgDate");
        kotlin.jvm.internal.k.f(epgProgram, "$epgItem");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        observableEmitter.onNext(g7.v.a.b0(epgDate, epgProgram));
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList U5(ArrayList arrayList, ArrayList arrayList2) {
        kotlin.jvm.internal.k.f(arrayList, "t1");
        kotlin.jvm.internal.k.f(arrayList2, "t2");
        ArrayList arrayList3 = new ArrayList();
        if (!wa.b.d(arrayList)) {
            arrayList3.addAll(arrayList);
        }
        if (!wa.b.d(arrayList2)) {
            arrayList3.addAll(arrayList2);
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList X4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList Y5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void c6(ArrayList<EpgDate> arrayList, int i2, boolean z2) {
        Channel channel = this.f;
        if (!wa.b.f(channel != null ? channel.getChannelCode() : null) || ((!z2 || i2 < 0) && (z2 || i2 > arrayList.size() - 1))) {
            this.b.m6(z2);
            return;
        }
        EpgDate epgDate = arrayList.get(i2);
        kotlin.jvm.internal.k.e(epgDate, "dates[selectionPos]");
        EpgDate epgDate2 = epgDate;
        this.l = Observable.zip(Observable.just(epgDate2).map(new l7.b0(new z())), Observable.just(epgDate2).map(new l7.a0(new y())), new l7.c0()).compose(v2.f.b()).subscribe(new l7.d0(new w(z2, i2)), new l7.e0(x.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList d6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList e6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList g6(ArrayList arrayList, ArrayList arrayList2) {
        kotlin.jvm.internal.k.f(arrayList, "t1");
        kotlin.jvm.internal.k.f(arrayList2, "t2");
        ArrayList arrayList3 = new ArrayList();
        if (!wa.b.d(arrayList)) {
            arrayList3.addAll(arrayList);
        }
        if (!wa.b.d(arrayList2)) {
            arrayList3.addAll(arrayList2);
        }
        return arrayList3;
    }

    private final void h5() {
        Disposable disposable = this.i;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.i = null;
        Disposable disposable2 = this.k;
        if (disposable2 != null) {
            wa.b.b(disposable2);
        }
        this.k = null;
        Disposable disposable3 = this.j;
        if (disposable3 != null) {
            wa.b.b(disposable3);
        }
        this.j = null;
        Disposable disposable4 = this.l;
        if (disposable4 != null) {
            wa.b.b(disposable4);
        }
        this.l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j5(y0 y0Var, int i2) {
        kotlin.jvm.internal.k.f(y0Var, "this$0");
        y0Var.b.N0(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(y0 y0Var, int i2) {
        kotlin.jvm.internal.k.f(y0Var, "this$0");
        y0Var.b.N0(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m6(ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        ArrayList arrayList = new ArrayList();
        Object objA = o9.a.a.a(k9.d.a.h());
        GetColumnContentsResultData getColumnContentsResultData = objA instanceof GetColumnContentsResultData ? (GetColumnContentsResultData) objA : null;
        if ((getColumnContentsResultData != null ? getColumnContentsResultData.getChildColumnList() : null) != null) {
            List childColumnList = getColumnContentsResultData.getChildColumnList();
            kotlin.jvm.internal.k.c(childColumnList);
            arrayList.addAll(childColumnList);
            g7.f fVar = g7.f.a;
            kotlin.jvm.internal.a0.a(arrayList).remove(fVar.m());
            UserInfo userInfoX = eb.e0.a.x();
            if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1")) {
                k2.a aVar = k2.a.a;
                if ((aVar.a().H() || aVar.a().r()) && fVar.m() != null) {
                    if (arrayList.size() > 1) {
                        ChildColumn childColumnM = fVar.m();
                        kotlin.jvm.internal.k.c(childColumnM);
                        arrayList.add(2, childColumnM);
                    } else {
                        ChildColumn childColumnM2 = fVar.m();
                        kotlin.jvm.internal.k.c(childColumnM2);
                        arrayList.add(childColumnM2);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            l2.a.a.c(ua.c.b.a(), "all_Column_key", Integer.valueOf(((ChildColumn) arrayList.get(0)).getId()));
        }
        observableEmitter.onNext(arrayList);
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n5(y0 y0Var, int i2) {
        kotlin.jvm.internal.k.f(y0Var, "this$0");
        y0Var.b.N0(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final Handler p5() {
        return (Handler) this.f5m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q6(int i2, y0 y0Var) {
        kotlin.jvm.internal.k.f(y0Var, "this$0");
        String strF = ca.k.a.f(String.valueOf(i2));
        if (y0Var.a.G6() == null) {
            return;
        }
        av.e.c(i2, strF, y0Var);
        boolean z2 = strF == null || strF.length() == 0;
        String str = BuildConfig.FLAVOR;
        if (z2) {
            l2.a aVar = l2.a.a;
            Context contextG6 = y0Var.a.G6();
            kotlin.jvm.internal.k.c(contextG6);
            aVar.c(contextG6, String.valueOf(i2), BuildConfig.FLAVOR);
        } else {
            l2.a aVar2 = l2.a.a;
            Context contextG7 = y0Var.a.G6();
            kotlin.jvm.internal.k.c(contextG7);
            str = (String) aVar2.a(contextG7, String.valueOf(i2), BuildConfig.FLAVOR);
        }
        cb.r0 r0Var = y0Var.g;
        g9.d<j7.c> dVar = y0Var.a;
        kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        cb.r0.d(r0Var, i2, str, !kotlin.jvm.internal.k.a(((p7.e1) dVar).Ga(), "HomeLive"), false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EpgProgram t6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (EpgProgram) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EpgProgram u6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (EpgProgram) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList x5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    public void A2(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        J5();
    }

    public void N0(Channel channel, s7.s sVar) {
        this.f = channel;
        boolean zL0 = g7.f.a.l0(channel);
        Observable.just(Boolean.valueOf(zL0)).map(new l7.o(new t())).compose(v2.f.b()).subscribe(new l7.p(new u(zL0, sVar)), new l7.q(v.e));
    }

    public void N2(GetLiveDataResult getLiveDataResult, final int i2) {
        kotlin.jvm.internal.k.f(getLiveDataResult, "getChannelDataResult");
        b9.a aVar = b9.a.a;
        b9.a.e(aVar, null, 1, null);
        g7.f fVar = g7.f.a;
        if (fVar.o() == i2) {
            fVar.e0(false);
        }
        if (kotlin.jvm.internal.k.a(getLiveDataResult.getReturnCode(), "304")) {
            List listJ = fVar.j(i2);
            if (listJ == null || listJ.isEmpty()) {
                String strF = ca.k.a.f(String.valueOf(i2));
                if (strF == null || strF.length() == 0) {
                    l2.a aVar2 = l2.a.a;
                    Context contextG6 = this.a.G6();
                    kotlin.jvm.internal.k.c(contextG6);
                    aVar2.c(contextG6, String.valueOf(i2), BuildConfig.FLAVOR);
                } else {
                    GetLiveDataResultData data = ((GetLiveDataResult) v2.d.a().fromJson(strF, GetLiveDataResult.class)).getData();
                    kotlin.jvm.internal.k.c(data);
                    List channelList = data.getChannelList();
                    kotlin.jvm.internal.k.c(channelList);
                    fVar.M(i2, channelList);
                    p5().post(new l7.l(this, i2));
                }
            } else {
                p5().post(new Runnable() { // from class: l7.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        y0.l5(this.a, i2);
                    }
                });
            }
        } else {
            GetLiveDataResultData data2 = getLiveDataResult.getData();
            kotlin.jvm.internal.k.c(data2);
            List channelList2 = data2.getChannelList();
            kotlin.jvm.internal.k.c(channelList2);
            fVar.M(i2, channelList2);
            p5().post(new h0(this, i2));
            av.e.i(i2, getLiveDataResult);
            av.e.f("n2_200", i2, 0);
        }
        b9.a.c(aVar, null, 1, null);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void R2(Channel channel, EpgDate epgDate, EpgProgram epgProgram, ReservationList reservationList) {
        kotlin.jvm.internal.k.f(channel, "channel");
        kotlin.jvm.internal.k.f(epgDate, "epgDate");
        kotlin.jvm.internal.k.f(epgProgram, "epgItem");
        kotlin.jvm.internal.k.f(reservationList, "reserveList");
        Observable.just(epgProgram).map(new n0(new c0(reservationList))).map(new o0(new d0(epgDate, epgProgram))).compose(v2.f.b()).subscribe(new p0(new e0()), new q0(f0.e));
    }

    public void V(ArrayList<EpgDate> arrayList, int i2, boolean z2) {
        kotlin.jvm.internal.k.f(arrayList, "dates");
        h5();
        c6(arrayList, i2, z2);
    }

    public void W0(EpgDate epgDate, EpgProgram epgProgram) {
        kotlin.jvm.internal.k.f(epgDate, "epgDate");
        kotlin.jvm.internal.k.f(epgProgram, "epgItem");
        if (epgProgram.getFlag() == 1) {
            Observable.just(epgProgram).map(new l7.f0(new a(epgProgram))).compose(v2.f.b()).subscribe(new g0(new b()), new i0(c.e));
        } else {
            Observable.create(new j0(epgDate, epgProgram)).map(new k0(new d(epgProgram, this, epgDate))).compose(v2.f.b()).subscribe(new l0(new e(epgDate, epgProgram)), new m0(f.e));
        }
    }

    public void W4(EpgData epgData, String str) {
        if (epgData == null || wa.b.d(epgData.getProgramList())) {
            J5();
            return;
        }
        List programList = epgData.getProgramList();
        kotlin.jvm.internal.k.c(programList);
        String channelCode = epgData.getChannelCode();
        kotlin.jvm.internal.k.c(channelCode);
        r5(programList, channelCode);
    }

    public void h2() {
        this.b.G();
    }

    public void i0(EpgProgram epgProgram) {
        kotlin.jvm.internal.k.f(epgProgram, "epgItem");
        re.c.d().m(new PlaySelectedChannelListEvent());
    }

    public final g9.d<j7.c> i5() {
        return this.a;
    }

    public void k3() {
        Observable.create(new r0()).compose(v2.f.b()).subscribe(new s0(new a0()), new t0(b0.e));
    }

    public final j7.d q5() {
        return this.b;
    }

    public void v3(EpgDate epgDate, int i2) {
        if (epgDate != null) {
            Channel channel = this.f;
            if (wa.b.c(channel != null ? channel.getChannelCode() : null)) {
                return;
            }
            h5();
            this.e = epgDate;
            if (!g7.f.a.l0(this.f)) {
                D5();
                return;
            }
            Channel channel2 = this.f;
            kotlin.jvm.internal.k.c(channel2);
            String channelCode = channel2.getChannelCode();
            long jCurrentTimeMillis = System.currentTimeMillis();
            g7.v vVar = g7.v.a;
            if (jCurrentTimeMillis - vVar.M(channelCode) > this.d) {
                vVar.w(channelCode);
            }
            if (!wa.b.d(vVar.L(channelCode))) {
                J5();
                return;
            }
            cb.y yVar = this.h;
            Channel channel3 = this.f;
            String channelCode2 = channel3 != null ? channel3.getChannelCode() : null;
            kotlin.jvm.internal.k.c(channelCode2);
            cb.y.c(yVar, channelCode2, i2, null, 4, null);
        }
    }

    private final void r5(List<EpgProgram> list, String str) {
        Observable map = Observable.just(list).map(new v0(g.e)).map(new w0(h.e));
        final i iVar = new i();
        this.k = map.map(new Function() { // from class: l7.x0
            public final Object apply(Object obj) {
                return y0.B5(iVar, obj);
            }
        }).compose(v2.f.b()).subscribe(new l7.m(new j(str)), new l7.n(k.e));
    }

    public void j0() {
        h5();
        this.f = null;
        this.e = null;
    }
}
