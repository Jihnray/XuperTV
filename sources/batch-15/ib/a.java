package ib;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.swlauthnew.R;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import m2.m;
import ob.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@SuppressLint({"ResourceAsColor"})
public class a extends Dialog implements View.OnClickListener {
    private String a;
    private int b;
    private Context c;
    private String d;
    private String e;
    private ImageView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private String k;
    private String l;
    private String m;

    /* JADX INFO: renamed from: ib.a$a, reason: collision with other inner class name */
    class C0010a implements Consumer<Bitmap> {
        C0010a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Bitmap bitmap) {
            if (bitmap != null) {
                a.this.f.setImageBitmap(bitmap);
            }
        }
    }

    class b implements Consumer<Throwable> {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Throwable th) {
            th.printStackTrace();
        }
    }

    class c implements Function<String, Bitmap> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Bitmap apply(String str) {
            return m.c(str, 180, 180);
        }
    }

    private void c() {
        Observable.just(this.m).map(new c()).compose(v2.f.b()).subscribe(new C0010a(), new b());
    }

    private void d() {
        this.g.setText(this.k);
        this.h.setText(this.l);
        if (TextUtils.isEmpty(this.m)) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            c();
        }
        if (TextUtils.isEmpty(this.e)) {
            this.i.setText(this.c.getText(R.string.have_activation_code_new));
        } else {
            this.i.setText(this.e);
        }
        this.i.requestFocus();
        if (mb.b.b(this.c)) {
            return;
        }
        Context context = this.c;
        mb.d.a(context, context.getString(R.string.net_state_tip_new));
    }

    private void e() {
        this.g = (TextView) findViewById(R.id.mTextTitle);
        this.h = (TextView) findViewById(R.id.mTextTips);
        this.i = (TextView) findViewById(R.id.mTextUseCode);
        this.j = (TextView) findViewById(R.id.mTextContinue);
        this.f = (ImageView) findViewById(R.id.mImageQRCode);
    }

    private void f() {
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
    }

    public void b() {
        this.j.requestFocus();
        this.i.requestFocus();
    }

    public a(Context context, int i, int i2, String str, String str2, String str3, String str4, String str5) {
        super(context, i);
        this.a = "AppAuthDialog";
        this.b = i2;
        this.c = context;
        this.k = str;
        this.l = str2;
        this.d = str3.trim();
        this.e = str5;
        this.m = str4;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.mTextUseCode) {
            if (this.i.getText() == this.c.getString(R.string.have_activation_code_new)) {
                if (TextUtils.isEmpty(this.d)) {
                    new ib.c(this.c, R.style.dialog, 7, "", this.d).show();
                } else {
                    new d(this.c, R.style.dialog, this.d).show();
                }
            } else if (this.i.getText() == this.c.getString(R.string.authmanager_purchase)) {
                i.d("http://module_mine/UserCenterActivity").u("SELECTED_POSITION", 1).t(262144).k(this.c);
            }
            dismiss();
            return;
        }
        if (view.getId() == R.id.mTextContinue) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    @SuppressLint({"ResourceAsColor"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.b);
        e();
        f();
        d();
    }
}
