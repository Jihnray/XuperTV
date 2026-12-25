package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import com.login.R;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.view.CustomImageTextView;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import com.module.view.NationSelectView;
import com.zhy.autolayout.AutoLinearLayout;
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
public final class q extends e9.e implements q9.e, q9.f, va.l {
    private View G0;
    private boolean J0;
    private Disposable M0;
    private boolean O0;
    private ee.a<td.t> P0;
    public Map<Integer, View> Q0 = new LinkedHashMap();
    private final String F0 = q.class.getSimpleName();
    private String H0 = "Brazil";
    private String I0 = "55";
    private final td.f K0 = td.g.a(new b());
    private final td.f L0 = td.g.a(new c());
    private final td.f N0 = td.g.a(new a());

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.m> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.m invoke() {
            return new cb.m(q.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<s9.d> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.d invoke() {
            q qVar = q.this;
            Context contextG6 = qVar.G6();
            kotlin.jvm.internal.k.c(contextG6);
            return new s9.d(qVar, contextG6);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<s9.e> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.e invoke() {
            return new s9.e(q.this);
        }
    }

    public static final class d implements NationSelectView.b {
        d() {
        }

        public void a(int i, String str, String str2) {
            kotlin.jvm.internal.k.f(str, "nation");
            kotlin.jvm.internal.k.f(str2, "nationCode");
            q.this.H0 = str;
            q.this.I0 = str2;
            ((CustomImageTextView) q.this.N9(R.id.mTextNationCode)).setViewText(str2);
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) q.this.N9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.i(editText, q.this.H0);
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
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) q.this.N9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.a(editText, this, q.this.H0);
            ((DialogBottomBar) q.this.N9(R.id.mBottomBar)).e();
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
            ((DialogBottomBar) q.this.N9(R.id.mBottomBar)).e();
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = uVar;
        }

        public final void b(Long l) {
            TextView textView = (TextView) q.this.N9(R.id.mTextGetCode);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = q.this.g7(R.string.dialog_verification_send_time);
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

    static final class i extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final i e = new i();

        i() {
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
        this.Q0.clear();
    }

    public View N9(int i2) {
        View viewFindViewById;
        Map<Integer, View> map = this.Q0;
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

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<td.t> {
        public static final e e = new e();

        e() {
            super(0);
        }

        public final void b() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    private final void R9(String str, String str2, String str3, String str4) {
        ((TextView) N9(R.id.mTextNextStep)).setEnabled(false);
        T9().b(str, str2, str3, str4);
    }

    private final cb.m T9() {
        return (cb.m) this.N0.getValue();
    }

    private final s9.d U9() {
        return (s9.d) this.K0.getValue();
    }

    private final s9.e V9() {
        return (s9.e) this.L0.getValue();
    }

    private final void W9() {
        ((TextView) N9(R.id.mDialogTitle)).setText(g7(R.string.personal_bind_mobile));
        if (this.O0) {
            ((AutoLinearLayout) N9(R.id.mLlTwoBtn)).setVisibility(0);
            ((TextView) N9(R.id.mTextNextStep)).setVisibility(8);
        } else {
            ((AutoLinearLayout) N9(R.id.mLlTwoBtn)).setVisibility(8);
            ((TextView) N9(R.id.mTextNextStep)).setVisibility(0);
        }
    }

    private final void Y9() {
        if (eb.e0.a.D()) {
            ((AutoLinearLayout) N9(R.id.mLayoutPrivacy)).setVisibility(0);
        } else {
            ((AutoLinearLayout) N9(R.id.mLayoutPrivacy)).setVisibility(4);
        }
        long jCurrentTimeMillis = ((long) 180) - ((System.currentTimeMillis() - x7.a.a.e("key_verifycode_bind_time")) / ((long) 1000));
        if (jCurrentTimeMillis > 0) {
            ha((int) jCurrentTimeMillis);
        }
        int i2 = R.id.mNationSelectView;
        ((NationSelectView) N9(i2)).setOnClickCallback(new View.OnClickListener() { // from class: w7.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.Z9(this.a, view);
            }
        });
        ((NationSelectView) N9(i2)).setOnItemClickListener(new d());
        TextView textView = (TextView) N9(R.id.mTextGetCode);
        kotlin.jvm.internal.k.e(textView, "mTextGetCode");
        ca.c0.m(textView, new View.OnClickListener() { // from class: w7.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.aa(this.a, view);
            }
        });
        ((TextView) N9(R.id.mTextPolicy)).setOnClickListener(new View.OnClickListener() { // from class: w7.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.ba(this.a, view);
            }
        });
        TextView textView2 = (TextView) N9(R.id.mTextNextStep);
        kotlin.jvm.internal.k.e(textView2, "mTextNextStep");
        ca.c0.m(textView2, new View.OnClickListener() { // from class: w7.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.ca(this.a, view);
            }
        });
        ((Button) N9(R.id.mBtnNextStep)).setOnClickListener(new View.OnClickListener() { // from class: w7.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.da(this.a, view);
            }
        });
        ((Button) N9(R.id.mBtnBindEmail)).setOnClickListener(new View.OnClickListener() { // from class: w7.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.ea(this.a, view);
            }
        });
        ((EditText) N9(R.id.mEditPhoneNum)).addTextChangedListener(new f());
        ((EditText) N9(R.id.mEditVerificationCode)).addTextChangedListener(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z9(q qVar, View view) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.J0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(q qVar, View view) {
        Resources resources;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        int i2 = R.id.mTextGetCode;
        CharSequence text = ((TextView) qVar.N9(i2)).getText();
        Context contextG6 = qVar.G6();
        if (kotlin.jvm.internal.k.a(text, (contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code))) {
            if (!qVar.ma()) {
                String strG7 = qVar.g7(R.string.phone_mumber_invalid);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_mumber_invalid)");
                qVar.fa(strG7, false);
            } else {
                String strE = ca.e1.a.e(me.l.f0(((EditText) qVar.N9(R.id.mEditPhoneNum)).getText().toString()).toString(), qVar.H0);
                qVar.a();
                qVar.V9().z3(strE, qVar.I0, "1");
                ((TextView) qVar.N9(i2)).setEnabled(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(q qVar, View view) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarF6 = qVar.F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        aVar.o(oVarF6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(q qVar, View view) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.la();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void da(q qVar, View view) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.la();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ea(q qVar, View view) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        if (qVar.O0) {
            x7.a aVar = x7.a.a;
            androidx.fragment.app.o oVarO6 = qVar.O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aVar.i(oVarO6, e.e, true);
        }
        qVar.n9();
    }

    private final void fa(String str, boolean z) {
        ((DialogBottomBar) N9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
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
                ((NationSelectView) N9(R.id.mNationSelectView)).setNationName(this.H0);
                ((CustomImageTextView) N9(R.id.mTextNationCode)).setViewText(this.I0);
                return;
            }
        }
        U9().I0();
    }

    private final void ha(int i2) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i2;
        Observable observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(((long) i2) + 1).observeOn(AndroidSchedulers.mainThread());
        final h hVar = new h(uVar);
        Consumer consumer = new Consumer() { // from class: w7.n
            public final void accept(Object obj) {
                q.ia(hVar, obj);
            }
        };
        final i iVar = i.e;
        this.M0 = observableObserveOn.subscribe(consumer, new Consumer() { // from class: w7.o
            public final void accept(Object obj) {
                q.ja(iVar, obj);
            }
        }, new Action() { // from class: w7.p
            public final void run() {
                q.ka(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ja(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ka(q qVar) {
        Resources resources;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        TextView textView = (TextView) qVar.N9(R.id.mTextGetCode);
        Context contextG6 = qVar.G6();
        textView.setText((contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code));
    }

    private final void la() {
        Editable text = ((EditText) N9(R.id.mEditPhoneNum)).getText();
        kotlin.jvm.internal.k.e(text, "mEditPhoneNum.text");
        String string = me.l.f0(text).toString();
        Editable text2 = ((EditText) N9(R.id.mEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text2, "mEditVerificationCode.text");
        String string2 = me.l.f0(text2).toString();
        if (TextUtils.isEmpty(string)) {
            String strG7 = g7(R.string.phone_please_input_number);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_please_input_number)");
            fa(strG7, false);
            return;
        }
        if (!ma()) {
            String strG8 = g7(R.string.phone_mumber_invalid);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.phone_mumber_invalid)");
            fa(strG8, false);
            return;
        }
        if (TextUtils.isEmpty(string2)) {
            String strG9 = g7(R.string.phone_please_input_verifitation_code);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.phone…_input_verifitation_code)");
            fa(strG9, false);
            return;
        }
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.D() && !((CheckBox) N9(R.id.mCheckBox)).isChecked()) {
            String strG10 = g7(R.string.personal_please_agree_privacy_policy);
            kotlin.jvm.internal.k.e(strG10, "getString(R.string.perso…ase_agree_privacy_policy)");
            fa(strG10, false);
            return;
        }
        String strE = ca.e1.a.e(string, this.H0);
        UserInfo userInfoX = e0Var.x();
        if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getHasPwd() : null, "1")) {
            R9(strE, this.I0, string2, null);
            return;
        }
        n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
        if (cVar != null) {
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            cVar.i(oVarO6, strE, this.I0, string2, this.P0);
        }
        n9();
    }

    private final boolean ma() {
        int i2 = R.id.mEditPhoneNum;
        if (TextUtils.isEmpty(me.l.f0(((EditText) N9(i2)).getText().toString()).toString())) {
            return false;
        }
        ca.e1 e1Var = ca.e1.a;
        String strE = e1Var.e(me.l.f0(((EditText) N9(i2)).getText().toString()).toString(), this.H0);
        return !TextUtils.isEmpty(strE) && e1Var.j(strE, this.H0);
    }

    public void D(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        S9();
        i2.b.b(this.F0, "requestGetVerifiCodeFail " + str, new Object[0]);
        ((TextView) N9(R.id.mTextGetCode)).setEnabled(true);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        if (strC.length() > 0) {
            fa(strC, false);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bind_phone, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public final void S9() {
        ((LoadingView) N9(R.id.mLoadingView)).setVisibility(8);
    }

    public void X3(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "nationCode");
        kotlin.jvm.internal.k.f(str2, "nation");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.J0 || !TextUtils.isEmpty(me.l.f0(((EditText) N9(R.id.mEditPhoneNum)).getText().toString()).toString())) {
            return;
        }
        this.I0 = str;
        this.H0 = str2;
        ((NationSelectView) N9(R.id.mNationSelectView)).setNationName(this.H0);
        ((CustomImageTextView) N9(R.id.mTextNationCode)).setViewText(this.I0);
    }

    public final void X9(ee.a<td.t> aVar) {
        this.P0 = aVar;
    }

    public final void a() {
        ((LoadingView) N9(R.id.mLoadingView)).setVisibility(0);
    }

    public final void ga(boolean z) {
        this.O0 = z;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        W9();
        Y9();
        g();
    }

    public void j6() {
        ((TextView) N9(R.id.mTextNextStep)).setEnabled(true);
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.L()) {
            ab.a aVar = ab.a.a;
            if (aVar.d() > 0 && e0Var.D()) {
                ca.o1 o1Var = ca.o1.a;
                d9.b.a aVar2 = d9.b.d;
                Context contextA = aVar2.a();
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String string = aVar2.a().getString(R.string.get_bind_gift_days_tips);
                if (string == null) {
                    string = "";
                }
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(aVar.d())}, 1));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                Spanned spannedFromHtml = Html.fromHtml(str);
                kotlin.jvm.internal.k.e(spannedFromHtml, "fromHtml(String.format(A…    SPConstant.giftDays))");
                ca.o1.c(o1Var, contextA, spannedFromHtml, 1, 0, 8, null);
            }
        }
        int i2 = R.id.mEditPhoneNum;
        String string2 = me.l.f0(((EditText) N9(i2)).getText().toString()).toString();
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (data != null) {
            data.setBindMobile("1");
        }
        UserInfo userInfoX = e0Var.x();
        if (userInfoX != null) {
            userInfoX.setBindMobile("1");
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 != null) {
            userInfoX2.setMobile(me.l.f0(((EditText) N9(i2)).getText().toString()).toString());
        }
        UserInfo userInfoX3 = e0Var.x();
        if (userInfoX3 != null) {
            userInfoX3.setAreaCode(this.I0);
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
        ee.a<td.t> aVar3 = this.P0;
        if (aVar3 == null) {
            x7.a aVar4 = x7.a.a;
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            x7.a.m(aVar4, oVarO6, ca.e1.a.f(string2, this.I0, false), null, 4, null);
        } else if (aVar3 != null) {
            aVar3.invoke();
        }
        n9();
    }

    public void x2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        ((TextView) N9(R.id.mTextNextStep)).setEnabled(true);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strG7 = g7(R.string.phone_bind_failed);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_bind_failed)");
        fa(e1Var.b(contextG6, str, strG7), false);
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
        ((TextView) N9(R.id.mTextGetCode)).setEnabled(true);
        x7.a.h("key_verifycode_bind_time", System.currentTimeMillis());
        ha(180);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.phone_verifitation_code_send);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_verifitation_code_send)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{ca.e1.a.h(me.l.f0(((EditText) N9(R.id.mEditPhoneNum)).getText().toString()).toString(), this.I0)}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        fa(str, true);
    }
}
