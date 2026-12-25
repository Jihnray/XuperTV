package m9;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.module.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c1 extends e9.e {
    public Map<Integer, View> F0 = new LinkedHashMap();

    public void C9() {
        this.F0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.F0;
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

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_user_token_invalid, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        eb.e0 e0Var = eb.e0.a;
        String strY = kotlin.jvm.internal.k.a(e0Var.d(), "6") ? e0Var.y() : e0Var.o();
        TextView textView = (TextView) E9(R.id.mTextAccount);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String string = contextG6.getString(R.string.error_dialog_account);
        kotlin.jvm.internal.k.e(string, "context!!.getString(R.string.error_dialog_account)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strY}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = (TextView) E9(R.id.mTextVersion);
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        String string2 = contextG7.getString(R.string.error_dialog_version);
        kotlin.jvm.internal.k.e(string2, "context!!.getString(R.string.error_dialog_version)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{m2.c.m(G6())}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView2.setText(str2);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        m9();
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
}
