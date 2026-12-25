package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.login.R;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.view.CustomImageTextView;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import com.module.view.NationSelectView;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.BaseResult;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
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
public final class h0 extends e9.e implements q9.e, q9.f, va.o, va.c1, va.p {
    private View G0;
    private boolean J0;
    private Disposable S0;
    public Map<Integer, View> T0 = new LinkedHashMap();
    private final String F0 = h0.class.getSimpleName();
    private String H0 = "Brazil";
    private String I0 = "55";
    private String K0 = "";
    private String L0 = "";
    private String M0 = "";
    private final td.f N0 = td.g.a(new d());
    private final td.f O0 = td.g.a(new a());
    private final td.f P0 = td.g.a(new b());
    private final td.f Q0 = td.g.a(new c());
    private final td.f R0 = td.g.a(new e());

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.r> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.r invoke() {
            return new cb.r(h0.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<cb.s> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.s invoke() {
            return new cb.s(h0.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<s9.d> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.d invoke() {
            h0 h0Var = h0.this;
            Context contextG6 = h0Var.G6();
            kotlin.jvm.internal.k.c(contextG6);
            return new s9.d(h0Var, contextG6);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<s9.e> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.e invoke() {
            return new s9.e(h0.this);
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<cb.p1> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.p1 invoke() {
            return new cb.p1(h0.this);
        }
    }

    public static final class f implements NationSelectView.b {
        f() {
        }

        public void a(int i, String str, String str2) {
            kotlin.jvm.internal.k.f(str, "nation");
            kotlin.jvm.internal.k.f(str2, "nationCode");
            h0.this.H0 = str;
            h0.this.I0 = str2;
            ((CustomImageTextView) h0.this.M9(R.id.mTextNationCode)).setViewText(str2);
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) h0.this.M9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.i(editText, h0.this.H0);
        }
    }

    public static final class g implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) h0.this.M9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.a(editText, this, h0.this.H0);
            ((DialogBottomBar) h0.this.M9(R.id.mBottomBar)).e();
        }
    }

    public static final class h implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((DialogBottomBar) h0.this.M9(R.id.mBottomBar)).e();
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = uVar;
        }

