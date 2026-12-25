package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.login.R;
import com.module.childlock.view.MarqueTextView;
import com.module.event.CloseDialogEvent;
import com.module.view.AutoFocusedTextView;
import com.module.view.CustomImageTextView;
import com.module.view.LoadingView;
import com.module.view.NationSelectView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.DeviceData;
import core.request.result.LoginResult;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x1 extends e9.e implements q9.e, t7.d, q9.f {
    private m9.v F0;
    private View H0;
    private ee.l<? super LoginResult, td.t> I0;
    private boolean M0;
    private Disposable P0;
    public Map<Integer, View> T0 = new LinkedHashMap();
    private final String G0 = x1.class.getSimpleName();
    private boolean J0 = true;
    private String K0 = "Brazil";
    private String L0 = "55";
    private String N0 = "";
    private String O0 = "";
    private final td.f Q0 = td.g.a(new b());
    private final td.f R0 = td.g.a(new c());
    private final td.f S0 = td.g.a(new d());

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (x1.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = x1.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing()) {
                    return;
                }
                ((AutoFocusedTextView) x1.this.N9(R.id.mTextContact)).setText(x1.this.h7(R.string.account_questions_contact, new Object[]{str}));
            }
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<s9.d> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.d invoke() {
            x1 x1Var = x1.this;
            Context contextG6 = x1Var.G6();
            kotlin.jvm.internal.k.c(contextG6);
            return new s9.d(x1Var, contextG6);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<s9.e> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.e invoke() {
            return new s9.e(x1.this);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<u7.b> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u7.b invoke() {
            return new u7.b(x1.this);
        }
    }

    public static final class e implements NationSelectView.b {
        e() {
        }

        public void a(int i, String str, String str2) {
            kotlin.jvm.internal.k.f(str, "nation");
            kotlin.jvm.internal.k.f(str2, "nationCode");
            x1.this.K0 = str;
            x1.this.L0 = str2;
            ((CustomImageTextView) x1.this.N9(R.id.mTextNationCode)).setViewText(str2);
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) x1.this.N9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.i(editText, x1.this.K0);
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
            EditText editText = (EditText) x1.this.N9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.a(editText, this, x1.this.K0);
            ((AutoLinearLayout) x1.this.N9(R.id.mLayoutNotify)).setVisibility(8);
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
            ((AutoLinearLayout) x1.this.N9(R.id.mLayoutNotify)).setVisibility(8);
        }
    }

    public static final class h implements m9.v.b {
        final /* synthetic */ m9.v b;

        public static final class a implements m9.t0.a {
            final /* synthetic */ x1 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            a(x1 x1Var) {
                this.a = x1Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                this.a.W9().x0();
            }
        }

        public static final class b implements m9.t0.a {
            final /* synthetic */ x1 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            b(x1 x1Var) {
                this.a = x1Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                m9.v vVar = this.a.F0;
                if (vVar != null) {
                    vVar.n9();
                }
            }
        }

        h(m9.v vVar) {
            this.b = vVar;
        }

        public void Z() {
            m9.v vVar = x1.this.F0;
            if (vVar != null) {
                vVar.n9();
            }
            x1.this.W9().A3();
        }

        public void a0() {
            String string;
            String string2;
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = this.b.L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            Context contextG6 = this.b.G6();
            if (contextG6 == null || (string = contextG6.getString(com.module.R.string.operation_failed_tips)) == null) {
                string = "";
            }
            Context contextG7 = this.b.G6();
            if (contextG7 == null || (string2 = contextG7.getString(com.module.R.string.commmon_confirm_text)) == null) {
                string2 = "";
            }
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new a(x1.this), false, null, false, 384, null);
        }

        public void b0() {
            String string;
            String string2;
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = this.b.L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            Context contextG6 = this.b.G6();
            if (contextG6 == null || (string = contextG6.getString(com.module.R.string.login_invaild_text)) == null) {
                string = "";
            }
            Context contextG7 = this.b.G6();
            if (contextG7 == null || (string2 = contextG7.getString(com.module.R.string.commmon_refresh_text)) == null) {
                string2 = "";
            }
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new b(x1.this), false, null, false, 384, null);
        }
    }

    public static final class i implements m9.t0.a {
        i() {
        }

        public void a(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }

        public void b(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = uVar;
        }

        public final void b(Long l) {
            TextView textView = (TextView) x1.this.N9(R.id.mTextGetCode);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = x1.this.g7(R.string.dialog_verification_send_time);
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

    static final class k extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final k e = new k();

        k() {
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

    public View N9(int i2) {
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

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    public void Z4(boolean z, LoginResult loginResult) {
        ia(false);
        ee.l<? super LoginResult, td.t> lVar = this.I0;
        if (lVar != null) {
            lVar.invoke(loginResult);
        }
        m9();
        re.c.d().m(new CloseDialogEvent());
    }

    private final s9.d U9() {
        return (s9.d) this.Q0.getValue();
    }

    private final s9.e V9() {
        return (s9.e) this.R0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u7.b W9() {
        return (u7.b) this.S0.getValue();
    }

    private final void Y9() {
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarF6 = F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        aVar.s(oVarF6, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(x1 x1Var, View view) {
        kotlin.jvm.internal.k.f(x1Var, "this$0");
        x1Var.M0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void da(x1 x1Var, View view) {
        Resources resources;
        kotlin.jvm.internal.k.f(x1Var, "this$0");
        int i2 = R.id.mTextGetCode;
        CharSequence text = ((TextView) x1Var.N9(i2)).getText();
        Context contextG6 = x1Var.G6();
        if (kotlin.jvm.internal.k.a(text, (contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code))) {
            if (!x1Var.pa()) {
                x1Var.ja(R.string.phone_mumber_invalid, true);
            } else {
                x1Var.V9().z3(ca.e1.a.e(me.l.f0(((EditText) x1Var.N9(R.id.mEditPhoneNum)).getText().toString()).toString(), x1Var.K0), x1Var.L0, "4");
                ((TextView) x1Var.N9(i2)).setEnabled(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ea(x1 x1Var, View view) {
        kotlin.jvm.internal.k.f(x1Var, "this$0");
        Editable text = ((EditText) x1Var.N9(R.id.mEditPhoneNum)).getText();
        kotlin.jvm.internal.k.e(text, "mEditPhoneNum.text");
        x1Var.N0 = me.l.f0(text).toString();
        Editable text2 = ((EditText) x1Var.N9(R.id.mEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text2, "mEditVerificationCode.text");
        x1Var.O0 = me.l.f0(text2).toString();
        if (TextUtils.isEmpty(x1Var.N0)) {
            String strG7 = x1Var.g7(R.string.phone_please_input_number);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_please_input_number)");
            x1Var.ka(strG7, true);
        } else if (!x1Var.pa()) {
            String strG8 = x1Var.g7(R.string.phone_mumber_invalid);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.phone_mumber_invalid)");
            x1Var.ka(strG8, true);
        } else if (TextUtils.isEmpty(x1Var.O0)) {
            String strG9 = x1Var.g7(R.string.phone_please_input_verifitation_code);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.phone…_input_verifitation_code)");
            x1Var.ka(strG9, true);
        } else {
            x1Var.W9().R("4", ca.e1.a.e(x1Var.N0, x1Var.K0), "", x1Var.L0, x1Var.O0, "");
            x1Var.ia(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(x1 x1Var, View view) {
        kotlin.jvm.internal.k.f(x1Var, "this$0");
        x1Var.Y9();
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
                this.K0 = (String) obj;
                Pair pairA4 = dVar.a();
                kotlin.jvm.internal.k.c(pairA4);
                Object obj2 = pairA4.second;
                kotlin.jvm.internal.k.e(obj2, "Pref.areaInfo!!.second");
                this.L0 = (String) obj2;
                ((NationSelectView) N9(R.id.mNationSelectView)).setNationName(this.K0);
                ((CustomImageTextView) N9(R.id.mTextNationCode)).setViewText(this.L0);
                return;
            }
        }
        U9().I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ga(x1 x1Var, View view) {
        kotlin.jvm.internal.k.f(x1Var, "this$0");
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.o oVarO6 = x1Var.O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aVar.c(oVarO6, x1Var.J0, "", x1Var.I0);
        }
        x1Var.m9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ha(x1 x1Var, View view) {
        kotlin.jvm.internal.k.f(x1Var, "this$0");
        n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
        if (cVar != null) {
            androidx.fragment.app.o oVarO6 = x1Var.O6();
            kotlin.jvm.internal.k.c(oVarO6);
            cVar.e(oVarO6, x1Var.J0, x1Var.I0);
        }
        x1Var.m9();
    }

    private final void ia(boolean z) {
        ((LoadingView) N9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((TextView) N9(R.id.mTextLogin)).setEnabled(!z);
        ((TextView) N9(R.id.mTextForgetPwd)).setEnabled(!z);
        ((TextView) N9(R.id.mTextGetCode)).setEnabled(!z);
        ((EditText) N9(R.id.mEditPhoneNum)).setEnabled(!z);
        ((EditText) N9(R.id.mEditVerificationCode)).setEnabled(!z);
        ((NationSelectView) N9(R.id.mNationSelectView)).setEnabled(!z);
        ((ImageView) N9(R.id.mImageAccountLogin)).setEnabled(!z);
        ((ImageView) N9(R.id.mImagePhoneLogin)).setEnabled(!z);
    }

    private final void ka(String str, boolean z) {
        Resources resources;
        int i2 = R.id.mLayoutNotify;
        ((AutoLinearLayout) N9(i2)).setVisibility(0);
        int i3 = R.id.mTextNotify;
        ((MarqueTextView) N9(i3)).setText(str);
        if (z) {
            ((AutoLinearLayout) N9(i2)).setBackgroundResource(R.drawable.bg_notify_error);
            ((ImageView) N9(R.id.mImageNotify)).setImageResource(R.mipmap.icon_notify_error);
            MarqueTextView marqueTextView = (MarqueTextView) N9(i3);
            Context contextG6 = G6();
            resources = contextG6 != null ? contextG6.getResources() : null;
            kotlin.jvm.internal.k.c(resources);
            marqueTextView.setTextColor(resources.getColor(R.color.color_333333));
            return;
        }
        ((AutoLinearLayout) N9(i2)).setBackgroundResource(R.drawable.bg_notify_success);
        ((ImageView) N9(R.id.mImageNotify)).setImageResource(R.drawable.icon_notify_success);
        MarqueTextView marqueTextView2 = (MarqueTextView) N9(i3);
        Context contextG7 = G6();
        resources = contextG7 != null ? contextG7.getResources() : null;
        kotlin.jvm.internal.k.c(resources);
        marqueTextView2.setTextColor(resources.getColor(R.color.color_ffffff));
    }

    private final void la(int i2) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i2;
        Observable observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(((long) i2) + 1).observeOn(AndroidSchedulers.mainThread());
        final j jVar = new j(uVar);
        Consumer consumer = new Consumer() { // from class: w7.u1
            public final void accept(Object obj) {
                x1.na(jVar, obj);
            }
        };
        final k kVar = k.e;
        this.P0 = observableObserveOn.subscribe(consumer, new Consumer() { // from class: w7.v1
            public final void accept(Object obj) {
                x1.oa(kVar, obj);
            }
        }, new Action() { // from class: w7.w1
            public final void run() {
                x1.ma(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ma(x1 x1Var) {
        Resources resources;
        kotlin.jvm.internal.k.f(x1Var, "this$0");
        TextView textView = (TextView) x1Var.N9(R.id.mTextGetCode);
        Context contextG6 = x1Var.G6();
        textView.setText((contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void na(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean pa() {
        int i2 = R.id.mEditPhoneNum;
        if (TextUtils.isEmpty(me.l.f0(((EditText) N9(i2)).getText().toString()).toString())) {
            return false;
        }
        ca.e1 e1Var = ca.e1.a;
        String strE = e1Var.e(me.l.f0(((EditText) N9(i2)).getText().toString()).toString(), this.K0);
        return !TextUtils.isEmpty(strE) && e1Var.j(strE, this.K0);
    }

    public void D(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        ((TextView) N9(R.id.mTextGetCode)).setEnabled(true);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        if (strC.length() > 0) {
            ka(strC, true);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_sms_login, viewGroup, false);
        this.H0 = viewInflate;
        return viewInflate;
    }

    public void X3(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "nationCode");
        kotlin.jvm.internal.k.f(str2, "nation");
        if ((str2.length() > 0) && !this.M0 && TextUtils.isEmpty(me.l.f0(((EditText) N9(R.id.mEditPhoneNum)).getText().toString()).toString())) {
            this.L0 = str;
            this.K0 = str2;
            ((NationSelectView) N9(R.id.mNationSelectView)).setNationName(this.K0);
            ((CustomImageTextView) N9(R.id.mTextNationCode)).setViewText(this.L0);
        }
    }

    public final void X9() {
        ((AutoLinearLayout) N9(R.id.mLayoutNotify)).setVisibility(8);
        ca.w.w(ca.w.a, new a(), null, null, 6, null);
    }

    public final void Z9(ee.l<? super LoginResult, td.t> lVar) {
        this.I0 = lVar;
    }

    public final void aa(boolean z) {
        this.J0 = z;
    }

    public final void ba() {
        long jCurrentTimeMillis = ((long) 180) - ((System.currentTimeMillis() - x7.a.a.e("key_verifycode_loing_time")) / ((long) 1000));
        if (jCurrentTimeMillis > 0) {
            la((int) jCurrentTimeMillis);
        }
        int i2 = R.id.mNationSelectView;
        ((NationSelectView) N9(i2)).setOnClickCallback(new View.OnClickListener() { // from class: w7.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x1.ca(this.a, view);
            }
        });
        ((NationSelectView) N9(i2)).setOnItemClickListener(new e());
        ((TextView) N9(R.id.mTextGetCode)).setOnClickListener(new View.OnClickListener() { // from class: w7.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x1.da(this.a, view);
            }
        });
        ((TextView) N9(R.id.mTextLogin)).setOnClickListener(new View.OnClickListener() { // from class: w7.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x1.ea(this.a, view);
            }
        });
        ((TextView) N9(R.id.mTextForgetPwd)).setOnClickListener(new View.OnClickListener() { // from class: w7.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x1.fa(this.a, view);
            }
        });
        ((ImageView) N9(R.id.mImageAccountLogin)).setOnClickListener(new View.OnClickListener() { // from class: w7.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x1.ga(this.a, view);
            }
        });
        ((ImageView) N9(R.id.mImagePhoneLogin)).setOnClickListener(new View.OnClickListener() { // from class: w7.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x1.ha(this.a, view);
            }
        });
        ((EditText) N9(R.id.mEditPhoneNum)).addTextChangedListener(new f());
        ((EditText) N9(R.id.mEditVerificationCode)).addTextChangedListener(new g());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r3.equals("aaa100018") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r3.equals("aaa100017") == false) goto L40;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d0(boolean r2, java.lang.String r3) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w7.x1.d0(boolean, java.lang.String):void");
    }

    public void e() {
        sb.c cVarT = ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        sb.c.q(cVarT, contextG6, null, 2, null);
        n9();
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        X9();
        ba();
        g();
    }

    public void l(List<DeviceData> list, String str, boolean z) {
        kotlin.jvm.internal.k.f(list, "deviceList");
        kotlin.jvm.internal.k.f(str, "tempToken");
        if (z) {
            m9.v vVar = this.F0;
            if (vVar != null) {
                vVar.N9(list);
                return;
            }
            return;
        }
        m9.v.a aVar = m9.v.P0;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        m9.v vVarA = aVar.a(contextG6, list, str, this.J0);
        vVarA.S9(new h(vVarA));
        this.F0 = vVarA;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        if (this.J0) {
            m9();
        } else {
            T9();
        }
    }

    public void w(boolean z) {
        String string;
        String string2;
        m9.v vVar;
        if (z && (vVar = this.F0) != null) {
            vVar.n9();
        }
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarL8 = L8();
        kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
        Context contextG6 = G6();
        if (contextG6 == null || (string = contextG6.getString(com.module.R.string.login_invaild_text)) == null) {
            string = "";
        }
        Context contextG7 = G6();
        if (contextG7 == null || (string2 = contextG7.getString(com.module.R.string.commmon_refresh_text)) == null) {
            string2 = "";
        }
        ca.d1.j(d1Var, oVarL8, string, "", string2, true, new i(), false, null, false, 384, null);
    }

    public void z() {
        ((TextView) N9(R.id.mTextGetCode)).setEnabled(true);
        x7.a.h("key_verifycode_loing_time", System.currentTimeMillis());
        la(180);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.phone_verifitation_code_send);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_verifitation_code_send)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{ca.e1.a.h(me.l.f0(((EditText) N9(R.id.mEditPhoneNum)).getText().toString()).toString(), this.L0)}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        ka(str, false);
    }

    private final void T9() {
        m9();
        v2.e.a("smsl");
        l9.e eVar = l9.e.a;
        Context contextA = d9.b.d.a();
        String strH = m2.c.h(G6());
        kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
        l9.e.f(eVar, contextA, strH, false, false, 12, null);
    }

    private final void ja(int i2, boolean z) {
        String strG7 = g7(i2);
        kotlin.jvm.internal.k.e(strG7, "getString(textId)");
        ka(strG7, z);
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
            window.setLayout(bd.b.j(720), bd.b.g(980));
        }
    }

    public void m9() {
        super.m9();
        Disposable disposable = this.P0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.P0;
                kotlin.jvm.internal.k.c(disposable2);
                disposable2.dispose();
            }
        }
    }
}
