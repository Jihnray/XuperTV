package ib;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.swlauthnew.R;
import ee.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends Dialog implements View.OnClickListener, TextWatcher {
    private Context a;
    private String b;
    private String c;
    private String d;
    private LinearLayout e;
    private LinearLayout f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private EditText l;
    private EditText m;
    private EditText n;
    private EditText o;
    private Button p;
    private Button q;
    private RelativeLayout r;

    class a implements l<String, t> {
        a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public t invoke(String str) {
            if (d.this.a != null && d.this.k != null) {
                d.this.k.setText(d.this.a.getString(R.string.questions_contact, str));
            }
            return null;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        View currentFocus;
        h("");
        if (TextUtils.isEmpty(this.l.getText()) && TextUtils.isEmpty(this.m.getText()) && TextUtils.isEmpty(this.n.getText()) && TextUtils.isEmpty(this.o.getText())) {
            this.p.setText(R.string.button_cancel_new);
        } else {
            this.p.setText(R.string.button_reset);
        }
        if (editable.length() != 4 || (currentFocus = getCurrentFocus()) == null) {
            return;
        }
        int id2 = currentFocus.getId();
        if (id2 == R.id.mEditFirst) {
            this.m.requestFocus();
            return;
        }
        if (id2 == R.id.mEditSecond) {
            this.n.requestFocus();
        } else if (id2 == R.id.mEditThird) {
            this.o.requestFocus();
        } else if (id2 == R.id.mEditFourth) {
            this.q.requestFocus();
        }
    }

    public void c() {
        this.l.getEditableText().clear();
        this.m.getEditableText().clear();
        this.n.getEditableText().clear();
        this.o.getEditableText().clear();
        this.d = "";
    }

    public void d() {
        this.e = (LinearLayout) findViewById(R.id.mLayoutInputCode);
        this.f = (LinearLayout) findViewById(R.id.mLayoutButton);
        this.g = (TextView) findViewById(R.id.mTextTitle);
        this.h = (TextView) findViewById(R.id.mTextShowCode);
        this.l = (EditText) findViewById(R.id.mEditFirst);
        this.m = (EditText) findViewById(R.id.mEditSecond);
        this.n = (EditText) findViewById(R.id.mEditThird);
        this.o = (EditText) findViewById(R.id.mEditFourth);
        this.p = (Button) findViewById(R.id.mButtonCancelOrReEnter);
        this.q = (Button) findViewById(R.id.mButtonConfirm);
        this.i = (TextView) findViewById(R.id.mTextInputTip);
        this.r = (RelativeLayout) findViewById(R.id.mLayoutBottomBar);
        this.j = (TextView) findViewById(R.id.mTextNotify);
        this.k = (TextView) findViewById(R.id.mTextQuestion);
        k2.a.a.b().i(new a());
        g(true);
        getWindow().setSoftInputMode(2);
    }

    public void f() {
        this.q.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.l.addTextChangedListener(this);
        this.m.addTextChangedListener(this);
        this.n.addTextChangedListener(this);
        this.o.addTextChangedListener(this);
    }

    public void g(boolean z) {
        this.i.setText(z ? R.string.enter_code_redemption : R.string.confirm_again_new);
        this.e.setVisibility(z ? 0 : 8);
        this.p.setText(z ? R.string.button_cancel_new : R.string.button_re_enter_new);
        this.h.setVisibility(z ? 8 : 0);
        this.h.setText(this.d);
        if (z) {
            this.q.setText(R.string.button_confirm_new);
        } else {
            this.q.setText(R.string.button_confirm_new);
        }
        if (z) {
            this.l.requestFocus();
        } else {
            this.q.requestFocus();
        }
    }

    public d(Context context, int i, String str) {
        super(context, i);
        this.d = "";
        this.a = context;
        this.b = str;
    }

    private void h(String str) {
        if (TextUtils.isEmpty(str)) {
            this.r.setVisibility(8);
            return;
        }
        this.r.setVisibility(0);
        this.j.setText(str);
        this.j.setSelected(true);
    }

    public void e() {
        if (mb.b.a()) {
            this.c = "en";
        } else {
            this.c = "zh";
        }
        if (!mb.b.b(this.a)) {
            h(this.a.getString(R.string.net_state_tip_new));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.mButtonCancelOrReEnter) {
            CharSequence text = this.p.getText();
            Context context = this.a;
            int i = R.string.button_cancel_new;
            if (!text.equals(context.getString(i)) && !this.p.getText().equals(this.a.getString(R.string.button_reset))) {
                c();
                g(true);
                return;
            } else if (this.p.getText().equals(this.a.getString(i))) {
                dismiss();
                return;
            } else {
                c();
                return;
            }
        }
        if (view.getId() == R.id.mButtonConfirm) {
            if (this.e.getVisibility() == 0) {
                String str = ((Object) this.l.getText()) + "-" + ((Object) this.m.getText()) + "-" + ((Object) this.n.getText()) + "-" + ((Object) this.o.getText());
                this.d = str;
                str.trim();
                if (this.d.length() == 19) {
                    g(false);
                    return;
                } else {
                    h(this.a.getString(R.string.redemption_invalid_code));
                    return;
                }
            }
            new c(this.a, R.style.dialog, -1, this.d, this.b).show();
            dismiss();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_input_code_brasiliptv);
        d();
        f();
        e();
    }
}
