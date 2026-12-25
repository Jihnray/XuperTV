package m9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import com.module.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s0 extends e9.e implements TextWatcher, View.OnKeyListener {
    private View F0;
    private String G0;
    private String H0;
    private int I0;
    private final Context J0;
    public Map<Integer, View> K0;

    public void C9() {
        this.K0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.K0;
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

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public s0(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.K0 = new LinkedHashMap();
        this.G0 = "";
        this.H0 = "";
        this.J0 = context;
    }

    private final void H9() {
        ((EditText) G9(R.id.mEditFirstOne)).setText("");
        ((EditText) G9(R.id.mEditSecondOne)).setText("");
        ((EditText) G9(R.id.mEditThirdOne)).setText("");
        ((EditText) G9(R.id.mEditFourthOne)).setText("");
        ((EditText) G9(R.id.mEditNewFirstOne)).setText("");
        ((EditText) G9(R.id.mEditNewSecondOne)).setText("");
        ((EditText) G9(R.id.mEditNewThirdOne)).setText("");
        ((EditText) G9(R.id.mEditNewFourthOne)).setText("");
    }

    private final boolean I9() {
        return j9.d.d.c();
    }

    private final void J9() {
        if (TextUtils.isEmpty(this.G0) || this.G0.length() < 4) {
            if (I9()) {
                this.I0 = 0;
                N9(R.string.input_more_error_tip, R.color.setting_error_color);
                return;
            }
            int i = this.I0 + 1;
            this.I0 = i;
            if (i >= 10) {
                j9.e.a.h();
            }
            N9(R.string.old_pwd_error, R.color.setting_error_color);
            return;
        }
        String str = this.G0;
        j9.e.a aVar = j9.e.a;
        if (!kotlin.jvm.internal.k.a(str, aVar.b())) {
            if (I9()) {
                this.I0 = 0;
                N9(R.string.input_more_error_tip, R.color.setting_error_color);
                return;
            }
            int i2 = this.I0 + 1;
            this.I0 = i2;
            if (i2 >= 10) {
                aVar.h();
            }
            N9(R.string.old_pwd_error, R.color.setting_error_color);
            return;
        }
        if (TextUtils.isEmpty(this.H0) || this.H0.length() < 4) {
            N9(R.string.new_pwd_error, R.color.setting_error_color);
            return;
        }
        if (kotlin.jvm.internal.k.a(this.H0, this.G0)) {
            N9(R.string.pwd_consistent, R.color.setting_error_color);
            return;
        }
        if (I9()) {
            this.I0 = 0;
            N9(R.string.input_more_error_tip, R.color.setting_error_color);
            return;
        }
        aVar.a();
        this.I0 = 0;
        aVar.e(this.H0);
        H9();
        j9.d.b bVar = j9.d.d;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        Context applicationContext = contextG6.getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext, "context!!.applicationContext");
        String strG7 = g7(R.string.pwd_modify_suc);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.pwd_modify_suc)");
        j9.d.b.f(bVar, applicationContext, strG7, false, 4, null);
        n9();
    }

    private final void K9() {
        ((Button) G9(R.id.mButtonConfirm)).setOnClickListener(new View.OnClickListener() { // from class: m9.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s0.L9(this.a, view);
            }
        });
        int i = R.id.mEditFirstOne;
        ((EditText) G9(i)).addTextChangedListener(this);
        int i2 = R.id.mEditSecondOne;
        ((EditText) G9(i2)).addTextChangedListener(this);
        int i3 = R.id.mEditThirdOne;
        ((EditText) G9(i3)).addTextChangedListener(this);
        int i4 = R.id.mEditFourthOne;
        ((EditText) G9(i4)).addTextChangedListener(this);
        int i5 = R.id.mEditNewFirstOne;
        ((EditText) G9(i5)).addTextChangedListener(this);
        int i6 = R.id.mEditNewSecondOne;
        ((EditText) G9(i6)).addTextChangedListener(this);
        int i7 = R.id.mEditNewThirdOne;
        ((EditText) G9(i7)).addTextChangedListener(this);
        int i8 = R.id.mEditNewFourthOne;
        ((EditText) G9(i8)).addTextChangedListener(this);
        ((EditText) G9(i)).setOnKeyListener(this);
        ((EditText) G9(i2)).setOnKeyListener(this);
        ((EditText) G9(i3)).setOnKeyListener(this);
        ((EditText) G9(i4)).setOnKeyListener(this);
        ((EditText) G9(i5)).setOnKeyListener(this);
        ((EditText) G9(i6)).setOnKeyListener(this);
        ((EditText) G9(i7)).setOnKeyListener(this);
        ((EditText) G9(i8)).setOnKeyListener(this);
        ((Button) G9(R.id.mButtonCancel)).setOnClickListener(new View.OnClickListener() { // from class: m9.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s0.M9(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L9(s0 s0Var, View view) {
        kotlin.jvm.internal.k.f(s0Var, "this$0");
        s0Var.O9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M9(s0 s0Var, View view) {
        kotlin.jvm.internal.k.f(s0Var, "this$0");
        s0Var.m9();
    }

    private final void N9(int i, int i2) {
        j9.d.b bVar = j9.d.d;
        Context context = this.J0;
        String string = a7().getString(i);
        kotlin.jvm.internal.k.e(string, "resources.getString(textId)");
        j9.d.b.f(bVar, context, string, false, 4, null);
    }

    private final void O9() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) ((EditText) G9(R.id.mEditFirstOne)).getText());
        sb2.append((Object) ((EditText) G9(R.id.mEditSecondOne)).getText());
        sb2.append((Object) ((EditText) G9(R.id.mEditThirdOne)).getText());
        sb2.append((Object) ((EditText) G9(R.id.mEditFourthOne)).getText());
        this.G0 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append((Object) ((EditText) G9(R.id.mEditNewFirstOne)).getText());
        sb3.append((Object) ((EditText) G9(R.id.mEditNewSecondOne)).getText());
        sb3.append((Object) ((EditText) G9(R.id.mEditNewThirdOne)).getText());
        sb3.append((Object) ((EditText) G9(R.id.mEditNewFourthOne)).getText());
        this.H0 = sb3.toString();
        J9();
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_modify_parent_pwd, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        H9();
        K9();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(view, "view");
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int id = view.getId();
        int i2 = R.id.mEditFirstOne;
        if (id != i2) {
            int i3 = R.id.mEditSecondOne;
            if (id == i3) {
                switch (i) {
                    case 19:
                        break;
                    case 20:
                        if (((AutoLinearLayout) G9(R.id.mLayoutSetNewPassword)).getVisibility() != 0) {
                            ((Button) G9(R.id.mButtonConfirm)).requestFocus();
                        } else {
                            ((EditText) G9(R.id.mEditNewSecondOne)).requestFocus();
                        }
                        break;
                    case 21:
                        ((EditText) G9(i2)).requestFocus();
                        break;
                    case 22:
                        ((EditText) G9(R.id.mEditThirdOne)).requestFocus();
                        break;
                    default:
                        return false;
                }
            } else {
                int i4 = R.id.mEditThirdOne;
                if (id == i4) {
                    if (i != 19) {
                        if (i == 21) {
                            ((EditText) G9(i3)).requestFocus();
                        } else {
                            if (i != 22) {
                                return false;
                            }
                            ((EditText) G9(R.id.mEditFourthOne)).requestFocus();
                        }
                    }
                } else if (id != R.id.mEditFourthOne) {
                    int i5 = R.id.mEditNewFirstOne;
                    if (id != i5) {
                        int i6 = R.id.mEditNewSecondOne;
                        if (id != i6) {
                            int i7 = R.id.mEditNewThirdOne;
                            if (id != i7) {
                                if (id != R.id.mEditNewFourthOne) {
                                    return false;
                                }
                                if (i == 21) {
                                    ((EditText) G9(i7)).requestFocus();
                                } else if (i != 22) {
                                    return false;
                                }
                            } else if (i == 21) {
                                ((EditText) G9(i6)).requestFocus();
                            } else {
                                if (i != 22) {
                                    return false;
                                }
                                ((EditText) G9(R.id.mEditNewFourthOne)).requestFocus();
                            }
                        } else if (i == 19) {
                            ((EditText) G9(i3)).requestFocus();
                        } else if (i == 21) {
                            ((EditText) G9(i5)).requestFocus();
                        } else {
                            if (i != 22) {
                                return false;
                            }
                            ((EditText) G9(R.id.mEditNewThirdOne)).requestFocus();
                        }
                    } else {
                        if (i != 22) {
                            return false;
                        }
                        ((EditText) G9(R.id.mEditNewSecondOne)).requestFocus();
                    }
                } else if (i != 19) {
                    if (i == 21) {
                        ((EditText) G9(i4)).requestFocus();
                    } else if (i != 22) {
                        return false;
                    }
                }
            }
        } else if (i != 19) {
            if (i != 20) {
                if (i != 22) {
                    return false;
                }
                ((EditText) G9(R.id.mEditSecondOne)).requestFocus();
            } else if (((AutoLinearLayout) G9(R.id.mLayoutSetNewPassword)).getVisibility() == 0) {
                ((EditText) G9(R.id.mEditNewFirstOne)).requestFocus();
            } else {
                ((Button) G9(R.id.mButtonConfirm)).requestFocus();
            }
        }
        return true;
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!TextUtils.isEmpty(String.valueOf(editable))) {
            int i = R.id.mEditFirstOne;
            if (((EditText) G9(i)).hasFocus() && ((EditText) G9(i)).length() == 1) {
                ((EditText) G9(R.id.mEditSecondOne)).requestFocus();
                return;
            }
            int i2 = R.id.mEditSecondOne;
            if (((EditText) G9(i2)).hasFocus() && ((EditText) G9(i2)).length() == 1) {
                ((EditText) G9(R.id.mEditThirdOne)).requestFocus();
                return;
            }
            int i3 = R.id.mEditThirdOne;
            if (((EditText) G9(i3)).hasFocus() && ((EditText) G9(i3)).length() == 1) {
                ((EditText) G9(R.id.mEditFourthOne)).requestFocus();
                return;
            }
            int i4 = R.id.mEditFourthOne;
            if (((EditText) G9(i4)).hasFocus() && ((EditText) G9(i4)).length() == 1) {
                ((EditText) G9(R.id.mEditNewFirstOne)).requestFocus();
                return;
            }
            int i5 = R.id.mEditNewFirstOne;
            if (((EditText) G9(i5)).hasFocus() && ((EditText) G9(i5)).length() == 1) {
                ((EditText) G9(R.id.mEditNewSecondOne)).requestFocus();
                return;
            }
            int i6 = R.id.mEditNewSecondOne;
            if (((EditText) G9(i6)).hasFocus() && ((EditText) G9(i6)).length() == 1) {
                ((EditText) G9(R.id.mEditNewThirdOne)).requestFocus();
                return;
            }
            int i7 = R.id.mEditNewThirdOne;
            if (((EditText) G9(i7)).hasFocus() && ((EditText) G9(i7)).length() == 1) {
                ((EditText) G9(R.id.mEditNewFourthOne)).requestFocus();
                return;
            }
            int i8 = R.id.mEditNewFourthOne;
            if (((EditText) G9(i8)).hasFocus() && ((EditText) G9(i8)).length() == 1) {
                ((Button) G9(R.id.mButtonConfirm)).requestFocus();
            }
        }
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(980), bd.b.g(763));
        }
    }

    public void h8() {
        super.h8();
        H9();
    }
}
