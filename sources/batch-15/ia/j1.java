package ia;

import android.content.Context;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.UserInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j1 extends AutoFrameLayout {
    public static final a c = new a(null);
    private b a;
    public Map<Integer, View> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public interface b {
        void R0(String str);

        void o4(String str);

        void onDismiss();

        void w1();
    }

    public static final class c implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            b bVar = j1.this.a;
            if (bVar != null) {
                bVar.o4("");
            }
        }
    }

    public static final class d implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            b bVar = j1.this.a;
            if (bVar != null) {
                bVar.o4("");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.k.f(context, "context");
        this.b = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.layout_set_password_panel, (ViewGroup) this, true);
        j();
    }

    public View h(int i) {
        Map<Integer, View> map = this.b;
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

    private final void j() {
        int i = R.id.mEtPwd;
        ((EditText) h(i)).requestFocus();
        setOnClickListener(null);
        ((Button) h(R.id.mBtnCancel)).setOnClickListener(new View.OnClickListener() { // from class: ia.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j1.k(this.a, view);
            }
        });
        ((Button) h(R.id.mBtnConfirm)).setOnClickListener(new View.OnClickListener() { // from class: ia.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j1.l(this.a, view);
            }
        });
        ((Button) h(R.id.mBtnClose)).setOnClickListener(new View.OnClickListener() { // from class: ia.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j1.m(this.a, view);
            }
        });
        ((EditText) h(i)).addTextChangedListener(new c());
        ((EditText) h(R.id.mEtConfirmPwd)).addTextChangedListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(j1 j1Var, View view) {
        kotlin.jvm.internal.k.f(j1Var, "this$0");
        b bVar = j1Var.a;
        if (bVar != null) {
            bVar.w1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(j1 j1Var, View view) {
        kotlin.jvm.internal.k.f(j1Var, "this$0");
        j1Var.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(j1 j1Var, View view) {
        kotlin.jvm.internal.k.f(j1Var, "this$0");
        b bVar = j1Var.a;
        if (bVar != null) {
            bVar.onDismiss();
        }
    }

    private final void o() {
        String string = me.l.f0(((EditText) h(R.id.mEtPwd)).getText().toString()).toString();
        String string2 = me.l.f0(((EditText) h(R.id.mEtConfirmPwd)).getText().toString()).toString();
        if (TextUtils.isEmpty(string) || !ca.c.c(string)) {
            b bVar = this.a;
            if (bVar != null) {
                String string3 = getContext().getString(R.string.password_format_wrong);
                kotlin.jvm.internal.k.e(string3, "context.getString(R.string.password_format_wrong)");
                bVar.o4(string3);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(string2) || !ca.c.c(string2)) {
            b bVar2 = this.a;
            if (bVar2 != null) {
                String string4 = getContext().getString(R.string.confirm_password_wrong);
                kotlin.jvm.internal.k.e(string4, "context.getString(R.string.confirm_password_wrong)");
                bVar2.o4(string4);
                return;
            }
            return;
        }
        if (TextUtils.equals(string, string2)) {
            b bVar3 = this.a;
            if (bVar3 != null) {
                bVar3.R0(string);
                return;
            }
            return;
        }
        b bVar4 = this.a;
        if (bVar4 != null) {
            String string5 = getContext().getString(R.string.personal_password_inconsistent);
            kotlin.jvm.internal.k.e(string5, "context.getString(R.stri…al_password_inconsistent)");
            bVar4.o4(string5);
        }
    }

    public final void n(String str, int i) {
        kotlin.jvm.internal.k.f(str, "email");
        ((AutoRelativeLayout) h(R.id.mLayoutPassword)).setVisibility(8);
        if (i == 0) {
            ((AutoRelativeLayout) h(R.id.mLayoutSuccess)).setVisibility(0);
            int i2 = R.id.mTextSuccess;
            ((TextView) h(i2)).setVisibility(0);
            int i3 = R.id.mTextAccount;
            ((TextView) h(i3)).setVisibility(0);
            ((TextView) h(R.id.mTvRemember)).setVisibility(0);
            ((TextView) h(R.id.mTvRetrieveSuccess)).setVisibility(8);
            TextView textView = (TextView) h(i2);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String string = getContext().getString(R.string.email_binding_success);
            kotlin.jvm.internal.k.e(string, "context.getString(R.string.email_binding_success)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.k.e(str2, "format(format, *args)");
            textView.setText(Html.fromHtml(str2));
            TextView textView2 = (TextView) h(i3);
            String string2 = getContext().getString(R.string.email_binding_account);
            kotlin.jvm.internal.k.e(string2, "context.getString(R.string.email_binding_account)");
            Object[] objArr = new Object[1];
            UserInfo userInfoX = eb.e0.a.x();
            objArr[0] = userInfoX != null ? userInfoX.getUserId() : null;
            String str3 = String.format(string2, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.k.e(str3, "format(format, *args)");
            textView2.setText(Html.fromHtml(str3));
        } else if (i == 1) {
            ((AutoRelativeLayout) h(R.id.mLayoutSuccess)).setVisibility(0);
            ((TextView) h(R.id.mTextSuccess)).setVisibility(8);
            ((TextView) h(R.id.mTextAccount)).setVisibility(8);
            ((TextView) h(R.id.mTvRemember)).setVisibility(8);
            ((TextView) h(R.id.mTvRetrieveSuccess)).setVisibility(0);
        }
        ((Button) h(R.id.mBtnClose)).requestFocus();
    }

    public final void setSetPasswordCallback(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "callback");
        this.a = bVar;
    }

    public /* synthetic */ j1(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
