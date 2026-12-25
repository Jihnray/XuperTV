package oc;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.o;
import ca.s1;
import com.dcs.bean.DomainInfo;
import com.mobile.bean.UpdateBean;
import com.module.db.UmengPush;
import com.module.view.LoadingView;
import com.vod.R;
import e9.e;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.f;
import td.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends e implements View.OnClickListener, w8.c {
    private boolean G0;
    private View H0;
    private UmengPush I0;
    private ia.b J0;
    public Map<Integer, View> L0 = new LinkedHashMap();
    private final String F0 = d.class.getSimpleName();
    private final f K0 = h.a(new b());

    public static final class a implements w8.a<UpdateBean> {
        public void b() {
        }

        a() {
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void a(UpdateBean updateBean) {
            androidx.fragment.app.e eVarZ6 = d.this.z6();
            if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || d.this.r7()) {
                return;
            }
            if (s1.e(d.this.G6())) {
                d.this.L9(updateBean);
            } else {
                d.this.G0 = false;
                ((LoadingView) d.this.F9(R.id.mLoadingView)).setVisibility(8);
            }
        }

        public void onError(Throwable th) {
            androidx.fragment.app.e eVarZ6 = d.this.z6();
            if (!((eVarZ6 == null || eVarZ6.isFinishing()) ? false : true) || d.this.r7()) {
                return;
            }
            d.this.G0 = false;
            ((LoadingView) d.this.F9(R.id.mLoadingView)).setVisibility(8);
            d dVar = d.this;
            String string = dVar.a7().getString(R.string.latest_version);
            k.e(string, "resources.getString(R.string.latest_version)");
            dVar.Q9(string);
        }
    }

    static final class b extends l implements ee.a<u8.a> {

        public static final class a implements u8.a.e {
            final /* synthetic */ DomainInfo a;

            a(DomainInfo domainInfo) {
                this.a = domainInfo;
            }

            public String a() {
                return w2.a.a.j("key_appdownload");
            }

            public void onBusinessFailure() {
                w2.a.a.v(this.a, "key_update");
            }
        }

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u8.a invoke() {
            DomainInfo domainInfoB = w2.a.a.b(na.a.k().first.toString(), na.a.k().second.toString(), "key_update");
            return new u8.a(d.this.G6(), pa.d.e.a(), new eb.d(".update"), domainInfoB.getFirst(), domainInfoB.getSecond(), new a(domainInfoB));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L9(UpdateBean updateBean) {
        if (updateBean == null) {
            this.G0 = false;
            return;
        }
        String strD = z8.c.d(K8(), k2.a.a.a().i());
        final v8.d dVar = new v8.d();
        dVar.n(strD);
        dVar.r(updateBean.url + s1.c());
        dVar.q(updateBean.spareUrl + s1.c());
        dVar.p(updateBean.md5);
        dVar.l(updateBean.forceUpdate == 1);
        new z8.d(new z8.d.a() { // from class: oc.c
            @Override // z8.d.a
            public final void a(String str) {
                d.M9(dVar, str);
            }
        }).execute(dVar.g(), dVar.f());
        ((LoadingView) F9(R.id.mLoadingView)).setVisibility(8);
        m9();
    }

    public void C9() {
        this.L0.clear();
    }

    public View F9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.L0;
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

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    @Override // w8.c
    public void S() {
    }

    @Override // w8.c
    public void h1(long j, long j2) {
    }

    private final void J9() {
        if (this.G0) {
            return;
        }
        this.G0 = true;
        ((LoadingView) F9(R.id.mLoadingView)).setVisibility(0);
        u8.a aVarK9 = K9();
        e0 e0Var = e0.a;
        aVarK9.f(e0Var.v(), e0Var.j(), new a());
    }

    private final u8.a K9() {
        return (u8.a) this.K0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M9(v8.d dVar, String str) {
        k.f(dVar, "$upgradeConfig");
        dVar.p(str);
        t8.a.f().l(d9.b.d.a(), dVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q9(String str) {
        ia.b bVar = new ia.b(G6(), R.layout.layout_checkupdate_dialog);
        this.J0 = bVar;
        bVar.b(str);
        ia.b bVar2 = this.J0;
        if (bVar2 != null) {
            bVar2.show();
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_msg_push_upgrade, viewGroup, false);
        this.H0 = viewInflate;
        return viewInflate;
    }

    public final void N9() {
        int i = R.id.mBtnConfirm;
        ((Button) F9(i)).setOnClickListener(this);
        ((Button) F9(i)).requestFocus();
    }

    public final void P9(o oVar, String str, UmengPush umengPush) {
        k.f(oVar, "manager");
        k.f(str, "tag");
        k.f(umengPush, "message");
        super.B9(oVar, str);
        this.I0 = umengPush;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        k.f(view, "view");
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        w9(true);
        super.i8(view, bundle);
        N9();
        O9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k.f(view, "v");
        if (view.getId() == R.id.mBtnConfirm) {
            J9();
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    @SuppressLint({"SetTextI18n"})
    public final void O9() {
        String text;
        String strM = m2.c.m(G6());
        ((TextView) F9(R.id.mTextCurVersion)).setText(g7(R.string.current_version_str) + strM);
        if (this.I0 != null) {
            TextView textView = (TextView) F9(R.id.mTextUpdateNote);
            UmengPush umengPush = this.I0;
            if (umengPush == null || (text = umengPush.getText()) == null) {
                text = "";
            }
            textView.setText(text);
        }
    }

    @Override // w8.c
    public void P2() {
        boolean z;
        androidx.fragment.app.e eVarZ6 = z6();
        if (eVarZ6 != null && !eVarZ6.isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        if (z && !r7()) {
            this.G0 = false;
            ((LoadingView) F9(R.id.mLoadingView)).setVisibility(8);
        }
    }

    public void g8() {
        Window window;
        super.g8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            window = dialogP9.getWindow();
        } else {
            window = null;
        }
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = bd.b.j(980);
            int iG = bd.b.g(580);
            attributes.height = iG;
            window.setLayout(attributes.width, iG);
        }
    }

    public void h8() {
        ia.b bVar;
        super.h8();
        ((LoadingView) F9(R.id.mLoadingView)).setVisibility(8);
        ia.b bVar2 = this.J0;
        boolean z = false;
        if (bVar2 != null && bVar2.isShowing()) {
            z = true;
        }
        if (z && (bVar = this.J0) != null) {
            bVar.dismiss();
        }
        K9().d();
    }

    public void m9() {
        super.m9();
    }

    @Override // w8.c
    public void r0(Exception exc) {
        boolean z;
        androidx.fragment.app.e eVarZ6 = z6();
        if (eVarZ6 != null && !eVarZ6.isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        if (z && !r7()) {
            this.G0 = false;
            ((LoadingView) F9(R.id.mLoadingView)).setVisibility(8);
        }
    }
}
