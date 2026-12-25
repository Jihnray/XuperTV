package com.live.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.R$id;
import com.live.R$layout;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k extends LinearLayout implements View.OnKeyListener, View.OnClickListener {
    private String a;
    private String b;
    private a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f401d;

    public interface a {
        void L3();

        void Q4(k kVar);

        void Y5(k kVar, String str, String str2);

        void x();
    }

    private final class b implements TextWatcher {
        private TextView a;
        final /* synthetic */ k b;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            kotlin.jvm.internal.k.f(charSequence, "s");
        }

        public b(k kVar, TextView textView) {
            kotlin.jvm.internal.k.f(textView, "view");
            this.b = kVar;
            this.a = textView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            kotlin.jvm.internal.k.f(editable, "s");
            if (editable.length() > 0) {
                int id = this.a.getId();
                int i = R$id.et_lock_time_one;
                if (id == i) {
                    this.b.a = editable.toString();
                    ca.n nVar = ca.n.a;
                    EditText editText = (EditText) this.b.a(i);
                    kotlin.jvm.internal.k.e(editText, "et_lock_time_one");
                    if (nVar.b(editText) < 5 || ((EditText) this.b.a(i)).getText().toString().length() < 5) {
                        return;
                    }
                    k kVar = this.b;
                    int i2 = R$id.et_lock_time_two;
                    ((EditText) kVar.a(i2)).requestFocus();
                    if (((EditText) this.b.a(i2)).getText().toString().length() > 1) {
                        ((EditText) this.b.a(i2)).setSelection(0);
                        return;
                    }
                    return;
                }
                int id2 = this.a.getId();
                int i3 = R$id.et_lock_time_two;
                if (id2 == i3) {
                    this.b.b = editable.toString();
                    ca.n nVar2 = ca.n.a;
                    EditText editText2 = (EditText) this.b.a(i3);
                    kotlin.jvm.internal.k.e(editText2, "et_lock_time_two");
                    if (nVar2.b(editText2) < 5 || ((EditText) this.b.a(i)).getText().toString().length() < 5 || ((EditText) this.b.a(i3)).getText().toString().length() < 5) {
                        return;
                    }
                    ((Button) this.b.a(R$id.btn_pwd_time_ok)).requestFocus();
                }
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            kotlin.jvm.internal.k.f(charSequence, "s");
            this.b.h();
            int id = this.a.getId();
            int i4 = R$id.et_lock_time_one;
            if (id == i4) {
                if (!TextUtils.isEmpty(this.b.a) && !TextUtils.isEmpty(charSequence.toString()) && charSequence.toString().length() > 1) {
                    String str = this.b.a;
                    if (!(str != null && charSequence.toString().length() == str.length())) {
                        ca.n nVar = ca.n.a;
                        EditText editText = (EditText) this.b.a(i4);
                        kotlin.jvm.internal.k.e(editText, "et_lock_time_one");
                        EditText editText2 = (EditText) this.b.a(R$id.et_lock_time_two);
                        kotlin.jvm.internal.k.e(editText2, "et_lock_time_two");
                        nVar.a(editText, editText2, this.b.b);
                        this.b.a = charSequence.toString();
                    }
                }
                if (TextUtils.isEmpty(charSequence.toString()) || charSequence.toString().length() < 2 || me.l.t(charSequence.toString(), ":", false, 2, null)) {
                    return;
                }
                ca.n nVar2 = ca.n.a;
                EditText editText3 = (EditText) this.b.a(i4);
                kotlin.jvm.internal.k.e(editText3, "et_lock_time_one");
                nVar2.c(editText3, ":");
                return;
            }
            int id2 = this.a.getId();
            int i5 = R$id.et_lock_time_two;
            if (id2 == i5) {
                if (!TextUtils.isEmpty(this.b.b) && !TextUtils.isEmpty(charSequence.toString()) && charSequence.toString().length() > 1) {
                    String str2 = this.b.b;
                    if (!(str2 != null && charSequence.toString().length() == str2.length())) {
                        ca.n nVar3 = ca.n.a;
                        EditText editText4 = (EditText) this.b.a(i5);
                        kotlin.jvm.internal.k.e(editText4, "et_lock_time_two");
                        EditText editText5 = (EditText) this.b.a(i4);
                        kotlin.jvm.internal.k.e(editText5, "et_lock_time_one");
                        nVar3.a(editText4, editText5, this.b.a);
                        this.b.b = charSequence.toString();
                    }
                }
                if (TextUtils.isEmpty(charSequence.toString()) || charSequence.toString().length() < 2 || me.l.t(charSequence.toString(), ":", false, 2, null)) {
                    return;
                }
                ca.n nVar4 = ca.n.a;
                EditText editText6 = (EditText) this.b.a(i5);
                kotlin.jvm.internal.k.e(editText6, "et_lock_time_two");
                nVar4.c(editText6, ":");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.k.f(context, "context");
        this.f401d = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R$layout.layout_locked_time, (ViewGroup) this, true);
        i();
    }

    public View a(int i) {
        Map<Integer, View> map = this.f401d;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (i == 4) {
            g();
            a aVar = this.c;
            if (aVar != null) {
                aVar.L3();
            }
            return true;
        }
        a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.x();
        }
        if (keyEvent != null && keyEvent.getAction() == 0) {
            if (view != null && view.getId() == R$id.et_lock_time_one) {
                switch (i) {
                    case 19:
                        return true;
                    case 20:
                        ((Button) a(R$id.btn_pwd_time_ok)).requestFocus();
                        return true;
                    case 21:
                        if (((EditText) a(R$id.et_lock_time_one)).getSelectionStart() == 0) {
                            return true;
                        }
                    default:
                        return false;
                }
            } else {
                if (!(view != null && view.getId() == R$id.et_lock_time_two)) {
                    if (!(view != null && view.getId() == R$id.btn_pwd_time_ok)) {
                        if (view != null && view.getId() == R$id.btn_pwd_time_unlock) {
                            switch (i) {
                                case 19:
                                    ((Button) a(R$id.btn_pwd_time_ok)).requestFocus();
                                    return true;
                                case 20:
                                case 21:
                                case 22:
                                    return true;
                            }
                        }
                    } else {
                        if (i == 19) {
                            ((EditText) a(R$id.et_lock_time_one)).requestFocus();
                            return true;
                        }
                        if (i == 21 || i == 22) {
                            return true;
                        }
                    }
                } else {
                    if (i == 19) {
                        return true;
                    }
                    if (i == 20) {
                        ((Button) a(R$id.btn_pwd_time_ok)).requestFocus();
                        return true;
                    }
                    if (i == 22) {
                        int i2 = R$id.et_lock_time_two;
                        if (((EditText) a(i2)).getSelectionStart() + 1 == ((EditText) a(i2)).getText().length()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private final void i() {
        int i = R$id.et_lock_time_one;
        ((EditText) a(i)).requestFocus();
        setOnKeyListener(this);
        ((EditText) a(i)).setOnKeyListener(this);
        int i2 = R$id.et_lock_time_two;
        ((EditText) a(i2)).setOnKeyListener(this);
        int i3 = R$id.btn_pwd_time_ok;
        ((Button) a(i3)).setOnKeyListener(this);
        int i4 = R$id.btn_pwd_time_unlock;
        ((Button) a(i4)).setOnKeyListener(this);
        EditText editText = (EditText) a(i);
        EditText editText2 = (EditText) a(i);
        kotlin.jvm.internal.k.e(editText2, "et_lock_time_one");
        editText.addTextChangedListener(new b(this, editText2));
        EditText editText3 = (EditText) a(i2);
        EditText editText4 = (EditText) a(i2);
        kotlin.jvm.internal.k.e(editText4, "et_lock_time_two");
        editText3.addTextChangedListener(new b(this, editText4));
        ((Button) a(i3)).setOnClickListener(this);
        ((Button) a(i4)).setOnClickListener(this);
    }

    public final void f() {
        ((Button) a(R$id.btn_pwd_time_ok)).performClick();
    }

    public final void h() {
        int i = R$id.mTvLockTimeHint;
        if (((TextView) a(i)).getVisibility() == 0) {
            ((TextView) a(i)).setVisibility(4);
        }
    }

    public final void k(int i, int i2) {
        int i3 = R$id.mTvLockTimeHint;
        ((TextView) a(i3)).setText(i);
        ((TextView) a(i3)).setTextColor(getResources().getColor(i2));
        ((TextView) a(i3)).setVisibility(0);
    }

    public final void l(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "startTime");
        kotlin.jvm.internal.k.f(str2, "endTime");
        ((EditText) a(R$id.et_lock_time_one)).setText(str);
        ((EditText) a(R$id.et_lock_time_two)).setText(str2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R$id.btn_pwd_time_ok;
        if (numValueOf != null && numValueOf.intValue() == i) {
            a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.Y5(this, this.a, this.b);
                return;
            }
            return;
        }
        int i2 = R$id.btn_pwd_time_unlock;
        if (numValueOf == null || numValueOf.intValue() != i2 || (aVar = this.c) == null) {
            return;
        }
        aVar.Q4(this);
    }

    public final void setLockListener(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.c = aVar;
    }

    public final void g() {
        ViewParent parent = getParent();
        kotlin.jvm.internal.k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(this);
    }

    public final boolean j() {
        if (getParent() == null) {
            return true;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public /* synthetic */ k(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
