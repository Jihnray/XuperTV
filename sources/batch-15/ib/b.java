package ib;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.swlauthnew.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends Dialog {
    private final String a;
    private Context b;
    private String c;
    private String d;
    private String e;
    private TextView f;
    private TextView g;
    private TextView h;

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public b(Context context, int i, String str, String str2, String str3) {
        super(context, i);
        this.a = "BottomInfoDialog";
        this.b = context;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public void a() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 11;
            attributes.y = 20;
            window.setAttributes(attributes);
            window.setGravity(85);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        setContentView(R.layout.dialog_bottom_info_brasiliptv);
        getWindow().setFlags(8, 8);
        this.f = (TextView) findViewById(R.id.mTextAuthTime);
        this.g = (TextView) findViewById(R.id.mTextTips);
        this.h = (TextView) findViewById(R.id.mTextPressMenu);
        this.f.setText(this.c);
        this.g.setText(this.d);
        if (!TextUtils.isEmpty(this.e)) {
            if (this.e.equals(this.b.getString(R.string.authmanager_purchase))) {
                string = this.b.getString(R.string.press_menu_to_purchase);
            } else {
                string = this.b.getString(R.string.press_menu_new);
            }
            this.h.setText(string);
            return;
        }
        this.h.setText(R.string.press_menu_to_purchase);
    }
}
