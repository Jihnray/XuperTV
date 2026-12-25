package p7;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.common.utils.mark.live.LiveRootView;
import com.live.R;
import com.live.db.ChannelList;
import com.live.view.player.LivePlayerBufferView;
import com.live.view.player.LivePlayerController;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.ChangeUserAccountSuccessEvent;
import com.module.event.GetLiveDataSuccessEvent;
import com.module.event.GetLiveFavoriteSucEvent;
import com.module.event.HideContentFragmentEvent;
import com.module.event.HideLockViewEvent;
import com.module.event.LiveFullScreenEvent;
import com.module.event.LiveGuideShow;
import com.module.event.LockChannelEvent;
import com.module.event.LockMonitorEvent;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.event.RefreshLockEvent;
import com.module.event.ShowLiveInfoBarEvent;
import com.module.event.StopLiveStreamEvent;
import com.module.event.ToStartPlayBackEvent;
import com.module.event.ToStartPlayEvent;
import com.module.event.ToStartPlayVoiceSearchEvent;
import com.module.event.UpdateLiveNoticeEvent;
import com.module.view.net.NetSpeedTextView;
import com.titan.ranger.Status;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.bean.AudioTrack;
import com.titans.entity.RangerPlayTag;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import core.request.result.LoginResult;
import core.request.result.MosaicChannelBean;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import me.jessyan.autosize.utils.AutoSizeUtils;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s1 extends e9.d<j7.e> implements j7.f, com.live.view.k.a, s7.g.a, i9.e.a, ec.a {
    public static final a l1 = new a(null);
    private static boolean m1;
    private static boolean n1;
    private hc.e A0;
    private com.live.view.r B0;
    private s7.g D0;
    private com.live.view.k E0;
    private i9.e F0;
    private boolean H0;
    private ia.w0 I0;
    private s7.m J0;
    private boolean K0;
    private boolean L0;
    private boolean M0;
    private boolean N0;
    private int O0;
    private boolean R0;
    private int S0;
    private int U0;
    private int W0;
    private Disposable Z0;
    private boolean a1;
    private boolean b1;
    private Channel d1;
    private Handler e1;
    private HandlerThread f1;
    private int g1;
    private hc.f z0;
    public Map<Integer, View> k1 = new LinkedHashMap();
    private final String y0 = "LiveFrag";
    private e1 C0 = new e1();
    private b G0 = new b(this);
    private Handler P0 = new Handler();
    private Runnable Q0 = new Runnable() { // from class: p7.n1
        @Override // java.lang.Runnable
        public final void run() {
            s1.Ma(this.a);
        }
    };
    private ArrayList<EpgProgram> T0 = new ArrayList<>();
    private String V0 = "HomeLive";
    private boolean X0 = true;
    private boolean Y0 = true;
    private String c1 = "";
    private final f h1 = new f();
    private final g i1 = new g();
    private d j1 = new d();

    public static final class b extends Handler {
        private final WeakReference<s1> a;

        public b(s1 s1Var) {
            kotlin.jvm.internal.k.f(s1Var, "frag");
            this.a = new WeakReference<>(s1Var);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            LivePlayerController livePlayerController;
            kotlin.jvm.internal.k.f(message, "msg");
            super.handleMessage(message);
            s1 s1Var = this.a.get();
            if (s1Var == null) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                s1Var.Ca();
                return;
            }
            if (i == 2) {
                s1Var.za();
            } else if (i == 41 && (livePlayerController = (LivePlayerController) s1Var.J9(R.id.mPlayerController)) != null) {
                livePlayerController.c();
            }
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        final /* synthetic */ ee.a<td.t> f;

        static final class a extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
            final /* synthetic */ s1 e;
            final /* synthetic */ int f;
            final /* synthetic */ ee.a<td.t> g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s1 s1Var, int i, ee.a<td.t> aVar) {
                super(1);
                this.e = s1Var;
                this.f = i;
                this.g = aVar;
            }

            public final void b(boolean z) {
                this.e.S0 = z ? this.f : 0;
                this.g.invoke();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b(((Boolean) obj).booleanValue());
                return td.t.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ee.a<td.t> aVar) {
            super(1);
            this.f = aVar;
        }

        public final void b(int i) {
            if (i == 0) {
                s1.this.S0 = 0;
                this.f.invoke();
            } else {
                ca.d1 d1Var = ca.d1.a;
                androidx.fragment.app.o oVarL8 = s1.this.L8();
                kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
                d1Var.f(oVarL8, i, new a(s1.this, i, this.f));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return td.t.a;
        }
    }

    public static final class d implements ca.z0.a {

        public static final class a implements ia.w0.a {
            final /* synthetic */ s1 a;

            a(s1 s1Var) {
                this.a = s1Var;
            }

            public void a(int i, KeyEvent keyEvent) {
                kotlin.jvm.internal.k.f(keyEvent, "event");
                this.a.onKeyDown(i, keyEvent);
            }
        }

        d() {
        }

        public void a(int i, KeyEvent keyEvent) {
            kotlin.jvm.internal.k.f(keyEvent, "event");
            if (s1.this.Ka()) {
                s1.this.onKeyDown(i, keyEvent);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0032 */
        /* JADX WARN: Code duplicated, block: B:19:0x0042 */
        /* JADX WARN: Code duplicated, block: B:21:0x0045 */
        /* JADX WARN: Code duplicated, block: B:26:0x0055 */
        /* JADX WARN: Code duplicated, block: B:50:0x00a5 */
        /* JADX WARN: Code duplicated, block: B:51:0x00a7 */
        /* JADX WARN: Code duplicated, block: B:68:? */
        /* JADX WARN: Code duplicated, block: B:69:? */
        public void b(boolean z, boolean z2, String str) {
            hc.e eVar;
            boolean z3;
            hc.e eVar2;
            boolean z4;
            ia.w0 w0Var;
            boolean z5;
            String channelCode;
            kotlin.jvm.internal.k.f(str, "errCode");
            if (z2) {
                return;
            }
            hc.f fVar = s1.this.z0;
            hc.f fVar2 = null;
            if (fVar == null) {
                kotlin.jvm.internal.k.u("mLSvPlay");
                fVar = null;
            }
            if (fVar.getVisibility() != 0) {
                eVar = s1.this.A0;
                if (eVar == null && eVar.getVisibility() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return;
                }
                eVar2 = s1.this.A0;
                if (eVar2 != null || eVar2.s()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    return;
                }
            } else {
                hc.f fVar3 = s1.this.z0;
                if (fVar3 == null) {
                    kotlin.jvm.internal.k.u("mLSvPlay");
                    fVar3 = null;
                }
                if (fVar3.s()) {
                    eVar = s1.this.A0;
                    if (eVar == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        return;
                    }
                    eVar2 = s1.this.A0;
                    if (eVar2 != null) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        return;
                    }
                }
            }
            if (z) {
                ca.o1 o1Var = ca.o1.a;
                Context contextG6 = s1.this.G6();
                kotlin.jvm.internal.k.c(contextG6);
                Context contextG7 = s1.this.G6();
                kotlin.jvm.internal.k.c(contextG7);
                String string = contextG7.getString(R.string.nd_stable_connect);
                kotlin.jvm.internal.k.e(string, "context!!.getString(R.string.nd_stable_connect)");
                ca.o1.f(o1Var, contextG6, string, 1, 0, 8, null);
                return;
            }
            if (s1.this.I0 == null) {
                hc.f fVar4 = s1.this.z0;
                if (fVar4 == null) {
                    kotlin.jvm.internal.k.u("mLSvPlay");
                } else {
                    fVar2 = fVar4;
                }
                if (fVar2.getVisibility() == 0) {
                    HashMap mapD = gc.b.a.d();
                    Channel channelV = g7.f.a.v();
                    if (channelV == null || (channelCode = channelV.getChannelCode()) == null) {
                        channelCode = "";
                    }
                    Integer num = (Integer) mapD.get(channelCode);
                    if (num != null && num.intValue() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else if (gc.b.a.e() == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                s1 s1Var = s1.this;
                Context contextG8 = s1.this.G6();
                kotlin.jvm.internal.k.c(contextG8);
                s1Var.I0 = new ia.w0(contextG8, z5);
                ia.w0 w0Var2 = s1.this.I0;
                if (w0Var2 != null) {
                    w0Var2.e(new a(s1.this));
                }
            }
            ia.w0 w0Var3 = s1.this.I0;
            if (!((w0Var3 == null || w0Var3.isShowing()) ? false : true) || (w0Var = s1.this.I0) == null) {
                return;
            }
            w0Var.show();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<td.t> {
        e() {
            super(0);
        }

        public final void b() {
            s1.this.Mb();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    public static final class f implements com.live.view.r.a {
        public void c(int i) {
            hc.e eVar;
            long j = i;
            hc.e eVar2 = s1.this.A0;
            if (eVar2 != null) {
                hc.e eVar3 = s1.this.A0;
                if (j >= (eVar3 != null ? eVar3.getDuration() : 0L)) {
                    j -= (long) 1000;
                }
                eVar2.w(j);
            }
            hc.e eVar4 = s1.this.A0;
            boolean z = false;
            if (eVar4 != null && !eVar4.s()) {
                z = true;
            }
            if (!z || (eVar = s1.this.A0) == null) {
                return;
            }
            eVar.v();
        }

        f() {
        }

        public void a() {
            com.live.view.r rVar = s1.this.B0;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            rVar.setStatus(6);
        }

        public void b() {
            com.live.view.r rVar = s1.this.B0;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            rVar.setStatus(7);
        }
    }

    public static final class g implements com.live.view.r.b {
        g() {
        }

        public void W(int i) {
            int iC = ca.g1.a.c(i);
            hc.e eVar = s1.this.A0;
            if (eVar != null) {
                eVar.setAspectRatio(iC);
            }
            ca.l1.b.d().h("play_ratio", Integer.valueOf(i));
        }

        public void j0(int i) {
            yb.b bVar = i == 0 ? yb.b.d : yb.b.c;
            hc.e eVar = s1.this.A0;
            if (eVar != null) {
                hc.f.z(eVar, bVar, null, true, 2, null);
            }
            gc.b.a.o(RangerPlayTag.RECORD.getValue(), "", bVar);
            com.live.view.r rVar = s1.this.B0;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            rVar.setStatus(10);
        }

        public void t0(int i) {
            if (i == 0) {
                com.live.view.r rVar = s1.this.B0;
                if (rVar == null) {
                    kotlin.jvm.internal.k.u("mBackInfoBar");
                    rVar = null;
                }
                String programTitle = rVar.getProgramTitle();
                if (wa.b.f(programTitle)) {
                    String programName = ((EpgProgram) s1.this.T0.get(s1.this.U0)).getProgramName();
                    if (programName == null) {
                        programName = "";
                    }
                    m9.c0 c0VarB = m9.c0.M0.b("back", programTitle + '_' + programName);
                    androidx.fragment.app.o oVarO6 = s1.this.O6();
                    kotlin.jvm.internal.k.c(oVarO6);
                    c0VarB.B9(oVarO6, "FeedbackDialog");
                }
            }
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.a<td.t> {
        final /* synthetic */ Program e;
        final /* synthetic */ s1 f;
        final /* synthetic */ EpgProgram g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Program program, s1 s1Var, EpgProgram epgProgram) {
            super(0);
            this.e = program;
            this.f = s1Var;
            this.g = epgProgram;
        }

        public final void b() {
            this.e.setStart(this.f.S0);
            hc.e eVar = this.f.A0;
            if (eVar != null) {
                Program program = this.e;
                String contentId = this.g.getContentId();
                if (contentId == null) {
                    contentId = "";
                }
                eVar.A(program, contentId, this.e.getBuss());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    public static final class i implements m9.t0.a {

        static final class a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
            public static final a e = new a();

            a() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((LoginResult) obj);
                return td.t.a;
            }

            public final void b(LoginResult loginResult) {
                re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
            }
        }

        public void b(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }

        i() {
        }

        public void a(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
            eb.e0.a.l0(null);
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarF6 = s1.this.F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                aa.a.a.a(aVar, oVarF6, true, null, a.e, 4, null);
            }
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.a<td.t> {
        j() {
            super(0);
        }

        public final void b() {
            s1.this.Ya(2, 15000L);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    public static final class k implements i9.e.a {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        public void f2() {
        }

        k(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        public void a3() {
            s1.this.Xa();
        }

        public void s2() {
            j7.e eVarS9 = s1.S9(s1.this);
            if (eVarS9 != null) {
                eVarS9.t0(this.b, this.c);
            }
        }

        public void m0() {
            i9.e.a.a.a(this);
        }
    }

    public static final class l implements i9.d.a {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        public void cancel() {
        }

        l(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        public void n0() {
            j7.e eVarS9 = s1.S9(s1.this);
            if (eVarS9 != null) {
                eVarS9.t0(this.b, this.c);
            }
        }

        public void x() {
            s1.this.Xa();
        }

        public void m0() {
            i9.d.a.a.a(this);
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        m() {
            super(1);
        }

        public final void b(int i) {
            String language;
            List mosaicChannes;
            s1.this.g1 = i;
            Channel channelV = g7.f.a.v();
            MosaicChannelBean mosaicChannelBean = (channelV == null || (mosaicChannes = channelV.getMosaicChannes()) == null) ? null : (MosaicChannelBean) ud.j.C(mosaicChannes, s1.this.g1);
            s1 s1Var = s1.this;
            if (mosaicChannelBean == null || (language = mosaicChannelBean.getLanguage()) == null) {
                language = "";
            }
            s1Var.Wa(language, i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return td.t.a;
        }
    }

    static final class n extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        n() {
            super(1);
        }

        public final void b(int i) {
            List mosaicChannes;
            g7.f fVar = g7.f.a;
            Channel channelV = fVar.v();
            MosaicChannelBean mosaicChannelBean = (channelV == null || (mosaicChannes = channelV.getMosaicChannes()) == null) ? null : (MosaicChannelBean) ud.j.C(mosaicChannes, i);
            ArrayList arrayListX = fVar.x();
            int size = arrayListX.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = arrayListX.get(i2);
                kotlin.jvm.internal.k.e(obj, "playChannels.get(index)");
                if (kotlin.jvm.internal.k.a(mosaicChannelBean != null ? mosaicChannelBean.getChannelCode() : null, ((Channel) obj).getChannelCode())) {
                    g7.f fVar2 = g7.f.a;
                    fVar2.L();
                    fVar2.c0(i2);
                    fVar2.W(true);
                    s1.this.Ib();
                    ca.p1.a.z(mosaicChannelBean.getChannelCode(), channelV.getChannelCode());
                    return;
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return td.t.a;
        }
    }

    static final class o extends kotlin.jvm.internal.l implements ee.l<Integer, Boolean> {
        o() {
            super(1);
        }

        public final Boolean b(int i) {
            if (i != 17) {
                return Boolean.FALSE;
            }
            s1.this.Da();
            if (!s1.this.C0.B7()) {
                s1.this.kb();
                s1.this.Ya(2, 15000L);
            }
            s1.this.C0.gb();
            return Boolean.TRUE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    public static final class p implements i9.e.a {
        final /* synthetic */ Channel b;
        final /* synthetic */ i9.e c;

        p(Channel channel, i9.e eVar) {
            this.b = channel;
            this.c = eVar;
        }

        public void a3() {
            s1.this.Xa();
        }

        public void f2() {
            this.c.n9();
        }

        public void s2() {
            s1 s1Var = s1.this;
            s1Var.b1 = s1Var.R0;
            j7.e eVarS9 = s1.S9(s1.this);
            if (eVarS9 != null) {
                eVarS9.a1(this.b, s1.this.R0);
            }
        }

        public void m0() {
            i9.e.a.a.a(this);
        }
    }

    static final class q extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        q() {
            super(1);
        }

        public final void b(Long l) {
            ((TextView) s1.this.J9(R.id.mTvTime)).setText(new SimpleDateFormat("HH:mm", Locale.ENGLISH).format(new Date()));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return td.t.a;
        }
    }

    public static final class r implements i9.e.a {
        public void f2() {
        }

        r() {
        }

        public void a3() {
            s1.this.Xa();
        }

        public void s2() {
            j7.e eVarS9 = s1.S9(s1.this);
            if (eVarS9 != null) {
                eVarS9.E0();
            }
        }

        public void m0() {
            i9.e.a.a.a(this);
        }
    }

    public static final class s implements i9.d.a {
        public void cancel() {
        }

        s() {
        }

        public void n0() {
            j7.e eVarS9 = s1.S9(s1.this);
            if (eVarS9 != null) {
                eVarS9.E0();
            }
        }

        public void x() {
            s1.this.Xa();
        }

        public void m0() {
            i9.d.a.a.a(this);
        }
    }

    public static final class t implements i9.d.a {
        public void x() {
        }

        t() {
        }

        public void cancel() {
            s1.this.tb(true);
        }

        public void n0() {
            s1.this.Ib();
        }

        public void m0() {
            i9.d.a.a.a(this);
        }
    }

    public static final class u implements i9.d.a {
        final /* synthetic */ Channel b;

        u(Channel channel) {
            this.b = channel;
        }

        public void cancel() {
            s1.this.tb(true);
        }

        public void n0() {
            s1 s1Var = s1.this;
            s1Var.b1 = s1Var.R0;
            j7.e eVarS9 = s1.S9(s1.this);
            if (eVarS9 != null) {
                eVarS9.a1(this.b, s1.this.R0);
            }
        }

        public void x() {
            s1.this.Xa();
        }

        public void m0() {
            i9.d.a.a.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ca() {
        Qa(1);
        s7.g gVar = this.D0;
        if (gVar != null) {
            gVar.setVisibility(8);
        }
        Ba();
        Mb();
        com.live.view.k kVar = this.E0;
        if ((kVar == null || kVar.j()) ? false : true) {
            com.live.view.k kVar2 = this.E0;
            if (kVar2 != null) {
                kVar2.g();
            }
            this.E0 = null;
        }
        i9.e eVar = this.F0;
        if (eVar != null && eVar.B7()) {
            i9.e eVar2 = this.F0;
            if (eVar2 != null) {
                eVar2.n9();
            }
            this.F0 = null;
        }
        j9.d.d.a().i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wa(String str, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wb(String str, s1 s1Var, int i2, Integer num, String str2, String str3, String str4, String str5, String str6, String str7) {
        String strE;
        String strD;
        String strValueOf;
        kotlin.jvm.internal.k.f(str, "$errMsg");
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        kotlin.jvm.internal.k.f(str2, "$mCode");
        kotlin.jvm.internal.k.f(str3, "$title");
        kotlin.jvm.internal.k.f(str4, "$host");
        kotlin.jvm.internal.k.f(str5, "$bussType");
        kotlin.jvm.internal.k.f(str6, "$cdnType");
        kotlin.jvm.internal.k.f(str7, "$uri");
        if (TextUtils.isEmpty(str)) {
            ca.x xVar = ca.x.a;
            Context contextK8 = s1Var.K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            strE = xVar.e(contextK8, i2);
        } else {
            strE = str;
        }
        int i3 = R.id.mLayoutError;
        if (((RelativeLayout) s1Var.J9(i3)) == null || TextUtils.isEmpty(strE)) {
            return;
        }
        if (((RelativeLayout) s1Var.J9(i3)).getVisibility() != 0) {
            s1Var.xb();
            androidx.fragment.app.e eVarZ6 = s1Var.z6();
            if (kotlin.jvm.internal.k.a(eVarZ6 != null ? eVarZ6.getClass().getSimpleName() : null, "HomeActivity")) {
                if (TextUtils.isEmpty(str)) {
                    ca.x xVar2 = ca.x.a;
                    Context contextK9 = s1Var.K8();
                    kotlin.jvm.internal.k.e(contextK9, "requireContext()");
                    strD = xVar2.d(contextK9, i2);
                } else {
                    strD = me.l.e0(str, "-", null, 2, null);
                }
                String str8 = strD;
                if (num == null || (strValueOf = num.toString()) == null) {
                    strValueOf = String.valueOf(i2);
                }
                z0.c.a.f(str2, str3, str4, str5, str6, str8, strValueOf, str7);
            }
        }
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) s1Var.J9(R.id.mTextAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string = s1Var.K8().getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string, "requireContext().getStri…ing.error_dialog_account)");
        String str9 = String.format(string, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str9, "format(format, *args)");
        textView.setText(str9);
        TextView textView2 = (TextView) s1Var.J9(R.id.mTextVersion);
        String string2 = s1Var.K8().getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string2, "requireContext().getStri…ing.error_dialog_version)");
        String str10 = String.format(string2, Arrays.copyOf(new Object[]{m2.c.m(s1Var.G6())}, 1));
        kotlin.jvm.internal.k.e(str10, "format(format, *args)");
        textView2.setText(str10);
        ((TextView) s1Var.J9(R.id.mTextError)).setText(strE);
    }

    public void F5() {
    }

    public void G5(long j2) {
    }

    public final void Ga() {
        this.R0 = true;
        j7.f.a.a(this, false, 1, null);
        hc.f fVar = this.z0;
        if (fVar == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar = null;
        }
        fVar.setVisibility(8);
        j7.f.a.b(this, false, 1, null);
        hc.e eVar = this.A0;
        if (eVar == null) {
            hc.e eVar2 = new hc.e(K8());
            this.A0 = eVar2;
            kotlin.jvm.internal.k.c(eVar2);
            eVar2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
            ((FrameLayout) J9(R.id.mPlayFrameLayout)).addView(this.A0);
        } else {
            kotlin.jvm.internal.k.c(eVar);
            eVar.setVisibility(0);
        }
        int iIntValue = ((Number) ca.l1.b.d().f("play_ratio", 0)).intValue();
        hc.e eVar3 = this.A0;
        kotlin.jvm.internal.k.c(eVar3);
        eVar3.setAspectRatio(ca.g1.a.c(iIntValue));
        hc.e eVar4 = this.A0;
        kotlin.jvm.internal.k.c(eVar4);
        eVar4.setPlayerListener(this);
    }

    @Override // s7.g.a
    public void J1(int i2, String str) {
        kotlin.jvm.internal.k.f(str, "operate");
    }

    public View J9(int i2) {
        View viewFindViewById;
        Map<Integer, View> map = this.k1;
        View view = map.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i2)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public void M2() {
        this.K0 = false;
        hc.f fVar = this.z0;
        if (fVar == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar = null;
        }
        fVar.B();
    }

    @Override // s7.g.a
    public void N() {
        Ya(1, 10000L);
    }

    public xb.d P5(List<AudioTrack> list) {
        kotlin.jvm.internal.k.f(list, "audioTrackList");
        return null;
    }

    public final void Pa() {
        this.Y0 = false;
        if (G6() == null) {
            return;
        }
        tb(false);
        hc.f fVar = this.z0;
        if (fVar != null) {
            this.K0 = false;
            if (fVar == null) {
                kotlin.jvm.internal.k.u("mLSvPlay");
                fVar = null;
            }
            fVar.B();
        }
        Gb();
    }

    public void Q1() {
    }

    public void R1(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "channelCode");
        kotlin.jvm.internal.k.f(str2, "quality");
    }

    public final void Ta(boolean z) {
        j7.e eVar;
        this.Y0 = true;
        if (this.R0) {
            if (this.N0 || (eVar = (j7.e) v9()) == null) {
                return;
            }
            eVar.v();
            return;
        }
        Channel channelV = g7.f.a.v();
        hc.f fVar = null;
        if (kotlin.jvm.internal.k.a(channelV != null ? channelV.getRestricted() : null, "1")) {
            UserInfo userInfoX = eb.e0.a.x();
            if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1")) {
                this.K0 = false;
                hc.f fVar2 = this.z0;
                if (fVar2 == null) {
                    kotlin.jvm.internal.k.u("mLSvPlay");
                } else {
                    fVar = fVar2;
                }
                fVar.B();
                return;
            }
        }
        G0("");
        Ib();
    }

    public void V1(int i2) {
        vb(this, i2, false, null, "ranger", null, null, null, null, null, null, 1014, null);
    }

    public void W1() {
    }

    public void Z2(Status status) {
        kotlin.jvm.internal.k.f(status, "status");
    }

    public void a2() {
    }

    public void b2(Bitmap bitmap) {
        kotlin.jvm.internal.k.f(bitmap, "bitmap");
    }

    public void i3() {
    }

    public void k(String str, String str2, long j2) {
        kotlin.jvm.internal.k.f(str, "adName");
        kotlin.jvm.internal.k.f(str2, "path");
    }

    public boolean k1() {
        return false;
    }

    public void k9() {
        this.k1.clear();
    }

    public void l9() {
    }

    public final void na() {
        this.Y0 = true;
        g7.f fVar = g7.f.a;
        if (fVar.w() == -1) {
            fVar.c0(0);
        }
        d4();
        if (fVar.s() == fVar.q()) {
            UserInfo userInfoX = eb.e0.a.x();
            if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getUserIdentity() : null, "2")) {
                return;
            }
            fVar.X(fVar.o());
            this.C0.hb(fVar.o());
        }
    }

    public void o9() {
    }

    public void q6(boolean z) {
        this.K0 = false;
        hc.f fVar = this.z0;
        if (fVar == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar = null;
        }
        fVar.B();
    }

    public void r2() {
    }

    public void s3(long j2) {
    }

    public void u4() {
    }

    public void z1() {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a() {
            return s1.m1;
        }

        public final boolean b() {
            return s1.n1;
        }

        public final void c(boolean z) {
            s1.m1 = z;
        }
    }

    private final void Aa() {
        if (this.C0.B7()) {
            androidx.fragment.app.x xVarM = F6().m();
            kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
            xVarM.n(this.C0).j();
            this.C0.tb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ab(s1 s1Var, DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        s1Var.F0 = null;
    }

    private final void Bb() {
        Disposable disposable = this.Z0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                return;
            }
        }
        ((TextView) J9(R.id.mTvTime)).setVisibility(0);
        Observable observableCompose = Observable.interval(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).compose(N3());
        final q qVar = new q();
        this.Z0 = observableCompose.subscribe(new Consumer() { // from class: p7.l1
            public final void accept(Object obj) {
                s1.Cb(qVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cb(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Da() {
        s7.m mVar = this.J0;
        if (mVar != null) {
            mVar.i();
        }
    }

    private final void Ea() {
        Disposable disposable = this.Z0;
        if (disposable != null) {
            disposable.dispose();
        }
        ((TextView) J9(R.id.mTvTime)).setVisibility(8);
    }

    private final void Eb(int i2, boolean z) {
        g7.f fVar = g7.f.a;
        Integer numH = fVar.h(i2);
        if (numH == null || numH.intValue() < 0 || fVar.x().size() <= 0 || numH.intValue() >= fVar.x().size()) {
            if (z) {
                pb();
                return;
            }
            return;
        }
        if (this.C0.B7()) {
            Qa(2);
            za();
        }
        fVar.L();
        fVar.c0(numH.intValue());
        Ib();
        pa();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036 */
    /* JADX WARN: Code duplicated, block: B:9:0x001f */
    private final void Fa() {
        com.live.view.r rVar;
        com.live.view.r rVar2 = null;
        if (this.B0 != null) {
            LiveRootView liveRootView = (LiveRootView) J9(R.id.mLiveRoot);
            com.live.view.r rVar3 = this.B0;
            if (rVar3 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar3 = null;
            }
            if (liveRootView.indexOfChild(rVar3) == -1) {
                this.B0 = new com.live.view.r(G6());
                LiveRootView liveRootView2 = (LiveRootView) J9(R.id.mLiveRoot);
                rVar = this.B0;
                if (rVar == null) {
                    kotlin.jvm.internal.k.u("mBackInfoBar");
                    rVar = null;
                }
                liveRootView2.addView(rVar, 2);
            }
        } else {
            this.B0 = new com.live.view.r(G6());
            LiveRootView liveRootView3 = (LiveRootView) J9(R.id.mLiveRoot);
            rVar = this.B0;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            liveRootView3.addView(rVar, 2);
        }
        com.live.view.r rVar4 = this.B0;
        if (rVar4 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar4 = null;
        }
        rVar4.setStatus(0);
        com.live.view.r rVar5 = this.B0;
        if (rVar5 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar5 = null;
        }
        rVar5.setOnSeekBarSeekListener(this.h1);
        com.live.view.r rVar6 = this.B0;
        if (rVar6 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar6 = null;
        }
        rVar6.setOnSettingFunctionListener(this.i1);
        com.live.view.r rVar7 = this.B0;
        if (rVar7 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
        } else {
            rVar2 = rVar7;
        }
        rVar2.setAutoHideListener(new e());
    }

    static /* synthetic */ void Fb(s1 s1Var, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        s1Var.Eb(i2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ja(s1 s1Var, View view) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        s1Var.qb();
    }

    private final void Kb() {
        String string;
        String programName;
        String programName2;
        Integer channelNumber;
        g7.v vVar = g7.v.a;
        Channel channelP = vVar.P();
        String str = "";
        if (channelP == null || (channelNumber = channelP.getChannelNumber()) == null || (string = channelNumber.toString()) == null) {
            string = "";
        }
        com.live.view.r rVar = this.B0;
        com.live.view.r rVar2 = null;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar = null;
        }
        rVar.setChannelIndex(string);
        com.live.view.r rVar3 = this.B0;
        if (rVar3 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar3 = null;
        }
        Channel channelP2 = vVar.P();
        rVar3.setChannelName(channelP2 != null ? channelP2.getName() : null);
        com.live.view.r rVar4 = this.B0;
        if (rVar4 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar4 = null;
        }
        ca.q0 q0Var = ca.q0.a;
        Channel channelP3 = vVar.P();
        rVar4.setChannelIcon(q0Var.i(channelP3 != null ? channelP3.getPosterList() : null, ca.q0.a.d));
        if (this.U0 >= this.T0.size() || (programName = this.T0.get(this.U0).getProgramName()) == null) {
            programName = "";
        }
        if (this.U0 + 1 < this.T0.size() && (programName2 = this.T0.get(this.U0 + 1).getProgramName()) != null) {
            str = programName2;
        }
        com.live.view.r rVar5 = this.B0;
        if (rVar5 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar5 = null;
        }
        rVar5.setTimeRange(this.T0.get(this.U0).getStart() + '-' + this.T0.get(this.U0).getStop());
        com.live.view.r rVar6 = this.B0;
        if (rVar6 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
        } else {
            rVar2 = rVar6;
        }
        rVar2.M(programName, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ma(s1 s1Var) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        g7.f fVar = g7.f.a;
        Integer numH = fVar.h(s1Var.O0);
        int iW = fVar.w();
        if (numH == null || numH.intValue() < 0 || fVar.x().size() <= 0 || numH.intValue() >= fVar.x().size()) {
            s1Var.pb();
            s1Var.O0 = 0;
            return;
        }
        if (s1Var.C0.B7()) {
            s1Var.Qa(2);
            s1Var.za();
        }
        if (numH.intValue() != iW) {
            fVar.L();
            fVar.c0(numH.intValue());
            s1Var.Ib();
        }
        s1Var.pa();
        s1Var.O0 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mb() {
        s7.m mVar = this.J0;
        boolean z = false;
        if (mVar != null && mVar.d()) {
            z = true;
        }
        if (z) {
            return;
        }
        int i2 = R.id.mPlayFrameLayout;
        ((FrameLayout) J9(i2)).setFocusable(true);
        ((FrameLayout) J9(i2)).requestFocus();
    }

    private final void Qa(int i2) {
        this.G0.removeMessages(i2);
    }

    private final void Ra() {
        int i2 = R.id.mTvDownSpeed;
        if (((NetSpeedTextView) J9(i2)) == null) {
            return;
        }
        fa.d dVar = fa.d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) J9(i2);
        kotlin.jvm.internal.k.e(netSpeedTextView, "mTvDownSpeed");
        dVar.n(netSpeedTextView);
    }

    private final void Sa() {
        com.live.view.r rVar = this.B0;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar = null;
        }
        rVar.setVisibility(8);
        sa();
        Ib();
    }

    public static /* synthetic */ void Ua(s1 s1Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        s1Var.Ta(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ya(int i2, long j2) {
        this.G0.removeMessages(i2);
        this.G0.sendEmptyMessageDelayed(i2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hb(s1 s1Var) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        s1Var.C0.na();
    }

    public static /* synthetic */ void ib(s1 s1Var, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        s1Var.I2(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jb(s1 s1Var, String str, boolean z) {
        String string;
        String string2;
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$errCode");
        int i2 = R.id.mLayoutError;
        if (((RelativeLayout) s1Var.J9(i2)) == null) {
            return;
        }
        if ((kotlin.jvm.internal.k.a("aaa100028", str) || kotlin.jvm.internal.k.a("aaa100027", str)) && k2.a.a.a().H()) {
            eb.e0.a.Y(true);
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarF6 = s1Var.F6();
            kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
            Context contextG6 = s1Var.G6();
            String str2 = (contextG6 == null || (string2 = contextG6.getString(com.module.R.string.login_invaild_tips)) == null) ? "" : string2;
            Context contextG7 = s1Var.G6();
            ca.d1.j(d1Var, oVarF6, str2, "", (contextG7 == null || (string = contextG7.getString(com.module.R.string.commmon_confirm_text)) == null) ? "" : string, true, s1Var.new i(), false, null, false, 384, null);
            return;
        }
        if (kotlin.jvm.internal.k.a("aaa100083", str)) {
            eb.e0.a.Y(true);
            n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar != null) {
                androidx.fragment.app.o oVarF7 = s1Var.F6();
                kotlin.jvm.internal.k.e(oVarF7, "childFragmentManager");
                cVar.a(oVarF7, null);
                return;
            }
            return;
        }
        if (((RelativeLayout) s1Var.J9(i2)).getVisibility() != 0) {
            s1Var.xb();
        }
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) s1Var.J9(R.id.mTextAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string3 = s1Var.K8().getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string3, "requireContext().getStri…ing.error_dialog_account)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str3, "format(format, *args)");
        textView.setText(str3);
        TextView textView2 = (TextView) s1Var.J9(R.id.mTextVersion);
        String string4 = s1Var.K8().getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string4, "requireContext().getStri…ing.error_dialog_version)");
        String str4 = String.format(string4, Arrays.copyOf(new Object[]{m2.c.m(s1Var.G6())}, 1));
        kotlin.jvm.internal.k.e(str4, "format(format, *args)");
        textView2.setText(str4);
        TextView textView3 = (TextView) s1Var.J9(R.id.mTextError);
        ca.x xVar = ca.x.a;
        Context contextK8 = s1Var.K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        textView3.setText(xVar.b(contextK8, str, z));
    }

    private final void ka() {
        if (this.D0 != null) {
            return;
        }
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        s7.g gVar = new s7.g(contextK8);
        this.D0 = gVar;
        gVar.setOnBottomMenuListener(this);
        s7.g gVar2 = this.D0;
        if (gVar2 != null) {
            gVar2.setLiveHandle(this.G0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, AutoSizeUtils.dp2px(G6(), 160.0f));
        layoutParams.gravity = 80;
        ((LiveRootView) J9(R.id.mLiveRoot)).addView(this.D0, layoutParams);
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.L();
        }
    }

    private final void la() {
        fa.d dVar = fa.d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) J9(R.id.mTvDownSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView, "mTvDownSpeed");
        dVar.e(netSpeedTextView);
    }

    private final void ma() {
        Handler handler = this.e1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        synchronized (this) {
            HandlerThread handlerThread = this.f1;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            this.f1 = null;
            this.e1 = null;
            td.t tVar = td.t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nb(s1 s1Var) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        s1Var.C0.ma();
    }

    private final void ob() {
        g7.f fVar = g7.f.a;
        if (fVar != null && fVar.D()) {
            s7.g gVar = this.D0;
            if (gVar != null && gVar.getVisibility() == 0) {
                Ca();
                return;
            }
            return;
        }
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.w1();
        }
        s7.g gVar2 = this.D0;
        if (gVar2 != null) {
            gVar2.setVisibility(0);
        }
        Lb();
        lb();
    }

    private final void pa() {
        s7.g gVar = this.D0;
        boolean z = false;
        if (gVar != null && gVar.getVisibility() == 0) {
            z = true;
        }
        if (z) {
            if (g7.f.a.D()) {
                Ca();
            } else {
                Lb();
                lb();
            }
        }
    }

    private final void pb() {
        Toast toastMakeText = Toast.makeText(G6(), (kotlin.jvm.internal.k.a(this.V0, "NewVoiceLive") && g7.f.a.u()) ? R.string.voice_channel_loading : R.string.tip_invalid_number, 0);
        u2.a.a(toastMakeText);
        toastMakeText.setGravity(17, 0, 100);
        if (G6() instanceof Activity) {
            Context contextG6 = G6();
            kotlin.jvm.internal.k.d(contextG6, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) contextG6).isFinishing()) {
                return;
            }
        }
        toastMakeText.show();
    }

    private final void sa() {
        g7.v.a.o0(-1);
        LiveRootView liveRootView = (LiveRootView) J9(R.id.mLiveRoot);
        com.live.view.r rVar = this.B0;
        hc.f fVar = null;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar = null;
        }
        liveRootView.removeView(rVar);
        Va();
        J0(true);
        this.R0 = false;
        hc.e eVar = this.A0;
        kotlin.jvm.internal.k.c(eVar);
        eVar.B();
        hc.e eVar2 = this.A0;
        kotlin.jvm.internal.k.c(eVar2);
        eVar2.setVisibility(8);
        ((FrameLayout) J9(R.id.mPlayFrameLayout)).removeView(this.A0);
        this.A0 = null;
        hc.f fVar2 = this.z0;
        if (fVar2 == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar2 = null;
        }
        fVar2.setVisibility(0);
        Mb();
        G0("");
        d4();
        int iIntValue = ((Number) ca.l1.b.d().f("play_ratio", 0)).intValue();
        hc.f fVar3 = this.z0;
        if (fVar3 == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
        } else {
            fVar = fVar3;
        }
        fVar.setAspectRatio(ca.g1.a.c(iIntValue));
    }

    private final void sb() {
        this.G0.removeMessages(41);
        this.G0.sendEmptyMessageDelayed(41, 3000L);
        ((LivePlayerController) J9(R.id.mPlayerController)).f(this.O0);
    }

    private final boolean ta() {
        s7.g gVar = this.D0;
        if (gVar != null) {
            return gVar != null && gVar.getVisibility() == 8;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tb(boolean z) {
        LivePlayerBufferView livePlayerBufferView;
        if (this.R0) {
            return;
        }
        int i2 = R.id.mPlayerController;
        LivePlayerController livePlayerController = (LivePlayerController) J9(i2);
        Integer numValueOf = (livePlayerController == null || (livePlayerBufferView = (LivePlayerBufferView) livePlayerController.b(R.id.mBufferView)) == null) ? null : Integer.valueOf(livePlayerBufferView.getVisibility());
        if (z && numValueOf != null && numValueOf.intValue() == 8) {
            ((LivePlayerBufferView) ((LivePlayerController) J9(i2)).b(R.id.mBufferView)).setVisibility(0);
        } else {
            if (z || numValueOf == null || numValueOf.intValue() != 0) {
                return;
            }
            ((LivePlayerBufferView) ((LivePlayerController) J9(i2)).b(R.id.mBufferView)).setVisibility(8);
        }
    }

    public static /* synthetic */ void vb(s1 s1Var, int i2, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, int i3, Object obj) {
        s1Var.ub(i2, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? "" : str5, (i3 & 128) != 0 ? "" : str6, (i3 & 256) == 0 ? str7 : "", (i3 & 512) != 0 ? null : num);
    }

    private final void xb() {
        int i2 = R.id.mLayoutError;
        if (((RelativeLayout) J9(i2)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) J9(i2)).getLayoutParams();
        kotlin.jvm.internal.k.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 17;
        layoutParams2.rightMargin = 0;
        ((RelativeLayout) J9(i2)).setLayoutParams(layoutParams2);
        ((RelativeLayout) J9(i2)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zb(s1 s1Var) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        s1Var.C0.oa();
    }

    public void B2() {
        ia.w0 w0Var;
        ia.w0 w0Var2 = this.I0;
        boolean z = false;
        if (w0Var2 != null && w0Var2.isShowing()) {
            z = true;
        }
        if (z && (w0Var = this.I0) != null) {
            w0Var.dismiss();
        }
        ca.z0.a.x(true);
    }

    public void B3(String str) {
        kotlin.jvm.internal.k.f(str, "name");
        LivePlayerController livePlayerController = (LivePlayerController) J9(R.id.mPlayerController);
        if (livePlayerController != null) {
            livePlayerController.setChannelName(str);
        }
    }

    @Override // s7.g.a
    public void B5() {
        if (kotlin.jvm.internal.k.a(this.V0, "NewVoiceLive") && g7.f.a.u()) {
            Db();
            return;
        }
        d4();
        g7.f fVar = g7.f.a;
        fVar.L();
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.D0(-1);
        }
        Da();
        if (fVar.D()) {
            Ca();
        } else {
            ka();
            ob();
        }
    }

    public void C2() {
        if (this.R0) {
            Za();
        }
    }

    public void C3(ArrayList<Drawable> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "menuIcons");
        s7.g gVar = this.D0;
        if (gVar != null) {
            gVar.setupBottomMenuIcon(arrayList);
        }
    }

    public void E0(Channel channel) {
        kotlin.jvm.internal.k.f(channel, "channel");
        i9.e eVar = new i9.e();
        eVar.N9(new p(channel, eVar));
        androidx.fragment.app.x xVarM = F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        eVar.A9(xVarM, "SetRestrictPwdDialog");
    }

    public void F() {
        j9.d dVarA = j9.d.d.a();
        androidx.fragment.app.o oVarA4 = J8().a4();
        kotlin.jvm.internal.k.e(oVarA4, "requireActivity().supportFragmentManager");
        j9.d.m(dVarA, oVarA4, new t(), false, 4, null);
    }

    public void G0(String str) {
        kotlin.jvm.internal.k.f(str, "text");
        tb(str.length() == 0);
        LivePlayerController livePlayerController = (LivePlayerController) J9(R.id.mPlayerController);
        if (livePlayerController != null) {
            livePlayerController.setPlayNotice(str);
        }
    }

    public void Gb() {
        if (this.R0) {
            Va();
            hc.e eVar = this.A0;
            if (eVar != null) {
                eVar.B();
            }
        }
    }

    public final String H0() {
        int size = this.T0.size();
        int i2 = this.U0;
        return (size <= i2 || i2 < 0) ? "" : this.T0.get(i2).getContentId();
    }

    public void I0() {
        RelativeLayout relativeLayout = (RelativeLayout) J9(R.id.mLayoutError);
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    public final void I2(final String str, final boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.G0.post(new Runnable() { // from class: p7.j1
            @Override // java.lang.Runnable
            public final void run() {
                s1.jb(this.a, str, z);
            }
        });
    }

    public void I5(Channel channel) {
        kotlin.jvm.internal.k.f(channel, "channel");
        if (this.Y0) {
            j9.d dVarA = j9.d.d.a();
            androidx.fragment.app.o oVarA4 = J8().a4();
            kotlin.jvm.internal.k.e(oVarA4, "requireActivity().supportFragmentManager");
            j9.d.m(dVarA, oVarA4, new u(channel), false, 4, null);
        }
    }

    public final void Ia() {
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        hc.f fVar = new hc.f(contextK8);
        this.z0 = fVar;
        fVar.setPlayerListener(this);
        this.R0 = false;
        hc.f fVar2 = null;
        j7.f.a.b(this, false, 1, null);
        hc.f fVar3 = this.z0;
        if (fVar3 == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar3 = null;
        }
        fVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        int i2 = R.id.mPlayFrameLayout;
        ((FrameLayout) J9(i2)).removeAllViews();
        FrameLayout frameLayout = (FrameLayout) J9(i2);
        hc.f fVar4 = this.z0;
        if (fVar4 == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar4 = null;
        }
        frameLayout.addView(fVar4);
        if (!kotlin.jvm.internal.k.a(this.V0, "HomeLive")) {
            this.W0 = ((Number) ca.l1.b.d().f("play_ratio", 0)).intValue();
            hc.f fVar5 = this.z0;
            if (fVar5 == null) {
                kotlin.jvm.internal.k.u("mLSvPlay");
            } else {
                fVar2 = fVar5;
            }
            fVar2.setAspectRatio(ca.g1.a.c(this.W0));
        }
        ((LiveRootView) J9(R.id.mLiveRoot)).setOnClickListener(new View.OnClickListener() { // from class: p7.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s1.Ja(this.a, view);
            }
        });
    }

    public void J(Program program, String str) {
        kotlin.jvm.internal.k.f(program, "program");
        kotlin.jvm.internal.k.f(str, "channelCode");
        hc.f fVar = null;
        if (g7.f.F(g7.f.a, str, false, 2, null) && this.Y0) {
            this.H0 = true;
            this.K0 = false;
            hc.f fVar2 = this.z0;
            if (fVar2 == null) {
                kotlin.jvm.internal.k.u("mLSvPlay");
            } else {
                fVar = fVar2;
            }
            fVar.A(program, str, program.getBuss());
            if (this.L0) {
                Pa();
            }
        }
    }

    public void J0(boolean z) {
        hc.e eVar = this.A0;
        if (eVar != null) {
            eVar.B();
        }
    }

    public void J2(List<Media> list, String str) {
        kotlin.jvm.internal.k.f(list, "mediaList");
        kotlin.jvm.internal.k.f(str, "from");
        EpgProgram epgProgramZ4 = z4();
        if (!this.R0 || epgProgramZ4 == null) {
            return;
        }
        String contentId = epgProgramZ4.getContentId();
        String str2 = contentId == null ? "" : contentId;
        String value = RangerPlayTag.RECORD.getValue();
        String programName = epgProgramZ4.getProgramName();
        Program program = new Program(str2, value, programName == null ? "" : programName, "-1", str, "user", list, list.get(0).getName(), 0L);
        v2.d.a();
        oa(new h(program, this, epgProgramZ4));
    }

    public void J5() {
        i9.e eVar = new i9.e();
        this.F0 = eVar;
        eVar.N9(this);
        i9.e eVar2 = this.F0;
        if (eVar2 != null) {
            eVar2.L9(new DialogInterface.OnDismissListener() { // from class: p7.m1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    s1.Ab(this.a, dialogInterface);
                }
            });
        }
        androidx.fragment.app.x xVarM = F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        i9.e eVar3 = this.F0;
        if (eVar3 != null) {
            eVar3.A9(xVarM, "SetPasswordDialog");
        }
    }

    public final void Jb() {
        if (this.R0) {
            sa();
        }
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.H2();
        }
    }

    public final boolean Ka() {
        return this.M0;
    }

    public void L3() {
        if (this.C0.B7()) {
            re.c.d().m(new HideLockViewEvent());
            return;
        }
        s7.g gVar = this.D0;
        if (gVar != null) {
            gVar.B();
        }
    }

    public final boolean La() {
        hc.f fVar = this.z0;
        if (fVar == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar = null;
        }
        return fVar.s();
    }

    public final void Na() {
        if (this.C0.B7()) {
            Qa(2);
            za();
        }
        S3();
    }

    public void O() {
        com.live.view.r rVar = this.B0;
        com.live.view.r rVar2 = null;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar = null;
        }
        if (rVar.D()) {
            return;
        }
        com.live.view.r rVar3 = this.B0;
        if (rVar3 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
        } else {
            rVar2 = rVar3;
        }
        rVar2.O();
    }

    public void O0(int i2) {
        ca.o1 o1Var = ca.o1.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        String string = a7().getString(i2);
        kotlin.jvm.internal.k.e(string, "resources.getString(resId)");
        ca.o1.f(o1Var, contextK8, string, 0, 0, 12, null);
    }

    public void O7() {
        ia.w0 w0Var;
        hc.f fVar = this.z0;
        if (fVar != null) {
            if (fVar == null) {
                kotlin.jvm.internal.k.u("mLSvPlay");
                fVar = null;
            }
            fVar.B();
        }
        ma();
        this.G0.removeCallbacksAndMessages(null);
        this.P0.removeCallbacksAndMessages(null);
        ca.z0.a.x(true);
        ia.w0 w0Var2 = this.I0;
        if ((w0Var2 != null && w0Var2.isShowing()) && (w0Var = this.I0) != null) {
            w0Var.dismiss();
        }
        this.I0 = null;
        super.O7();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045 */
    /* JADX WARN: Code duplicated, block: B:29:0x0055 */
    public final boolean Oa(int i2, KeyEvent keyEvent) {
        boolean z;
        boolean z2;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        Channel channelV = g7.f.a.v();
        String channelCode = channelV != null ? channelV.getChannelCode() : null;
        Channel channel = this.d1;
        if (kotlin.jvm.internal.k.a(channelCode, channel != null ? channel.getChannelCode() : null)) {
            Channel channel2 = this.d1;
            if (!TextUtils.isEmpty(channel2 != null ? channel2.getChannelCode() : null)) {
                return false;
            }
        }
        com.live.view.k kVar = this.E0;
        if (kVar != null) {
            kotlin.jvm.internal.k.c(kVar);
            if (kVar.j()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        i9.e eVar = this.F0;
        if (eVar != null) {
            kotlin.jvm.internal.k.c(eVar);
            if (eVar.B7()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (this.C0.B7() || z || z2 || (!(i2 == 19 || i2 == 20) || this.R0)) {
            return false;
        }
        Ib();
        return true;
    }

    public void P3(long j2) {
        if (this.R0) {
            com.live.view.r rVar = this.B0;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            rVar.U((int) j2);
        }
    }

    @Override // s7.g.a
    public void Q3(int i2) {
        String channelCode;
        yb.b bVar = i2 == 0 ? yb.b.d : yb.b.c;
        hc.f fVar = this.z0;
        if (fVar == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar = null;
        }
        hc.f.z(fVar, bVar, null, true, 2, null);
        gc.b bVar2 = gc.b.a;
        String value = RangerPlayTag.LIVE.getValue();
        Channel channelV = g7.f.a.v();
        if (channelV == null || (channelCode = channelV.getChannelCode()) == null) {
            channelCode = "";
        }
        bVar2.o(value, channelCode, bVar);
        LivePlayerController livePlayerController = (LivePlayerController) J9(R.id.mPlayerController);
        if (livePlayerController != null) {
            livePlayerController.e();
        }
    }

    public void Q4(com.live.view.k kVar) {
        kotlin.jvm.internal.k.f(kVar, "view");
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.J2();
        }
    }

    public void Q7() {
        ((LiveRootView) J9(R.id.mLiveRoot)).removeView(this.D0);
        this.D0 = null;
        Qa(1);
        Qa(2);
        Ba();
        super.Q7();
        k9();
    }

    public void S() {
        String language;
        List mosaicChannes;
        MosaicChannelBean mosaicChannelBean;
        if (this.R0) {
            com.live.view.r rVar = this.B0;
            com.live.view.r rVar2 = null;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            rVar.setStatus(4);
            com.live.view.r rVar3 = this.B0;
            if (rVar3 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar3 = null;
            }
            hc.e eVar = this.A0;
            rVar3.setTotalTime(eVar != null ? (int) eVar.getDuration() : 0);
            com.live.view.r rVar4 = this.B0;
            if (rVar4 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
            } else {
                rVar2 = rVar4;
            }
            rVar2.setStatus(3);
        } else {
            n1 = true;
            this.K0 = true;
            qa();
            g7.f fVar = g7.f.a;
            if (fVar.D()) {
                Channel channelV = fVar.v();
                if (channelV == null || (mosaicChannes = channelV.getMosaicChannes()) == null || (mosaicChannelBean = (MosaicChannelBean) ud.j.C(mosaicChannes, this.g1)) == null || (language = mosaicChannelBean.getLanguage()) == null) {
                    language = "";
                }
                Wa(language, this.g1);
            }
            LivePlayerController livePlayerController = (LivePlayerController) J9(R.id.mPlayerController);
            if (livePlayerController != null) {
                livePlayerController.d();
            }
        }
        tb(false);
        d4();
    }

    @Override // s7.g.a
    public void S3() {
        g7.f.a.b0(null);
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.y2(this.D0);
        }
        Da();
        Ya(1, 10000L);
    }

    public final void Va() {
        if (this.R0) {
            hc.e eVar = this.A0;
            Long lValueOf = eVar != null ? Long.valueOf(eVar.getCurrentProgress()) : null;
            String contentId = this.T0.get(this.U0).getContentId();
            if (lValueOf == null || lValueOf.longValue() <= 1000 || contentId == null) {
                return;
            }
            this.S0 = (int) lValueOf.longValue();
            j7.e eVar2 = (j7.e) v9();
            if (eVar2 != null) {
                eVar2.g(contentId, (int) lValueOf.longValue());
            }
        }
    }

    public void W0(long j2) {
        if (this.R0) {
            com.live.view.r rVar = this.B0;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            rVar.setSecondaryProgress((int) j2);
        }
    }

    @Override // s7.g.a
    public void W3(int i2, String str) {
        kotlin.jvm.internal.k.f(str, "quality");
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.B2(i2, str);
        }
        Ya(1, 10000L);
    }

    public final void Xa() {
        if (this.C0.B7()) {
            Ya(2, 15000L);
            return;
        }
        s7.g gVar = this.D0;
        boolean z = false;
        if (gVar != null && gVar.getVisibility() == 0) {
            z = true;
        }
        if (z) {
            Ya(1, 10000L);
        }
    }

    public void Y5(com.live.view.k kVar, String str, String str2) {
        kotlin.jvm.internal.k.f(kVar, "view");
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.h0(str, str2);
        }
    }

    public final boolean a4() {
        return this.R0;
    }

    public void a5(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "startTime");
        kotlin.jvm.internal.k.f(str2, "endTime");
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        com.live.view.k kVar = new com.live.view.k(contextK8, null, 0, 6, null);
        this.E0 = kVar;
        kVar.setId(R.id.live_lock_time_root);
        com.live.view.k kVar2 = this.E0;
        if (kVar2 != null) {
            kVar2.setBackgroundColor(K8().getResources().getColor(R.color.color_80414141));
        }
        com.live.view.k kVar3 = this.E0;
        if (kVar3 != null) {
            kVar3.setOrientation(1);
        }
        com.live.view.k kVar4 = this.E0;
        if (kVar4 != null) {
            kVar4.l(str, str2);
        }
        com.live.view.k kVar5 = this.E0;
        if (kVar5 != null) {
            kVar5.setLockListener(this);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(AutoSizeUtils.dp2px(G6(), 308.0f), AutoSizeUtils.dp2px(G6(), 227.0f));
        layoutParams.gravity = 17;
        ((LiveRootView) J9(R.id.mLiveRoot)).addView(this.E0, layoutParams);
    }

    public final void ab(boolean z) {
        this.M0 = z;
    }

    public void b3() {
        if (kotlin.jvm.internal.k.a(this.V0, "HomeLive")) {
            Fragment fragmentT6 = T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.HomeLiveFragment");
            if (!((p7.t) fragmentT6).na()) {
                return;
            }
        }
        if (this.C0.B7()) {
            return;
        }
        ka();
        ob();
    }

    public final void bb(boolean z) {
        this.L0 = z;
    }

    @Override // s7.g.a
    public void c0(int i2) {
        hc.f fVar = this.z0;
        if (fVar == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar = null;
        }
        fVar.setAspectRatio(i2);
        Ya(1, 10000L);
    }

    public final void cb(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.V0 = str;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void changeUserAccountSuccess(ChangeUserAccountSuccessEvent changeUserAccountSuccessEvent) {
        kotlin.jvm.internal.k.f(changeUserAccountSuccessEvent, "event");
        eb.e0 e0Var = eb.e0.a;
        e0Var.W(true);
        e0Var.f0(true);
        if (this.Y0) {
            toStartPlay(new ToStartPlayEvent("HomeLive"));
        }
    }

    public void d4() {
        ia.w0 w0Var;
        RelativeLayout relativeLayout = (RelativeLayout) J9(R.id.mLayoutError);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        boolean z = false;
        ca.z0.y(ca.z0.a, false, 1, null);
        ia.w0 w0Var2 = this.I0;
        if (w0Var2 != null && w0Var2.isShowing()) {
            z = true;
        }
        if (!z || (w0Var = this.I0) == null) {
            return;
        }
        w0Var.dismiss();
    }

    public final void db(boolean z) {
        this.N0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d */
    public final void eb() {
        boolean z;
        hc.f fVar = null;
        if (kotlin.jvm.internal.k.a(this.V0, "HomeLive")) {
            Fragment fragmentT6 = T6();
            p7.t tVar = fragmentT6 instanceof p7.t ? (p7.t) fragmentT6 : null;
            if (tVar != null) {
                z = tVar.na();
            }
            if (!z) {
                if (((Number) ca.l1.b.d().f("play_ratio", 0)).intValue() != 0) {
                    hc.f fVar2 = this.z0;
                    if (fVar2 == null) {
                        kotlin.jvm.internal.k.u("mLSvPlay");
                    } else {
                        fVar = fVar2;
                    }
                    fVar.setAspectRatio(ca.g1.a.c(0));
                    return;
                }
                return;
            }
        }
        int iIntValue = ((Number) ca.l1.b.d().f("play_ratio", 0)).intValue();
        hc.f fVar3 = this.z0;
        if (fVar3 == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
        } else {
            fVar = fVar3;
        }
        fVar.setAspectRatio(ca.g1.a.c(iIntValue));
    }

    public void f1(Channel channel) {
        kotlin.jvm.internal.k.f(channel, "channel");
        if (G6() != null && kotlin.jvm.internal.k.a(channel.getRestricted(), "0")) {
            g7.f fVar = g7.f.a;
            int iT = fVar.t();
            int iS = fVar.s();
            if (iT == -1) {
                iT = !kotlin.jvm.internal.k.a(this.V0, "NewVoiceLive") ? this.C0.Fa() : e1.U0.b();
            }
            if (iS == -1 && !kotlin.jvm.internal.k.a(this.V0, "NewVoiceLive")) {
                iS = this.C0.Ea();
            }
            l2.a aVar = l2.a.a;
            Context contextK8 = K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            aVar.c(contextK8, "live_last_tab", Integer.valueOf(iT));
            Context contextK9 = K8();
            kotlin.jvm.internal.k.e(contextK9, "requireContext()");
            aVar.c(contextK9, "live_last_column_id", Integer.valueOf(iS));
            Context contextK10 = K8();
            kotlin.jvm.internal.k.e(contextK10, "requireContext()");
            aVar.c(contextK10, "live_last_channel_code", channel.getChannelCode());
        }
    }

    public void f2() {
        i9.e eVar = this.F0;
        boolean z = false;
        if (eVar != null && eVar.B7()) {
            z = true;
        }
        if (z) {
            i9.e eVar2 = this.F0;
            if (eVar2 != null) {
                eVar2.n9();
            }
            this.F0 = null;
        }
    }

    public void f4() {
        if (j9.e.a.b().length() == 0) {
            j9.d dVarA = j9.d.d.a();
            androidx.fragment.app.o oVarA4 = J8().a4();
            kotlin.jvm.internal.k.e(oVarA4, "requireActivity().supportFragmentManager");
            j9.d.p(dVarA, oVarA4, new r(), false, false, 12, null);
            return;
        }
        j9.d dVarA2 = j9.d.d.a();
        androidx.fragment.app.o oVarA5 = J8().a4();
        kotlin.jvm.internal.k.e(oVarA5, "requireActivity().supportFragmentManager");
        j9.d.m(dVarA2, oVarA5, new s(), false, 4, null);
    }

    public final void fb(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.c1 = str;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void findLockChannel(LockMonitorEvent lockMonitorEvent) {
        j7.e eVar;
        kotlin.jvm.internal.k.f(lockMonitorEvent, "event");
        if (this.R0 || lockMonitorEvent.getLockedChannel() == null || !(lockMonitorEvent.getLockedChannel() instanceof ChannelList)) {
            return;
        }
        Object lockedChannel = lockMonitorEvent.getLockedChannel();
        kotlin.jvm.internal.k.d(lockedChannel, "null cannot be cast to non-null type com.live.db.ChannelList");
        if (wa.b.c(((ChannelList) lockedChannel).getChannelCode()) || (eVar = (j7.e) v9()) == null) {
            return;
        }
        Object lockedChannel2 = lockMonitorEvent.getLockedChannel();
        kotlin.jvm.internal.k.d(lockedChannel2, "null cannot be cast to non-null type com.live.db.ChannelList");
        eVar.s2((ChannelList) lockedChannel2, lockMonitorEvent.isLock());
    }

    @re.m
    public final void getFavListSucMessage(GetLiveFavoriteSucEvent getLiveFavoriteSucEvent) {
        kotlin.jvm.internal.k.f(getLiveFavoriteSucEvent, "event");
        s7.g gVar = this.D0;
        boolean z = false;
        if (gVar != null && gVar.getVisibility() == 0) {
            z = true;
        }
        if (z) {
            Lb();
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void getLiveDataSuccess(GetLiveDataSuccessEvent getLiveDataSuccessEvent) {
        j7.e eVar;
        kotlin.jvm.internal.k.f(getLiveDataSuccessEvent, "event");
        if (!kotlin.jvm.internal.k.a(this.V0, "HomeLive") || kotlin.jvm.internal.k.a(getLiveDataSuccessEvent.getFrom(), "NewVoiceLive") || av.q.e() || (eVar = (j7.e) v9()) == null) {
            return;
        }
        eVar.J(getLiveDataSuccessEvent.getColumnId());
    }

    @re.m
    public final void hideContent(HideContentFragmentEvent hideContentFragmentEvent) {
        kotlin.jvm.internal.k.f(hideContentFragmentEvent, "event");
        if (z7()) {
            Qa(2);
            za();
        }
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        if (kotlin.jvm.internal.k.a(this.V0, "HomeLive") || kotlin.jvm.internal.k.a(this.V0, "VoiceLive") || kotlin.jvm.internal.k.a(this.V0, "NewVoiceLive")) {
            return;
        }
        Jb();
    }

    public void j4() {
        if (!this.R0) {
            ((LivePlayerBufferView) ((LivePlayerController) J9(R.id.mPlayerController)).b(R.id.mBufferView)).setVisibility(8);
            return;
        }
        com.live.view.r rVar = this.B0;
        com.live.view.r rVar2 = null;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar = null;
        }
        if (rVar.getState() == 1) {
            com.live.view.r rVar3 = this.B0;
            if (rVar3 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
            } else {
                rVar2 = rVar3;
            }
            rVar2.setStatus(3);
        }
    }

    public void k3(String str) {
        kotlin.jvm.internal.k.f(str, "channelCode");
        g7.f fVar = g7.f.a;
        if (g7.f.F(fVar, str, false, 2, null)) {
            this.d1 = fVar.v();
        }
    }

    public void k4() {
        if (!this.R0) {
            ((LivePlayerBufferView) ((LivePlayerController) J9(R.id.mPlayerController)).b(R.id.mBufferView)).setVisibility(0);
            return;
        }
        com.live.view.r rVar = this.B0;
        com.live.view.r rVar2 = null;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar = null;
        }
        if (rVar.getState() != 0) {
            com.live.view.r rVar3 = this.B0;
            if (rVar3 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar3 = null;
            }
            if (rVar3.getState() != 2) {
                com.live.view.r rVar4 = this.B0;
                if (rVar4 == null) {
                    kotlin.jvm.internal.k.u("mBackInfoBar");
                } else {
                    rVar2 = rVar4;
                }
                rVar2.setStatus(1);
            }
        }
    }

    @Override // s7.g.a
    public void l6() {
        s7.g gVar = this.D0;
        if (gVar != null) {
            gVar.setVisibility(8);
        }
        Qa(1);
        Ya(2, 15000L);
        kb();
        this.C0.gb();
        lb();
    }

    @re.m
    public final void liveGuideShow(LiveGuideShow liveGuideShow) {
        kotlin.jvm.internal.k.f(liveGuideShow, "event");
        if (z7()) {
            this.a1 = liveGuideShow.isShowing();
            if (!liveGuideShow.isShowing()) {
                Ya(2, 15000L);
                return;
            }
            Qa(2);
            if (!ta() || this.C0.B7()) {
                return;
            }
            Ya(2, 15000L);
            kb();
            this.C0.gb();
            if (this.R0) {
                return;
            }
            lb();
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void lockChannel(LockChannelEvent lockChannelEvent) {
        kotlin.jvm.internal.k.f(lockChannelEvent, "event");
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.j2(lockChannelEvent.getChannel());
        }
    }

    public int n9() {
        return R.layout.frag_live;
    }

    public void o3() {
        com.live.view.r rVar = this.B0;
        com.live.view.r rVar2 = null;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar = null;
        }
        if (rVar.E()) {
            com.live.view.r rVar3 = this.B0;
            if (rVar3 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar3 = null;
            }
            rVar3.setSettingVisibility(false);
            Mb();
        }
        com.live.view.r rVar4 = this.B0;
        if (rVar4 == null) {
            kotlin.jvm.internal.k.u("mBackInfoBar");
            rVar4 = null;
        }
        if (rVar4.D()) {
            com.live.view.r rVar5 = this.B0;
            if (rVar5 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
            } else {
                rVar2 = rVar5;
            }
            rVar2.s();
            Mb();
        }
    }

    public void o6(boolean z) {
        s7.g gVar = this.D0;
        if (gVar != null) {
            gVar.setLockStatus(z);
        }
        re.c.d().m(new RefreshLockEvent(z));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x002a */
    /* JADX WARN: Code duplicated, block: B:16:0x002e */
    /* JADX WARN: Code duplicated, block: B:260:0x02c8 */
    /* JADX WARN: Code duplicated, block: B:262:0x02cc */
    /* JADX WARN: Code duplicated, block: B:264:0x02d2 */
    /* JADX WARN: Code duplicated, block: B:266:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:269:0x02e0 */
    /* JADX WARN: Code duplicated, block: B:270:0x02e1 */
    /* JADX WARN: Code duplicated, block: B:272:0x02e5 */
    /* JADX WARN: Code duplicated, block: B:275:0x02ef */
    /* JADX WARN: Code duplicated, block: B:277:0x02f3 */
    /* JADX WARN: Code duplicated, block: B:280:0x02fe */
    /* JADX WARN: Code duplicated, block: B:282:0x0302 */
    /* JADX WARN: Code duplicated, block: B:285:0x030c */
    /* JADX WARN: Code duplicated, block: B:287:0x0310 */
    /* JADX WARN: Code duplicated, block: B:290:0x031a */
    /* JADX WARN: Code duplicated, block: B:292:0x031e */
    /* JADX WARN: Code duplicated, block: B:295:0x032a */
    /* JADX WARN: Code duplicated, block: B:297:0x032e */
    /* JADX WARN: Code duplicated, block: B:300:0x0339 */
    /* JADX WARN: Code duplicated, block: B:302:0x033d */
    /* JADX WARN: Code duplicated, block: B:305:0x0348 */
    /* JADX WARN: Code duplicated, block: B:307:0x034c */
    /* JADX WARN: Code duplicated, block: B:311:0x0358 */
    /* JADX WARN: Code duplicated, block: B:313:0x035c */
    /* JADX WARN: Code duplicated, block: B:316:0x0366 */
    /* JADX WARN: Code duplicated, block: B:321:0x0372 */
    /* JADX WARN: Code duplicated, block: B:323:0x0375 */
    /* JADX WARN: Code duplicated, block: B:325:0x0379 */
    /* JADX WARN: Code duplicated, block: B:328:0x0382 */
    /* JADX WARN: Code duplicated, block: B:329:0x0386 */
    /* JADX WARN: Code duplicated, block: B:331:0x038b */
    /* JADX WARN: Code duplicated, block: B:333:0x038f */
    /* JADX WARN: Code duplicated, block: B:336:0x0398 */
    /* JADX WARN: Code duplicated, block: B:339:0x03a2 */
    /* JADX WARN: Code duplicated, block: B:341:0x03a6 */
    /* JADX WARN: Code duplicated, block: B:342:0x03aa */
    /* JADX WARN: Code duplicated, block: B:345:0x03af */
    /* JADX WARN: Code duplicated, block: B:351:0x03c5 */
    /* JADX WARN: Code duplicated, block: B:352:0x03c6 */
    /* JADX WARN: Code duplicated, block: B:354:0x03d5 */
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        com.live.view.r rVar;
        com.live.view.r rVar2;
        com.live.view.r rVar3;
        com.live.view.r rVar4;
        com.live.view.r rVar5;
        com.live.view.r rVar6;
        com.live.view.r rVar7;
        com.live.view.r rVar8;
        com.live.view.r rVar9;
        com.live.view.r rVar10;
        hc.e eVar;
        com.live.view.r rVar11;
        com.live.view.r rVar12;
        hc.e eVar2;
        boolean z;
        hc.e eVar3;
        com.live.view.r rVar13;
        com.live.view.r rVar14;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        com.live.view.r rVar15 = null;
        com.live.view.r rVar16 = null;
        com.live.view.r rVar17 = null;
        com.live.view.r rVar18 = null;
        com.live.view.r rVar19 = null;
        com.live.view.r rVar20 = null;
        com.live.view.r rVar21 = null;
        com.live.view.r rVar22 = null;
        com.live.view.r rVar23 = null;
        com.live.view.r rVar24 = null;
        com.live.view.r rVar25 = null;
        com.live.view.r rVar26 = null;
        com.live.view.r rVar27 = null;
        com.live.view.r rVar28 = null;
        if (this.R0) {
            com.live.view.r rVar29 = this.B0;
            if (rVar29 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar29 = null;
            }
            if (rVar29.E()) {
                rVar14 = this.B0;
                if (rVar14 == null) {
                    kotlin.jvm.internal.k.u("mBackInfoBar");
                    rVar14 = null;
                }
                rVar14.J();
            } else {
                com.live.view.r rVar30 = this.B0;
                if (rVar30 == null) {
                    kotlin.jvm.internal.k.u("mBackInfoBar");
                    rVar30 = null;
                }
                if (rVar30.D()) {
                    rVar14 = this.B0;
                    if (rVar14 == null) {
                        kotlin.jvm.internal.k.u("mBackInfoBar");
                        rVar14 = null;
                    }
                    rVar14.J();
                }
            }
        }
        s7.m mVar = this.J0;
        if (mVar != null ? mVar.e(i2, keyEvent) : false) {
            return true;
        }
        if (this.R0) {
            hc.e eVar4 = this.A0;
            if ((eVar4 == null || eVar4.s()) ? false : true) {
                com.live.view.r rVar31 = this.B0;
                if (rVar31 == null) {
                    kotlin.jvm.internal.k.u("mBackInfoBar");
                    rVar31 = null;
                }
                if (rVar31.B()) {
                    if (i2 == 7) {
                        com.live.view.r rVar32 = this.B0;
                        if (rVar32 == null) {
                            kotlin.jvm.internal.k.u("mBackInfoBar");
                        } else {
                            rVar17 = rVar32;
                        }
                        rVar17.p();
                        return true;
                    }
                    if (i2 == 20) {
                        com.live.view.r rVar33 = this.B0;
                        if (rVar33 == null) {
                            kotlin.jvm.internal.k.u("mBackInfoBar");
                        } else {
                            rVar16 = rVar33;
                        }
                        rVar16.setAdVisible(false);
                        return true;
                    }
                    if (i2 == 23 || i2 == 66) {
                        hc.e eVar5 = this.A0;
                        if (eVar5 != null) {
                            eVar5.v();
                        }
                        com.live.view.r rVar34 = this.B0;
                        if (rVar34 == null) {
                            kotlin.jvm.internal.k.u("mBackInfoBar");
                        } else {
                            rVar15 = rVar34;
                        }
                        rVar15.setStatus(3);
                        return true;
                    }
                }
            }
        }
        switch (i2) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                if (this.R0) {
                    return true;
                }
                if (this.C0.B7() && this.C0.Da() == 0 && this.C0.Da() == 1) {
                    return false;
                }
                this.P0.removeCallbacks(this.Q0);
                int i3 = i2 - 7;
                int i4 = this.O0;
                if ((i4 * 10) + i3 <= 9999) {
                    this.O0 = (i4 * 10) + i3;
                }
                this.P0.postDelayed(this.Q0, 1100L);
                if (this.C0.B7()) {
                    Qa(2);
                    za();
                }
                sb();
                return true;
            default:
                if (this.C0.B7() && this.C0.onKeyDown(i2, keyEvent)) {
                    return true;
                }
                s7.g gVar = this.D0;
                if (gVar != null && gVar.getVisibility() == 0) {
                    s7.g gVar2 = this.D0;
                    boolean zY = gVar2 != null ? gVar2.y(i2, keyEvent) : false;
                    if (zY) {
                        return zY;
                    }
                }
                if (i2 != 4) {
                    if (i2 == 66) {
                        if (this.R0) {
                            if (keyEvent.getRepeatCount() == 0) {
                                rVar = this.B0;
                                if (rVar == null) {
                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                    rVar = null;
                                }
                                if (rVar.E()) {
                                    return false;
                                }
                                rVar2 = this.B0;
                                if (rVar2 == null) {
                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                    rVar2 = null;
                                }
                                if (rVar2.getState() != 7) {
                                    rVar3 = this.B0;
                                    if (rVar3 == null) {
                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                        rVar3 = null;
                                    }
                                    if (rVar3.getState() != 6) {
                                        rVar4 = this.B0;
                                        if (rVar4 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar4 = null;
                                        }
                                        if (rVar4.getState() != 4) {
                                            rVar5 = this.B0;
                                            if (rVar5 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                                rVar5 = null;
                                            }
                                            if (rVar5.getState() != 0) {
                                                rVar6 = this.B0;
                                                if (rVar6 == null) {
                                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                                    rVar6 = null;
                                                }
                                                if (rVar6.getState() != 9) {
                                                    rVar7 = this.B0;
                                                    if (rVar7 == null) {
                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                        rVar7 = null;
                                                    }
                                                    if (rVar7.getState() != -1) {
                                                        rVar8 = this.B0;
                                                        if (rVar8 == null) {
                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                            rVar8 = null;
                                                        }
                                                        if (rVar8.getState() != -3) {
                                                            rVar9 = this.B0;
                                                            if (rVar9 == null) {
                                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                rVar9 = null;
                                                            }
                                                            if (rVar9.getState() != -2) {
                                                                rVar10 = this.B0;
                                                                if (rVar10 == null) {
                                                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                    rVar10 = null;
                                                                }
                                                                if (rVar10.getState() == 1) {
                                                                    eVar = this.A0;
                                                                    if (eVar != null) {
                                                                        eVar.v();
                                                                    }
                                                                    this.N0 = false;
                                                                    rVar11 = this.B0;
                                                                    if (rVar11 == null) {
                                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                        rVar11 = null;
                                                                    }
                                                                    if (rVar11.getState() != 1) {
                                                                        rVar12 = this.B0;
                                                                        if (rVar12 == null) {
                                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                        } else {
                                                                            rVar26 = rVar12;
                                                                        }
                                                                        rVar26.setStatus(3);
                                                                    }
                                                                } else {
                                                                    eVar2 = this.A0;
                                                                    if (eVar2 == null && eVar2.s()) {
                                                                        z = true;
                                                                    } else {
                                                                        z = false;
                                                                    }
                                                                    if (z) {
                                                                        eVar3 = this.A0;
                                                                        if (eVar3 != null) {
                                                                            eVar3.u();
                                                                        }
                                                                        this.N0 = true;
                                                                        rVar13 = this.B0;
                                                                        if (rVar13 == null) {
                                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                        } else {
                                                                            rVar25 = rVar13;
                                                                        }
                                                                        rVar25.setStatus(2);
                                                                    } else {
                                                                        eVar = this.A0;
                                                                        if (eVar != null) {
                                                                            eVar.v();
                                                                        }
                                                                        this.N0 = false;
                                                                        rVar11 = this.B0;
                                                                        if (rVar11 == null) {
                                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                            rVar11 = null;
                                                                        }
                                                                        if (rVar11.getState() != 1) {
                                                                            rVar12 = this.B0;
                                                                            if (rVar12 == null) {
                                                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                            } else {
                                                                                rVar26 = rVar12;
                                                                            }
                                                                            rVar26.setStatus(3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return true;
                        }
                        if (ta() && !this.C0.B7()) {
                            if (g7.f.a.D()) {
                                return true;
                            }
                            Ya(2, 15000L);
                            kb();
                            this.C0.gb();
                            if (!this.R0) {
                                lb();
                            }
                            return true;
                        }
                    } else if (i2 != 82) {
                        if (i2 != 169 && i2 != 186 && i2 != 455) {
                            switch (i2) {
                                case 19:
                                    if (this.R0) {
                                        if (this.C0.B7()) {
                                            return false;
                                        }
                                        com.live.view.r rVar35 = this.B0;
                                        if (rVar35 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar35 = null;
                                        }
                                        if (rVar35.E()) {
                                            com.live.view.r rVar36 = this.B0;
                                            if (rVar36 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                            } else {
                                                rVar21 = rVar36;
                                            }
                                            rVar21.L();
                                            return false;
                                        }
                                        com.live.view.r rVar37 = this.B0;
                                        if (rVar37 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar37 = null;
                                        }
                                        if (rVar37.D()) {
                                            com.live.view.r rVar38 = this.B0;
                                            if (rVar38 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                            } else {
                                                rVar22 = rVar38;
                                            }
                                            rVar22.s();
                                        } else {
                                            com.live.view.r rVar39 = this.B0;
                                            if (rVar39 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                            } else {
                                                rVar23 = rVar39;
                                            }
                                            rVar23.O();
                                        }
                                        return true;
                                    }
                                    if (!this.C0.B7() && ta()) {
                                        if (this.M0) {
                                            w2();
                                        }
                                        return true;
                                    }
                                    break;
                                case 20:
                                    if (this.R0) {
                                        if (this.C0.B7()) {
                                            return false;
                                        }
                                        com.live.view.r rVar40 = this.B0;
                                        if (rVar40 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar40 = null;
                                        }
                                        if (rVar40.E()) {
                                            com.live.view.r rVar41 = this.B0;
                                            if (rVar41 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                            } else {
                                                rVar19 = rVar41;
                                            }
                                            rVar19.L();
                                            return false;
                                        }
                                        com.live.view.r rVar42 = this.B0;
                                        if (rVar42 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar42 = null;
                                        }
                                        if (rVar42.E()) {
                                            return false;
                                        }
                                        com.live.view.r rVar43 = this.B0;
                                        if (rVar43 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                        } else {
                                            rVar20 = rVar43;
                                        }
                                        rVar20.setSettingVisibility(true);
                                        return true;
                                    }
                                    if (!this.C0.B7() && ta()) {
                                        if (this.M0) {
                                            B5();
                                        }
                                        return true;
                                    }
                                    break;
                                case 21:
                                case 22:
                                    if (this.R0) {
                                        if (this.C0.B7()) {
                                            return false;
                                        }
                                        com.live.view.r rVar44 = this.B0;
                                        if (rVar44 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar44 = null;
                                        }
                                        if (rVar44.E()) {
                                            return false;
                                        }
                                        com.live.view.r rVar45 = this.B0;
                                        if (rVar45 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar45 = null;
                                        }
                                        if (!rVar45.D()) {
                                            com.live.view.r rVar46 = this.B0;
                                            if (rVar46 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                            } else {
                                                rVar18 = rVar46;
                                            }
                                            rVar18.O();
                                            return true;
                                        }
                                    } else if (!this.C0.B7() && ta()) {
                                        xa();
                                        return true;
                                    }
                                case 23:
                                    if (this.R0) {
                                        if (keyEvent.getRepeatCount() == 0) {
                                            rVar = this.B0;
                                            if (rVar == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                                rVar = null;
                                            }
                                            if (rVar.E()) {
                                                return false;
                                            }
                                            rVar2 = this.B0;
                                            if (rVar2 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                                rVar2 = null;
                                            }
                                            if (rVar2.getState() != 7) {
                                                rVar3 = this.B0;
                                                if (rVar3 == null) {
                                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                                    rVar3 = null;
                                                }
                                                if (rVar3.getState() != 6) {
                                                    rVar4 = this.B0;
                                                    if (rVar4 == null) {
                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                        rVar4 = null;
                                                    }
                                                    if (rVar4.getState() != 4) {
                                                        rVar5 = this.B0;
                                                        if (rVar5 == null) {
                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                            rVar5 = null;
                                                        }
                                                        if (rVar5.getState() != 0) {
                                                            rVar6 = this.B0;
                                                            if (rVar6 == null) {
                                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                rVar6 = null;
                                                            }
                                                            if (rVar6.getState() != 9) {
                                                                rVar7 = this.B0;
                                                                if (rVar7 == null) {
                                                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                    rVar7 = null;
                                                                }
                                                                if (rVar7.getState() != -1) {
                                                                    rVar8 = this.B0;
                                                                    if (rVar8 == null) {
                                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                        rVar8 = null;
                                                                    }
                                                                    if (rVar8.getState() != -3) {
                                                                        rVar9 = this.B0;
                                                                        if (rVar9 == null) {
                                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                            rVar9 = null;
                                                                        }
                                                                        if (rVar9.getState() != -2) {
                                                                            rVar10 = this.B0;
                                                                            if (rVar10 == null) {
                                                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                                rVar10 = null;
                                                                            }
                                                                            if (rVar10.getState() == 1) {
                                                                                eVar = this.A0;
                                                                                if (eVar != null) {
                                                                                    eVar.v();
                                                                                }
                                                                                this.N0 = false;
                                                                                rVar11 = this.B0;
                                                                                if (rVar11 == null) {
                                                                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                                    rVar11 = null;
                                                                                }
                                                                                if (rVar11.getState() != 1) {
                                                                                    rVar12 = this.B0;
                                                                                    if (rVar12 == null) {
                                                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                                    } else {
                                                                                        rVar26 = rVar12;
                                                                                    }
                                                                                    rVar26.setStatus(3);
                                                                                }
                                                                            } else {
                                                                                eVar2 = this.A0;
                                                                                if (eVar2 == null) {
                                                                                    z = false;
                                                                                } else {
                                                                                    z = false;
                                                                                }
                                                                                if (z) {
                                                                                    eVar3 = this.A0;
                                                                                    if (eVar3 != null) {
                                                                                        eVar3.u();
                                                                                    }
                                                                                    this.N0 = true;
                                                                                    rVar13 = this.B0;
                                                                                    if (rVar13 == null) {
                                                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                                    } else {
                                                                                        rVar25 = rVar13;
                                                                                    }
                                                                                    rVar25.setStatus(2);
                                                                                } else {
                                                                                    eVar = this.A0;
                                                                                    if (eVar != null) {
                                                                                        eVar.v();
                                                                                    }
                                                                                    this.N0 = false;
                                                                                    rVar11 = this.B0;
                                                                                    if (rVar11 == null) {
                                                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                                        rVar11 = null;
                                                                                    }
                                                                                    if (rVar11.getState() != 1) {
                                                                                        rVar12 = this.B0;
                                                                                        if (rVar12 == null) {
                                                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                                                        } else {
                                                                                            rVar26 = rVar12;
                                                                                        }
                                                                                        rVar26.setStatus(3);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                    if (ta()) {
                                        if (g7.f.a.D()) {
                                            return true;
                                        }
                                        Ya(2, 15000L);
                                        kb();
                                        this.C0.gb();
                                        if (!this.R0) {
                                            lb();
                                        }
                                        return true;
                                    }
                                    break;
                            }
                        } else {
                            if (!this.R0 && keyEvent.getRepeatCount() == 0) {
                                Na();
                            }
                            return true;
                        }
                    } else if (this.R0) {
                        com.live.view.r rVar47 = this.B0;
                        if (rVar47 == null) {
                            kotlin.jvm.internal.k.u("mBackInfoBar");
                            rVar47 = null;
                        }
                        if (rVar47.E()) {
                            com.live.view.r rVar48 = this.B0;
                            if (rVar48 == null) {
                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                rVar48 = null;
                            }
                            rVar48.setSettingVisibility(false);
                            Mb();
                        }
                        com.live.view.r rVar49 = this.B0;
                        if (rVar49 == null) {
                            kotlin.jvm.internal.k.u("mBackInfoBar");
                            rVar49 = null;
                        }
                        if (rVar49.D()) {
                            com.live.view.r rVar50 = this.B0;
                            if (rVar50 == null) {
                                kotlin.jvm.internal.k.u("mBackInfoBar");
                            } else {
                                rVar24 = rVar50;
                            }
                            rVar24.s();
                            Mb();
                        }
                        if (ta() && !this.C0.B7()) {
                            Ya(2, 15000L);
                            kb();
                            if (this.R0) {
                                this.C0.mb();
                            } else {
                                this.C0.gb();
                                lb();
                            }
                            return true;
                        }
                    } else if (!this.C0.B7()) {
                        xa();
                        return true;
                    }
                } else {
                    if (keyEvent.getRepeatCount() != 0) {
                        return false;
                    }
                    if (this.C0.B7()) {
                        Qa(2);
                        za();
                        return true;
                    }
                    s7.g gVar3 = this.D0;
                    if (gVar3 != null && gVar3.getVisibility() == 0) {
                        s7.g gVar4 = this.D0;
                        if (gVar4 != null) {
                            gVar4.setVisibility(8);
                        }
                        Ba();
                        Qa(1);
                        Mb();
                        return true;
                    }
                    if (this.R0) {
                        com.live.view.r rVar51 = this.B0;
                        if (rVar51 == null) {
                            kotlin.jvm.internal.k.u("mBackInfoBar");
                            rVar51 = null;
                        }
                        if (rVar51.D()) {
                            com.live.view.r rVar52 = this.B0;
                            if (rVar52 == null) {
                                kotlin.jvm.internal.k.u("mBackInfoBar");
                            } else {
                                rVar27 = rVar52;
                            }
                            rVar27.s();
                            Mb();
                        } else {
                            com.live.view.r rVar53 = this.B0;
                            if (rVar53 == null) {
                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                rVar53 = null;
                            }
                            if (rVar53.E()) {
                                com.live.view.r rVar54 = this.B0;
                                if (rVar54 == null) {
                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                } else {
                                    rVar28 = rVar54;
                                }
                                rVar28.setSettingVisibility(false);
                                Mb();
                            } else {
                                Sa();
                            }
                        }
                        return true;
                    }
                    g7.f fVar = g7.f.a;
                    if (fVar.r()) {
                        Channel channelV = fVar.v();
                        Channel channelY = fVar.y();
                        S3();
                        Qa(1);
                        ca.p1.a.x(channelV != null ? channelV.getChannelCode() : null, channelY != null ? channelY.getChannelCode() : null);
                        return true;
                    }
                }
                return false;
        }
    }

    public void q1() {
        LivePlayerController livePlayerController = (LivePlayerController) J9(R.id.mPlayerController);
        if (livePlayerController != null) {
            livePlayerController.setPlayNotice("");
        }
        tb(true);
    }

    public final void qa() {
        if (this.M0 && this.K0 && g7.f.a.D()) {
            rb();
        } else {
            Da();
        }
    }

    public final void ra() {
        j7.e eVar;
        if (!this.R0 || this.T0.get(this.U0).getContentId() == null || (eVar = (j7.e) v9()) == null) {
            return;
        }
        String contentId = this.T0.get(this.U0).getContentId();
        kotlin.jvm.internal.k.c(contentId);
        eVar.a3(contentId);
    }

    public void s2() {
        com.live.view.k kVar = this.E0;
        if (kVar != null) {
            kVar.f();
        }
    }

    @re.m
    public final void showInfoBar(ShowLiveInfoBarEvent showLiveInfoBarEvent) {
        kotlin.jvm.internal.k.f(showLiveInfoBarEvent, "event");
        if (this.C0.B7()) {
            return;
        }
        ka();
        ob();
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void stopLiveStream(StopLiveStreamEvent stopLiveStreamEvent) {
        kotlin.jvm.internal.k.f(stopLiveStreamEvent, "event");
        if (kotlin.jvm.internal.k.a(this.V0, "VoiceLive")) {
            return;
        }
        hc.f fVar = this.z0;
        if (fVar == null) {
            kotlin.jvm.internal.k.u("mLSvPlay");
            fVar = null;
        }
        fVar.B();
    }

    public void t6() {
        ia.w0 w0Var;
        ia.w0 w0Var2 = this.I0;
        boolean z = false;
        if (w0Var2 != null && w0Var2.isShowing()) {
            z = true;
        }
        if (z && (w0Var = this.I0) != null) {
            w0Var.dismiss();
        }
        ca.z0 z0Var = ca.z0.a;
        if (z0Var.z()) {
            return;
        }
        String name = null;
        if (this.R0) {
            EpgProgram epgProgramZ4 = z4();
            if (epgProgramZ4 != null) {
                name = epgProgramZ4.getProgramName();
            }
        } else {
            Channel channelV = g7.f.a.v();
            if (channelV != null) {
                name = channelV.getName();
            }
        }
        z0Var.C(null, new ArrayList(), false, eb.z.a.l(), "EC11", "11", name == null ? "" : name, "", (this.R0 ? eb.z.a.d : eb.z.a.b).e(), "", "");
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        z0Var.F(contextK8);
        z0Var.E(this.j1);
    }

    @re.m
    public final void toStartPlay(ToStartPlayEvent toStartPlayEvent) {
        kotlin.jvm.internal.k.f(toStartPlayEvent, "event");
        if (kotlin.jvm.internal.k.a(this.V0, toStartPlayEvent.getParentType())) {
            if (this.R0) {
                sa();
            }
            Ib();
        }
    }

    @re.m
    public final void toStartPlayBack(ToStartPlayBackEvent toStartPlayBackEvent) {
        kotlin.jvm.internal.k.f(toStartPlayBackEvent, "event");
        if (kotlin.jvm.internal.k.a(toStartPlayBackEvent.getParentType(), this.V0)) {
            tb(false);
            Va();
            this.T0.clear();
            this.T0.addAll(g7.v.a.Q());
            this.U0 = 0;
            Ga();
            d4();
            G0("");
            Fa();
            Kb();
            j7.e eVar = (j7.e) v9();
            if (eVar != null) {
                eVar.v();
            }
            Da();
        }
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void toStartPlayVoiceSearch(ToStartPlayVoiceSearchEvent toStartPlayVoiceSearchEvent) {
        kotlin.jvm.internal.k.f(toStartPlayVoiceSearchEvent, "event");
        if (kotlin.jvm.internal.k.a(this.V0, "VoiceLive")) {
            if (this.R0) {
                sa();
            }
            Ib();
            re.c.d().t(toStartPlayVoiceSearchEvent);
        }
    }

    public final String ua() {
        return this.V0;
    }

    public final void ub(final int i2, boolean z, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final Integer num) {
        kotlin.jvm.internal.k.f(str, "errMsg");
        kotlin.jvm.internal.k.f(str2, "uri");
        kotlin.jvm.internal.k.f(str3, "bussType");
        kotlin.jvm.internal.k.f(str4, "mCode");
        kotlin.jvm.internal.k.f(str5, "title");
        kotlin.jvm.internal.k.f(str6, "host");
        kotlin.jvm.internal.k.f(str7, "cdnType");
        this.G0.post(new Runnable() { // from class: p7.k1
            @Override // java.lang.Runnable
            public final void run() {
                s1.wb(str, this, i2, num, str4, str5, str6, str3, str7, str2);
            }
        });
    }

    @re.m
    public final void updateLiveNotice(UpdateLiveNoticeEvent updateLiveNoticeEvent) {
        kotlin.jvm.internal.k.f(updateLiveNoticeEvent, "event");
        LivePlayerController livePlayerController = (LivePlayerController) J9(R.id.mPlayerController);
        if (livePlayerController != null) {
            livePlayerController.h();
        }
    }

    public void v5(int i2, int i3) {
        com.live.view.k kVar = this.E0;
        if (kVar != null) {
            kVar.k(i2, i3);
        }
    }

    /* JADX INFO: renamed from: va, reason: from bridge method before code generation */
    public j7.e x9() {
        return new l7.f2(this, this);
    }

    @Override // s7.g.a
    public void w2() {
        if (kotlin.jvm.internal.k.a(this.V0, "NewVoiceLive") && g7.f.a.u()) {
            Db();
            return;
        }
        d4();
        g7.f fVar = g7.f.a;
        fVar.L();
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.D0(1);
        }
        Da();
        if (fVar.D()) {
            Ca();
        } else {
            ka();
            ob();
        }
    }

    public boolean w9() {
        return this.X0;
    }

    public final String wa() {
        return this.c1;
    }

    public void x3(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "startTime");
        kotlin.jvm.internal.k.f(str2, "endTime");
        if (j9.e.a.b().length() == 0) {
            j9.d dVarA = j9.d.d.a();
            androidx.fragment.app.o oVarA4 = J8().a4();
            kotlin.jvm.internal.k.e(oVarA4, "requireActivity().supportFragmentManager");
            j9.d.p(dVarA, oVarA4, new k(str, str2), false, false, 12, null);
            return;
        }
        j9.d dVarA2 = j9.d.d.a();
        androidx.fragment.app.o oVarA5 = J8().a4();
        kotlin.jvm.internal.k.e(oVarA5, "requireActivity().supportFragmentManager");
        j9.d.m(dVarA2, oVarA5, new l(str, str2), false, 4, null);
    }

    public final void ya(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        kotlin.jvm.internal.k.f(awakenVoiceAssistEvent, "event");
        boolean z = false;
        com.live.view.r rVar = null;
        if (!this.R0) {
            int commad = awakenVoiceAssistEvent.getCommad();
            try {
                if (commad == 5) {
                    Fb(this, Integer.parseInt(awakenVoiceAssistEvent.getVoiceMsg()), false, 2, null);
                } else {
                    if (commad != 6) {
                        if (commad == 8 && !this.M0 && kotlin.jvm.internal.k.a(awakenVoiceAssistEvent.getVoiceMsg(), "fullscreen_live")) {
                            re.c.d().m(new LiveFullScreenEvent());
                            return;
                        }
                        return;
                    }
                    Eb(Integer.parseInt(awakenVoiceAssistEvent.getVoiceMsg()) + g7.f.a.w() + 1, false);
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (awakenVoiceAssistEvent.getCommad() == 1) {
            com.live.view.r rVar2 = this.B0;
            if (rVar2 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar2 = null;
            }
            if (rVar2.getState() != 7) {
                com.live.view.r rVar3 = this.B0;
                if (rVar3 == null) {
                    kotlin.jvm.internal.k.u("mBackInfoBar");
                    rVar3 = null;
                }
                if (rVar3.getState() != 6) {
                    com.live.view.r rVar4 = this.B0;
                    if (rVar4 == null) {
                        kotlin.jvm.internal.k.u("mBackInfoBar");
                        rVar4 = null;
                    }
                    if (rVar4.getState() != 4) {
                        com.live.view.r rVar5 = this.B0;
                        if (rVar5 == null) {
                            kotlin.jvm.internal.k.u("mBackInfoBar");
                            rVar5 = null;
                        }
                        if (rVar5.getState() != 0) {
                            com.live.view.r rVar6 = this.B0;
                            if (rVar6 == null) {
                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                rVar6 = null;
                            }
                            if (rVar6.getState() != 9) {
                                com.live.view.r rVar7 = this.B0;
                                if (rVar7 == null) {
                                    kotlin.jvm.internal.k.u("mBackInfoBar");
                                    rVar7 = null;
                                }
                                if (rVar7.getState() != -1) {
                                    com.live.view.r rVar8 = this.B0;
                                    if (rVar8 == null) {
                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                        rVar8 = null;
                                    }
                                    if (rVar8.getState() != -3) {
                                        com.live.view.r rVar9 = this.B0;
                                        if (rVar9 == null) {
                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                            rVar9 = null;
                                        }
                                        if (rVar9.getState() == -2) {
                                            return;
                                        }
                                        String voiceMsg = awakenVoiceAssistEvent.getVoiceMsg();
                                        int iHashCode = voiceMsg.hashCode();
                                        if (iHashCode == 2490196) {
                                            if (voiceMsg.equals("Play")) {
                                                hc.e eVar = this.A0;
                                                if ((eVar == null || eVar.s()) ? false : true) {
                                                    hc.e eVar2 = this.A0;
                                                    if (eVar2 != null) {
                                                        eVar2.v();
                                                    }
                                                    this.N0 = false;
                                                    com.live.view.r rVar10 = this.B0;
                                                    if (rVar10 == null) {
                                                        kotlin.jvm.internal.k.u("mBackInfoBar");
                                                        rVar10 = null;
                                                    }
                                                    if (rVar10.getState() != 1) {
                                                        com.live.view.r rVar11 = this.B0;
                                                        if (rVar11 == null) {
                                                            kotlin.jvm.internal.k.u("mBackInfoBar");
                                                        } else {
                                                            rVar = rVar11;
                                                        }
                                                        rVar.setStatus(3);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        if (iHashCode != 2587682) {
                                            if (iHashCode != 76887510 || !voiceMsg.equals("Pause")) {
                                                return;
                                            }
                                        } else if (!voiceMsg.equals("Stop")) {
                                            return;
                                        }
                                        hc.e eVar3 = this.A0;
                                        if (eVar3 != null && eVar3.s()) {
                                            z = true;
                                        }
                                        if (z) {
                                            hc.e eVar4 = this.A0;
                                            if (eVar4 != null) {
                                                eVar4.u();
                                            }
                                            this.N0 = true;
                                            com.live.view.r rVar12 = this.B0;
                                            if (rVar12 == null) {
                                                kotlin.jvm.internal.k.u("mBackInfoBar");
                                            } else {
                                                rVar = rVar12;
                                            }
                                            rVar.setStatus(2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final EpgProgram z4() {
        if (this.T0.size() <= 0 || this.U0 >= this.T0.size()) {
            return null;
        }
        return this.T0.get(this.U0);
    }

    public final void za() {
        if (this.a1) {
            return;
        }
        Aa();
        Mb();
        qa();
        Ba();
        com.live.view.k kVar = this.E0;
        if ((kVar == null || kVar.j()) ? false : true) {
            com.live.view.k kVar2 = this.E0;
            if (kVar2 != null) {
                kVar2.g();
            }
            this.E0 = null;
        }
        i9.e eVar = this.F0;
        if (eVar != null && eVar.B7()) {
            i9.e eVar2 = this.F0;
            if (eVar2 != null) {
                eVar2.n9();
            }
            this.F0 = null;
        }
        j9.d.d.a().i();
        e1 e1Var = this.C0;
        if (e1Var != null) {
            e1Var.sa();
        }
        Object systemService = K8().getSystemService("input_method");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((LiveRootView) J9(R.id.mLiveRoot)).getWindowToken(), 0);
    }

    private final void Ba() {
        Ea();
        ((LinearLayout) J9(R.id.mLlNetStatus)).setVisibility(8);
        Ra();
    }

    private final void Db() {
        Toast toastMakeText = Toast.makeText(G6(), R.string.voice_channel_loading, 0);
        u2.a.a(toastMakeText);
        toastMakeText.setGravity(17, 0, 100);
        if (G6() instanceof Activity) {
            Context contextG6 = G6();
            kotlin.jvm.internal.k.d(contextG6, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) contextG6).isFinishing()) {
                return;
            }
        }
        toastMakeText.show();
    }

    private final void Ha() {
        androidx.fragment.app.x xVarM = F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        xVarM.r(R.id.mFlContent, this.C0, "liveContentFrag").n(this.C0).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ib() {
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.H2();
        }
        Da();
    }

    private final void Lb() {
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.i(this.D0);
        }
        Ya(1, 10000L);
    }

    public static final /* synthetic */ j7.e S9(s1 s1Var) {
        return (j7.e) s1Var.v9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kb() {
        androidx.fragment.app.x xVarM = F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        if (!this.C0.q7()) {
            xVarM.r(R.id.mFlContent, this.C0, "liveContentFrag").h();
        } else {
            xVarM.u(this.C0).h();
        }
        this.C0.db(new j());
        Da();
    }

    private final void lb() {
        Bb();
        ((LinearLayout) J9(R.id.mLlNetStatus)).setVisibility(0);
        la();
    }

    private final void oa(ee.a<td.t> aVar) {
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.q(this.T0.get(this.U0).getContentId(), new c(aVar));
        }
    }

    private final void rb() {
        if (G6() != null) {
            int i2 = R.id.mLiveRoot;
            if (((LiveRootView) J9(i2)) != null) {
                if (this.J0 == null) {
                    Context contextK8 = K8();
                    kotlin.jvm.internal.k.e(contextK8, "requireContext()");
                    LiveRootView liveRootView = (LiveRootView) J9(i2);
                    kotlin.jvm.internal.k.e(liveRootView, "mLiveRoot");
                    s7.m mVar = new s7.m(contextK8, liveRootView);
                    this.J0 = mVar;
                    mVar.h(new m());
                    s7.m mVar2 = this.J0;
                    if (mVar2 != null) {
                        mVar2.g(new n());
                    }
                    s7.m mVar3 = this.J0;
                    if (mVar3 != null) {
                        mVar3.f(new o());
                    }
                }
                Aa();
                s7.m mVar4 = this.J0;
                if (mVar4 != null) {
                    mVar4.b(this.g1);
                }
            }
        }
    }

    private final void xa() {
        if (ta()) {
            ka();
            ob();
        } else {
            Ca();
        }
    }

    public final void Hb(int i2) {
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.J(i2);
        }
    }

    @Override // s7.g.a
    public boolean O1(int i2) {
        boolean zJ2;
        Channel channelH0;
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            j7.e eVar2 = (j7.e) v9();
            if (eVar2 != null) {
                channelH0 = eVar2.H0();
            } else {
                channelH0 = null;
            }
            zJ2 = eVar.j2(channelH0);
        } else {
            zJ2 = false;
        }
        Ya(1, 20000L);
        return zJ2;
    }

    public void Z0(boolean z) {
        tb(z);
    }

    public final void Za() {
        ra();
        if (this.U0 + 1 < this.T0.size()) {
            J0(true);
            com.live.view.r rVar = this.B0;
            com.live.view.r rVar2 = null;
            if (rVar == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
                rVar = null;
            }
            rVar.K();
            com.live.view.r rVar3 = this.B0;
            if (rVar3 == null) {
                kotlin.jvm.internal.k.u("mBackInfoBar");
            } else {
                rVar2 = rVar3;
            }
            rVar2.setStatus(0);
            this.U0++;
            Kb();
            j7.e eVar = (j7.e) v9();
            if (eVar != null) {
                eVar.v();
                return;
            }
            return;
        }
        Sa();
    }

    public void a3() {
        Xa();
    }

    public final void gb() {
        kb();
        ((LiveRootView) J9(R.id.mLiveRoot)).post(new Runnable() { // from class: p7.r1
            @Override // java.lang.Runnable
            public final void run() {
                s1.hb(this.a);
            }
        });
    }

    public void m0() {
        i9.e.a.a.a(this);
    }

    public void m9() {
        Ha();
        Ia();
    }

    public final void mb() {
        kb();
        ((LiveRootView) J9(R.id.mLiveRoot)).post(new Runnable() { // from class: p7.p1
            @Override // java.lang.Runnable
            public final void run() {
                s1.nb(this.a);
            }
        });
    }

    @Override // s7.g.a
    public void p5() {
        j7.e eVar = (j7.e) v9();
        if (eVar != null) {
            eVar.T1(this.D0);
        }
        Ya(1, 10000L);
    }

    public final void qb() {
        if (!ta()) {
            Ca();
            return;
        }
        if (!this.C0.B7()) {
            if (g7.f.a.D()) {
                return;
            }
            Ya(2, 15000L);
            kb();
            this.C0.gb();
            if (!this.R0) {
                lb();
                return;
            }
            return;
        }
        Qa(2);
        za();
    }

    public void x() {
        Xa();
    }

    public final void yb() {
        kb();
        ((LiveRootView) J9(R.id.mLiveRoot)).post(new Runnable() { // from class: p7.q1
            @Override // java.lang.Runnable
            public final void run() {
                s1.zb(this.a);
            }
        });
    }
}
