package m9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import ca.p1;
import com.module.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x extends e9.e {
    private Boolean G0;
    public Map<Integer, View> H0 = new LinkedHashMap();
    private String F0 = "";

    public void C9() {
        this.H0.clear();
    }

    public View F9(int i) {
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

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H9(x xVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(xVar, "this$0");
        if (keyEvent.getAction() == 0) {
            if (keyEvent.getKeyCode() == 4) {
                xVar.n9();
                return true;
            }
            xVar.n9();
        }
        return false;
    }

    private final void J9() {
        Context contextG6;
        String string;
        Context contextG7;
        Boolean bool = this.G0;
        if (bool != null) {
            kotlin.jvm.internal.k.c(bool);
            String str = "";
            if (!bool.booleanValue() ? !((contextG6 = G6()) == null || (string = contextG6.getString(R.string.vod_menu_player_1)) == null) : !((contextG7 = G6()) == null || (string = contextG7.getString(R.string.vod_menu_player_2)) == null)) {
                str = string;
            }
            ((TextView) F9(R.id.mTvPlayer)).setText('(' + str + ')');
            Boolean bool2 = this.G0;
            kotlin.jvm.internal.k.c(bool2);
            p1.a.f(bool2.booleanValue() ? "Player 2" : "Player 1");
        }
    }

    public final void G9(Boolean bool) {
        this.G0 = bool;
        Dialog dialogP9 = p9();
        boolean z = false;
        if (dialogP9 != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            J9();
        }
    }

    public final void I9(String str) {
        kotlin.jvm.internal.k.f(str, "msg");
        this.F0 = str;
        Dialog dialogP9 = p9();
        boolean z = false;
        if (dialogP9 != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            ((TextView) F9(R.id.mTextError)).setText(this.F0);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_error_msg, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) F9(R.id.mTextAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String string = contextG6.getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string, "context!!.getString(R.string.error_dialog_account)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = (TextView) F9(R.id.mTextVersion);
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        String string2 = contextG7.getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string2, "context!!.getString(R.string.error_dialog_version)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{m2.c.m(G6())}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView2.setText(str2);
        ((TextView) F9(R.id.mTextError)).setText(this.F0);
        J9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setCancelable(true);
        }
        Dialog dialogP10 = p9();
        if (dialogP10 != null) {
            dialogP10.setCanceledOnTouchOutside(true);
        }
        Dialog dialogP11 = p9();
        if (dialogP11 != null) {
            dialogP11.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: m9.w
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return x.H9(this.a, dialogInterface, i, keyEvent);
                }
            });
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }
}
