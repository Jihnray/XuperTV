package ia;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.module.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l1 extends androidx.fragment.app.d {
    public static final a H0 = new a(null);
    private final Context C0;
    private final String D0;
    private final long E0;
    private final b F0;
    public Map<Integer, View> G0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final l1 a(Context context, String str, long j) {
            androidx.fragment.app.o oVarA4;
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(str, "text");
            l1 l1Var = new l1(context, str, j);
            androidx.appcompat.app.c cVar = context instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) context : null;
            if (cVar != null && (oVarA4 = cVar.a4()) != null) {
                l1Var.B9(oVarA4, "reserve_match_dialog");
            }
            return l1Var;
        }
    }

    public static final class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            kotlin.jvm.internal.k.f(message, "msg");
            super.handleMessage(message);
            l1.this.n9();
        }
    }

    public void D9() {
        this.G0.clear();
    }

    public View E9(int i) {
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
        D9();
    }

    public l1(Context context, String str, long j) {
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(str, "text");
        this.G0 = new LinkedHashMap();
        this.C0 = context;
        this.D0 = str;
        this.E0 = j;
        this.F0 = new b();
    }

    private final void F9() {
        this.F0.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G9(l1 l1Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(l1Var, "this$0");
        if (keyEvent.getAction() != 0 || keyEvent.getRepeatCount() != 0) {
            return true;
        }
        l1Var.F9();
        l1Var.m9();
        return true;
    }

    private final void H9() {
        this.F0.sendEmptyMessageDelayed(1, this.E0);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_toast_view, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        ((TextView) E9(R.id.mToastText)).setText(this.D0);
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: ia.k1
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return l1.G9(this.a, dialogInterface, i, keyEvent);
                }
            });
        }
        H9();
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.LoadingDialog);
    }
}
