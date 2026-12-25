package com.module.view;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import av.r0;
import com.module.R;
import ee.l;
import ia.p;
import ia.q;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LeftkeybordView extends LinearLayout implements View.OnClickListener, View.OnKeyListener {
    private final String a;
    private l<? super String, t> b;
    private ee.a<t> c;
    private ee.a<Boolean> d;
    private ee.a<Boolean> e;
    private final td.f f;
    private boolean g;
    private CharSequence h;
    private boolean i;
    private boolean j;
    public Map<Integer, View> k;

    public static final class a implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            k.f(charSequence, "s");
            if (!k.a(LeftkeybordView.this.getStringBuilder().toString(), charSequence.toString())) {
                me.l.b(LeftkeybordView.this.getStringBuilder());
                LeftkeybordView.this.getStringBuilder().append(charSequence.toString());
            }
            LeftkeybordView.this.g = true;
            LeftkeybordView leftkeybordView = LeftkeybordView.this;
            leftkeybordView.h = charSequence;
            r0.i(leftkeybordView, charSequence);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<StringBuilder> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final StringBuilder invoke() {
            return new StringBuilder();
        }
    }

    public View c(int i) {
        Map<Integer, View> map = this.k;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeftkeybordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        this.k = new LinkedHashMap();
        this.a = LeftkeybordView.class.getSimpleName();
        this.f = td.g.a(b.e);
        this.h = "";
        setOrientation(1);
        LayoutInflater.from(context).inflate(R.layout.layout_search_keybord_full_uni, (ViewGroup) this, true);
        j();
        this.j = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StringBuilder getStringBuilder() {
        return (StringBuilder) this.f.getValue();
    }

    private final void j() {
        int i = R.id.etSearchInput;
        ((EditText) c(i)).setOnClickListener(new p(this));
        ((EditText) c(i)).addTextChangedListener(new a());
        ((ImageButton) c(R.id.mIbSwitch)).setOnClickListener(this);
        ((Button) c(R.id.a)).setOnClickListener(this);
        ((Button) c(R.id.Á)).setOnClickListener(this);
        ((Button) c(R.id.b)).setOnClickListener(this);
        ((Button) c(R.id.c)).setOnClickListener(this);
        ((Button) c(R.id.d)).setOnClickListener(this);
        ((Button) c(R.id.e)).setOnClickListener(this);
        int i2 = R.id.É;
        ((Button) c(i2)).setOnClickListener(this);
        ((Button) c(R.id.f)).setOnClickListener(this);
        ((Button) c(R.id.g)).setOnClickListener(this);
        ((Button) c(R.id.h)).setOnClickListener(this);
        ((Button) c(R.id.i)).setOnClickListener(this);
        ((Button) c(R.id.Í)).setOnClickListener(this);
        ((Button) c(R.id.j)).setOnClickListener(this);
        int i3 = R.id.k;
        ((Button) c(i3)).setOnClickListener(this);
        ((Button) c(R.id.l)).setOnClickListener(this);
        ((Button) c(R.id.m)).setOnClickListener(this);
        ((Button) c(R.id.n)).setOnClickListener(this);
        ((Button) c(R.id.Ñ)).setOnClickListener(this);
        ((Button) c(R.id.o)).setOnClickListener(this);
        ((Button) c(R.id.Ó)).setOnClickListener(this);
        int i4 = R.id.p;
        ((Button) c(i4)).setOnClickListener(this);
        ((Button) c(R.id.q)).setOnClickListener(this);
        ((Button) c(R.id.r)).setOnClickListener(this);
        ((Button) c(R.id.s)).setOnClickListener(this);
        ((Button) c(R.id.t)).setOnClickListener(this);
        ((Button) c(R.id.u)).setOnClickListener(this);
        ((Button) c(R.id.Ú)).setOnClickListener(this);
        int i5 = R.id.Ü;
        ((Button) c(i5)).setOnClickListener(this);
        ((Button) c(R.id.v)).setOnClickListener(this);
        ((Button) c(R.id.w)).setOnClickListener(this);
        ((Button) c(R.id.X)).setOnClickListener(this);
        ((Button) c(R.id.Y)).setOnClickListener(this);
        ((Button) c(R.id.Z)).setOnClickListener(this);
        ((ImageButton) c(R.id.ibKeyDelete)).setOnClickListener(this);
        int i6 = R.id.ibKeySpace;
        ((ImageButton) c(i6)).setOnClickListener(this);
        ((ImageButton) c(R.id.ibKeyClear)).setOnClickListener(this);
        int i7 = R.id.flKeyFeedback;
        ((TextView) c(i7)).setOnClickListener(this);
        int i8 = R.id.mBtKeySearch;
        ((Button) c(i8)).setOnClickListener(this);
        ((Button) c(i2)).setOnKeyListener(this);
        ((Button) c(i3)).setOnKeyListener(this);
        ((Button) c(i4)).setOnKeyListener(this);
        ((Button) c(i5)).setOnKeyListener(this);
        ((ImageButton) c(i6)).setOnKeyListener(this);
        ((Button) c(i8)).setOnKeyListener(this);
        ((TextView) c(i7)).setOnKeyListener(this);
        ((EditText) c(i)).setOnKeyListener(new q(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(LeftkeybordView leftkeybordView, View view) {
        k.f(leftkeybordView, "this$0");
        leftkeybordView.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(LeftkeybordView leftkeybordView, View view, int i, KeyEvent keyEvent) {
        ee.a<Boolean> aVar;
        k.f(leftkeybordView, "this$0");
        if (i != 22) {
            return false;
        }
        if (!(keyEvent != null && keyEvent.getAction() == 0) || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        int i2 = R.id.etSearchInput;
        if (((EditText) leftkeybordView.c(i2)).getSelectionEnd() < ((EditText) leftkeybordView.c(i2)).getText().length() || (aVar = leftkeybordView.d) == null) {
            return false;
        }
        return ((Boolean) aVar.invoke()).booleanValue();
    }

    private final void m() {
        if (!this.i) {
            ((ViewStub) c(R.id.mVbNumberKeyboard)).inflate();
            ((Button) c(R.id.key_0)).setOnClickListener(this);
            ((Button) c(R.id.key_1)).setOnClickListener(this);
            ((Button) c(R.id.key_2)).setOnClickListener(this);
            ((Button) c(R.id.key_3)).setOnClickListener(this);
            ((Button) c(R.id.key_4)).setOnClickListener(this);
            ((Button) c(R.id.key_5)).setOnClickListener(this);
            ((Button) c(R.id.key_6)).setOnClickListener(this);
            int i = R.id.key_7;
            ((Button) c(i)).setOnClickListener(this);
            ((Button) c(R.id.key_8)).setOnClickListener(this);
            ((Button) c(R.id.key_9)).setOnClickListener(this);
            int i2 = R.id.ibKeySpace1;
            ((ImageButton) c(i2)).setOnClickListener(this);
            ((Button) c(i)).setOnKeyListener(this);
            ((ImageButton) c(i2)).setOnKeyListener(this);
            this.i = true;
        }
        boolean z = !this.j;
        this.j = z;
        if (z) {
            ((ImageButton) c(R.id.mIbSwitch)).setImageResource(R.drawable.selector_vod_search_123);
            ((LinearLayout) c(R.id.mKeyboardLine1)).setVisibility(0);
            ((LinearLayout) c(R.id.mKeyboardLine2)).setVisibility(0);
            ((LinearLayout) c(R.id.mKeyboardLine3)).setVisibility(0);
            ((LinearLayout) c(R.id.mKeyboardLine4)).setVisibility(0);
            ((LinearLayout) c(R.id.mKeyboardLine5)).setVisibility(0);
            ((LinearLayout) c(R.id.mKeyboardLine6)).setVisibility(8);
            return;
        }
        ((ImageButton) c(R.id.mIbSwitch)).setImageResource(R.drawable.selector_vod_search_abc);
        ((LinearLayout) c(R.id.mKeyboardLine1)).setVisibility(8);
        ((LinearLayout) c(R.id.mKeyboardLine2)).setVisibility(8);
        ((LinearLayout) c(R.id.mKeyboardLine3)).setVisibility(8);
        ((LinearLayout) c(R.id.mKeyboardLine4)).setVisibility(8);
        ((LinearLayout) c(R.id.mKeyboardLine5)).setVisibility(8);
        ((LinearLayout) c(R.id.mKeyboardLine6)).setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            if (this.h.length() > 0) {
                int i = R.id.mBtKeySearch;
                if (!((Button) c(i)).hasFocus()) {
                    ((EditText) c(R.id.etSearchInput)).clearFocus();
                    ((Button) c(i)).requestFocus();
                    return true;
                }
            }
        }
        if (keyEvent.getAction() == 0) {
            int i2 = R.id.etSearchInput;
            if (!((EditText) c(i2)).hasFocus()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 67) {
                    switch (keyCode) {
                        case 7:
                            EditText editText = (EditText) c(i2);
                            StringBuilder stringBuilder = getStringBuilder();
                            stringBuilder.append("0");
                            editText.setText(stringBuilder);
                            break;
                        case 8:
                            EditText editText2 = (EditText) c(i2);
                            StringBuilder stringBuilder2 = getStringBuilder();
                            stringBuilder2.append("1");
                            editText2.setText(stringBuilder2);
                            break;
                        case 9:
                            EditText editText3 = (EditText) c(i2);
                            StringBuilder stringBuilder3 = getStringBuilder();
                            stringBuilder3.append("2");
                            editText3.setText(stringBuilder3);
                            break;
                        case 10:
                            EditText editText4 = (EditText) c(i2);
                            StringBuilder stringBuilder4 = getStringBuilder();
                            stringBuilder4.append("3");
                            editText4.setText(stringBuilder4);
                            break;
                        case 11:
                            EditText editText5 = (EditText) c(i2);
                            StringBuilder stringBuilder5 = getStringBuilder();
                            stringBuilder5.append("4");
                            editText5.setText(stringBuilder5);
                            break;
                        case 12:
                            EditText editText6 = (EditText) c(i2);
                            StringBuilder stringBuilder6 = getStringBuilder();
                            stringBuilder6.append("5");
                            editText6.setText(stringBuilder6);
                            break;
                        case 13:
                            EditText editText7 = (EditText) c(i2);
                            StringBuilder stringBuilder7 = getStringBuilder();
                            stringBuilder7.append("6");
                            editText7.setText(stringBuilder7);
                            break;
                        case 14:
                            EditText editText8 = (EditText) c(i2);
                            StringBuilder stringBuilder8 = getStringBuilder();
                            stringBuilder8.append("7");
                            editText8.setText(stringBuilder8);
                            break;
                        case 15:
                            EditText editText9 = (EditText) c(i2);
                            StringBuilder stringBuilder9 = getStringBuilder();
                            stringBuilder9.append("8");
                            editText9.setText(stringBuilder9);
                            break;
                        case 16:
                            EditText editText10 = (EditText) c(i2);
                            StringBuilder stringBuilder10 = getStringBuilder();
                            stringBuilder10.append("9");
                            editText10.setText(stringBuilder10);
                            break;
                    }
                } else if (getStringBuilder().length() > 0) {
                    getStringBuilder().delete(getStringBuilder().length() - 1, getStringBuilder().length());
                    ((EditText) c(i2)).setText(getStringBuilder());
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final ee.a<t> getFeedbackClickListener() {
        return this.c;
    }

    public final View getFeedbackView() {
        TextView textView = (TextView) c(R.id.flKeyFeedback);
        k.e(textView, "flKeyFeedback");
        return textView;
    }

    public final ee.a<Boolean> getInputRightKeyListener() {
        return this.d;
    }

    public final ee.a<Boolean> getSearchRightKeyListener() {
        return this.e;
    }

    public final l<String, t> getTextChangeListener() {
        return this.b;
    }

    public final void h() {
        ((Button) c(R.id.a)).requestFocus();
    }

    public final void i() {
        if (this.j) {
            ((Button) c(R.id.g)).requestFocus();
        } else {
            ((Button) c(R.id.key_7)).requestFocus();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k.f(view, "v");
        int id = view.getId();
        boolean z = true;
        if (id == R.id.mBtKeySearch) {
            if (this.g) {
                this.g = false;
                String string = this.h.toString();
                int length = string.length() - 1;
                int i = 0;
                boolean z2 = false;
                while (i <= length) {
                    boolean z3 = k.h(string.charAt(!z2 ? i : length), 32) <= 0;
                    if (z2) {
                        if (!z3) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z3) {
                        i++;
                    } else {
                        z2 = true;
                    }
                }
                String string2 = string.subSequence(i, length + 1).toString();
                r0.h(this, string2);
                l<? super String, t> lVar = this.b;
                if (lVar != null) {
                    lVar.invoke(string2);
                    return;
                }
                return;
            }
            return;
        }
        if (id == R.id.mIbSwitch) {
            m();
            return;
        }
        if (id == R.id.ibKeyDelete) {
            if (getStringBuilder().length() > 0) {
                getStringBuilder().delete(getStringBuilder().length() - 1, getStringBuilder().length());
                ((EditText) c(R.id.etSearchInput)).setText(getStringBuilder());
                return;
            }
            return;
        }
        if (id != R.id.ibKeySpace && id != R.id.ibKeySpace1) {
            z = false;
        }
        if (z) {
            EditText editText = (EditText) c(R.id.etSearchInput);
            StringBuilder stringBuilder = getStringBuilder();
            stringBuilder.append(" ");
            editText.setText(stringBuilder);
            return;
        }
        if (id == R.id.ibKeyClear) {
            getStringBuilder().delete(0, getStringBuilder().length());
            ((EditText) c(R.id.etSearchInput)).setText("");
            return;
        }
        if (id == R.id.flKeyFeedback) {
            ee.a<t> aVar = this.c;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        Object tag = view.getTag();
        k.d(tag, "null cannot be cast to non-null type kotlin.String");
        EditText editText2 = (EditText) c(R.id.etSearchInput);
        StringBuilder stringBuilder2 = getStringBuilder();
        stringBuilder2.append((String) tag);
        editText2.setText(stringBuilder2);
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        ee.a<Boolean> aVar;
        if (i != 22) {
            return false;
        }
        if (!(keyEvent != null && keyEvent.getAction() == 0) || (aVar = this.e) == null) {
            return false;
        }
        return ((Boolean) aVar.invoke()).booleanValue();
    }

    public final void setFeedbackClickListener(ee.a<t> aVar) {
        this.c = aVar;
    }

    public final void setInputRightKeyListener(ee.a<Boolean> aVar) {
        this.d = aVar;
    }

    public final void setSearchRightKeyListener(ee.a<Boolean> aVar) {
        this.e = aVar;
    }

    public final void setTextChangeListener(l<? super String, t> lVar) {
        this.b = lVar;
    }

    private final void g() {
        Object systemService = getContext().getSystemService("input_method");
        k.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((EditText) c(R.id.etSearchInput)).getWindowToken(), 0);
    }

    public final void setHintSize(int i) {
        String string = getContext().getString(i);
        k.e(string, "context.getString(resId)");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new AbsoluteSizeSpan(16, true), 0, spannableString.length(), 33);
        ((EditText) c(R.id.etSearchInput)).setHint(new SpannedString(spannableString));
    }
}
