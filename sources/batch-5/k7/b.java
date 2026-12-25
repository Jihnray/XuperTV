package k7;

import cb.l2;
import com.module.event.ToStartPlayEvent;
import core.request.result.Channel;
import core.request.result.LiveAddress;
import core.request.result.StartPlayLiveResult;
import core.request.result.StartPlayLiveResultData;
import java.util.List;
import va.m1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements i7.b, m1 {
    private e9.a a;
    private i7.c b;
    private final String c;
    private final td.f d;

    static final class a extends kotlin.jvm.internal.l implements ee.a<l2> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l2 invoke() {
            return new l2(b.this);
        }
    }

    /* JADX INFO: renamed from: k7.b$b, reason: collision with other inner class name */
    static final class C0035b extends kotlin.jvm.internal.l implements ee.a<List<? extends Channel>> {
        final /* synthetic */ List<Channel> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0035b(List<Channel> list) {
            super(0);
            this.e = list;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke() {
            return this.e;
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public b(e9.a act, i7.c view) {
        kotlin.jvm.internal.k.f(act, "act");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = act;
        this.b = view;
        this.c = "LiveNewVoiceSearch";
        this.d = td.g.a(new a());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037 */
    private final void A3(StartPlayLiveResult startPlayLiveResult) {
        g7.f fVar = g7.f.a;
        if (fVar.G() || fVar.o() == -1) {
            Channel channelI0 = I0(startPlayLiveResult);
            fVar.Z(true);
            fVar.d0(ud.j.b(channelI0));
            fVar.c0(0);
        } else {
            List<Channel> listJ = fVar.j(fVar.o());
            if (listJ == null || listJ.isEmpty()) {
                Channel channelI1 = I0(startPlayLiveResult);
                fVar.Z(true);
                fVar.d0(ud.j.b(channelI1));
                fVar.c0(0);
            } else {
                B3();
                fVar.Y(3);
                fVar.X(fVar.o());
            }
        }
        re.c.d().p(new ToStartPlayEvent("NewVoiceLive"));
    }

    private final void B3() {
        g7.f fVar = g7.f.a;
        List<Channel> listG = fVar.g(fVar.o());
        int i8 = 0;
        fVar.g0(k9.b.b("last_sort", 0), listG, new C0035b(listG));
        int size = listG.size();
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (kotlin.jvm.internal.k.a(listG.get(i8).getChannelCode(), this.b.u2())) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 == -1) {
            return;
        }
        g7.f fVar2 = g7.f.a;
        fVar2.d0(listG);
        fVar2.c0(i8);
    }

    private final Channel I0(StartPlayLiveResult startPlayLiveResult) {
        StartPlayLiveResultData data = startPlayLiveResult.getData();
        String quality = "1";
        if (wa.b.g(data != null ? data.getLiveAddressList() : null)) {
            StartPlayLiveResultData data2 = startPlayLiveResult.getData();
            kotlin.jvm.internal.k.c(data2);
            List<LiveAddress> liveAddressList = data2.getLiveAddressList();
            kotlin.jvm.internal.k.c(liveAddressList);
            for (LiveAddress liveAddress : liveAddressList) {
                if (liveAddress.getQuality() != null) {
                    String quality2 = liveAddress.getQuality();
                    kotlin.jvm.internal.k.c(quality2);
                    if (quality2.compareTo(quality) > 0) {
                        quality = liveAddress.getQuality();
                        kotlin.jvm.internal.k.c(quality);
                    }
                }
            }
        }
        String str = quality;
        String strU2 = this.b.u2();
        String strF3 = this.b.F3();
        Integer numValueOf = Integer.valueOf(this.b.E0());
        StartPlayLiveResultData data3 = startPlayLiveResult.getData();
        return new Channel(strU2, strF3, null, numValueOf, null, "0", "LIVE", str, data3 != null ? data3.getLiveAddressList() : null, false, false, "2", this.b.R2(), "");
    }

    private final l2 z3() {
        return (l2) this.d.getValue();
    }

    public <T> ic.b<T> N3() {
        ic.b<T> bVarN3 = this.a.N3();
        kotlin.jvm.internal.k.e(bVarN3, "act.bindToLifecycle()");
        return bVarN3;
    }

    public void l2(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        if (kotlin.jvm.internal.k.a("aaa100002", errCode)) {
            A3(new StartPlayLiveResult(errCode, "鉴权失败，按无授权播放收费频道处理", null));
        } else {
            this.b.T2(errCode);
        }
    }

    public void y1(StartPlayLiveResult result) {
        kotlin.jvm.internal.k.f(result, "result");
        A3(result);
    }

    @Override // i7.b
    public void J1() {
        z3().c("1", null, this.b.u2());
    }
}
