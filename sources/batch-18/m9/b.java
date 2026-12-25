package m9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import ca.p1;
import com.advertlib.bean.AdInfo;
import com.module.R;
import com.module.ui.activity.WebActivity;
import com.module.view.LoadingView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends Dialog implements View.OnClickListener {
    private AdInfo a;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ AdInfo f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AdInfo adInfo) {
            super(1);
            this.f = adInfo;
        }

        public final void b(boolean z) {
            ((LoadingView) b.this.findViewById(R.id.mLoadingView)).setVisibility(8);
            if (z) {
                o0.s sVar = o0.s.a;
                Context context = b.this.getContext();
                kotlin.jvm.internal.k.e(context, "context");
                sVar.i(context, eb.e0.a.y(), m0.a.a.b(), this.f);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return td.t.a;
        }
    }

    private final void d() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        int i = R.id.mIvAd;
        ((ImageView) findViewById(i)).setOnClickListener(this);
        ((ImageView) findViewById(i)).requestFocus();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context, R.style.InputPasswordDialog);
        kotlin.jvm.internal.k.f(context, "context");
        setContentView(R.layout.dialog_ad_screen);
    }

    private final void a() {
        AdInfo adInfo = this.a;
        if (adInfo != null) {
            o0.s sVar = o0.s.a;
            Context context = getContext();
            kotlin.jvm.internal.k.e(context, "context");
            sVar.h(context, eb.e0.a.y(), m0.a.a.b(), adInfo);
            String action = adInfo.getAction();
            if (action != null) {
                if (me.l.t(action, "toInviteFriends", false, 2, null)) {
                    p1.a.p("1");
                }
                WebActivity.a aVar = WebActivity.I;
                Context context2 = getContext();
                kotlin.jvm.internal.k.e(context2, "context");
                aVar.a(context2, action);
            }
        }
    }

    private final void b() {
        AdInfo adInfo = this.a;
        if (adInfo != null) {
            o0.o oVar = o0.o.a;
            Context context = getContext();
            kotlin.jvm.internal.k.e(context, "context");
            m0.a aVar = m0.a.a;
            oVar.l0(context, aVar.b(), adInfo.getAd_id());
            ((LoadingView) findViewById(R.id.mLoadingView)).setVisibility(0);
            Context context2 = getContext();
            kotlin.jvm.internal.k.e(context2, "context");
            ImageView imageView = (ImageView) findViewById(R.id.mIvAd);
            kotlin.jvm.internal.k.e(imageView, "mIvAd");
            o0.o.p0(oVar, context2, imageView, aVar.b(), this.a, null, new a(adInfo), null, false, 0, 464, null);
        }
    }

    public final void c(AdInfo adInfo) {
        kotlin.jvm.internal.k.f(adInfo, "adInfo");
        this.a = adInfo;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 3) {
            return super.dispatchKeyEvent(keyEvent);
        }
        dismiss();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        if (view.getId() == R.id.mIvAd) {
            AdInfo adInfo = this.a;
            if (kotlin.jvm.internal.k.a(adInfo != null ? adInfo.getAction_type() : null, "1")) {
                AdInfo adInfo2 = this.a;
                if (TextUtils.isEmpty(adInfo2 != null ? adInfo2.getAction() : null)) {
                    return;
                }
                a();
                dismiss();
            }
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d();
        b();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = bd.b.j(1280);
            int iG = bd.b.g(720);
            attributes.height = iG;
            window.setLayout(attributes.width, iG);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
