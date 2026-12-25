package rc;

import android.annotation.SuppressLint;
import android.text.Html;
import ca.q0;
import ca.s1;
import cb.x0;
import cb.z0;
import com.vod.R;
import core.request.result.AssetList;
import core.request.result.ChildColumn;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;
import core.request.result.GetShelveResult;
import core.request.result.RecommendColumnContentDataBean;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.Arrays;
import java.util.List;
import va.p0;
import va.r0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u implements h9.a, r0, p0, va.c0 {
    private e9.a a;
    private pc.m b;
    private final String c;
    private final td.f d;
    private final td.f e;
    private final td.f f;
    private String g;
    private final td.f h;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.h0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.h0 invoke() {
            return new cb.h0(u.this, null, 2, null);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<x0> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final x0 invoke() {
            return new x0(u.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<z0> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final z0 invoke() {
            return new z0(u.this);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k2.a.a.a().I() ? "1" : "0";
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<GetShelveResult, GetShelveResult> {
        e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final GetShelveResult invoke(GetShelveResult getShelveResult) {
            kotlin.jvm.internal.k.f(getShelveResult, "it");
            List<AssetList> assetList = getShelveResult.getData().getAssetList();
            if (assetList != null) {
                u uVar = u.this;
                for (AssetList assetList2 : assetList) {
                    assetList2.setMIconPosterUrl(q0.a.i(assetList2.getPosterList(), q0.a.d));
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String string = uVar.B3().getString(R.string.program_score);
                    kotlin.jvm.internal.k.e(string, "activity.getString(R.string.program_score)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((int) assetList2.getScore()) % 10), Integer.valueOf(((int) (assetList2.getScore() * 10)) % 10)}, 2));
                    kotlin.jvm.internal.k.e(str, "format(format, *args)");
                    assetList2.setMScoreStr(Html.fromHtml(str));
                    assetList2.setMShowName(m2.i.c(assetList2.getName(), assetList2.getAlias()));
                }
            }
            return getShelveResult;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<GetShelveResult, td.t> {
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i) {
            super(1);
            this.f = i;
        }

        public final void b(GetShelveResult getShelveResult) {
            pc.m mVarO3 = u.this.O3();
            kotlin.jvm.internal.k.e(getShelveResult, "it");
            mVarO3.Q(getShelveResult, this.f);
            u.this.O3().F();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((GetShelveResult) obj);
            return td.t.a;
        }
    }

    public u(e9.a aVar, pc.m mVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(mVar, "view");
        this.a = aVar;
        this.b = mVar;
        this.c = u.class.getSimpleName();
        this.d = td.h.a(new b());
        this.e = td.h.a(new a());
        this.f = td.h.a(new c());
        this.g = "";
        this.h = td.h.a(d.e);
    }

    private final cb.h0 F3() {
        return (cb.h0) this.e.getValue();
    }

    private final x0 G3() {
        return (x0) this.d.getValue();
    }

    private final z0 H3() {
        return (z0) this.f.getValue();
    }

    private final String I3() {
        return (String) this.h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetShelveResult P3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (GetShelveResult) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final e9.a B3() {
        return this.a;
    }

    public void C3(Integer num, String str, int i) {
        if (mb.b.b(this.a)) {
            this.b.B();
            G3().b(num, str, 1, 100, null, I3());
        } else {
            e9.a aVar = this.a;
            s1.h(aVar, aVar.getString(R.string.net_state_tip_new), new int[]{0});
        }
    }

    @Override // va.p0
    public void D3(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.V(str, false);
        this.b.F();
    }

    public void J3(Integer num, String str, int i, String str2) {
        if (str2 == null) {
            return;
        }
        this.g = str2;
        Object objA = o9.a.a.a(str2);
        ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
        if (childColumn != null) {
            C3(Integer.valueOf(childColumn.getId()), str, i);
        } else if (mb.b.b(this.a)) {
            this.b.B();
            F3().b(num, str, 1, 100, null, i, I3());
        } else {
            e9.a aVar = this.a;
            s1.h(aVar, aVar.getString(R.string.net_state_tip_new), new int[]{0});
        }
    }

    @Override // va.c0
    public void K5(String str, int i, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.V(str, false);
        this.b.F();
    }

    public void L3(int i, int i2, int i3, Integer num) {
        if (mb.b.b(this.a)) {
            this.b.B();
            H3().c(i, "2", i2, i3, num, 0);
        } else {
            e9.a aVar = this.a;
            s1.h(aVar, aVar.getString(R.string.net_state_tip_new), new int[]{0});
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.G4(jc.a.DESTROY);
    }

    public final pc.m O3() {
        return this.b;
    }

    @SuppressLint({"CheckResult"})
    public void X(GetShelveResult getShelveResult, int i) {
        kotlin.jvm.internal.k.f(getShelveResult, "getShelveDataResult");
        Observable observableJust = Observable.just(getShelveResult);
        final e eVar = new e();
        Observable observableCompose = observableJust.map(new Function() { // from class: rc.s
            public final Object apply(Object obj) {
                return u.P3(eVar, obj);
            }
        }).compose(v2.f.b());
        final f fVar = new f(i);
        observableCompose.subscribe(new Consumer() { // from class: rc.t
            public final void accept(Object obj) {
                u.Q3(fVar, obj);
            }
        });
    }

    public void h2() {
        this.b.G();
    }

    @Override // va.p0
    public void n2(RecommendColumnContentDataBean recommendColumnContentDataBean) {
        kotlin.jvm.internal.k.f(recommendColumnContentDataBean, "data");
        this.b.b0(recommendColumnContentDataBean);
    }

    public void q0() {
        this.b.g();
    }

    public void s(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.O(str, i);
        this.b.F();
    }

    @Override // va.c0
    public void v0(GetColumnContentsResult getColumnContentsResult, int i) {
        kotlin.jvm.internal.k.f(getColumnContentsResult, "result");
        GetColumnContentsResultData data = getColumnContentsResult.getData();
        List<ChildColumn> childColumnList = data != null ? data.getChildColumnList() : null;
        if (childColumnList != null) {
            for (ChildColumn childColumn : childColumnList) {
                if (kotlin.jvm.internal.k.a(childColumn.getCode(), this.g)) {
                    this.b.W0(childColumn.getId());
                    o9.a.a.e(this.g, childColumn);
                    C3(Integer.valueOf(childColumn.getId()), null, 1);
                    return;
                }
            }
        }
        this.b.V("portal100006", false);
        this.b.F();
    }

    public void A3() {
        Disposable disposableB = H3().b();
        boolean z = false;
        if (disposableB != null && !disposableB.isDisposed()) {
            z = true;
        }
        if (z) {
            Disposable disposableB2 = H3().b();
            if (disposableB2 != null) {
                disposableB2.dispose();
            }
            H3().d(null);
        }
    }
}
