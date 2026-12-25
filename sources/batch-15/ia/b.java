package ia;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.module.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends Dialog implements View.OnClickListener {
    private TextView a;
    private Button b;
    private Button c;
    private String d;
    private String e;
    private String f;
    private DialogInterface.OnClickListener g;
    private DialogInterface.OnClickListener h;
    private boolean i;

    public b(Context context, int i) {
        this(context, R.style.BasePopDialog, i);
    }

    public b(Context context, int i, int i2) {
        super(context, i);
        setContentView(i2);
        this.a = (TextView) findViewById(R.id.layout_double_dialog_msg_tv);
        this.b = (Button) findViewById(R.id.layout_double_dialog_positive_btn);
        this.c = (Button) findViewById(R.id.layout_double_dialog_negative_btn);
    }

    public Button a() {
        return this.b;
    }

    public void b(String str) {
        this.d = str;
    }

    public Button c(String str, DialogInterface.OnClickListener onClickListener) {
        this.f = str;
        this.h = onClickListener;
        return this.c;
    }

    public Button d(String str, DialogInterface.OnClickListener onClickListener) {
        this.e = str;
        this.g = onClickListener;
        return this.b;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.layout_double_dialog_positive_btn) {
            DialogInterface.OnClickListener onClickListener = this.g;
            if (onClickListener != null) {
                onClickListener.onClick(this, 0);
            }
            dismiss();
            return;
        }
        if (id2 == R.id.layout_double_dialog_negative_btn) {
            DialogInterface.OnClickListener onClickListener2 = this.h;
            if (onClickListener2 != null) {
                onClickListener2.onClick(this, 1);
            }
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (this.a != null && !TextUtils.isEmpty(this.d)) {
            this.a.setText(this.d);
            if (!this.i) {
                this.a.setGravity(17);
            }
        }
        if (this.b != null && !TextUtils.isEmpty(this.e)) {
            this.b.setText(this.e);
            this.b.setVisibility(0);
            this.a.setGravity(1);
            this.b.setOnClickListener(this);
        }
        if (this.c != null && !TextUtils.isEmpty(this.f)) {
            this.c.setText(this.f);
            this.c.setVisibility(0);
            this.a.setGravity(1);
            this.c.setOnClickListener(this);
        }
    }
}
