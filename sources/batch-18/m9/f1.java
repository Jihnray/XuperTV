package m9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import ca.s1;
import com.dcs.bean.DomainInfo;
import com.mobile.bean.UpdateBean;
import com.module.R;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f1 extends e9.e {
    private String F0;
    public Map<Integer, View> G0 = new LinkedHashMap();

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

    public static final class b implements w8.a<UpdateBean> {
        b() {
        }

        public void b() {
            if (f1.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = f1.this.z6();
                if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || f1.this.r7()) {
                    return;
                }
                ((LoadingView) f1.this.G9(R.id.loadView)).setVisibility(8);
            }
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void a(UpdateBean updateBean) {
            if (f1.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = f1.this.z6();
                if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || f1.this.r7()) {
                    return;
                }
                ((LoadingView) f1.this.G9(R.id.loadView)).setVisibility(8);
                androidx.fragment.app.e eVarZ7 = f1.this.z6();
                if (eVarZ7 != null) {
                    f1.this.N9(eVarZ7, updateBean);
                }
            }
        }

        public void onError(Throwable th) {
            if (f1.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = f1.this.z6();
                if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || f1.this.r7()) {
                    return;
                }
                ((LoadingView) f1.this.G9(R.id.loadView)).setVisibility(8);
                f1 f1Var = f1.this;
                int i = R.id.mBottomBar;
                ((DialogBottomBar) f1Var.G9(i)).setVisibility(0);
                DialogBottomBar dialogBottomBar = (DialogBottomBar) f1.this.G9(i);
                String strG7 = f1.this.g7(R.string.check_update_fail);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.check_update_fail)");
                dialogBottomBar.g(strG7, DialogBottomBar.a.b);
            }
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (f1.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = f1.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing()) {
                    return;
                }
                ((TextView) f1.this.G9(R.id.tvContact)).setText(f1.this.h7(R.string.account_questions_contact, new Object[]{str}));
            }
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public final void invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (f1.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = f1.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing()) {
                    return;
                }
                f1 f1Var = f1.this;
                int i = R.id.mUpdateDownloadUrl;
                ((TextView) f1Var.G9(i)).setVisibility(0);
                ((TextView) f1.this.G9(R.id.mTvDownloadHint)).setVisibility(0);
                f1.this.M9(str);
                SpannableString spannableString = new SpannableString(f1.this.J9());
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
                ((TextView) f1.this.G9(i)).setText(spannableString);
            }
        }
    }

    public void C9() {
        this.G0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.G0;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K9(f1 f1Var, View view) {
        kotlin.jvm.internal.k.f(f1Var, "this$0");
        f1Var.I9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L9(f1 f1Var, View view) {
        kotlin.jvm.internal.k.f(f1Var, "this$0");
        Intent action = new Intent().setAction("android.intent.action.VIEW");
        kotlin.jvm.internal.k.e(action, "Intent().setAction(Intent.ACTION_VIEW)");
        action.setFlags(268697600);
        action.setData(Uri.parse(f1Var.F0));
        try {
            Context contextG6 = f1Var.G6();
            kotlin.jvm.internal.k.c(contextG6);
            contextG6.startActivity(action);
        } catch (Exception unused) {
            Context contextG7 = f1Var.G6();
            kotlin.jvm.internal.k.c(contextG7);
            Context applicationContext = contextG7.getApplicationContext();
            Context contextG8 = f1Var.G6();
            kotlin.jvm.internal.k.c(contextG8);
            a9.a.a(applicationContext, contextG8.getApplicationContext().getString(R.string.error_hint_no_browser), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N9(androidx.fragment.app.e eVar, UpdateBean updateBean) {
        if (updateBean == null) {
            return;
        }
        v8.d dVar = new v8.d();
        k2.a aVar = k2.a.a;
        if (wa.b.c(aVar.a().g())) {
            dVar.m("");
        } else {
            String defaultDownloadUrl = updateBean.getDefaultDownloadUrl();
            if (wa.b.c(defaultDownloadUrl)) {
                defaultDownloadUrl = aVar.a().g();
            }
            dVar.m(defaultDownloadUrl);
        }
        dVar.o(ca.w.a.E());
        d9.b.a aVar2 = d9.b.d;
        Context contextA = aVar2.a();
        kotlin.jvm.internal.k.c(contextA);
        dVar.k(contextA.getString(R.string.version_format, m2.c.m(aVar2.a())));
        eb.e0 e0Var = eb.e0.a;
        dVar.s(wa.b.f(e0Var.o()) ? e0Var.o() : e0Var.j());
        dVar.p(updateBean.md5);
        dVar.r(updateBean.url + s1.c());
        dVar.q(updateBean.spareUrl + s1.c());
        dVar.n(z8.c.d(eVar, aVar.a().i()));
        if (updateBean.forceUpdate == 1) {
            dVar.l(true);
            new x8.a(eVar, updateBean, dVar).show();
        } else {
            dVar.l(false);
            new x8.b(eVar, updateBean, dVar).show();
        }
    }

    public final void I9() {
        ((LoadingView) G9(R.id.loadView)).setVisibility(0);
        DomainInfo domainInfoB = w2.a.a.b(na.a.k().first.toString(), na.a.k().second.toString(), "key_update");
        u8.a aVar = new u8.a(z6(), pa.d.e.a(), new eb.d(".update"), domainInfoB.getFirst(), domainInfoB.getSecond(), new a(domainInfoB));
        eb.e0 e0Var = eb.e0.a;
        aVar.f(e0Var.v(), e0Var.j(), new b());
    }

    public final String J9() {
        return this.F0;
    }

    public final void M9(String str) {
        this.F0 = str;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_version_not_support, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        int i = R.id.tvUpdate;
        ((TextView) G9(i)).setOnClickListener(new View.OnClickListener() { // from class: m9.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                f1.K9(this.a, view2);
            }
        });
        ((TextView) G9(i)).requestFocus();
        ca.w.a.v(new c(), d.e, new e());
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String string = contextG6.getString(R.string.version_format, m2.c.m(G6()));
        kotlin.jvm.internal.k.e(string, "context!!.getString(R.st….getVersionName(context))");
        TextView textView = (TextView) G9(R.id.mTvCurrentVersion);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        String string2 = contextG7.getString(R.string.update_current_version);
        kotlin.jvm.internal.k.e(string2, "context!!.getString(R.st…g.update_current_version)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(str);
        eb.e0 e0Var = eb.e0.a;
        String strO = wa.b.f(e0Var.o()) ? e0Var.o() : e0Var.j();
        TextView textView2 = (TextView) G9(R.id.mTvUserId);
        Context contextG8 = G6();
        kotlin.jvm.internal.k.c(contextG8);
        String string3 = contextG8.getString(R.string.update_id);
        kotlin.jvm.internal.k.e(string3, "context!!.getString(R.string.update_id)");
        String str2 = String.format(string3, Arrays.copyOf(new Object[]{strO}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView2.setText(str2);
        ((TextView) G9(R.id.mUpdateDownloadUrl)).setOnClickListener(new View.OnClickListener() { // from class: m9.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                f1.L9(this.a, view2);
            }
        });
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        m9();
        v2.e.a("vnsd");
        l9.e eVar = l9.e.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strH = m2.c.h(G6());
        kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
        l9.e.f(eVar, contextG6, strH, false, false, 12, null);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(860), -2);
        }
    }
}
