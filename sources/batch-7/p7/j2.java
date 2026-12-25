package p7;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.R;
import com.live.ui.activity.MatchDetailActivity;
import com.live.view.player.LivePlayerController;
import com.titan.ranger.Status;
import com.titan.ranger.bean.Program;
import com.titans.bean.AudioTrack;
import core.request.result.Channel;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l7.v3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j2 extends g9.d<j7.o> implements j7.p, com.live.view.e, ec.a {
    public static final a K0 = new a(null);
    private s7.q C0;
    private int D0;
    private boolean E0;
    private boolean G0;
    private ia.w0 H0;
    public Map<Integer, View> J0 = new LinkedHashMap();
    private final String y0 = "MatchPlayFragment";
    private String z0 = "";
    private final td.f A0 = td.g.a(new e());
    private b B0 = new b(this);
    private boolean F0 = true;
    private d I0 = new d();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final j2 a(String str) {
            kotlin.jvm.internal.k.f(str, "channelCode");
            j2 j2Var = new j2();
            Bundle bundle = new Bundle();
            bundle.putString("match_channel_code", str);
            j2Var.T8(bundle);
            return j2Var;
        }
    }

    public static final class b extends Handler {
        private final WeakReference<j2> a;

        public b(j2 j2Var) {
            kotlin.jvm.internal.k.f(j2Var, "frag");
            this.a = new WeakReference<>(j2Var);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            kotlin.jvm.internal.k.f(message, "msg");
            j2 j2Var = this.a.get();
            if (j2Var != null && message.what == 1) {
                j2Var.Q9();
            }
        }
    }

    public static final class c implements s7.q.a {
        c() {
        }

        @Override // s7.q.a
        public void N() {
            j2.this.T9(1, 10000L);
        }

        @Override // s7.q.a
        public void a() {
            j2.this.Q9();
        }

        @Override // s7.q.a
        public void c0(int i) {
            j2.this.O9().setAspectRatio(i);
            j2.this.T9(1, 10000L);
        }
    }

    public static final class d implements ca.z0.a {

        public static final class a implements ia.w0.a {
            final /* synthetic */ j2 a;

            a(j2 j2Var) {
                this.a = j2Var;
            }

            public void a(int i, KeyEvent keyEvent) {
                kotlin.jvm.internal.k.f(keyEvent, "event");
                this.a.onKeyDown(i, keyEvent);
            }
        }

        public void a(int i, KeyEvent keyEvent) {
            kotlin.jvm.internal.k.f(keyEvent, "event");
        }

        d() {
        }

        public void b(boolean z, boolean z2, String str) {
            ia.w0 w0Var;
            kotlin.jvm.internal.k.f(str, "errCode");
            if (z2 || j2.this.O9().getVisibility() != 0 || j2.this.O9().s()) {
                return;
            }
            if (z) {
                ca.o1 o1Var = ca.o1.a;
                Context contextG6 = j2.this.G6();
                kotlin.jvm.internal.k.c(contextG6);
                Context contextG7 = j2.this.G6();
                kotlin.jvm.internal.k.c(contextG7);
                String string = contextG7.getString(R.string.nd_stable_connect);
                kotlin.jvm.internal.k.e(string, "context!!.getString(R.string.nd_stable_connect)");
                ca.o1.f(o1Var, contextG6, string, 1, 0, 8, null);
                return;
            }
            if (j2.this.H0 == null) {
                j2 j2Var = j2.this;
                Context contextG8 = j2.this.G6();
                kotlin.jvm.internal.k.c(contextG8);
                j2Var.H0 = new ia.w0(contextG8, true);
                ia.w0 w0Var2 = j2.this.H0;
                if (w0Var2 != null) {
                    w0Var2.e(new a(j2.this));
                }
            }
            ia.w0 w0Var3 = j2.this.H0;
            if (!((w0Var3 == null || w0Var3.isShowing()) ? false : true) || (w0Var = j2.this.H0) == null) {
                return;
            }
            w0Var.show();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<hc.f> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final hc.f invoke() {
            Context contextK8 = j2.this.K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            hc.f fVar = new hc.f(contextK8);
            fVar.setPlayerListener(j2.this);
            return fVar;
        }
    }

    private final void R9() {
        V9(false);
        O9().B();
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
        Map<Integer, View> map = this.J0;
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

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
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
        this.J0.clear();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N9(j2 j2Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(j2Var, "this$0");
        if (!j2Var.E0) {
            return false;
        }
        if (i != 4) {
            if (i != 82) {
                switch (i) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        return true;
                }
            }
            if (keyEvent.getAction() == 0) {
                j2Var.i5();
            }
        } else if (keyEvent.getAction() == 0) {
            androidx.fragment.app.e eVarZ6 = j2Var.z6();
            MatchDetailActivity matchDetailActivity = eVarZ6 instanceof MatchDetailActivity ? (MatchDetailActivity) eVarZ6 : null;
            if (matchDetailActivity != null) {
                matchDetailActivity.C6();
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final hc.f O9() {
        return (hc.f) this.A0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q9() {
        s7.q qVar = this.C0;
        if (qVar != null) {
            qVar.setVisibility(8);
        }
        Y9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T9(int i, long j) {
        this.B0.removeMessages(i);
        this.B0.sendEmptyMessageDelayed(i, j);
    }

    private final void U9() {
        if (!this.E0) {
            O9().setAspectRatio(ca.g1.a.c(0));
        } else {
            this.D0 = ((Number) ca.l1.b.d().f("play_ratio", 0)).intValue();
            O9().setAspectRatio(ca.g1.a.c(this.D0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W9(j2 j2Var, int i) {
        kotlin.jvm.internal.k.f(j2Var, "this$0");
        ca.x xVar = ca.x.a;
        Context contextK8 = j2Var.K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        String strE = xVar.e(contextK8, i);
        int i2 = R.id.mLayoutError;
        if (((RelativeLayout) j2Var.G9(i2)) == null || TextUtils.isEmpty(strE)) {
            return;
        }
        ((RelativeLayout) j2Var.G9(i2)).setVisibility(0);
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) j2Var.G9(R.id.mTextAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string = j2Var.K8().getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string, "requireContext().getStri…ing.error_dialog_account)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = (TextView) j2Var.G9(R.id.mTextVersion);
        String string2 = j2Var.K8().getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string2, "requireContext().getStri…ing.error_dialog_version)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{m2.c.m(j2Var.G6())}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView2.setText(str2);
        ((TextView) j2Var.G9(R.id.mTextError)).setText(strE);
    }

    private final void Y9() {
        int i = R.id.flContainer;
        ((FrameLayout) G9(i)).setFocusable(true);
        ((FrameLayout) G9(i)).requestFocus();
    }

    public void J(Program program, String str) {
        hc.f fVarO9;
        kotlin.jvm.internal.k.f(program, "program");
        kotlin.jvm.internal.k.f(str, "channelCode");
        if (!this.F0 || (fVarO9 = O9()) == null) {
            return;
        }
        fVarO9.A(program, str, program.getBuss());
    }

    public final void M9() {
        if (this.C0 != null || G6() == null) {
            return;
        }
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        s7.q qVar = new s7.q(contextK8);
        this.C0 = qVar;
        qVar.setOnBottomMenuListener(new c());
        ((FrameLayout) G9(R.id.flContainer)).addView(this.C0, 1, new FrameLayout.LayoutParams(-1, -1));
    }

    public void O7() {
        ia.w0 w0Var;
        this.B0.removeCallbacksAndMessages(null);
        O9().B();
        ca.z0.a.x(true);
        ia.w0 w0Var2 = this.H0;
        if ((w0Var2 != null && w0Var2.isShowing()) && (w0Var = this.H0) != null) {
            w0Var.dismiss();
        }
        this.H0 = null;
        super.O7();
    }

    /* JADX INFO: renamed from: P9, reason: from bridge method before code generation */
    public j7.o w9() {
        return new v3(this, this);
    }

    public void V9(boolean z) {
        ((LivePlayerController) G9(R.id.mPlayerController)).g(z);
    }

    public void e6(boolean z) {
        this.E0 = z;
        if (n9()) {
            if (this.E0) {
                Y9();
                i5();
            }
            U9();
        }
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        ((j7.o) u9()).C1(this.z0);
        e6(this.E0);
    }

    public boolean v9() {
        return this.G0;
    }

    public void y(final int i) {
        this.B0.post(new Runnable() { // from class: p7.h2
            @Override // java.lang.Runnable
            public final void run() {
                j2.W9(this.a, i);
            }
        });
    }

    public int y9() {
        return R.layout.fragment_matchplay;
    }

    private final void S9() {
        Channel channelI;
        if (z9() && (channelI = ((j7.o) u9()).I()) != null) {
            ((j7.o) u9()).C1(channelI.getChannelCode());
        }
    }

    private final void X9() {
        ((j7.o) u9()).i(this.C0);
        T9(1, 10000L);
    }

    public void Z7() {
        super.Z7();
    }

    public void e8() {
        super.e8();
        if (!this.F0 && !O9().s()) {
            S9();
        }
        this.F0 = true;
    }

    public void h8() {
        super.h8();
        this.F0 = false;
        R9();
    }

    public void i5() {
        Channel channelI = ((j7.o) u9()).I();
        if (this.E0 && channelI != null) {
            M9();
            s7.q qVar = this.C0;
            if (qVar != null) {
                qVar.setVisibility(0);
            }
            X9();
        }
    }

    public void l9() {
        String string;
        Bundle bundleE6 = E6();
        if (bundleE6 != null) {
            string = bundleE6.getString("match_channel_code");
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        this.z0 = string;
        hc.f fVarO9 = O9();
        fVarO9.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        int i = R.id.flContainer;
        ((FrameLayout) G9(i)).addView(fVarO9, 0);
        V9(true);
        ((FrameLayout) G9(i)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.i2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return j2.N9(this.a, view, i2, keyEvent);
            }
        });
    }
}
