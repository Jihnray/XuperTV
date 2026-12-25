package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.login.R;
import com.module.view.CustomImageTextView;
import com.module.view.DialogBottomBar;
import com.module.view.NationSelectView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b1 extends e9.e implements q9.f, q9.e, va.p {
    private View G0;
    private boolean J0;
    private Disposable K0;
    public Map<Integer, View> P0 = new LinkedHashMap();
    private final String F0 = b1.class.getSimpleName();
    private String H0 = "Brazil";
    private String I0 = "55";
    private final td.f L0 = td.g.a(new b());
    private final td.f M0 = td.g.a(new c());
    private final td.f N0 = td.g.a(new a());
    private boolean O0 = true;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.s> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.s invoke() {
            return new cb.s(b1.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<s9.d> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.d invoke() {
            b1 b1Var = b1.this;
            Context contextG6 = b1Var.G6();
            kotlin.jvm.internal.k.c(contextG6);
            return new s9.d(b1Var, contextG6);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<s9.e> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.e invoke() {
            return new s9.e(b1.this);
        }
    }

    public static final class d implements NationSelectView.b {
        d() {
        }

        public void a(int i, String str, String str2) {
            kotlin.jvm.internal.k.f(str, "nation");
            kotlin.jvm.internal.k.f(str2, "nationCode");
            b1.this.H0 = str;
            b1.this.I0 = str2;
            ((CustomImageTextView) b1.this.K9(R.id.mTextNationCode)).setViewText(str2);
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) b1.this.K9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.i(editText, b1.this.H0);
        }
    }

    public static final class e implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) b1.this.K9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.a(editText, this, b1.this.H0);
            ((DialogBottomBar) b1.this.K9(R.id.mBottomBar)).e();
        }
    }

    public static final class f implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((DialogBottomBar) b1.this.K9(R.id.mBottomBar)).e();
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = uVar;
        }

        public final void b(Long l) {
            TextView textView = (TextView) b1.this.K9(R.id.mTextGetCode);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = b1.this.g7(R.string.dialog_verification_send_time);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.dialog_verification_send_time)");
            String str = String.format(strG7, Arrays.copyOf(new Object[]{Integer.valueOf(this.f.a)}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(str);
            this.f.a--;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return td.t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final h e = new h();

        h() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    private final void S9() {
    }

    public void C9() {
        this.P0.clear();
    }

    public View K9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.P0;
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

    private final cb.s P9() {
        return (cb.s) this.N0.getValue();
    }

    private final s9.d Q9() {
        return (s9.d) this.L0.getValue();
    }

    private final s9.e R9() {
        return (s9.e) this.M0.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c3 */
    private final void U9() {
        String areaCode;
        String mobile;
        String areaCode2;
        String areaCode3;
        if (this.O0) {
            eb.e0 e0Var = eb.e0.a;
            UserInfo userInfoX = e0Var.x();
            if ((userInfoX != null ? userInfoX.getMobile() : null) != null) {
                UserInfo userInfoX2 = e0Var.x();
                if (userInfoX2 == null || (areaCode = userInfoX2.getAreaCode()) == null) {
                    areaCode = "";
                }
                this.I0 = areaCode;
                ca.e1 e1Var = ca.e1.a;
                Context contextG6 = G6();
                kotlin.jvm.internal.k.c(contextG6);
                this.H0 = e1Var.d(contextG6, this.I0);
                ((AutoLinearLayout) K9(R.id.mLayoutVerifyPhone)).setVisibility(0);
                ((AutoLinearLayout) K9(R.id.mLayoutInputPhone)).setVisibility(8);
                UserInfo userInfoX3 = e0Var.x();
                if (userInfoX3 == null || (mobile = userInfoX3.getMobile()) == null) {
                    mobile = "";
                }
                UserInfo userInfoX4 = e0Var.x();
                if (userInfoX4 == null || (areaCode2 = userInfoX4.getAreaCode()) == null) {
                    areaCode2 = "";
                }
                String strH = e1Var.h(mobile, areaCode2);
                UserInfo userInfoX5 = e0Var.x();
                String strG = ca.e1.g(e1Var, strH, (userInfoX5 == null || (areaCode3 = userInfoX5.getAreaCode()) == null) ? "" : areaCode3, false, 4, null);
                TextView textView = (TextView) K9(R.id.mTextPhoneVerify);
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String strH7 = h7(R.string.phone_retrieve_tip, new Object[]{strG});
                kotlin.jvm.internal.k.e(strH7, "getString(R.string.phone_retrieve_tip, phone)");
                String str = String.format(strH7, Arrays.copyOf(new Object[0], 0));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                textView.setText(Html.fromHtml(str));
                ((TextView) K9(R.id.mTextGetCode)).requestFocus();
            } else {
                this.O0 = false;
                ((AutoLinearLayout) K9(R.id.mLayoutVerifyPhone)).setVisibility(8);
                ((AutoLinearLayout) K9(R.id.mLayoutInputPhone)).setVisibility(0);
            }
        } else {
            this.O0 = false;
            ((AutoLinearLayout) K9(R.id.mLayoutVerifyPhone)).setVisibility(8);
            ((AutoLinearLayout) K9(R.id.mLayoutInputPhone)).setVisibility(0);
        }
        long jCurrentTimeMillis = ((long) 180) - ((System.currentTimeMillis() - x7.a.a.e("key_verifycode_retrieve_pwd_time")) / ((long) 1000));
        if (jCurrentTimeMillis > 0) {
            Z9((int) jCurrentTimeMillis);
        }
        ((NationSelectView) K9(R.id.mNationSelectView)).setOnItemClickListener(new d());
        TextView textView2 = (TextView) K9(R.id.mTextGetCode);
        kotlin.jvm.internal.k.e(textView2, "mTextGetCode");
        ca.c0.m(textView2, new View.OnClickListener() { // from class: w7.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b1.V9(this.a, view);
            }
        });
        TextView textView3 = (TextView) K9(R.id.mTextNextStep);
        kotlin.jvm.internal.k.e(textView3, "mTextNextStep");
        ca.c0.m(textView3, new View.OnClickListener() { // from class: w7.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b1.X9(this.a, view);
            }
        });
        ((EditText) K9(R.id.mEditPhoneNum)).addTextChangedListener(new e());
        ((EditText) K9(R.id.mEditVerificationCode)).addTextChangedListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V9(final b1 b1Var, View view) {
        String strE;
        String areaCode;
        Resources resources;
        kotlin.jvm.internal.k.f(b1Var, "this$0");
        int i = R.id.mTextGetCode;
        CharSequence text = ((TextView) b1Var.K9(i)).getText();
        Context contextG6 = b1Var.G6();
        if (kotlin.jvm.internal.k.a(text, (contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code))) {
            ((NationSelectView) b1Var.K9(R.id.mNationSelectView)).setOnClickCallback(new View.OnClickListener() { // from class: w7.x0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b1.W9(this.a, view2);
                }
            });
            if (!b1Var.O0 && !b1Var.ea()) {
                String strG7 = b1Var.g7(R.string.phone_mumber_invalid);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_mumber_invalid)");
                b1Var.Y9(strG7, false);
                return;
            }
            if (b1Var.O0) {
                UserInfo userInfoX = eb.e0.a.x();
                if (userInfoX == null || (areaCode = userInfoX.getAreaCode()) == null) {
                    areaCode = b1Var.I0;
                }
                b1Var.I0 = areaCode;
                ca.e1 e1Var = ca.e1.a;
                Context contextG7 = b1Var.G6();
                kotlin.jvm.internal.k.c(contextG7);
                b1Var.H0 = e1Var.d(contextG7, b1Var.I0);
            }
            if (b1Var.O0) {
                UserInfo userInfoX2 = eb.e0.a.x();
                if (userInfoX2 == null || (strE = userInfoX2.getMobile()) == null) {
                    strE = "";
                }
            } else {
                strE = ca.e1.a.e(me.l.f0(((EditText) b1Var.K9(R.id.mEditPhoneNum)).getText().toString()).toString(), b1Var.H0);
            }
            b1Var.R9().z3(strE, b1Var.I0, "3");
            ((TextView) b1Var.K9(i)).setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W9(b1 b1Var, View view) {
        kotlin.jvm.internal.k.f(b1Var, "this$0");
        b1Var.J0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X9(b1 b1Var, View view) {
        kotlin.jvm.internal.k.f(b1Var, "this$0");
        b1Var.da();
    }

    private final void Y9(String str, boolean z) {
        ((DialogBottomBar) K9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void Z9(int i) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i;
        Observable observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(((long) i) + 1).observeOn(AndroidSchedulers.mainThread());
        final g gVar = new g(uVar);
        Consumer consumer = new Consumer() { // from class: w7.y0
            public final void accept(Object obj) {
                b1.aa(gVar, obj);
            }
        };
        final h hVar = h.e;
        this.K0 = observableObserveOn.subscribe(consumer, new Consumer() { // from class: w7.z0
            public final void accept(Object obj) {
                b1.ba(hVar, obj);
            }
        }, new Action() { // from class: w7.a1
            public final void run() {
                b1.ca(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(b1 b1Var) {
        Resources resources;
        kotlin.jvm.internal.k.f(b1Var, "this$0");
        TextView textView = (TextView) b1Var.K9(R.id.mTextGetCode);
        Context contextG6 = b1Var.G6();
        textView.setText((contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code));
    }

    private final void da() {
        String strE;
        if (this.O0) {
            UserInfo userInfoX = eb.e0.a.x();
            if (userInfoX == null || (strE = userInfoX.getMobile()) == null) {
                strE = "";
            }
        } else {
            strE = ca.e1.a.e(me.l.f0(((EditText) K9(R.id.mEditPhoneNum)).getText().toString()).toString(), this.H0);
        }
        Editable text = ((EditText) K9(R.id.mEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text, "mEditVerificationCode.text");
        String string = me.l.f0(text).toString();
        if (TextUtils.isEmpty(strE)) {
            String strG7 = g7(R.string.phone_please_input_number);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_please_input_number)");
            Y9(strG7, false);
        } else if (!ea()) {
            String strG8 = g7(R.string.phone_mumber_invalid);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.phone_mumber_invalid)");
            Y9(strG8, false);
        } else {
            if (!TextUtils.isEmpty(string)) {
                O9(strE, string);
                return;
            }
            String strG9 = g7(R.string.phone_please_input_verifitation_code);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.phone…_input_verifitation_code)");
            Y9(strG9, false);
        }
    }

    private final boolean ea() {
        String string;
        if (this.O0) {
            UserInfo userInfoX = eb.e0.a.x();
            if (userInfoX == null || (string = userInfoX.getMobile()) == null) {
                string = "";
            }
        } else {
            Editable text = ((EditText) K9(R.id.mEditPhoneNum)).getText();
            kotlin.jvm.internal.k.e(text, "mEditPhoneNum.text");
            string = me.l.f0(text).toString();
        }
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        ca.e1 e1Var = ca.e1.a;
        String strE = e1Var.e(string, this.H0);
        return !TextUtils.isEmpty(strE) && e1Var.j(strE, this.H0);
    }

    private final void g() {
        k9.d dVar = k9.d.a;
        Pair pairA = dVar.a();
        String str = pairA != null ? (String) pairA.first : null;
        if (!(str == null || str.length() == 0)) {
            Pair pairA2 = dVar.a();
            String str2 = pairA2 != null ? (String) pairA2.second : null;
            if (!(str2 == null || str2.length() == 0)) {
                Pair pairA3 = dVar.a();
                kotlin.jvm.internal.k.c(pairA3);
                Object obj = pairA3.first;
                kotlin.jvm.internal.k.e(obj, "Pref.areaInfo!!.first");
                this.H0 = (String) obj;
                Pair pairA4 = dVar.a();
                kotlin.jvm.internal.k.c(pairA4);
                Object obj2 = pairA4.second;
                kotlin.jvm.internal.k.e(obj2, "Pref.areaInfo!!.second");
                this.I0 = (String) obj2;
                ((NationSelectView) K9(R.id.mNationSelectView)).setNationName(this.H0);
                ((CustomImageTextView) K9(R.id.mTextNationCode)).setViewText(this.I0);
                return;
            }
        }
        Q9().I0();
    }

    public void D(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        ((TextView) K9(R.id.mTextGetCode)).setEnabled(true);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        if (strC.length() > 0) {
            Y9(strC, false);
        }
    }

    public void K1() {
        String strE;
        if (this.O0) {
            UserInfo userInfoX = eb.e0.a.x();
            if (userInfoX == null || (strE = userInfoX.getMobile()) == null) {
                strE = "";
            }
        } else {
            strE = ca.e1.a.e(me.l.f0(((EditText) K9(R.id.mEditPhoneNum)).getText().toString()).toString(), this.H0);
        }
        Editable text = ((EditText) K9(R.id.mEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text, "mEditVerificationCode.text");
        String string = me.l.f0(text).toString();
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarO6 = O6();
        kotlin.jvm.internal.k.c(oVarO6);
        aVar.u(oVarO6, strE, this.I0, string);
        n9();
    }

    public void L4(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        if (strC.length() > 0) {
            Y9(strC, false);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_phone_retrieve_pwd, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public final void T9(boolean z) {
        this.O0 = z;
    }

    public void X3(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "nationCode");
        kotlin.jvm.internal.k.f(str2, "nation");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.J0 || !TextUtils.isEmpty(me.l.f0(((EditText) K9(R.id.mEditPhoneNum)).getText().toString()).toString())) {
            return;
        }
        this.I0 = str;
        this.H0 = str2;
        ((NationSelectView) K9(R.id.mNationSelectView)).setNationName(this.H0);
        ((CustomImageTextView) K9(R.id.mTextNationCode)).setViewText(this.I0);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        S9();
        U9();
        g();
    }

    public void z() {
        ((TextView) K9(R.id.mTextGetCode)).setEnabled(true);
        x7.a.h("key_verifycode_retrieve_pwd_time", System.currentTimeMillis());
        Z9(180);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.phone_verifitation_code_send);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_verifitation_code_send)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{ca.e1.a.h(me.l.f0(((EditText) K9(R.id.mEditPhoneNum)).getText().toString()).toString(), this.I0)}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        Y9(str, true);
    }

    private final void O9(String str, String str2) {
        P9().b(str, this.I0, str2, "5", "");
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(980), bd.b.g(720));
        }
    }
}
