package s8;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import ca.s1;
import com.mine.R;
import com.module.event.UpdateRestrictStateEvent;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.UserInfo;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends s8.c<m8.g> implements m8.h {
    private boolean B0;
    private boolean C0;
    public Map<Integer, View> D0 = new LinkedHashMap();

    public static final class a extends f9.a {
        a() {
        }

        public void c(View view) {
            if (!g.this.B0 && wa.b.c(j9.e.a.b())) {
                s1.h(g.this.G6(), g.this.g7(R.string.cr_switch_to_set_pwd_toast_tips), new int[0]);
            } else {
                g gVar = g.this;
                gVar.W9(!gVar.B0);
            }
        }
    }

    public static final class b implements View.OnClickListener {

        public static final class a implements i9.e.a {
            final /* synthetic */ g a;

            public void a3() {
            }

            public void f2() {
            }

            /* JADX INFO: renamed from: s8.g$b$a$a, reason: collision with other inner class name */
            static final class C0018a extends kotlin.jvm.internal.l implements ee.a<td.t> {
                public static final C0018a e = new C0018a();

                C0018a() {
                    super(0);
                }

                public final void b() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    b();
                    return td.t.a;
                }
            }

            a(g gVar) {
                this.a = gVar;
            }

            public void m0() {
                eb.e0 e0Var = eb.e0.a;
                UserInfo userInfoX = e0Var.x();
                if (userInfoX != null) {
                    userInfoX.setRestrictedStatus("1");
                }
                g gVar = this.a;
                UserInfo userInfoX2 = e0Var.x();
                gVar.W9(kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getRestrictedStatus() : null, "1"));
                ca.d1 d1Var = ca.d1.a;
                androidx.fragment.app.o oVarO6 = this.a.O6();
                kotlin.jvm.internal.k.c(oVarO6);
                d1Var.g(oVarO6, true, false, C0018a.e);
            }

            public void s2() {
                this.a.V9();
                j9.d.b bVar = j9.d.d;
                Context contextG6 = this.a.G6();
                kotlin.jvm.internal.k.c(contextG6);
                Context contextG7 = this.a.G6();
                kotlin.jvm.internal.k.c(contextG7);
                String string = contextG7.getString(R.string.pwd_set_suc);
                kotlin.jvm.internal.k.e(string, "context!!.getString(R.string.pwd_set_suc)");
                j9.d.b.f(bVar, contextG6, string, false, 4, null);
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TextView textView = (TextView) g.this.Q9(R.id.mTvChangeCrPwd);
            if (!kotlin.jvm.internal.k.a(textView != null ? textView.getText() : null, g.this.a7().getString(R.string.cr_switch_change_parent_control_pwd))) {
                j9.d dVarA = j9.d.d.a();
                androidx.fragment.app.o oVarO6 = g.this.O6();
                kotlin.jvm.internal.k.c(oVarO6);
                j9.d.p(dVarA, oVarO6, new a(g.this), false, false, 4, null);
                return;
            }
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarF6 = g.this.F6();
            kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
            Context contextG6 = g.this.G6();
            kotlin.jvm.internal.k.c(contextG6);
            d1Var.h(oVarF6, contextG6);
        }
    }

    public static final class c implements View.OnClickListener {

        public static final class a implements i9.d.a {
            final /* synthetic */ g a;

            public void m0() {
            }

            public void n0() {
            }

            public void x() {
            }

            a(g gVar) {
                this.a = gVar;
            }

            public void cancel() {
                this.a.V9();
            }
        }

        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserInfo userInfoX = eb.e0.a.x();
            if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getHasPwd() : null, "0")) {
                m9.h hVar = new m9.h();
                hVar.M9(new a(g.this));
                androidx.fragment.app.o oVarO6 = g.this.O6();
                kotlin.jvm.internal.k.c(oVarO6);
                hVar.B9(oVarO6, "CheckLoginPwdDialog");
                return;
            }
            if (m2.n.a.c()) {
                j9.d.b bVar = j9.d.d;
                Context contextG6 = g.this.G6();
                kotlin.jvm.internal.k.c(contextG6);
                Context contextG7 = g.this.G6();
                kotlin.jvm.internal.k.c(contextG7);
                String string = contextG7.getString(com.module.R.string.adult_reset_child_pwd_without_pwd_tips_other);
                kotlin.jvm.internal.k.e(string, "context!!.getString(com.…d_without_pwd_tips_other)");
                bVar.e(contextG6, string, true);
                return;
            }
            j9.d.b bVar2 = j9.d.d;
            Context contextG8 = g.this.G6();
            kotlin.jvm.internal.k.c(contextG8);
            Context contextG9 = g.this.G6();
            kotlin.jvm.internal.k.c(contextG9);
            String string2 = contextG9.getString(com.module.R.string.adult_reset_child_pwd_without_pwd_tips_own);
            kotlin.jvm.internal.k.e(string2, "context!!.getString(com.…pwd_without_pwd_tips_own)");
            bVar2.e(contextG8, string2, true);
        }
    }

    public static final class d implements i9.d.a {
        public void x() {
        }

        static final class a extends kotlin.jvm.internal.l implements ee.a<td.t> {
            public static final a e = new a();

            a() {
                super(0);
            }

            public final void b() {
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                b();
                return td.t.a;
            }
        }

        d() {
        }

        public void cancel() {
            g.this.V9();
        }

        public void m0() {
            UserInfo userInfoX = eb.e0.a.x();
            if (userInfoX != null) {
                userInfoX.setRestrictedStatus("1");
            }
            re.c.d().m(new UpdateRestrictStateEvent());
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarO6 = g.this.O6();
            kotlin.jvm.internal.k.c(oVarO6);
            d1Var.g(oVarO6, true, false, a.e);
        }

        public void n0() {
            ImageView imageView = (ImageView) g.this.Q9(R.id.mLockBtn);
            if (imageView != null) {
                imageView.setSelected(g.this.B0);
            }
            g gVar = g.this;
            int i = R.id.tvLockStatusDes;
            TextView textView = (TextView) gVar.Q9(i);
            if (textView != null) {
                textView.setText(g.this.a7().getString(com.module.R.string.cr_switch_open_tips));
            }
            TextView textView2 = (TextView) g.this.Q9(i);
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
        }
    }

    @Override // m8.h
    public void E1() {
    }

    @Override // s8.c
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View Q9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.D0;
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

    @Override // m8.h
    public void T1() {
    }

    @Override // s8.c
    public void k9() {
        this.D0.clear();
    }

    protected void o9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V9() {
        UserInfo userInfoX = eb.e0.a.x();
        this.B0 = kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1");
        ImageView imageView = (ImageView) Q9(R.id.mLockBtn);
        if (imageView != null) {
            imageView.setSelected(this.B0);
        }
        if (this.B0) {
            int i = R.id.tvLockStatusDes;
            TextView textView = (TextView) Q9(i);
            if (textView != null) {
                textView.setText(a7().getString(com.module.R.string.cr_switch_open_tips));
            }
            TextView textView2 = (TextView) Q9(i);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            TextView textView3 = (TextView) Q9(R.id.tvLockStatusDes);
            if (textView3 != null) {
                textView3.setVisibility(4);
            }
        }
        if (wa.b.c(j9.e.a.b())) {
            TextView textView4 = (TextView) Q9(R.id.mTvChangeCrPwd);
            if (textView4 != null) {
                textView4.setText(a7().getString(com.module.R.string.cr_switch_to_set_pwd));
            }
            TextView textView5 = (TextView) Q9(R.id.tvLockDes);
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            TextView textView6 = (TextView) Q9(R.id.mTvForgetCrPwd);
            if (textView6 == null) {
                return;
            }
            textView6.setVisibility(8);
            return;
        }
        TextView textView7 = (TextView) Q9(R.id.mTvChangeCrPwd);
        if (textView7 != null) {
            textView7.setText(a7().getString(com.module.R.string.cr_switch_change_parent_control_pwd));
        }
        TextView textView8 = (TextView) Q9(R.id.tvLockDes);
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        TextView textView9 = (TextView) Q9(R.id.mTvForgetCrPwd);
        if (textView9 == null) {
            return;
        }
        textView9.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W9(boolean z) {
        this.B0 = z;
        if (z) {
            j9.d dVarA = j9.d.d.a();
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            dVarA.l(oVarO6, new d(), true);
            return;
        }
        ((m8.g) u9()).W2("0");
        ImageView imageView = (ImageView) Q9(R.id.mLockBtn);
        if (imageView != null) {
            imageView.setSelected(this.B0);
        }
        UserInfo userInfoX = eb.e0.a.x();
        if (userInfoX != null) {
            userInfoX.setRestrictedStatus("0");
        }
        TextView textView = (TextView) Q9(R.id.tvLockStatusDes);
        if (textView != null) {
            textView.setVisibility(4);
        }
        re.c.d().m(new UpdateRestrictStateEvent());
    }

    @Override // s8.c
    protected boolean F9() {
        ImageView imageView = (ImageView) Q9(R.id.mLockBtn);
        if (imageView != null && imageView.hasFocus()) {
            return true;
        }
        TextView textView = (TextView) Q9(R.id.mTvChangeCrPwd);
        if (textView != null && textView.hasFocus()) {
            return true;
        }
        TextView textView2 = (TextView) Q9(R.id.mTvForgetCrPwd);
        return textView2 != null && textView2.hasFocus();
    }

    @Override // s8.c
    public boolean H9() {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) Q9(R.id.mRootLayout);
        return (autoRelativeLayout != null ? autoRelativeLayout.getFocusedChild() : null) != null;
    }

    @Override // s8.c
    public boolean J9() {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) Q9(R.id.mRootLayout);
        return autoRelativeLayout != null && autoRelativeLayout.getVisibility() == 0;
    }

    @Override // s8.c
    public void M9() {
        ImageView imageView = (ImageView) Q9(R.id.mLockBtn);
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    /* JADX INFO: renamed from: U9, reason: from bridge method before code generation */
    public m8.g w9() {
        return new o8.i(this, this);
    }

    public void l9() {
        UserInfo userInfoX = eb.e0.a.x();
        this.B0 = kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1");
        int i = R.id.mLockBtn;
        ((ImageView) Q9(i)).setSelected(this.B0);
        V9();
        ((ImageView) Q9(i)).setOnClickListener(new a());
        ((TextView) Q9(R.id.mTvChangeCrPwd)).setOnClickListener(new b());
        ((TextView) Q9(R.id.mTvForgetCrPwd)).setOnClickListener(new c());
    }

    @Override // s8.c
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 20) {
            ImageView imageView = (ImageView) Q9(R.id.mLockBtn);
            boolean z = false;
            if (imageView != null && imageView.hasFocus()) {
                TextView textView = (TextView) Q9(R.id.mTvChangeCrPwd);
                if (textView != null) {
                    textView.requestFocus();
                }
                return true;
            }
            TextView textView2 = (TextView) Q9(R.id.mTvChangeCrPwd);
            if (textView2 != null && textView2.hasFocus()) {
                int i2 = R.id.mTvForgetCrPwd;
                TextView textView3 = (TextView) Q9(i2);
                if (textView3 != null && textView3.getVisibility() == 0) {
                    z = true;
                }
                if (!z) {
                    return true;
                }
                TextView textView4 = (TextView) Q9(i2);
                if (textView4 != null) {
                    textView4.requestFocus();
                }
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public boolean v9() {
        return this.C0;
    }

    public int y9() {
        return R.layout.fragment_cr_switch;
    }
}
