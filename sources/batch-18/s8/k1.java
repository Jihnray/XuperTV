package s8;

import android.content.Context;
import android.os.Environment;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import ca.s1;
import com.dcs.bean.DomainInfo;
import com.mine.R;
import com.mobile.bean.UpdateBean;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoFrameLayout;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k1 extends c<m8.c0> implements m8.d0, View.OnClickListener, View.OnKeyListener, w8.c {
    private boolean B0;
    private boolean C0;
    private boolean D0;
    private UpdateBean E0;
    private k8.a F0;
    public Map<Integer, View> H0 = new LinkedHashMap();
    private final td.f G0 = td.h.a(new a());

    static final class a extends kotlin.jvm.internal.l implements ee.a<u8.a> {

        /* JADX INFO: renamed from: s8.k1$a$a, reason: collision with other inner class name */
        public static final class C0019a implements u8.a.e {
            final /* synthetic */ DomainInfo a;

            C0019a(DomainInfo domainInfo) {
                this.a = domainInfo;
            }

            public String a() {
                return w2.a.a.j("key_appdownload");
            }

            public void onBusinessFailure() {
                w2.a.a.v(this.a, "key_update");
            }
        }

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u8.a invoke() {
            DomainInfo domainInfoB = w2.a.a.b(na.a.k().first.toString(), na.a.k().second.toString(), "key_update");
            return new u8.a(k1.this.G6(), pa.d.e.a(), new eb.d(".update"), domainInfoB.getFirst(), domainInfoB.getSecond(), new C0019a(domainInfoB));
        }
    }

    public static final class b implements w8.a<UpdateBean> {
        b() {
        }

        public void b() {
            androidx.fragment.app.e eVarZ6 = k1.this.z6();
            if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || k1.this.r7()) {
                return;
            }
            k1.this.C0 = false;
            k1.this.D0 = true;
            LoadingView loadingView = (LoadingView) k1.this.V9(R.id.mLoadingView);
            if (loadingView == null) {
                return;
            }
            loadingView.setVisibility(8);
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void a(UpdateBean updateBean) {
            androidx.fragment.app.e eVarZ6 = k1.this.z6();
            if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || k1.this.r7()) {
                return;
            }
            TextView textView = (TextView) k1.this.V9(R.id.tvVersionName);
            if (textView != null) {
                textView.setText(k1.this.a7().getString(R.string.personal_cur_upgrade) + ": V" + m2.c.m(k1.this.G6()));
            }
            TextView textView2 = (TextView) k1.this.V9(R.id.tvUpdate);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            k1.this.E0 = updateBean;
        }

        public void onError(Throwable th) {
            androidx.fragment.app.e eVarZ6 = k1.this.z6();
            if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || k1.this.r7()) {
                return;
            }
            k1.this.C0 = false;
            k1.this.D0 = true;
            LoadingView loadingView = (LoadingView) k1.this.V9(R.id.mLoadingView);
            if (loadingView != null) {
                loadingView.setVisibility(8);
            }
            TextView textView = (TextView) k1.this.V9(R.id.tvVersionName);
            if (textView != null) {
                textView.setText(k1.this.a7().getString(R.string.latest_version_frg, m2.c.m(k1.this.G6())));
            }
            TextView textView2 = (TextView) k1.this.V9(R.id.tvUpdate);
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
        }
    }

    public View V9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.H0;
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

    @Override // s8.c
    public void k9() {
        this.H0.clear();
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        TextView textView;
        boolean z = false;
        if ((keyEvent != null && keyEvent.getAction() == 0) && keyEvent.getKeyCode() == 20) {
            if (view != null && view.getId() == R.id.mCleanAllBtn) {
                int i2 = R.id.tvUpdate;
                TextView textView2 = (TextView) V9(i2);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    z = true;
                }
                if (z && (textView = (TextView) V9(i2)) != null) {
                    textView.requestFocus();
                }
                return true;
            }
        }
        return (keyEvent != null && keyEvent.getAction() == 0) && keyEvent.getKeyCode() == 22;
    }

    private final u8.a aa() {
        return (u8.a) this.G0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(k1 k1Var) {
        kotlin.jvm.internal.k.f(k1Var, "this$0");
        k1Var.Z9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void da(k1 k1Var) {
        kotlin.jvm.internal.k.f(k1Var, "this$0");
        k8.a aVar = k1Var.F0;
        kotlin.jvm.internal.k.c(aVar);
        aVar.f(k9.d.a.y0());
        if (k2.a.a.a().x()) {
            String strE = m2.c.e();
            kotlin.jvm.internal.k.e(strE, "getEnglishAppName()");
            String strM = me.l.m(strE, " ", "", false, 4, null);
            Locale locale = Locale.US;
            kotlin.jvm.internal.k.e(locale, "US");
            String lowerCase = strM.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db_" + lowerCase;
            d9.b.a aVar2 = d9.b.d;
            String path = aVar2.a().getDatabasePath("user_vod.db").getPath();
            String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-shm_" + lowerCase;
            String path2 = aVar2.a().getDatabasePath("user_vod.db-shm").getPath();
            String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-wal_" + lowerCase;
            String path3 = aVar2.a().getDatabasePath("user_vod.db-wal").getPath();
            k8.a aVar3 = k1Var.F0;
            kotlin.jvm.internal.k.c(aVar3);
            aVar3.c(path, str);
            if (new File(path2).exists()) {
                k8.a aVar4 = k1Var.F0;
                kotlin.jvm.internal.k.c(aVar4);
                aVar4.c(path2, str2);
            }
            if (new File(path3).exists()) {
                k8.a aVar5 = k1Var.F0;
                kotlin.jvm.internal.k.c(aVar5);
                aVar5.c(path3, str3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ea(k1 k1Var) {
        kotlin.jvm.internal.k.f(k1Var, "this$0");
        k1Var.Z9();
        k8.a aVar = k1Var.F0;
        kotlin.jvm.internal.k.c(aVar);
        aVar.e();
        if (k2.a.a.a().x()) {
            String strE = m2.c.e();
            kotlin.jvm.internal.k.e(strE, "getEnglishAppName()");
            String strM = me.l.m(strE, " ", "", false, 4, null);
            Locale locale = Locale.US;
            kotlin.jvm.internal.k.e(locale, "US");
            String lowerCase = strM.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db_" + lowerCase;
            String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-shm_" + lowerCase;
            String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-wal_" + lowerCase;
            if (new File(str).exists()) {
                k8.a aVar2 = k1Var.F0;
                kotlin.jvm.internal.k.c(aVar2);
                aVar2.d(str);
            }
            if (new File(str2).exists()) {
                k8.a aVar3 = k1Var.F0;
                kotlin.jvm.internal.k.c(aVar3);
                aVar3.d(str2);
            }
            if (new File(str3).exists()) {
                k8.a aVar4 = k1Var.F0;
                kotlin.jvm.internal.k.c(aVar4);
                aVar4.d(str3);
            }
        }
    }

    private final void fa() {
        ((TextView) V9(R.id.tvUpdate)).setOnClickListener(new View.OnClickListener() { // from class: s8.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k1.ga(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ga(final k1 k1Var, View view) {
        kotlin.jvm.internal.k.f(k1Var, "this$0");
        if (!s1.e(k1Var.G6())) {
            i2.b.b("UpgradeFragment", "net is not ok!", new Object[0]);
            return;
        }
        UpdateBean updateBean = k1Var.E0;
        if (updateBean != null) {
            String strD = z8.c.d(k1Var.K8(), k2.a.a.a().i());
            final v8.d dVar = new v8.d();
            dVar.n(strD);
            dVar.r(updateBean.url + s1.c());
            dVar.q(updateBean.spareUrl + s1.c());
            dVar.p(updateBean.md5);
            dVar.l(updateBean.forceUpdate == 1);
            new z8.d(new z8.d.a() { // from class: s8.j1
                @Override // z8.d.a
                public final void a(String str) {
                    k1.ha(dVar, k1Var, str);
                }
            }).execute(dVar.g(), dVar.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ha(v8.d dVar, k1 k1Var, String str) {
        kotlin.jvm.internal.k.f(dVar, "$upgradeConfig");
        kotlin.jvm.internal.k.f(k1Var, "this$0");
        dVar.p(str);
        t8.a.f().l(k1Var.K8(), dVar, true);
    }

    private final void ia() {
        if (this.C0 || this.D0) {
            return;
        }
        this.C0 = true;
        LoadingView loadingView = (LoadingView) V9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(0);
        }
        u8.a aVarAa = aa();
        eb.e0 e0Var = eb.e0.a;
        aVarAa.f(e0Var.v(), e0Var.j(), new b());
    }

    @Override // s8.c
    protected boolean F9() {
        Button button = (Button) V9(R.id.mCleanHistoryBtn);
        if (button != null && button.hasFocus()) {
            return true;
        }
        Button button2 = (Button) V9(R.id.mCleanImageBtn);
        if (button2 != null && button2.hasFocus()) {
            return true;
        }
        Button button3 = (Button) V9(R.id.mCleanAllBtn);
        if (button3 != null && button3.hasFocus()) {
            return true;
        }
        TextView textView = (TextView) V9(R.id.tvUpdate);
        return textView != null && textView.hasFocus();
    }

    @Override // s8.c
    public boolean H9() {
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) V9(R.id.mRootLayout);
        return (autoFrameLayout != null ? autoFrameLayout.getFocusedChild() : null) != null;
    }

    @Override // s8.c
    public boolean J9() {
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) V9(R.id.mRootLayout);
        return autoFrameLayout != null && autoFrameLayout.getVisibility() == 0;
    }

    @Override // s8.c
    public void M9() {
        Button button = (Button) V9(R.id.mCleanHistoryBtn);
        if (button != null) {
            button.requestFocus();
        }
    }

    @Override // w8.c
    public void P2() {
        TextView textView = (TextView) V9(R.id.tvProgress);
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // w8.c
    public void S() {
        int i = R.id.tvProgress;
        TextView textView = (TextView) V9(i);
        if (textView != null) {
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = g7(R.string.update_download_process);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.update_download_process)");
            String str = String.format(strG7, Arrays.copyOf(new Object[]{"0%"}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(Html.fromHtml(str));
        }
        TextView textView2 = (TextView) V9(i);
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    public final void Z9() {
        com.bumptech.glide.c.d(d9.b.d.a()).b();
    }

    /* JADX INFO: renamed from: ba, reason: from bridge method before code generation */
    public m8.c0 w9() {
        return new o8.d0(this, this);
    }

    @Override // w8.c
    public void h1(long j, long j2) {
        long j3 = (((long) 100) * j) / j2;
        int i = R.id.tvProgress;
        TextView textView = (TextView) V9(i);
        if (textView != null) {
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            Context contextG6 = G6();
            kotlin.jvm.internal.k.c(contextG6);
            String string = contextG6.getResources().getString(R.string.update_download_process);
            kotlin.jvm.internal.k.e(string, "context!!.resources.getS….update_download_process)");
            String str = String.format(string, Arrays.copyOf(new Object[]{j3 + "%"}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(Html.fromHtml(str));
        }
        TextView textView2 = (TextView) V9(i);
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mCleanImageBtn;
        if (numValueOf != null && numValueOf.intValue() == i) {
            v2.g.c("clear img cache", new Runnable() { // from class: s8.g1
                @Override // java.lang.Runnable
                public final void run() {
                    k1.ca(this.a);
                }
            }, false);
            s1.h(G6(), a7().getString(R.string.clean_image_cache), new int[]{0});
            return;
        }
        int i2 = R.id.mCleanHistoryBtn;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            v2.g.c("clear play record", new Runnable() { // from class: s8.h1
                @Override // java.lang.Runnable
                public final void run() {
                    k1.da(this.a);
                }
            }, false);
            s1.h(G6(), a7().getString(R.string.clean_play_cache), new int[]{0});
            return;
        }
        int i3 = R.id.mCleanAllBtn;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            v2.g.c("clear all cache", new Runnable() { // from class: s8.i1
                @Override // java.lang.Runnable
                public final void run() {
                    k1.ea(this.a);
                }
            }, false);
            s1.h(G6(), a7().getString(R.string.clean_all), new int[]{0});
        }
    }

    @Override // w8.c
    public void r0(Exception exc) {
        TextView textView = (TextView) V9(R.id.tvProgress);
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_upgrade;
    }

    public void O7() {
        super.O7();
        this.C0 = false;
        aa().d();
    }

    @Override // s8.c
    public void Q7() {
        t8.a.f().m(this);
        super.Q7();
        k9();
    }

    public void l9() {
        fa();
        ia();
        this.F0 = new k8.a();
        int i = R.id.mCleanImageBtn;
        ((Button) V9(i)).setOnClickListener(this);
        int i2 = R.id.mCleanHistoryBtn;
        ((Button) V9(i2)).setOnClickListener(this);
        int i3 = R.id.mCleanAllBtn;
        ((Button) V9(i3)).setOnClickListener(this);
        ((Button) V9(i)).setOnKeyListener(this);
        ((Button) V9(i2)).setOnKeyListener(this);
        ((Button) V9(i3)).setOnKeyListener(this);
        ((TextView) V9(R.id.tvUpdate)).setOnKeyListener(this);
        t8.a.f().i(this);
    }

    protected void o9() {
        ia();
    }
}
