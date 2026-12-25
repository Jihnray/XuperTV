package m9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import com.advertlib.bean.AdInfo;
import com.module.R;
import com.module.view.LoadingView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 extends Dialog implements View.OnClickListener {
    private View a;
    private AdInfo b;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ AdInfo f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AdInfo adInfo) {
            super(1);
            this.f = adInfo;
        }

        public final void b(boolean z) {
            ((LoadingView) d0.this.findViewById(R.id.mLoadingView)).setVisibility(8);
            if (z) {
                o0.s sVar = o0.s.a;
                Context context = d0.this.getContext();
                kotlin.jvm.internal.k.e(context, "context");
                sVar.i(context, eb.e0.a.y(), m0.a.a.d(), this.f);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return td.t.a;
        }
    }

    private final void c() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        ((Button) findViewById(R.id.mBtnOk)).setOnClickListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, View view) {
        super(context, R.style.InputPasswordDialog);
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(view, "mContentView");
        this.a = view;
        setContentView(view);
    }

    private final void a() {
        AdInfo adInfo = this.b;
        if (adInfo != null) {
            o0.o oVar = o0.o.a;
            Context context = getContext();
            kotlin.jvm.internal.k.e(context, "context");
            m0.a aVar = m0.a.a;
            oVar.l0(context, aVar.d(), adInfo.getAd_id());
            ((LoadingView) findViewById(R.id.mLoadingView)).setVisibility(0);
            Context context2 = getContext();
            ImageView imageView = (ImageView) findViewById(R.id.mIvAd);
            String strD = aVar.d();
            AdInfo adInfo2 = this.b;
            kotlin.jvm.internal.k.e(context2, "context");
            kotlin.jvm.internal.k.e(imageView, "mIvAd");
            o0.o.p0(oVar, context2, imageView, strD, adInfo2, null, new a(adInfo), null, false, 1, 208, null);
        }
    }

    public final void b(AdInfo adInfo) {
        kotlin.jvm.internal.k.f(adInfo, "adInfo");
        this.b = adInfo;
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
        if (view.getId() == R.id.mBtnOk) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c();
        a();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
