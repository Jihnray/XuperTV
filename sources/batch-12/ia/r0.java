package ia;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$string;
import com.module.R$style;
import com.module.view.NetConnectStatusView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r0 extends Dialog implements z9.a.a {
    private final Context a;
    private z9.a b;
    private b c;

    public enum a {
        Route,
        ExtraNet,
        Server
    }

    public interface b {
        void a(int i, KeyEvent keyEvent);

        void b();
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Route.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ExtraNet.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Server.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final void i() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        ((ImageView) findViewById(R$id.mIvBox)).setActivated(true);
        setOnKeyListener(new q0(this));
    }

    public void b(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(Context context) {
        super(context, R$style.Dialog_Fullscreen);
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        setContentView(R$layout.dialog_network_detection);
    }

    private final void e() {
        if (this.b == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            z9.a aVar = new z9.a();
            this.b = aVar;
            aVar.a(this);
            getContext().registerReceiver(this.b, intentFilter);
        }
    }

    public static /* synthetic */ void g(r0 r0Var, a aVar, NetConnectStatusView.a aVar2, String str, long j, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i & 8) != 0) {
            j = 0;
        }
        r0Var.f(aVar, aVar2, str2, j, (i & 16) != 0 ? false : z);
    }

    private final void h(String str) {
        int i = R$id.mTvErrorMsg;
        ((TextView) findViewById(i)).setVisibility(0);
        ((TextView) findViewById(i)).setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(r0 r0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        b bVar;
        kotlin.jvm.internal.k.f(r0Var, "this$0");
        if (keyEvent.getAction() == 0) {
            if (keyEvent.getKeyCode() == 4) {
                r0Var.dismiss();
                return true;
            }
            if (keyEvent.getKeyCode() == 23 || keyEvent.getKeyCode() == 66) {
                if (((Button) r0Var.findViewById(R$id.mBtnNetFb)).getVisibility() == 0) {
                    ca.o1 o1Var = ca.o1.a;
                    Context context = r0Var.a;
                    String string = context.getString(R$string.nd_fb_suc);
                    kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.nd_fb_suc)");
                    ca.o1.f(o1Var, context, string, 1, 0, 8, null);
                }
                r0Var.dismiss();
            } else {
                if ((keyEvent.getKeyCode() == 19 || keyEvent.getKeyCode() == 20) && (bVar = r0Var.c) != null) {
                    kotlin.jvm.internal.k.e(keyEvent, "event");
                    bVar.a(i, keyEvent);
                }
                r0Var.dismiss();
            }
        }
        return false;
    }

    private final void l() {
        if (this.b != null) {
            try {
                getContext().unregisterReceiver(this.b);
            } catch (Exception unused) {
                this.b = null;
            }
        }
    }

    public void a(NetworkInfo networkInfo) {
        ((TextView) findViewById(R$id.mTvErrorMsg)).setVisibility(4);
        ((Button) findViewById(R$id.mBtnNetFb)).setVisibility(4);
        b bVar = this.c;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final Context d() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0107 */
    public final void f(a aVar, NetConnectStatusView.a aVar2, String str, long j, boolean z) {
        String string;
        kotlin.jvm.internal.k.f(aVar, "channel");
        kotlin.jvm.internal.k.f(aVar2, "state");
        kotlin.jvm.internal.k.f(str, "errCode");
        ((TextView) findViewById(R$id.mTvErrorMsg)).setVisibility(4);
        int i = c.a[aVar.ordinal()];
        if (i == 1) {
            ((ImageView) findViewById(R$id.mIvRoute)).setActivated(aVar2 == NetConnectStatusView.a.c);
            ((NetConnectStatusView) findViewById(R$id.mConnectingViewRoute)).c(aVar2, j);
            if (aVar2 == NetConnectStatusView.a.d) {
                string = getContext().getString(R$string.network_detection_check_router);
                kotlin.jvm.internal.k.e(string, "context.getString(R.stri…k_detection_check_router)");
            } else {
                string = "";
            }
        } else if (i == 2) {
            ((ImageView) findViewById(R$id.mIvExtraNet)).setActivated(aVar2 == NetConnectStatusView.a.c);
            ((NetConnectStatusView) findViewById(R$id.mConnectingViewExtraNet)).c(aVar2, j);
            if (aVar2 == NetConnectStatusView.a.d) {
                string = getContext().getString(R$string.network_detection_check_network);
                kotlin.jvm.internal.k.e(string, "context.getString(R.stri…_detection_check_network)");
            } else {
                string = "";
            }
        } else if (i != 3) {
            string = "";
        } else {
            ((ImageView) findViewById(R$id.mIvServer)).setActivated(aVar2 == NetConnectStatusView.a.c);
            ((NetConnectStatusView) findViewById(R$id.mConnectingViewServer)).c(aVar2, j);
            if (!z) {
                string = "";
            } else if (aVar2 == NetConnectStatusView.a.d) {
                int i2 = R$id.mBtnNetFb;
                ((Button) findViewById(i2)).setVisibility(0);
                ((Button) findViewById(i2)).requestFocusFromTouch();
                ((Button) findViewById(i2)).requestFocus();
                string = str + this.a.getString(R$string.cdn_ea7_2);
            } else {
                string = str + this.a.getString(R$string.cdn_ea7);
            }
        }
        if (string.length() > 0) {
            h(string);
        }
    }

    public final void k(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "iNetConnectChanged");
        this.c = bVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        l();
        super.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i();
        e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }
}
