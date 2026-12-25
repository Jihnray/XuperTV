package i9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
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
import cb.p2;
import com.module.R;
import com.module.childlock.view.MarqueTextView;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.f;
import td.g;
import va.q1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends e9.e implements View.OnClickListener, TextWatcher, View.OnKeyListener, q1 {
    private int H0;
    private a I0;
    private boolean J0;
    private DialogInterface.OnDismissListener K0;
    private boolean L0;
    public Map<Integer, View> N0 = new LinkedHashMap();
    private final String F0 = "SetPasswordDialog";
    private String G0 = "";
    private final f M0 = g.a(new b());

    public interface a {

        /* JADX INFO: renamed from: i9.e$a$a, reason: collision with other inner class name */
        public static final class C0009a {
            public static void a(a aVar) {
            }
        }

        void a3();

        void f2();

        void m0();

        void s2();
    }

    static final class b extends l implements ee.a<p2> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final p2 invoke() {
            return new p2(e.this);
        }
    }

    @Override // e9.e, e9.b
    public void C9() {
        this.N0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.N0;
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

    public final void H9() {
        this.L0 = true;
    }

    public final void O9() {
        this.J0 = true;
    }

    @Override // e9.e, e9.b
    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    private final p2 G9() {
        return (p2) this.M0.getValue();
    }

    private final void J9(boolean z) {
        ((LoadingView) E9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((EditText) E9(R.id.mEditFirst)).setEnabled(!z);
        ((EditText) E9(R.id.mEditSecond)).setEnabled(!z);
        ((EditText) E9(R.id.mEditThird)).setEnabled(!z);
        ((EditText) E9(R.id.mEditFourth)).setEnabled(!z);
        ((Button) E9(R.id.mButtonConfirm)).setEnabled(!z);
        ((Button) E9(R.id.mButtonTwoConfirm)).setEnabled(!z);
        ((Button) E9(R.id.mButtonCancel)).setEnabled(!z);
    }

    private final void M9() {
        if (TextUtils.isEmpty(this.G0) || this.G0.length() < 4) {
            String strG7 = g7(R.string.pwd_input_format_error);
            k.e(strG7, "getString(R.string.pwd_input_format_error)");
            K9(strG7, false);
            return;
        }
        j9.e.a aVar = j9.e.a;
        aVar.a();
        this.H0 = 0;
        aVar.e(this.G0);
        F9();
        a aVar2 = this.I0;
        if (aVar2 != null) {
            k.c(aVar2);
            aVar2.s2();
        }
        j9.d.b bVar = j9.d.d;
        Context contextG6 = G6();
        k.c(contextG6);
        String strG8 = g7(R.string.pwd_set_suc);
        k.e(strG8, "getString(R.string.pwd_set_suc)");
        j9.d.b.f(bVar, contextG6, strG8, false, 4, null);
        if (this.L0) {
            J9(true);
            G9().c("1");
        } else {
            n9();
        }
        aVar.f(System.currentTimeMillis());
    }

    private final void P9() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) ((EditText) E9(R.id.mEditFirst)).getText());
        sb.append((Object) ((EditText) E9(R.id.mEditSecond)).getText());
        sb.append((Object) ((EditText) E9(R.id.mEditThird)).getText());
        sb.append((Object) ((EditText) E9(R.id.mEditFourth)).getText());
        this.G0 = sb.toString();
        M9();
    }

    @Override // va.q1
    public void D1() {
        a aVar = this.I0;
        if (aVar != null) {
            k.c(aVar);
            aVar.m0();
        }
        J9(false);
        n9();
    }

    public final void F9() {
        ((EditText) E9(R.id.mEditFirst)).setText("");
        ((EditText) E9(R.id.mEditSecond)).setText("");
        ((EditText) E9(R.id.mEditThird)).setText("");
        ((EditText) E9(R.id.mEditFourth)).setText("");
    }

    public final void I9() {
        int i = R.id.mButtonConfirm;
        ((Button) E9(i)).setOnClickListener(this);
        int i2 = R.id.mButtonCancel;
        ((Button) E9(i2)).setOnClickListener(this);
        ((Button) E9(R.id.mButtonTwoConfirm)).setOnClickListener(this);
        int i3 = R.id.mEditFirst;
        ((EditText) E9(i3)).addTextChangedListener(this);
        int i4 = R.id.mEditSecond;
        ((EditText) E9(i4)).addTextChangedListener(this);
        int i5 = R.id.mEditThird;
        ((EditText) E9(i5)).addTextChangedListener(this);
        int i6 = R.id.mEditFourth;
        ((EditText) E9(i6)).addTextChangedListener(this);
        ((EditText) E9(i3)).setOnKeyListener(this);
        ((EditText) E9(i4)).setOnKeyListener(this);
        ((EditText) E9(i5)).setOnKeyListener(this);
        ((EditText) E9(i6)).setOnKeyListener(this);
        ((Button) E9(i)).setOnKeyListener(this);
        ((Button) E9(i2)).setOnKeyListener(this);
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
            r2.J9(r0)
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
            r2.K9(r3, r0)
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
            r2.K9(r3, r0)
            goto L72
        L63:
            int r3 = com.module.R.string.cr_switch_open_failed
            java.lang.String r3 = r2.g7(r3)
            java.lang.String r1 = "getString(R.string.cr_switch_open_failed)"
            kotlin.jvm.internal.k.e(r3, r1)
            r2.K9(r3, r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i9.e.K3(java.lang.String):void");
    }

    public final void K9(String str, boolean z) {
        k.f(str, "msg");
        ((DialogBottomBar) E9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    public final void L9(DialogInterface.OnDismissListener onDismissListener) {
        k.f(onDismissListener, "onDismissListener");
        this.K0 = onDismissListener;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_set_password, viewGroup, true);
    }

    public final void N9(a aVar) {
        this.I0 = aVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        k.f(editable, "s");
        ((DialogBottomBar) E9(R.id.mBottomBar)).e();
        if (TextUtils.isEmpty(editable.toString())) {
            return;
        }
        int i = R.id.mEditFirst;
        if (((EditText) E9(i)).hasFocus() && ((EditText) E9(i)).length() == 1) {
            ((EditText) E9(R.id.mEditSecond)).requestFocus();
            return;
        }
        int i2 = R.id.mEditSecond;
        if (((EditText) E9(i2)).hasFocus() && ((EditText) E9(i2)).length() == 1) {
            ((EditText) E9(R.id.mEditThird)).requestFocus();
            return;
        }
        int i3 = R.id.mEditThird;
        if (((EditText) E9(i3)).hasFocus() && ((EditText) E9(i3)).length() == 1) {
            ((EditText) E9(R.id.mEditFourth)).requestFocus();
            return;
        }
        int i4 = R.id.mEditFourth;
        if (((EditText) E9(i4)).hasFocus() && ((EditText) E9(i4)).length() == 1) {
            if (this.J0) {
                ((Button) E9(R.id.mButtonTwoConfirm)).requestFocus();
            } else {
                ((Button) E9(R.id.mButtonConfirm)).requestFocus();
            }
        }
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        k.f(view, "view");
        if (this.J0) {
            ((TextView) E9(R.id.mTextPassword)).setVisibility(0);
            ((TextView) E9(R.id.mTvTips1)).setVisibility(8);
            ((TextView) E9(R.id.mTvTips2)).setVisibility(8);
            ((Button) E9(R.id.mButtonTwoConfirm)).setVisibility(0);
            ((Button) E9(R.id.mButtonConfirm)).setVisibility(8);
            ((Button) E9(R.id.mButtonCancel)).setVisibility(8);
            ((MarqueTextView) E9(R.id.mAttentionText)).setVisibility(0);
            w9(false);
        } else {
            ((TextView) E9(R.id.mTextPassword)).setVisibility(8);
            ((TextView) E9(R.id.mTvTips1)).setVisibility(0);
            ((TextView) E9(R.id.mTvTips2)).setVisibility(0);
            ((Button) E9(R.id.mButtonTwoConfirm)).setVisibility(8);
            ((Button) E9(R.id.mButtonConfirm)).setVisibility(0);
            ((Button) E9(R.id.mButtonCancel)).setVisibility(0);
            ((MarqueTextView) E9(R.id.mAttentionText)).setVisibility(8);
            w9(true);
        }
        I9();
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
            k.c(aVar);
            aVar.f2();
        }
        F9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k.f(view, "v");
        int id2 = view.getId();
        if (id2 == R.id.mButtonConfirm) {
            P9();
            return;
        }
        if (id2 != R.id.mButtonCancel) {
            if (id2 == R.id.mButtonTwoConfirm) {
                P9();
            }
        } else {
            F9();
            a aVar = this.I0;
            if (aVar != null) {
                k.c(aVar);
                aVar.f2();
            }
            n9();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.K0;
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
        a aVar = this.I0;
        if (aVar != null) {
            aVar.a3();
        }
        int id2 = view.getId();
        int i2 = R.id.mEditFirst;
        if (id2 != i2) {
            int i3 = R.id.mEditSecond;
            if (id2 != i3) {
                int i4 = R.id.mEditThird;
                if (id2 == i4) {
                    if (i != 19) {
                        if (i == 21) {
                            ((EditText) E9(i3)).requestFocus();
                        } else {
                            if (i != 22) {
                                return false;
                            }
                            ((EditText) E9(R.id.mEditFourth)).requestFocus();
                        }
                    }
                } else {
                    if (id2 != R.id.mEditFourth) {
                        return false;
                    }
                    if (i != 19) {
                        if (i == 21) {
                            ((EditText) E9(i4)).requestFocus();
                        } else if (i != 22) {
                            return false;
                        }
                    }
                }
            } else if (i != 19) {
                if (i == 21) {
                    ((EditText) E9(i2)).requestFocus();
                } else {
                    if (i != 22) {
                        return false;
                    }
                    ((EditText) E9(R.id.mEditThird)).requestFocus();
                }
            }
        } else if (i != 19 && i != 21) {
            if (i != 22) {
                return false;
            }
            ((EditText) E9(R.id.mEditSecond)).requestFocus();
        }
        return true;
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void T7(boolean z) {
        super.T7(z);
        if (z) {
            F9();
        }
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
            int iG = bd.b.g(600);
            attributes.height = iG;
            window.setLayout(attributes.width, iG);
        }
    }
}