        public final void b(Long l) {
            TextView textView = (TextView) h0.this.M9(R.id.mTextGetCode);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = h0.this.g7(R.string.dialog_verification_send_time);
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

    static final class j extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final j e = new j();

        j() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    public void C9() {
        this.T0.clear();
    }

    public View M9(int i2) {
        View viewFindViewById;
        Map<Integer, View> map = this.T0;
        View view = map.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i2)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    private final void Q9(String str, String str2, String str3) {
        this.K0 = str2;
        this.L0 = str3;
        this.M0 = k2.a.a.a().Y(str);
        X9().b(this.M0);
    }

    private final cb.r T9() {
        return (cb.r) this.O0.getValue();
    }

    private final cb.s U9() {
        return (cb.s) this.P0.getValue();
    }

    private final s9.d V9() {
        return (s9.d) this.Q0.getValue();
    }

    private final s9.e W9() {
        return (s9.e) this.N0.getValue();
    }

    private final cb.p1 X9() {
        return (cb.p1) this.R0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z9(h0 h0Var, View view) {
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        h0Var.J0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(h0 h0Var, View view) {
        Resources resources;
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        int i2 = R.id.mTextGetCode;
        CharSequence text = ((TextView) h0Var.M9(i2)).getText();
        Context contextG6 = h0Var.G6();
        if (kotlin.jvm.internal.k.a(text, (contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code))) {
            if (!h0Var.ja()) {
                String strG7 = h0Var.g7(R.string.phone_mumber_invalid);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_mumber_invalid)");
                h0Var.ea(strG7, false);
            } else {
                String strE = ca.e1.a.e(me.l.f0(((EditText) h0Var.M9(R.id.mEditPhoneNum)).getText().toString()).toString(), h0Var.H0);
                h0Var.a();
                h0Var.W9().z3(strE, h0Var.I0, "2");
                ((TextView) h0Var.M9(i2)).setEnabled(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(h0 h0Var, View view) {
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        h0Var.ka();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(h0 h0Var, View view) {
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        h0Var.m9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void da(h0 h0Var, View view) {
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        h0Var.m9();
    }

    private final void ea(String str, boolean z) {
        Log.d(this.F0, "setNotifyView,MSG : " + str);
        ((DialogBottomBar) M9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void fa(int i2) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i2;
        Observable observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(((long) i2) + 1).observeOn(AndroidSchedulers.mainThread());
        final i iVar = new i(uVar);
        Consumer consumer = new Consumer() { // from class: w7.e0
            public final void accept(Object obj) {
                h0.ga(iVar, obj);
            }
        };
        final j jVar = j.e;
        this.S0 = observableObserveOn.subscribe(consumer, new Consumer() { // from class: w7.f0
            public final void accept(Object obj) {
                h0.ha(jVar, obj);
            }
        }, new Action() { // from class: w7.g0
            public final void run() {
                h0.ia(this.a);
            }
        });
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
                ((NationSelectView) M9(R.id.mNationSelectView)).setNationName(this.H0);
                ((CustomImageTextView) M9(R.id.mTextNationCode)).setViewText(this.I0);
                return;
            }
        }
        V9().I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ga(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ha(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(h0 h0Var) {
        Resources resources;
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        TextView textView = (TextView) h0Var.M9(R.id.mTextGetCode);
        Context contextG6 = h0Var.G6();
        textView.setText((contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code));
    }

    private final boolean ja() {
        int i2 = R.id.mEditPhoneNum;
        if (TextUtils.isEmpty(me.l.f0(((EditText) M9(i2)).getText().toString()).toString())) {
            return false;
        }
        ca.e1 e1Var = ca.e1.a;
        String strE = e1Var.e(me.l.f0(((EditText) M9(i2)).getText().toString()).toString(), this.H0);
        return !TextUtils.isEmpty(strE) && e1Var.j(strE, this.H0);
    }

    private final void ka() {
        Editable text = ((EditText) M9(R.id.mEditPhoneNum)).getText();
        kotlin.jvm.internal.k.e(text, "mEditPhoneNum.text");
        String string = me.l.f0(text).toString();
        Editable text2 = ((EditText) M9(R.id.mChangeEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text2, "mChangeEditVerificationCode.text");
        String string2 = me.l.f0(text2).toString();
        String string3 = me.l.f0(((EditText) M9(R.id.mEditPassword)).getText().toString()).toString();
        if (TextUtils.isEmpty(string)) {
            String strG7 = g7(R.string.phone_please_input_number);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_please_input_number)");
            ea(strG7, false);
            return;
        }
        if (!ja()) {
            String strG8 = g7(R.string.phone_mumber_invalid);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.phone_mumber_invalid)");
            ea(strG8, false);
        } else if (TextUtils.isEmpty(string2)) {
            String strG9 = g7(R.string.phone_please_input_verifitation_code);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.phone…_input_verifitation_code)");
            ea(strG9, false);
        } else {
            if (ca.c.d(string3)) {
                Q9(string3, ca.e1.a.e(string, this.H0), string2);
                return;
            }
            String strG10 = g7(R.string.personal_password_format_incorrect);
            kotlin.jvm.internal.k.e(strG10, "getString(R.string.perso…assword_format_incorrect)");
            ea(strG10, false);
        }
    }

    public void D(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        S9();
        i2.b.b(this.F0, "requestGetVerifiCodeFail " + str, new Object[0]);
        ((TextView) M9(R.id.mTextGetCode)).setEnabled(true);
        ((EditText) M9(R.id.mChangeEditVerificationCode)).requestFocus();
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        if (strC.length() > 0) {
            ea(strC, false);
        }
    }

    public void K1() {
        T9().b(this.K0, this.I0, this.L0, m2.n.a.c() ? "2" : "1");
    }

    public void L4(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        if (strC.length() > 0) {
            ea(strC, false);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_change_phone, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void Q7() {
        Disposable disposable = this.S0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.S0;
                kotlin.jvm.internal.k.c(disposable2);
                disposable2.dispose();
            }
        }
        super.Q7();
        C9();
    }

    public final void S9() {
        ((LoadingView) M9(R.id.mLoadingView)).setVisibility(8);
    }

    public void U0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        ((TextView) M9(R.id.mTextGetCode)).setEnabled(true);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        Log.d(this.F0, "MSG :" + strC + " ; errCode :" + str);
        if (strC.length() > 0) {
            ea(strC, false);
        }
    }

    public void V2(String str) {
        kotlin.jvm.internal.k.f(str, "phone");
        ((Button) M9(R.id.mBtnConfirm)).setEnabled(true);
        ((AutoRelativeLayout) M9(R.id.mLayoutSuccess)).setVisibility(0);
        ((AutoLinearLayout) M9(R.id.mLayoutChangePhone)).setVisibility(4);
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (data != null) {
            data.setBindMobile("1");
        }
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        if (userInfoX != null) {
            userInfoX.setBindMobile("1");
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 != null) {
            userInfoX2.setMobile(str);
        }
        UserInfo userInfoX3 = e0Var.x();
        if (userInfoX3 != null) {
            userInfoX3.setAreaCode(this.I0);
        }
        if (TextUtils.equals(e0Var.d(), "3") || TextUtils.equals(e0Var.d(), "4") || TextUtils.equals(e0Var.d(), "5")) {
            e0Var.n0(str);
            if (k2.a.a.a().x()) {
                m2.h hVar = m2.h.a;
                hVar.x(hVar.f(), str);
            }
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
    }

    public void X3(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "nationCode");
        kotlin.jvm.internal.k.f(str2, "nation");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.J0 || !TextUtils.isEmpty(me.l.f0(((EditText) M9(R.id.mEditPhoneNum)).getText().toString()).toString())) {
            return;
        }
        this.I0 = str;
        this.H0 = str2;
        ((NationSelectView) M9(R.id.mNationSelectView)).setNationName(this.H0);
        ((CustomImageTextView) M9(R.id.mTextNationCode)).setViewText(this.I0);
    }

    public final void Y9() {
        long jCurrentTimeMillis = ((long) 180) - ((System.currentTimeMillis() - x7.a.a.e("key_verifycode_bind_time")) / ((long) 1000));
        if (jCurrentTimeMillis > 0) {
            fa((int) jCurrentTimeMillis);
        }
        int i2 = R.id.mNationSelectView;
        ((NationSelectView) M9(i2)).setOnClickCallback(new View.OnClickListener() { // from class: w7.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h0.Z9(this.a, view);
            }
        });
        ((NationSelectView) M9(i2)).setOnItemClickListener(new f());
        TextView textView = (TextView) M9(R.id.mTextGetCode);
        kotlin.jvm.internal.k.e(textView, "mTextGetCode");
        ca.c0.m(textView, new View.OnClickListener() { // from class: w7.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h0.aa(this.a, view);
            }
        });
        ((Button) M9(R.id.mBtnConfirm)).setOnClickListener(new View.OnClickListener() { // from class: w7.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h0.ba(this.a, view);
            }
        });
        ((Button) M9(R.id.mBtnCancel)).setOnClickListener(new View.OnClickListener() { // from class: w7.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h0.ca(this.a, view);
            }
        });
        ((Button) M9(R.id.mBtnClose)).setOnClickListener(new View.OnClickListener() { // from class: w7.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h0.da(this.a, view);
            }
        });
        ((EditText) M9(R.id.mEditPhoneNum)).addTextChangedListener(new g());
        ((EditText) M9(R.id.mChangeEditVerificationCode)).addTextChangedListener(new h());
    }

    public final void a() {
        ((LoadingView) M9(R.id.mLoadingView)).setVisibility(0);
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        Y9();
        g();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        ((EditText) M9(R.id.mEditPassword)).setTransformationMethod(new PasswordTransformationMethod());
    }

    public void p2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        ((Button) M9(R.id.mBtnConfirm)).setEnabled(true);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strG7 = g7(R.string.phone_bind_failed);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_bind_failed)");
        ea(e1Var.b(contextG6, str, strG7), false);
    }

    public void r3(BaseResult baseResult) {
        kotlin.jvm.internal.k.f(baseResult, "bean");
        R9(this.K0, this.L0, this.M0);
    }

    private final void R9(String str, String str2, String str3) {
        U9().b(str, this.I0, str2, "2", str3);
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

    public void z() {
        S9();
        ((TextView) M9(R.id.mTextGetCode)).setEnabled(true);
        ((EditText) M9(R.id.mChangeEditVerificationCode)).requestFocus();
        x7.a.h("key_verifycode_bind_time", System.currentTimeMillis());
        fa(180);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.phone_verifitation_code_send);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_verifitation_code_send)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{ca.e1.a.h(me.l.f0(((EditText) M9(R.id.mEditPhoneNum)).getText().toString()).toString(), this.I0)}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        ea(str, true);
    }
}
