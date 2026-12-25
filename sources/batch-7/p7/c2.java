package p7;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.live.R;
import com.live.ui.activity.MatchDetailActivity;
import com.live.view.InterceptKeyView;
import com.module.event.LoginSuccessRequestDataEvent;
import com.titan.ranger.Status;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.bean.AudioTrack;
import com.titans.entity.RangerPlayTag;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import core.request.result.LoginResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l7.j3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c2 extends g9.d<j7.i> implements j7.j, InterceptKeyView.a, com.live.view.e, ec.a {
    private static Channel Q0;
    private boolean A0;
    private hc.e B0;
    private com.live.view.r C0;
    private ia.w0 D0;
    private int E0;
    private int F0;
    private boolean I0;
    private boolean z0;
    public static final a P0 = new a(null);
    private static ArrayList<EpgProgram> R0 = new ArrayList<>();
    private static final String S0 = "OUT_CHAIN_URL";
    public Map<Integer, View> O0 = new LinkedHashMap();
    private final String y0 = "MatchBackPlayFragment";
    private Handler G0 = new Handler();
    private boolean H0 = true;
    private String J0 = "";
    private String K0 = "0";
    private final e L0 = new e();
    private final f M0 = new f();
    private c N0 = new c();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final c2 b(String str) {
            c2 c2Var = new c2();
            if (str != null) {
                Bundle bundle = new Bundle();
                bundle.putString(c2.S0, str);
                c2Var.T8(bundle);
            }
            return c2Var;
        }

        public final void c(Channel channel) {
            kotlin.jvm.internal.k.f(channel, "backChannel");
            c2.Q0 = channel;
        }

        public final void d(ArrayList<EpgProgram> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "playingEpgs");
            c2.R0.clear();
            if (wa.b.d(arrayList)) {
                return;
            }
            c2.R0.addAll(arrayList);
        }

        public final Channel a() {
            return c2.Q0;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {

        static final class a extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
            final /* synthetic */ c2 e;
            final /* synthetic */ int f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c2 c2Var, int i) {
                super(1);
                this.e = c2Var;
                this.f = i;
            }

            public final void b(boolean z) {
                this.e.F0 = z ? this.f : 0;
                if (this.e.I0) {
                    return;
                }
                ((j7.i) this.e.u9()).v();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b(((Boolean) obj).booleanValue());
                return td.t.a;
            }
        }

        b() {
            super(1);
        }

        public final void b(int i) {
            if (i != 0) {
                ca.d1 d1Var = ca.d1.a;
                androidx.fragment.app.o oVarL8 = c2.this.L8();
                kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
                d1Var.f(oVarL8, i, new a(c2.this, i));
                return;
            }
            c2.this.F0 = 0;
            if (c2.this.I0) {
                return;
            }
            ((j7.i) c2.this.u9()).v();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return td.t.a;
        }
    }

    public static final class c implements ca.z0.a {

        public static final class a implements ia.w0.a {
            final /* synthetic */ c2 a;

            a(c2 c2Var) {
                this.a = c2Var;
            }

            public void a(int i, KeyEvent keyEvent) {
                kotlin.jvm.internal.k.f(keyEvent, "event");
                this.a.onKeyDown(i, keyEvent);
            }
        }

        public void a(int i, KeyEvent keyEvent) {
            kotlin.jvm.internal.k.f(keyEvent, "event");
        }

        c() {
        }

        public void b(boolean z, boolean z2, String str) {
            ia.w0 w0Var;
            kotlin.jvm.internal.k.f(str, "errCode");
            if (z2) {
                return;
            }
            hc.e eVar = c2.this.B0;
            if (eVar != null && eVar.getVisibility() == 0) {
                hc.e eVar2 = c2.this.B0;
                if ((eVar2 == null || eVar2.s()) ? false : true) {
                    if (z) {
                        if (c2.this.G6() != null) {
                            ca.o1 o1Var = ca.o1.a;
                            Context contextG6 = c2.this.G6();
                            kotlin.jvm.internal.k.c(contextG6);
                            Context contextG7 = c2.this.G6();
                            kotlin.jvm.internal.k.c(contextG7);
                            String string = contextG7.getString(R.string.nd_stable_connect);
                            kotlin.jvm.internal.k.e(string, "context!!.getString(R.string.nd_stable_connect)");
                            ca.o1.f(o1Var, contextG6, string, 1, 0, 8, null);
                            return;
                        }
                        return;
                    }
                    if (c2.this.D0 == null) {
                        c2 c2Var = c2.this;
                        Context contextG8 = c2.this.G6();
                        kotlin.jvm.internal.k.c(contextG8);
                        c2Var.D0 = new ia.w0(contextG8, true);
                        ia.w0 w0Var2 = c2.this.D0;
                        if (w0Var2 != null) {
                            w0Var2.e(new a(c2.this));
                        }
                    }
                    ia.w0 w0Var3 = c2.this.D0;
                    if (!((w0Var3 == null || w0Var3.isShowing()) ? false : true) || (w0Var = c2.this.D0) == null) {
                        return;
                    }
                    w0Var.show();
                }
            }
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<td.t> {
        d() {
            super(0);
        }

        public final void b() {
            c2.this.ea();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    public static final class e implements com.live.view.r.a {
        e() {
        }

        public void a() {
            com.live.view.r rVar = c2.this.C0;
            if (rVar != null) {
                rVar.setStatus(6);
            }
        }

        public void b() {
            com.live.view.r rVar = c2.this.C0;
            if (rVar != null) {
                rVar.setStatus(7);
            }
        }

        public void c(int i) {
            hc.e eVar;
            hc.e eVar2 = c2.this.B0;
            if (eVar2 != null) {
                long j = i;
                hc.e eVar3 = c2.this.B0;
                if (j >= (eVar3 != null ? eVar3.getDuration() : 0L)) {
                    j -= (long) 1000;
                }
                eVar2.w(j);
            }
            hc.e eVar4 = c2.this.B0;
            boolean z = false;
            if (eVar4 != null && !eVar4.s()) {
                z = true;
            }
            if (!z || (eVar = c2.this.B0) == null) {
                return;
            }
            eVar.v();
        }
    }

    public static final class f implements com.live.view.r.b {
        public void j0(int i) {
        }

        f() {
        }

        public void W(int i) {
            int iC = ca.g1.a.c(i);
            hc.e eVar = c2.this.B0;
            if (eVar != null) {
                eVar.setAspectRatio(iC);
            }
            ca.l1.b.d().h("play_ratio", Integer.valueOf(i));
        }

        public void t0(int i) {
            if (i == 0) {
                com.live.view.r rVar = c2.this.C0;
                String programTitle = rVar != null ? rVar.getProgramTitle() : null;
                if (wa.b.f(programTitle) || c2.this.I0) {
                    m9.c0.a aVar = m9.c0.M0;
                    if (programTitle == null) {
                        programTitle = "";
                    }
                    m9.c0 c0VarB = aVar.b("back", programTitle);
                    androidx.fragment.app.o oVarO6 = c2.this.O6();
                    kotlin.jvm.internal.k.c(oVarO6);
                    c0VarB.B9(oVarO6, "FeedbackDialog");
                }
            }
        }
    }

    public static final class g implements m9.t0.a {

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

        g() {
        }

        public void a(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
            eb.e0.a.l0(null);
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarF6 = c2.this.F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                aa.a.a.a(aVar, oVarF6, true, null, a.e, 4, null);
            }
        }
    }

    public void B2() {
    }

    public void C2() {
    }

    public void F5() {
    }

    public void G5(long j) {
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.O0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public void I0() {
    }

    public void P3(long j) {
    }

    public xb.d P5(List<AudioTrack> list) {
        kotlin.jvm.internal.k.f(list, "audioTrackList");
        return null;
    }

    public void Q1() {
    }

    public void S() {
    }

    public void V1(int i) {
    }

    public void W0(long j) {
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

    public void j4() {
    }

    public void k(String str, String str2, long j) {
        kotlin.jvm.internal.k.f(str, "adName");
        kotlin.jvm.internal.k.f(str2, "path");
    }

    public boolean k1() {
        return false;
    }

    public void k4() {
    }

    public void k9() {
        this.O0.clear();
    }

    protected void o9() {
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        return false;
    }

    public void r2() {
    }

    public void s3(long j) {
    }

    public void t6() {
    }

    public void u4() {
    }

    public void z1() {
    }

    private final void S9() {
        ((j7.i) u9()).q(this.I0 ? m2.j.a(this.J0) : R0.get(this.E0).getContentId(), new b());
    }

    private final void U9() {
        if (this.C0 == null) {
            this.C0 = new com.live.view.r(G6());
            ((InterceptKeyView) G9(R.id.flContainer)).addView(this.C0, 1);
            com.live.view.r rVar = this.C0;
            if (rVar != null) {
                rVar.r();
            }
            com.live.view.r rVar2 = this.C0;
            if (rVar2 != null) {
                rVar2.x();
            }
            com.live.view.r rVar3 = this.C0;
            if (rVar3 != null) {
                rVar3.v();
            }
            com.live.view.r rVar4 = this.C0;
            if (rVar4 != null) {
                rVar4.setPauseAdType("");
            }
        }
        com.live.view.r rVar5 = this.C0;
        if (rVar5 != null) {
            rVar5.setStatus(0);
        }
        com.live.view.r rVar6 = this.C0;
        if (rVar6 != null) {
            rVar6.setOnSeekBarSeekListener(this.L0);
        }
        com.live.view.r rVar7 = this.C0;
        if (rVar7 != null) {
            rVar7.setOnSettingFunctionListener(this.M0);
        }
        com.live.view.r rVar8 = this.C0;
        if (rVar8 != null) {
            rVar8.setAutoHideListener(new d());
        }
    }

    private final void V9() {
        if (this.B0 != null || G6() == null) {
            return;
        }
        hc.e eVar = new hc.e(K8());
        this.B0 = eVar;
        kotlin.jvm.internal.k.c(eVar);
        eVar.setLayoutParams(new AutoFrameLayout.a(-1, -1, 17));
        ((InterceptKeyView) G9(R.id.flContainer)).addView(this.B0, 0);
        hc.e eVar2 = this.B0;
        kotlin.jvm.internal.k.c(eVar2);
        eVar2.setPlayerListener(this);
    }

    private final void W9() {
        hc.e eVar = this.B0;
        if (eVar != null) {
            eVar.v();
        }
    }

    private final void Y9() {
        if (!this.A0) {
            hc.e eVar = this.B0;
            if (eVar != null) {
                eVar.setAspectRatio(ca.g1.a.c(0));
                return;
            }
            return;
        }
        int iIntValue = ((Number) ca.l1.b.d().f("play_ratio", 0)).intValue();
        hc.e eVar2 = this.B0;
        if (eVar2 != null) {
            eVar2.setAspectRatio(ca.g1.a.c(iIntValue));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z9(c2 c2Var, String str, boolean z) {
        String string;
        String string2;
        kotlin.jvm.internal.k.f(c2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$errCode");
        int i = R.id.mLayoutError;
        if (((AutoRelativeLayout) c2Var.G9(i)) == null) {
            return;
        }
        if (kotlin.jvm.internal.k.a("aaa100028", str) || kotlin.jvm.internal.k.a("aaa100027", str)) {
            eb.e0.a.Y(true);
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarF6 = c2Var.F6();
            kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
            Context contextG6 = c2Var.G6();
            String str2 = (contextG6 == null || (string2 = contextG6.getString(com.module.R.string.login_invaild_tips)) == null) ? "" : string2;
            Context contextG7 = c2Var.G6();
            ca.d1.j(d1Var, oVarF6, str2, "", (contextG7 == null || (string = contextG7.getString(com.module.R.string.commmon_confirm_text)) == null) ? "" : string, true, c2Var.new g(), false, null, false, 384, null);
            return;
        }
        if (kotlin.jvm.internal.k.a("aaa100083", str)) {
            eb.e0.a.Y(true);
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarF7 = c2Var.F6();
                kotlin.jvm.internal.k.e(oVarF7, "childFragmentManager");
                aVar.a(oVarF7, null);
                return;
            }
            return;
        }
        if (((AutoRelativeLayout) c2Var.G9(i)).getVisibility() != 0) {
            ((AutoRelativeLayout) c2Var.G9(i)).setVisibility(0);
        }
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) c2Var.G9(R.id.mTextAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string3 = c2Var.K8().getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string3, "requireContext().getStri…ing.error_dialog_account)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str3, "format(format, *args)");
        textView.setText(str3);
        TextView textView2 = (TextView) c2Var.G9(R.id.mTextVersion);
        String string4 = c2Var.K8().getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string4, "requireContext().getStri…ing.error_dialog_version)");
        String str4 = String.format(string4, Arrays.copyOf(new Object[]{m2.c.m(c2Var.G6())}, 1));
        kotlin.jvm.internal.k.e(str4, "format(format, *args)");
        textView2.setText(str4);
        TextView textView3 = (TextView) c2Var.G9(R.id.mTextError);
        ca.x xVar = ca.x.a;
        Context contextK8 = c2Var.K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        textView3.setText(xVar.b(contextK8, str, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(c2 c2Var, int i) {
        kotlin.jvm.internal.k.f(c2Var, "this$0");
        ca.x xVar = ca.x.a;
        Context contextK8 = c2Var.K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        String strE = xVar.e(contextK8, i);
        int i2 = R.id.mLayoutError;
        if (((AutoRelativeLayout) c2Var.G9(i2)) == null || TextUtils.isEmpty(strE)) {
            return;
        }
        ((AutoRelativeLayout) c2Var.G9(i2)).setVisibility(0);
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) c2Var.G9(R.id.mTextAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string = c2Var.K8().getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string, "requireContext().getStri…ing.error_dialog_account)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = (TextView) c2Var.G9(R.id.mTextVersion);
        String string2 = c2Var.K8().getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string2, "requireContext().getStri…ing.error_dialog_version)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{m2.c.m(c2Var.G6())}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView2.setText(str2);
        ((TextView) c2Var.G9(R.id.mTextError)).setText(strE);
    }

    private final void ba() {
        hc.e eVar = this.B0;
        if (eVar != null) {
            eVar.B();
        }
    }

    private final void da() {
        Channel channel;
        if (this.I0 || (channel = Q0) == null) {
            return;
        }
        com.live.view.r rVar = this.C0;
        if (rVar != null) {
            rVar.setChannelIndex("");
        }
        com.live.view.r rVar2 = this.C0;
        if (rVar2 != null) {
            rVar2.setChannelName(channel.getName());
        }
        com.live.view.r rVar3 = this.C0;
        if (rVar3 != null) {
            rVar3.setChannelIcon(ca.q0.a.i(channel.getPosterList(), ca.q0.a.d));
        }
        com.live.view.r rVar4 = this.C0;
        if (rVar4 != null) {
            rVar4.setTimeRange(R0.get(this.E0).getStart() + '-' + R0.get(this.E0).getStop());
        }
        com.live.view.r rVar5 = this.C0;
        if (rVar5 != null) {
            rVar5.M("", "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ea() {
        int i = R.id.flContainer;
        ((InterceptKeyView) G9(i)).setFocusable(true);
        ((InterceptKeyView) G9(i)).requestFocus();
    }

    public void I2(String str, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.G0.post(new b2(this, str, z));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:125:0x0119 */
    /* JADX WARN: Code duplicated, block: B:127:0x011f */
    /* JADX WARN: Code duplicated, block: B:132:0x012b */
    /* JADX WARN: Code duplicated, block: B:134:0x012e */
    /* JADX WARN: Code duplicated, block: B:136:0x0132 */
    /* JADX WARN: Code duplicated, block: B:138:0x0136 */
    /* JADX WARN: Code duplicated, block: B:143:0x0142 */
    /* JADX WARN: Code duplicated, block: B:145:0x0145 */
    /* JADX WARN: Code duplicated, block: B:150:0x0152 */
    /* JADX WARN: Code duplicated, block: B:152:0x0155 */
    /* JADX WARN: Code duplicated, block: B:157:0x0161 */
    /* JADX WARN: Code duplicated, block: B:159:0x0164 */
    /* JADX WARN: Code duplicated, block: B:164:0x0170 */
    /* JADX WARN: Code duplicated, block: B:166:0x0173 */
    /* JADX WARN: Code duplicated, block: B:171:0x0181 */
    /* JADX WARN: Code duplicated, block: B:173:0x0184 */
    /* JADX WARN: Code duplicated, block: B:178:0x0191 */
    /* JADX WARN: Code duplicated, block: B:180:0x0194 */
    /* JADX WARN: Code duplicated, block: B:185:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:187:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:192:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:195:0x01b5 */
    /* JADX WARN: Code duplicated, block: B:200:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:202:0x01c4 */
    /* JADX WARN: Code duplicated, block: B:208:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:210:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:213:0x01dc */
    /* JADX WARN: Code duplicated, block: B:214:0x01e1 */
    /* JADX WARN: Code duplicated, block: B:216:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:219:0x01ec */
    public boolean M1(KeyEvent keyEvent, boolean z) {
        com.live.view.r rVar;
        boolean z2;
        com.live.view.r rVar2;
        boolean z3;
        com.live.view.r rVar3;
        boolean z4;
        com.live.view.r rVar4;
        boolean z5;
        com.live.view.r rVar5;
        boolean z6;
        com.live.view.r rVar6;
        boolean z7;
        com.live.view.r rVar7;
        boolean z8;
        com.live.view.r rVar8;
        boolean z9;
        com.live.view.r rVar9;
        boolean z10;
        com.live.view.r rVar10;
        boolean z11;
        hc.e eVar;
        com.live.view.r rVar11;
        hc.e eVar2;
        hc.e eVar3;
        com.live.view.r rVar12;
        com.live.view.r rVar13;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        boolean z12 = false;
        if (!this.A0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        hc.e eVar4 = this.B0;
        if ((eVar4 == null || eVar4.s()) ? false : true) {
            com.live.view.r rVar14 = this.C0;
            if (rVar14 != null && rVar14.B()) {
                if (keyCode == 7) {
                    com.live.view.r rVar15 = this.C0;
                    if (rVar15 != null) {
                        rVar15.p();
                    }
                    return true;
                }
                if (keyCode == 20) {
                    com.live.view.r rVar16 = this.C0;
                    if (rVar16 != null) {
                        rVar16.setAdVisible(false);
                    }
                    return true;
                }
                if (keyCode == 23 || keyCode == 66) {
                    hc.e eVar5 = this.B0;
                    if (eVar5 != null) {
                        eVar5.v();
                    }
                    com.live.view.r rVar17 = this.C0;
                    if (rVar17 != null) {
                        rVar17.setStatus(3);
                    }
                    return true;
                }
            }
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                if (keyEvent.getRepeatCount() != 0) {
                    return false;
                }
                com.live.view.r rVar18 = this.C0;
                if (rVar18 != null && rVar18.D()) {
                    ea();
                    com.live.view.r rVar19 = this.C0;
                    if (rVar19 != null) {
                        rVar19.s();
                    }
                } else {
                    com.live.view.r rVar20 = this.C0;
                    if (rVar20 != null && rVar20.E()) {
                        ea();
                        com.live.view.r rVar21 = this.C0;
                        if (rVar21 != null) {
                            rVar21.setSettingVisibility(false);
                        }
                    } else {
                        androidx.fragment.app.e eVarZ6 = z6();
                        MatchDetailActivity matchDetailActivity = eVarZ6 instanceof MatchDetailActivity ? (MatchDetailActivity) eVarZ6 : null;
                        if (matchDetailActivity != null) {
                            matchDetailActivity.C6();
                        }
                    }
                }
                return true;
            }
            if (keyCode != 66) {
                if (keyCode != 82) {
                    switch (keyCode) {
                        case 20:
                            com.live.view.r rVar22 = this.C0;
                            if (rVar22 != null && rVar22.E()) {
                                com.live.view.r rVar23 = this.C0;
                                if (rVar23 != null) {
                                    rVar23.J();
                                }
                                com.live.view.r rVar24 = this.C0;
                                if (rVar24 == null) {
                                    return false;
                                }
                                rVar24.L();
                                return false;
                            }
                            com.live.view.r rVar25 = this.C0;
                            if (!((rVar25 == null || rVar25.E()) ? false : true)) {
                                return false;
                            }
                            ea();
                            com.live.view.r rVar26 = this.C0;
                            if (rVar26 != null) {
                                rVar26.setSettingVisibility(true);
                            }
                            return true;
                        case 21:
                        case 22:
                            com.live.view.r rVar27 = this.C0;
                            if (rVar27 != null && rVar27.E()) {
                                com.live.view.r rVar28 = this.C0;
                                if (rVar28 != null) {
                                    rVar28.J();
                                }
                                return false;
                            }
                            com.live.view.r rVar29 = this.C0;
                            if ((rVar29 == null || rVar29.D()) ? false : true) {
                                com.live.view.r rVar30 = this.C0;
                                if (rVar30 != null) {
                                    rVar30.O();
                                }
                                return true;
                            }
                            break;
                        case 23:
                            if (keyEvent.getRepeatCount() == 0) {
                                rVar = this.C0;
                                if (rVar == null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    rVar13 = this.C0;
                                    if (rVar13 != null) {
                                        rVar13.J();
                                    }
                                    return false;
                                }
                                rVar2 = this.C0;
                                if (rVar2 == null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (!z3) {
                                    rVar3 = this.C0;
                                    if (rVar3 == null) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        rVar4 = this.C0;
                                        if (rVar4 == null) {
                                            z5 = false;
                                        } else {
                                            z5 = false;
                                        }
                                        if (!z5) {
                                            rVar5 = this.C0;
                                            if (rVar5 == null) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            if (!z6) {
                                                rVar6 = this.C0;
                                                if (rVar6 == null) {
                                                    z7 = false;
                                                } else {
                                                    z7 = false;
                                                }
                                                if (!z7) {
                                                    rVar7 = this.C0;
                                                    if (rVar7 == null) {
                                                        z8 = false;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    if (!z8) {
                                                        rVar8 = this.C0;
                                                        if (rVar8 == null) {
                                                            z9 = false;
                                                        } else {
                                                            z9 = false;
                                                        }
                                                        if (!z9) {
                                                            rVar9 = this.C0;
                                                            if (rVar9 == null) {
                                                                z10 = false;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            if (!z10) {
                                                                rVar10 = this.C0;
                                                                if (rVar10 == null) {
                                                                    z11 = false;
                                                                } else {
                                                                    z11 = false;
                                                                }
                                                                if (z11) {
                                                                    eVar = this.B0;
                                                                    if (eVar != null) {
                                                                        eVar.v();
                                                                    }
                                                                    rVar11 = this.C0;
                                                                    if (rVar11 != null) {
                                                                        rVar11.setStatus(3);
                                                                    }
                                                                } else {
                                                                    eVar2 = this.B0;
                                                                    if (eVar2 != null) {
                                                                        z12 = true;
                                                                    }
                                                                    if (z12) {
                                                                        eVar3 = this.B0;
                                                                        if (eVar3 != null) {
                                                                            eVar3.u();
                                                                        }
                                                                        rVar12 = this.C0;
                                                                        if (rVar12 != null) {
                                                                            rVar12.setStatus(2);
                                                                        }
                                                                    } else {
                                                                        eVar = this.B0;
                                                                        if (eVar != null) {
                                                                            eVar.v();
                                                                        }
                                                                        rVar11 = this.C0;
                                                                        if (rVar11 != null) {
                                                                            rVar11.setStatus(3);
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
                            break;
                    }
                }
                com.live.view.r rVar31 = this.C0;
                if (rVar31 != null && rVar31.E()) {
                    com.live.view.r rVar32 = this.C0;
                    if (rVar32 != null) {
                        rVar32.J();
                    }
                    com.live.view.r rVar33 = this.C0;
                    if (rVar33 == null) {
                        return false;
                    }
                    rVar33.L();
                    return false;
                }
                com.live.view.r rVar34 = this.C0;
                if (rVar34 != null && rVar34.D()) {
                    z12 = true;
                }
                if (z12) {
                    ea();
                    com.live.view.r rVar35 = this.C0;
                    if (rVar35 != null) {
                        rVar35.s();
                    }
                } else {
                    com.live.view.r rVar36 = this.C0;
                    if (rVar36 != null) {
                        rVar36.O();
                    }
                }
                return true;
            }
            if (keyEvent.getRepeatCount() == 0) {
                rVar = this.C0;
                if (rVar == null && rVar.E()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    rVar13 = this.C0;
                    if (rVar13 != null) {
                        rVar13.J();
                    }
                    return false;
                }
                rVar2 = this.C0;
                if (rVar2 == null && rVar2.getState() == 7) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    rVar3 = this.C0;
                    if (rVar3 == null && rVar3.getState() == 6) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        rVar4 = this.C0;
                        if (rVar4 == null && rVar4.getState() == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                            rVar5 = this.C0;
                            if (rVar5 == null && rVar5.getState() == 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (!z6) {
                                rVar6 = this.C0;
                                if (rVar6 == null && rVar6.getState() == 9) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (!z7) {
                                    rVar7 = this.C0;
                                    if (rVar7 == null && rVar7.getState() == -1) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z8) {
                                        rVar8 = this.C0;
                                        if (rVar8 == null && rVar8.getState() == -3) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (!z9) {
                                            rVar9 = this.C0;
                                            if (rVar9 == null && rVar9.getState() == -2) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (!z10) {
                                                rVar10 = this.C0;
                                                if (rVar10 == null && rVar10.getState() == 1) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    eVar = this.B0;
                                                    if (eVar != null) {
                                                        eVar.v();
                                                    }
                                                    rVar11 = this.C0;
                                                    if (rVar11 != null) {
                                                        rVar11.setStatus(3);
                                                    }
                                                } else {
                                                    eVar2 = this.B0;
                                                    if (eVar2 != null && eVar2.s()) {
                                                        z12 = true;
                                                    }
                                                    if (z12) {
                                                        eVar3 = this.B0;
                                                        if (eVar3 != null) {
                                                            eVar3.u();
                                                        }
                                                        rVar12 = this.C0;
                                                        if (rVar12 != null) {
                                                            rVar12.setStatus(2);
                                                        }
                                                    } else {
                                                        eVar = this.B0;
                                                        if (eVar != null) {
                                                            eVar.v();
                                                        }
                                                        rVar11 = this.C0;
                                                        if (rVar11 != null) {
                                                            rVar11.setStatus(3);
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
        }
        return false;
    }

    public void O() {
        com.live.view.r rVar;
        com.live.view.r rVar2 = this.C0;
        boolean z = false;
        if (rVar2 != null && !rVar2.D()) {
            z = true;
        }
        if (z && this.A0 && (rVar = this.C0) != null) {
            rVar.O();
        }
    }

    public void Q7() {
        ia.w0 w0Var;
        this.G0.removeCallbacksAndMessages(null);
        hc.e eVar = this.B0;
        if (eVar != null) {
            eVar.B();
        }
        ca.z0.a.x(true);
        ia.w0 w0Var2 = this.D0;
        if ((w0Var2 != null && w0Var2.isShowing()) && (w0Var = this.D0) != null) {
            w0Var.dismiss();
        }
        this.D0 = null;
        super.Q7();
        k9();
    }

    /* JADX INFO: renamed from: T9, reason: from bridge method before code generation */
    public j7.i w9() {
        return new j3(this, this);
    }

    public final void X9() {
        hc.e eVar = this.B0;
        Integer numValueOf = eVar != null ? Integer.valueOf((int) eVar.getCurrentProgress()) : null;
        String strA = this.I0 ? m2.j.a(this.J0) : R0.get(this.E0).getContentId();
        if (numValueOf == null || numValueOf.intValue() <= 1000 || strA == null) {
            return;
        }
        this.F0 = numValueOf.intValue();
        ((j7.i) u9()).g(strA, numValueOf.intValue());
    }

    public void d4() {
        ia.w0 w0Var;
        AutoRelativeLayout autoRelativeLayout;
        int i = R.id.mLayoutError;
        AutoRelativeLayout autoRelativeLayout2 = (AutoRelativeLayout) G9(i);
        if ((autoRelativeLayout2 != null && autoRelativeLayout2.getVisibility() == 0) && (autoRelativeLayout = (AutoRelativeLayout) G9(i)) != null) {
            autoRelativeLayout.setVisibility(8);
        }
        ca.z0.y(ca.z0.a, false, 1, null);
        ia.w0 w0Var2 = this.D0;
        if (!(w0Var2 != null && w0Var2.isShowing()) || (w0Var = this.D0) == null) {
            return;
        }
        w0Var.dismiss();
    }

    public void e6(boolean z) {
        this.A0 = z;
        if (n9()) {
            if (this.A0) {
                com.live.view.r rVar = this.C0;
                if (rVar != null) {
                    rVar.O();
                }
                com.live.view.r rVar2 = this.C0;
                boolean z2 = false;
                if (rVar2 != null && rVar2.C()) {
                    z2 = true;
                }
                if (!z2) {
                    ea();
                }
            }
            Y9();
        }
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        ca();
    }

    public void n3(List<Media> list) {
        String contentId;
        String programName;
        kotlin.jvm.internal.k.f(list, "mediaList");
        if (z4() != null) {
            EpgProgram epgProgramZ4 = z4();
            if (epgProgramZ4 == null || (contentId = epgProgramZ4.getContentId()) == null) {
                contentId = "";
            }
            Program program = new Program(contentId, RangerPlayTag.RECORD.getValue(), (epgProgramZ4 == null || (programName = epgProgramZ4.getProgramName()) == null) ? "" : programName, "-1", "match", "user", list, list.get(0).getName(), this.F0);
            hc.e eVar = this.B0;
            if (eVar != null) {
                eVar.A(program, program.getName(), program.getBuss());
            }
        }
    }

    public boolean v9() {
        return this.z0;
    }

    public void y(int i) {
        this.G0.post(new a2(this, i));
    }

    public int y9() {
        return R.layout.fragment_matchbackplay;
    }

    public EpgProgram z4() {
        if (R0.size() <= 0 || this.E0 >= R0.size()) {
            return null;
        }
        return R0.get(this.E0);
    }

    public void Z7() {
        super.Z7();
    }

    public final void ca() {
        X9();
        this.E0 = 0;
        d4();
        U9();
        da();
        S9();
    }

    public void e8() {
        super.e8();
        if (!this.H0) {
            hc.e eVar = this.B0;
            boolean z = false;
            if (eVar != null && eVar.s()) {
                z = true;
            }
            if (!z) {
                W9();
            }
            this.H0 = true;
        }
    }

    public void h8() {
        super.h8();
        X9();
        this.H0 = false;
        ba();
    }

    public void l9() {
        String string;
        Bundle bundleE6 = E6();
        if (bundleE6 != null) {
            string = bundleE6.getString(S0);
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        this.J0 = string;
        this.I0 = wa.b.f(string);
        this.E0 = 0;
        V9();
        e6(this.A0);
        ((InterceptKeyView) G9(R.id.flContainer)).setOnInterceptKeyEventListener(this);
    }
}
