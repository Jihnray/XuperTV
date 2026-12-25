package d8;

import android.os.Handler;
import android.os.Looper;
import ca.l1;
import cb.z0;
import core.request.result.Channel;
import core.request.result.GetLiveDataResult;
import core.request.result.GetLiveDataResultData;
import core.request.result.GetShelveResult;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.f;
import td.g;
import va.j0;
import va.r0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements b8.a, j0, r0 {
    private e9.c a;
    private b8.b b;
    private final String c;
    private final f d;
    private final f e;
    private z0 f;

    static final class a extends l implements ee.a<cb.r0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.r0 invoke() {
            return new cb.r0(d.this, null, 2, null);
        }
    }

    static final class b extends l implements ee.a<Handler> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    public void h2() {
    }

    public d(e9.c cVar, b8.b bVar) {
        k.f(cVar, "fragment");
        k.f(bVar, "view");
        this.a = cVar;
        this.b = bVar;
        this.c = d.class.getSimpleName();
        this.d = g.a(new a());
        this.e = g.a(b.e);
    }

    private final cb.r0 B3() {
        return (cb.r0) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C3(d dVar) {
        k.f(dVar, "this$0");
        dVar.b.R2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F3(d dVar, GetLiveDataResult getLiveDataResult) {
        k.f(dVar, "this$0");
        b8.b bVar = dVar.b;
        k.e(getLiveDataResult, "channelDataResult");
        bVar.k2(getLiveDataResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3(d dVar, GetLiveDataResult getLiveDataResult) {
        k.f(dVar, "this$0");
        k.f(getLiveDataResult, "$getChannelDataResult");
        dVar.b.k2(getLiveDataResult);
    }

    private final Handler H3() {
        return (Handler) this.e.getValue();
    }

    public void K2(int i, String str, int i2, int i3, Integer num, int i4) {
        k.f(str, "columnType");
        z0 z0Var = new z0(this);
        this.f = z0Var;
        z0Var.c(i, str, i2, i3, num, i4);
    }

    @Override // va.j0
    public void N2(final GetLiveDataResult getLiveDataResult, int i) {
        k.f(getLiveDataResult, "getChannelDataResult");
        if (k.a(getLiveDataResult.getReturnCode(), "304")) {
            String strF = ca.k.a.f(String.valueOf(i));
            if (strF == null || strF.length() == 0) {
                l1.b.b().h(String.valueOf(i), "");
                return;
            }
            final GetLiveDataResult getLiveDataResult2 = (GetLiveDataResult) v2.d.a().fromJson(strF, GetLiveDataResult.class);
            g7.f fVar = g7.f.a;
            GetLiveDataResultData data = getLiveDataResult2.getData();
            k.c(data);
            List<Channel> channelList = data.getChannelList();
            k.c(channelList);
            fVar.M(i, channelList);
            H3().post(new Runnable() { // from class: d8.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.F3(this.a, getLiveDataResult2);
                }
            });
            return;
        }
        g7.f fVar2 = g7.f.a;
        GetLiveDataResultData data2 = getLiveDataResult.getData();
        k.c(data2);
        List<Channel> channelList2 = data2.getChannelList();
        k.c(channelList2);
        fVar2.M(i, channelList2);
        String json = v2.d.a().toJson(getLiveDataResult);
        if (!(json == null || json.length() == 0)) {
            ca.k kVar = ca.k.a;
            String strValueOf = String.valueOf(i);
            k.e(json, "strJson");
            kVar.g(strValueOf, json);
        }
        H3().post(new Runnable() { // from class: d8.c
            @Override // java.lang.Runnable
            public final void run() {
                d.G3(this.a, getLiveDataResult);
            }
        });
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.r0
    public void X(GetShelveResult getShelveResult, int i) {
        k.f(getShelveResult, "getShelveDataResult");
        this.b.X(getShelveResult, i);
    }

    public void X0(int i, String str) {
        k.f(str, "dataVersion");
        cb.r0.d(B3(), i, str, false, false, 12, null);
    }

    public void q0() {
        this.b.X0();
    }

    @Override // va.r0
    public void s(String str, int i) {
        k.f(str, "errCode");
        this.b.s(str, i);
    }

    @Override // va.j0
    public void x4(String str, int i) {
        k.f(str, "errCode");
        H3().post(new Runnable() { // from class: d8.a
            @Override // java.lang.Runnable
            public final void run() {
                d.C3(this.a);
            }
        });
    }
}
