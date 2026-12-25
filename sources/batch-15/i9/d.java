package i9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.o;
import ca.p1;
import cb.p2;
import com.module.R;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import core.request.result.UserInfo;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m2.n;
import m9.h;
import td.f;
import td.g;
import va.q1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends e9.e implements View.OnClickListener, TextWatcher, View.OnKeyListener, q1 {
    private int H0;
    private a I0;
    private DialogInterface.OnDismissListener J0;
    private boolean K0;
    public Map<Integer, View> M0 = new LinkedHashMap();
    private final String F0 = "InputPasswordDialog";
    private String G0 = "";
    private final f L0 = g.a(new b());

    public interface a {

        /* JADX INFO: renamed from: i9.d$a$a, reason: collision with other inner class name */
        public static final class C0008a {
            public static void a(a aVar) {
            }
        }

        void cancel();

        void m0();

        void n0();

        void x();
    }

    static final class b extends l implements ee.a<p2> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final p2 invoke() {
            return new p2(d.this);
        }
    }

    public static final class c implements a {
        c() {
        }

        @Override // i9.d.a
        public void cancel() {
            a aVar = d.this.I0;
            if (aVar != null) {
                aVar.cancel();
            }
        }

        @Override // i9.d.a
        public void n0() {
            if (d.this.K0) {
                d.this.T9(true);
                d.this.O9().c("1");
                return;
            }
            d.this.n9();
            a aVar = d.this.I0;
            if (aVar != null) {
                aVar.n0();
            }
        }

        @Override // i9.d.a
        public void x() {
            a aVar = d.this.I0;
            if (aVar != null) {
                aVar.x();
            }
        }

        @Override // i9.d.a
        public void m0() {
            a.C0008a.a(this);
        }
    }

    @Override // e9.e, e9.b
    public void C9() {
        this.M0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.M0;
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

    @Override // e9.e, e9.b
    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    public final void Q9() {
        this.K0 = true;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p2 O9() {
        return (p2) this.L0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R9(d dVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        a aVar;
        k.f(dVar, "this$0");
        if (keyEvent.getAction() != 0 || (aVar = dVar.I0) == null) {
            return false;
        }
        aVar.x();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T9(boolean z) {
        ((LoadingView) G9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((EditText) G9(R.id.mEditPasswordFirst)).setEnabled(!z);
        ((EditText) G9(R.id.mEditPasswordSecond)).setEnabled(!z);
        ((EditText) G9(R.id.mEditPasswordThird)).setEnabled(!z);
        ((EditText) G9(R.id.mEditPasswordFourth)).setEnabled(!z);
        ((Button) G9(R.id.mButtonConfirm)).setEnabled(!z);
        ((Button) G9(R.id.mButtonCancel)).setEnabled(!z);
        ((TextView) G9(R.id.tvForget)).setEnabled(!z);
    }

    private final void X9() {
        ia.l.a aVar = ia.l.P0;
        if (aVar.a() || aVar.b(ia.l.c.InputPassword)) {
            return;
        }
        aVar.c(true);
        final ia.l lVar = new ia.l();
        int i = R.id.tvForget;
        TextView textView = (TextView) G9(i);
        k.e(textView, "tvForget");
        lVar.ba(textView);
        lVar.Z9(ia.l.b.TOP_LEFT);
        lVar.X9(R.layout.layout_guide_child_lock_input);
        lVar.Y9(0, 40);
        ((TextView) G9(i)).postDelayed(new Runnable() { // from class: i9.c
            @Override // java.lang.Runnable
            public final void run() {
                d.Y9(this.a, lVar);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y9(d dVar, ia.l lVar) {
        k.f(dVar, "this$0");
        k.f(lVar, "$guideDialog");
        o oVarO6 = dVar.O6();
        if (oVarO6 != null) {
            lVar.B9(oVarO6, "ChildLockGuide");
            ia.l.P0.d(ia.l.c.InputPassword, true);
        }
    }

    private final void Z9() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) ((EditText) G9(R.id.mEditPasswordFirst)).getText());
        sb.append((Object) ((EditText) G9(R.id.mEditPasswordSecond)).getText());
        sb.append((Object) ((EditText) G9(R.id.mEditPasswordThird)).getText());
        sb.append((Object) ((EditText) G9(R.id.mEditPasswordFourth)).getText());
        this.G0 = sb.toString();
        if (P9()) {
            this.H0 = 0;
            L9();
            String strG7 = g7(R.string.input_more_error_tip);
            k.e(strG7, "getString(R.string.input_more_error_tip)");
            U9(strG7, false);
            return;
        }
        if (!TextUtils.isEmpty(this.G0)) {
            String str = this.G0;
            j9.e.a aVar = j9.e.a;
            if (k.a(str, aVar.b())) {
                this.H0 = 0;
                aVar.a();
                aVar.g(System.currentTimeMillis());
                M9();
                a aVar2 = this.I0;
                if (aVar2 != null) {
                    k.c(aVar2);
                    aVar2.n0();
                }
                aVar.f(System.currentTimeMillis());
                N9();
                if (!this.K0) {
                    n9();
                    return;
                } else {
                    T9(true);
                    O9().c("1");
                    return;
                }
            }
        }
        L9();
        if (P9()) {
            this.H0 = 0;
            String strG8 = g7(R.string.input_more_error_tip);
            k.e(strG8, "getString(R.string.input_more_error_tip)");
            U9(strG8, false);
            return;
        }
        int i = this.H0 + 1;
        this.H0 = i;
        if (i >= 10) {
            j9.e.a.h();
        }
        String strG9 = g7(R.string.pwd_input_error);
        k.e(strG9, "getString(R.string.pwd_input_error)");
        U9(strG9, false);
    }

    @Override // va.q1
    public void D1() {
        a aVar = this.I0;
        if (aVar != null) {
            k.c(aVar);
            aVar.m0();
        }
        T9(false);
        n9();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if (r3.equals("aaa100027") == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r3.equals("aaa100028") == false) goto L15;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // va.q1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K3(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "errCode"
            kotlin.jvm.internal.k.f(r3, r0)
            r0 = 0
            r2.T9(r0)
            int r1 = r3.hashCode()
            switch(r1) {
                case -338366875: goto L35;
                case -338366874: goto L2b;
                case 68379: goto L12;
                default: goto L11;
            }
        L11:
            goto L63
        L12:
            java.lang.String r1 = "EA7"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L63
            int r3 = com.module.R.string.network_timed_out
            java.lang.String r3 = r2.g7(r3)
            java.lang.String r1 = "getString(R.string.network_timed_out)"
            kotlin.jvm.internal.k.e(r3, r1)
            r2.U9(r3, r0)
            goto L72
        L2b:
            java.lang.String r1 = "aaa100028"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L3f
            goto L63
        L35:
            java.lang.String r1 = "aaa100027"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L3f
            goto L63
        L3f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r1 = com.module.R.string.error_code_net_type
            java.lang.String r1 = r2.g7(r1)
            r3.append(r1)
            r1 = 50
            r3.append(r1)
            int r1 = com.module.R.string.cdn_ee2
            java.lang.String r1 = r2.g7(r1)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r2.U9(r3, r0)
            goto L72
        L63:
            int r3 = com.module.R.string.cr_switch_open_failed
            java.lang.String r3 = r2.g7(r3)
            java.lang.String r1 = "getString(R.string.cr_switch_open_failed)"
            kotlin.jvm.internal.k.e(r3, r1)
            r2.U9(r3, r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i9.d.K3(java.lang.String):void");
    }

    public final void L9() {
        int i = R.id.mEditPasswordFirst;
        ((EditText) G9(i)).setText("");
        ((EditText) G9(R.id.mEditPasswordSecond)).setText("");
        ((EditText) G9(R.id.mEditPasswordThird)).setText("");
        ((EditText) G9(R.id.mEditPasswordFourth)).setText("");
        ((EditText) G9(i)).requestFocus();
    }

    public final void M9() {
        ((EditText) G9(R.id.mEditPasswordFirst)).setText("");
        ((EditText) G9(R.id.mEditPasswordSecond)).setText("");
        ((EditText) G9(R.id.mEditPasswordThird)).setText("");
        ((EditText) G9(R.id.mEditPasswordFourth)).setText("");
        ((DialogBottomBar) G9(R.id.mBottomBar)).e();
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_input_password, viewGroup, false);
    }

    public final void N9() {
        ((EditText) G9(R.id.mEditPasswordFirst)).setText("");
        ((EditText) G9(R.id.mEditPasswordSecond)).setText("");
        ((EditText) G9(R.id.mEditPasswordThird)).setText("");
        ((EditText) G9(R.id.mEditPasswordFourth)).setText("");
    }

    public final boolean P9() {
        return j9.d.d.c();
    }

    public final void S9() {
        ((Button) G9(R.id.mButtonConfirm)).setOnClickListener(this);
        ((Button) G9(R.id.mButtonCancel)).setOnClickListener(this);
        int i = R.id.tvForget;
        ((TextView) G9(i)).setOnClickListener(this);
        int i2 = R.id.mEditPasswordFirst;
        ((EditText) G9(i2)).addTextChangedListener(this);
        int i3 = R.id.mEditPasswordSecond;
        ((EditText) G9(i3)).addTextChangedListener(this);
        int i4 = R.id.mEditPasswordThird;
        ((EditText) G9(i4)).addTextChangedListener(this);
        int i5 = R.id.mEditPasswordFourth;
        ((EditText) G9(i5)).addTextChangedListener(this);
        ((EditText) G9(i2)).setOnKeyListener(this);
        ((EditText) G9(i3)).setOnKeyListener(this);
        ((EditText) G9(i4)).setOnKeyListener(this);
        ((EditText) G9(i5)).setOnKeyListener(this);
        if (k2.a.a.a().H()) {
            X9();
        } else {
            ((TextView) G9(i)).setVisibility(8);
        }
    }

    public void T7(boolean z) {
        if (z) {
            M9();
        }
        super.T7(z);
    }

    public final void U9(String str, boolean z) {
        k.f(str, "msg");
        ((DialogBottomBar) G9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    public final void V9(DialogInterface.OnDismissListener onDismissListener) {
        k.f(onDismissListener, "onDismissListener");
        this.J0 = onDismissListener;
    }

    public final void W9(a aVar) {
        this.I0 = aVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        ((DialogBottomBar) G9(R.id.mBottomBar)).e();
        int i = R.id.mEditPasswordFirst;
        if (((EditText) G9(i)).hasFocus() && ((EditText) G9(i)).length() == 1) {
            ((EditText) G9(R.id.mEditPasswordSecond)).requestFocus();
            return;
        }
        int i2 = R.id.mEditPasswordSecond;
        if (((EditText) G9(i2)).hasFocus() && ((EditText) G9(i2)).length() == 1) {
            ((EditText) G9(R.id.mEditPasswordThird)).requestFocus();
            return;
        }
        int i3 = R.id.mEditPasswordThird;
        if (((EditText) G9(i3)).hasFocus() && ((EditText) G9(i3)).length() == 1) {
            ((EditText) G9(R.id.mEditPasswordFourth)).requestFocus();
            return;
        }
        int i4 = R.id.mEditPasswordFourth;
        if (((EditText) G9(i4)).hasFocus() && ((EditText) G9(i4)).length() == 1) {
            ((Button) G9(R.id.mButtonConfirm)).requestFocus();
        }
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        k.f(view, "view");
        if (this.K0) {
            TextView textView = (TextView) G9(R.id.mDialogTitle);
            Context contextG6 = G6();
            k.c(contextG6);
            textView.setText(contextG6.getResources().getString(R.string.adult_live_channels));
            ((TextView) G9(R.id.mTvPwd)).setVisibility(8);
            int i = R.id.mTvOpenLiveAdult;
            ((TextView) G9(i)).setVisibility(0);
            TextView textView2 = (TextView) G9(i);
            Context contextG7 = G6();
            k.c(contextG7);
            textView2.setText(Html.fromHtml(contextG7.getResources().getString(R.string.adult_need_pwd_to_show_live)));
        }
        S9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        a aVar = this.I0;
        if (aVar != null) {
            aVar.cancel();
        }
        M9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k.f(view, "v");
        int id2 = view.getId();
        if (id2 == R.id.mButtonConfirm) {
            Z9();
            return;
        }
        if (id2 == R.id.mButtonCancel) {
            M9();
            a aVar = this.I0;
            if (aVar != null) {
                aVar.cancel();
            }
            n9();
            return;
        }
        if (id2 == R.id.tvForget) {
            p1.a.m();
            UserInfo userInfoX = e0.a.x();
            if (!k.a(userInfoX != null ? userInfoX.getHasPwd() : null, "0")) {
                h hVar = new h();
                hVar.M9(this.I0);
                hVar.M9(new c());
                o oVarO6 = O6();
                k.c(oVarO6);
                hVar.B9(oVarO6, "CheckLoginPwdDialog");
                return;
            }
            if (n.a.c()) {
                j9.d.b bVar = j9.d.d;
                Context contextG6 = G6();
                k.c(contextG6);
                Context contextG7 = G6();
                k.c(contextG7);
                String string = contextG7.getString(R.string.adult_reset_child_pwd_without_pwd_tips_other);
                k.e(string, "context!!.getString(R.st…d_without_pwd_tips_other)");
                bVar.e(contextG6, string, true);
                return;
            }
            j9.d.b bVar2 = j9.d.d;
            Context contextG8 = G6();
            k.c(contextG8);
            Context contextG9 = G6();
            k.c(contextG9);
            String string2 = contextG9.getString(R.string.adult_reset_child_pwd_without_pwd_tips_own);
            k.e(string2, "context!!.getString(R.st…pwd_without_pwd_tips_own)");
            bVar2.e(contextG8, string2, true);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.J0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        k.f(view, "view");
        k.f(keyEvent, "keyEvent");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int id2 = view.getId();
        int i2 = R.id.mEditPasswordFirst;
        if (id2 != i2) {
            int i3 = R.id.mEditPasswordSecond;
            if (id2 != i3) {
                int i4 = R.id.mEditPasswordThird;
                if (id2 == i4) {
                    if (i != 19) {
                        if (i == 21) {
                            ((EditText) G9(i3)).requestFocus();
                        } else {
                            if (i != 22) {
                                return false;
                            }
                            ((EditText) G9(R.id.mEditPasswordFourth)).requestFocus();
                        }
                    }
                } else {
                    if (id2 != R.id.mEditPasswordFourth) {
                        return false;
                    }
                    if (i != 19) {
                        if (i == 21) {
                            ((EditText) G9(i4)).requestFocus();
                        } else if (i != 22) {
                            return false;
                        }
                    }
                }
            } else if (i != 19) {
                if (i == 21) {
                    ((EditText) G9(i2)).requestFocus();
                } else {
                    if (i != 22) {
                        return false;
                    }
                    ((EditText) G9(R.id.mEditPasswordThird)).requestFocus();
                }
            }
        } else if (i != 19 && i != 21) {
            if (i != 22) {
                return false;
            }
            ((EditText) G9(R.id.mEditPasswordSecond)).requestFocus();
        }
        return true;
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void g8() {
        Window window;
        super.g8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            window = dialogP9.getWindow();
        } else {
            window = null;
        }
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = bd.b.j(980);
            int iG = bd.b.g(680);
            attributes.height = iG;
            window.setLayout(attributes.width, iG);
        }
        Dialog dialogP10 = p9();
        if (dialogP10 != null) {
            dialogP10.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: i9.b
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return d.R9(this.a, dialogInterface, i, keyEvent);
                }
            });
        }
    }
}
