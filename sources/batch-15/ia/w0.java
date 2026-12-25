package ia;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoRelativeLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w0 extends Dialog {
    private boolean a;
    private final Runnable b;
    private a c;

    public interface a {
        void a(int i, KeyEvent keyEvent);
    }

    private final void f() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: ia.v0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return w0.g(this.a, dialogInterface, i, keyEvent);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(Context context, boolean z) {
        super(context, R.style.Dialog_Fullscreen);
        kotlin.jvm.internal.k.f(context, "context");
        this.a = z;
        setContentView(R.layout.dialog_palyer_feedback);
        this.b = new Runnable() { // from class: ia.u0
            @Override // java.lang.Runnable
            public final void run() {
                w0.c(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(w0 w0Var) {
        kotlin.jvm.internal.k.f(w0Var, "this$0");
        if (w0Var.isShowing()) {
            w0Var.dismiss();
        }
    }

    private final void d() {
        Context context;
        int i;
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) findViewById(R.id.mTvAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string = getContext().getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string, "context.getString(R.string.error_dialog_account)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = (TextView) findViewById(R.id.mTvVersion);
        String string2 = getContext().getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string2, "context.getString(R.string.error_dialog_version)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{m2.c.m(getContext())}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView2.setText(str2);
        ((TextView) findViewById(R.id.mTvError)).setText(getContext().getString(R.string.error_code_play_type) + "23" + getContext().getString(R.string.cdn_ec23));
        if (this.a) {
            context = getContext();
            i = R.string.vod_menu_player_2;
        } else {
            context = getContext();
            i = R.string.vod_menu_player_1;
        }
        String string3 = context.getString(i);
        kotlin.jvm.internal.k.e(string3, "if (isJik) context.getSt…string.vod_menu_player_1)");
        ((TextView) findViewById(R.id.mTvPlayer)).setText('(' + string3 + ')');
        ca.p1.a.f(this.a ? "Player 2" : "Player 1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(w0 w0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        a aVar;
        kotlin.jvm.internal.k.f(w0Var, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (keyEvent.getKeyCode() == 4) {
            w0Var.dismiss();
            return true;
        }
        if (keyEvent.getKeyCode() == 23 || keyEvent.getKeyCode() == 66) {
            int i2 = R.id.mBtnFeedback;
            ((Button) w0Var.findViewById(i2)).clearFocus();
            ((AutoRelativeLayout) w0Var.findViewById(R.id.mLayoutFeedback)).setVisibility(8);
            ((TextView) w0Var.findViewById(R.id.mTvFbSuccess)).setVisibility(0);
            ((Button) w0Var.findViewById(i2)).removeCallbacks(w0Var.b);
            ((Button) w0Var.findViewById(i2)).postDelayed(w0Var.b, 3000L);
            return false;
        }
        if ((keyEvent.getKeyCode() == 19 || keyEvent.getKeyCode() == 20) && (aVar = w0Var.c) != null) {
            kotlin.jvm.internal.k.e(keyEvent, "event");
            aVar.a(i, keyEvent);
        }
        w0Var.dismiss();
        return false;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ((Button) findViewById(R.id.mBtnFeedback)).removeCallbacks(this.b);
        ((AutoRelativeLayout) findViewById(R.id.mLayoutFeedback)).setVisibility(0);
        ((TextView) findViewById(R.id.mTvFbSuccess)).setVisibility(8);
        super.dismiss();
    }

    public final void e(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "iKeyLister");
        this.c = aVar;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d();
        f();
    }
}
