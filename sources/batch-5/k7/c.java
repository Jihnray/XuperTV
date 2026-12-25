package k7;

import com.module.event.SelectAllChannelTabEvent;
import com.module.event.SetVoiceSearchLiveDataEvent;
import com.module.event.StopLiveStreamEvent;
import com.module.event.ToStartPlayVoiceSearchEvent;
import core.request.result.Channel;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements i7.d {
    private e9.a a;
    private i7.e b;
    private final String c;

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

    public void h2() {
    }

    public void q0() {
    }

    public c(e9.a act, i7.e view) {
        kotlin.jvm.internal.k.f(act, "act");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = act;
        this.b = view;
        this.c = c.class.getSimpleName();
    }

    private final void a(String str) {
        g7.f fVar = g7.f.a;
        List<Channel> listG = fVar.g(fVar.o());
        if (wa.b.d(listG)) {
            return;
        }
        fVar.g0(k9.b.b("last_sort", 0), listG, new a(listG));
        int size = listG.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (kotlin.jvm.internal.k.a(listG.get(i8).getChannelCode(), str)) {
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
        i2.b.b(this.c, "current set play channel index: " + i8, new Object[0]);
    }

    @Override // i7.d
    public void S(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        a(channelCode);
        g7.f fVar = g7.f.a;
        fVar.Y(3);
        fVar.X(fVar.o());
        re.c.d().p(new ToStartPlayVoiceSearchEvent());
        re.c.d().p(new SetVoiceSearchLiveDataEvent());
    }

    @Override // i7.d
    public void g1() {
        re.c.d().m(new SelectAllChannelTabEvent());
    }

    @Override // i7.d
    public void q1() {
        re.c.d().m(new StopLiveStreamEvent());
    }
}
