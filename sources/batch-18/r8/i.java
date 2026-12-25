package r8;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.mine.R;
import com.module.view.LoadingView;
import core.request.result.UserInfo;
import eb.e0;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends androidx.fragment.app.d {
    public static final a H0 = new a(null);
    private static final String I0 = "invite_code";
    private Disposable F0;
    public Map<Integer, View> G0 = new LinkedHashMap();
    private final String C0 = "InviteQrCodeDialog";
    private final td.f D0 = td.h.a(b.e);
    private String E0 = "";

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, Bitmap> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Bitmap invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            return m2.m.a(str, bd.b.j(253));
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Bitmap, t> {
        d() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            ((LoadingView) i.this.G9(R.id.mLoadingView)).setVisibility(8);
            i iVar = i.this;
            int i = R.id.mImgQrCode;
            ((ImageView) iVar.G9(i)).setVisibility(0);
            if (bitmap.isRecycled()) {
                return;
            }
            ((ImageView) i.this.G9(i)).setImageBitmap(bitmap);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
            ((LoadingView) i.this.G9(R.id.mLoadingView)).setVisibility(8);
            if (((ImageView) i.this.G9(R.id.mImgQrCode)).getVisibility() == 8) {
                ((TextView) i.this.G9(R.id.mTvError)).setVisibility(0);
            }
        }
    }

    public void F9() {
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

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a() {
            return i.I0;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return na.a.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap J9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String M9() {
        return m2.n.a.c() ? "2" : "1";
    }

    private final String N9() {
        return (String) this.D0.getValue();
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_invite_qr_code, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        LoadingView loadingView = (LoadingView) G9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(0);
        }
        I9();
    }

    private final void I9() {
        String email;
        String strN9 = N9();
        String strB = m2.i.b();
        e0 e0Var = e0.a;
        String strO = e0Var.o();
        k2.b bVarA = k2.a.a.a();
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strJ = bVarA.j(contextG6);
        int iL = m2.c.l(ua.c.b.a());
        String strP = e0Var.p();
        String strM9 = M9();
        long time = new Date().getTime();
        String strM = e0Var.m();
        String str = this.E0;
        UserInfo userInfoX = e0Var.x();
        String activeTime = null;
        if (userInfoX != null) {
            email = userInfoX.getEmail();
        } else {
            email = null;
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 != null) {
            activeTime = userInfoX2.getActiveTime();
        }
        Observable observableJust = Observable.just("http://" + strN9 + "/#/invite?lang=" + strB + "&userId=" + strO + "&appId=" + strJ + "&appVersion=" + iL + "&tk=" + strP + "&loginType=" + strM9 + "&timeStamp=" + time + "&portalCode=" + strM + "&shareCode=" + str + "&email=" + email + "&activeTime=" + activeTime);
        final c cVar = c.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: r8.f
            public final Object apply(Object obj) {
                return i.J9(cVar, obj);
            }
        }).compose(v2.f.a());
        final d dVar = new d();
        Consumer consumer = new Consumer() { // from class: r8.g
            public final void accept(Object obj) {
                i.K9(dVar, obj);
            }
        };
        final e eVar = new e();
        this.F0 = observableCompose.subscribe(consumer, new Consumer() { // from class: r8.h
            public final void accept(Object obj) {
                i.L9(eVar, obj);
            }
        });
    }

    public void J7(Bundle bundle) {
        String string;
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
        Bundle bundleE6 = E6();
        if (bundleE6 != null) {
            string = bundleE6.getString(I0);
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        this.E0 = string;
    }

    public void Q7() {
        super.Q7();
        Disposable disposable = this.F0;
        if (disposable != null) {
            disposable.dispose();
        }
        F9();
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(1142), bd.b.g(540));
        }
    }
}
