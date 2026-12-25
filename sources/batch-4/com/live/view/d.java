package com.live.view;

import android.content.Context;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import ca.p1;
import com.live.R$id;
import com.live.R$layout;
import com.live.R$string;
import com.module.view.DialogBottomBar;
import core.request.result.UserInfo;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import p7.e1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends RelativeLayout implements View.OnFocusChangeListener, TextWatcher, View.OnKeyListener {
    public static final a h = new a(null);
    private final e9.c a;
    private final androidx.fragment.app.o b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ee.a<td.t> f384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ee.a<td.t> f385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f386f;
    public Map<Integer, View> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final class b implements i9.d.a {
        public void cancel() {
        }

        public void x() {
        }

        b() {
        }

        public void n0() {
            ee.a aVar = d.this.f384d;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public void m0() {
            i9.d.a.a.a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet, int i, e9.c cVar, androidx.fragment.app.o oVar) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(oVar, "fragmentManager");
        this.g = new LinkedHashMap();
        this.a = cVar;
        this.b = oVar;
        this.c = "AdultControlPanel";
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        LayoutInflater.from(context).inflate(R$layout.layout_adult_control_panel_new, (ViewGroup) this, true);
        i();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public View d(int i) {
        Map<Integer, View> map = this.g;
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

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    private final void g() {
        int i = R$id.mButtonConfirm;
        if (((Button) d(i)).getVisibility() == 0) {
            ((Button) d(i)).requestFocus();
        } else {
            ((Button) d(R$id.mButtonSetConfirm)).requestFocus();
        }
    }

    private final boolean h() {
        return j9.d.d.c();
    }

    private final void i() {
        ((Button) d(R$id.mButtonConfirm)).setOnClickListener(new View.OnClickListener() { // from class: com.live.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.j(this.a, view);
            }
        });
        ((Button) d(R$id.mButtonSetConfirm)).setOnClickListener(new View.OnClickListener() { // from class: com.live.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.k(this.a, view);
            }
        });
        int i = R$id.mEditFirst;
        ((EditText) d(i)).addTextChangedListener(this);
        int i2 = R$id.mEditSecond;
        ((EditText) d(i2)).addTextChangedListener(this);
        int i3 = R$id.mEditThird;
        ((EditText) d(i3)).addTextChangedListener(this);
        int i4 = R$id.mEditFourth;
        ((EditText) d(i4)).addTextChangedListener(this);
        ((EditText) d(i)).setOnFocusChangeListener(this);
        ((EditText) d(i2)).setOnFocusChangeListener(this);
        ((EditText) d(i3)).setOnFocusChangeListener(this);
        ((EditText) d(i4)).setOnFocusChangeListener(this);
        ((EditText) d(i)).setOnKeyListener(this);
        ((EditText) d(i2)).setOnKeyListener(this);
        ((EditText) d(i3)).setOnKeyListener(this);
        ((EditText) d(i4)).setOnKeyListener(this);
        int i5 = R$id.mTextForget;
        ((TextView) d(i5)).setOnKeyListener(this);
        ((TextView) d(i5)).setOnClickListener(new View.OnClickListener() { // from class: com.live.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.l(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(d dVar, View view) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        dVar.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(d dVar, View view) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        dVar.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(d dVar, View view) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        p1.a.m();
        UserInfo userInfoX = e0.a.x();
        if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getHasPwd() : null, "0")) {
            m9.h hVar = new m9.h();
            hVar.M9(dVar.new b());
            hVar.B9(dVar.b, "CheckLoginPwdDialog");
            return;
        }
        if (m2.n.a.c()) {
            j9.d.b bVar = j9.d.d;
            Context context = dVar.getContext();
            kotlin.jvm.internal.k.c(context);
            Context context2 = dVar.getContext();
            kotlin.jvm.internal.k.c(context2);
            String string = context2.getString(R$string.adult_reset_child_pwd_without_pwd_tips_other);
            kotlin.jvm.internal.k.e(string, "context!!.getString(R.st…d_without_pwd_tips_other)");
            bVar.e(context, string, true);
            return;
        }
        j9.d.b bVar2 = j9.d.d;
        Context context3 = dVar.getContext();
        kotlin.jvm.internal.k.c(context3);
        Context context4 = dVar.getContext();
        kotlin.jvm.internal.k.c(context4);
        String string2 = context4.getString(R$string.adult_reset_child_pwd_without_pwd_tips_own);
        kotlin.jvm.internal.k.e(string2, "context!!.getString(R.st…pwd_without_pwd_tips_own)");
        bVar2.e(context3, string2, true);
    }

    private final void o(String str, boolean z) {
        ((DialogBottomBar) d(R$id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void p() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) ((EditText) d(R$id.mEditFirst)).getText());
        sb.append((Object) ((EditText) d(R$id.mEditSecond)).getText());
        sb.append((Object) ((EditText) d(R$id.mEditThird)).getText());
        sb.append((Object) ((EditText) d(R$id.mEditFourth)).getText());
        String string = sb.toString();
        if (h()) {
            this.f386f = 0;
            f();
            String string2 = getResources().getString(R$string.input_more_error_tip);
            kotlin.jvm.internal.k.e(string2, "resources.getString(R.string.input_more_error_tip)");
            o(string2, false);
            return;
        }
        if (!TextUtils.isEmpty(string)) {
            j9.e.a aVar = j9.e.a;
            if (kotlin.jvm.internal.k.a(string, aVar.b())) {
                this.f386f = 0;
                aVar.a();
                aVar.g(System.currentTimeMillis());
                f();
                ((DialogBottomBar) d(R$id.mBottomBar)).e();
                aVar.f(System.currentTimeMillis());
                ee.a<td.t> aVar2 = this.f384d;
                if (aVar2 != null) {
                    aVar2.invoke();
                    return;
                }
                return;
            }
        }
        f();
        if (h()) {
            this.f386f = 0;
            String string3 = getResources().getString(R$string.input_more_error_tip);
            kotlin.jvm.internal.k.e(string3, "resources.getString(R.string.input_more_error_tip)");
            o(string3, false);
            return;
        }
        int i = this.f386f + 1;
        this.f386f = i;
        if (i >= 10) {
            j9.e.a.h();
        }
        String string4 = getResources().getString(R$string.pwd_input_error);
        kotlin.jvm.internal.k.e(string4, "resources.getString(R.string.pwd_input_error)");
        o(string4, false);
    }

    private final void q() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) ((EditText) d(R$id.mEditFirst)).getText());
        sb.append((Object) ((EditText) d(R$id.mEditSecond)).getText());
        sb.append((Object) ((EditText) d(R$id.mEditThird)).getText());
        sb.append((Object) ((EditText) d(R$id.mEditFourth)).getText());
        setPassword(sb.toString());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        ((DialogBottomBar) d(R$id.mBottomBar)).e();
        int i = R$id.mEditFirst;
        if (((EditText) d(i)).hasFocus() && ((EditText) d(i)).length() == 1) {
            ((EditText) d(R$id.mEditSecond)).requestFocus();
            return;
        }
        int i2 = R$id.mEditSecond;
        if (((EditText) d(i2)).hasFocus() && ((EditText) d(i2)).length() == 1) {
            ((EditText) d(R$id.mEditThird)).requestFocus();
            return;
        }
        int i3 = R$id.mEditThird;
        if (((EditText) d(i3)).hasFocus() && ((EditText) d(i3)).length() == 1) {
            ((EditText) d(R$id.mEditFourth)).requestFocus();
            return;
        }
        int i4 = R$id.mEditFourth;
        if (((EditText) d(i4)).hasFocus() && ((EditText) d(i4)).length() == 1) {
            int i5 = R$id.mButtonConfirm;
            if (((Button) d(i5)).getVisibility() == 0) {
                ((Button) d(i5)).requestFocus();
            } else {
                ((Button) d(R$id.mButtonSetConfirm)).requestFocus();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        switch (keyEvent.getKeyCode()) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                if (((TextView) d(R$id.mTextForget)).hasFocus()) {
                    return false;
                }
                if (((Button) d(R$id.mButtonConfirm)).hasFocus() || ((Button) d(R$id.mButtonSetConfirm)).hasFocus()) {
                    ee.a<td.t> aVar = this.f385e;
                    if (aVar == null) {
                        return true;
                    }
                    aVar.invoke();
                    return true;
                }
                break;
        }
        ee.a<td.t> aVar2 = this.f385e;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void f() {
        ((EditText) d(R$id.mEditFirst)).setText("");
        ((EditText) d(R$id.mEditSecond)).setText("");
        ((EditText) d(R$id.mEditThird)).setText("");
        ((EditText) d(R$id.mEditFourth)).setText("");
    }

    public final e9.c getFragment() {
        return this.a;
    }

    public final androidx.fragment.app.o getFragmentManager() {
        return this.b;
    }

    public final void m(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        if (kotlin.jvm.internal.k.a(str, "type_check")) {
            ((TextView) d(R$id.mTvCrTips)).setText(getResources().getString(R$string.child_lock));
            ((Button) d(R$id.mButtonConfirm)).setVisibility(0);
            ((Button) d(R$id.mButtonSetConfirm)).setVisibility(8);
            ((TextView) d(R$id.mTextForget)).setVisibility(0);
            ((TextView) d(R$id.mTvTips)).setVisibility(8);
            return;
        }
        if (kotlin.jvm.internal.k.a(str, "type_set")) {
            ((TextView) d(R$id.mTvCrTips)).setText(getResources().getString(R$string.adult_set_child_pwd_tips_1) + '\n' + getResources().getString(R$string.adult_set_child_pwd_tips_2));
            ((Button) d(R$id.mButtonConfirm)).setVisibility(8);
            ((Button) d(R$id.mButtonSetConfirm)).setVisibility(0);
            ((TextView) d(R$id.mTextForget)).setVisibility(8);
            int i = R$id.mTvTips;
            ((TextView) d(i)).setVisibility(0);
            ((TextView) d(i)).setText(Html.fromHtml(getResources().getString(R$string.adult_control_category_display_tips)));
        }
    }

    public final void n(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "callback");
        this.f385e = aVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        ((DialogBottomBar) d(R$id.mBottomBar)).e();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(view, "view");
        kotlin.jvm.internal.k.f(keyEvent, "event");
        boolean z = false;
        if (keyEvent.getAction() == 0) {
            int id = view.getId();
            int i2 = R$id.mEditFirst;
            if (id == i2) {
                switch (i) {
                    case 20:
                        g();
                        break;
                    case 21:
                        Fragment fragmentT6 = this.a.T6();
                        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                        ((e1) fragmentT6).pa();
                        break;
                    case 22:
                        ((EditText) d(R$id.mEditSecond)).requestFocus();
                        break;
                }
                z = true;
            } else {
                int i3 = R$id.mEditSecond;
                if (id == i3) {
                    switch (i) {
                        case 20:
                            g();
                            break;
                        case 21:
                            ((EditText) d(i2)).requestFocus();
                            break;
                        case 22:
                            ((EditText) d(R$id.mEditThird)).requestFocus();
                            break;
                    }
                    z = true;
                } else {
                    int i4 = R$id.mEditThird;
                    if (id == i4) {
                        switch (i) {
                            case 20:
                                g();
                                break;
                            case 21:
                                ((EditText) d(i3)).requestFocus();
                                break;
                            case 22:
                                ((EditText) d(R$id.mEditFourth)).requestFocus();
                                break;
                        }
                        z = true;
                    } else if (id == R$id.mEditFourth) {
                        switch (i) {
                            case 20:
                                g();
                                z = true;
                                break;
                            case 21:
                                ((EditText) d(i4)).requestFocus();
                                z = true;
                                break;
                            case 22:
                                z = true;
                                break;
                        }
                    } else if (id == R$id.mTextForget && i == 21) {
                        g();
                        z = true;
                    }
                }
            }
        }
        if (keyEvent.getAction() == 1) {
            int id2 = view.getId();
            if (id2 == R$id.mEditFirst) {
                if (i == 66) {
                    ((EditText) d(R$id.mEditSecond)).requestFocus();
                    return true;
                }
            } else if (id2 == R$id.mEditSecond) {
                if (i == 66) {
                    ((EditText) d(R$id.mEditThird)).requestFocus();
                    return true;
                }
            } else if (id2 == R$id.mEditThird) {
                if (i == 66) {
                    ((EditText) d(R$id.mEditFourth)).requestFocus();
                    return true;
                }
            } else if (id2 == R$id.mEditFourth && i == 66) {
                return true;
            }
        }
        return z;
    }

    public final void setCallBack(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "callBack");
        this.f384d = aVar;
    }

    private final void setPassword(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 4) {
            j9.e.a aVar = j9.e.a;
            aVar.a();
            this.f386f = 0;
            aVar.e(str);
            f();
            j9.d.b bVar = j9.d.d;
            Context context = getContext();
            kotlin.jvm.internal.k.c(context);
            String string = getResources().getString(R$string.pwd_set_suc);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.string.pwd_set_suc)");
            j9.d.b.f(bVar, context, string, false, 4, null);
            aVar.f(System.currentTimeMillis());
            ee.a<td.t> aVar2 = this.f384d;
            if (aVar2 != null) {
                aVar2.invoke();
                return;
            }
            return;
        }
        String string2 = getResources().getString(R$string.pwd_input_format_error);
        kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…g.pwd_input_format_error)");
        o(string2, false);
    }

    public /* synthetic */ d(Context context, AttributeSet attributeSet, int i, e9.c cVar, androidx.fragment.app.o oVar, int i2, kotlin.jvm.internal.g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, cVar, oVar);
    }
}
