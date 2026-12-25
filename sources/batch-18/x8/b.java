package x8;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.mobile.autoupdate.R;
import com.mobile.bean.UpdateBean;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends Dialog implements View.OnClickListener {
    private final UpdateBean a;
    private final v8.d b;

    class a implements z8.d.a {
        a() {
        }

        @Override // z8.d.a
        public void a(String str) {
            b.this.b.p(str);
            t8.a.f().l(b.this.getContext(), b.this.b, true);
        }
    }

    public b(Context context, UpdateBean updateBean, v8.d dVar) {
        super(context, R.style.dialog_style);
        this.a = updateBean;
        this.b = dVar;
    }

    private String b() {
        if (TextUtils.isEmpty(this.a.getNote())) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArrSplit = this.a.getNote().split(";");
        int i = 0;
        while (i < strArrSplit.length) {
            int i2 = i + 1;
            sb2.append(i2);
            sb2.append(".");
            sb2.append(strArrSplit[i]);
            sb2.append("\n");
            i = i2;
        }
        return sb2.toString();
    }

    private void d() {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268697600);
        intent.setData(Uri.parse(this.b.b()));
        try {
            getContext().startActivity(intent);
        } catch (Exception unused) {
            a9.a.a(getContext().getApplicationContext(), getContext().getApplicationContext().getString(R.string.error_hint_no_browser), 1);
        }
    }

    private String c() {
        return getContext().getString(R.string.normal_upgrade_version, this.a.getVersionName());
    }

    public void e() {
        t8.a.f().i(new c(getContext()));
        new z8.d(new a()).execute(this.b.g(), this.b.f());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.mTvOfficialDownloadUrl) {
            d();
            return;
        }
        if (view.getId() == R.id.mBtnCancel) {
            dismiss();
        } else if (view.getId() == R.id.mBtnUpgrade) {
            e();
            dismiss();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        String strH;
        super.onCreate(bundle);
        setContentView(R.layout.dialog_normal_upgrade);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = AutoSizeUtils.dp2px(getContext(), 656.0f);
        attributes.height = AutoSizeUtils.dp2px(getContext(), 440.0f);
        getWindow().setAttributes(attributes);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) findViewById(R.id.mTvVersionName);
        TextView textView2 = (TextView) findViewById(R.id.mStvReleaseNote);
        TextView textView3 = (TextView) findViewById(R.id.mTvDownloadHint);
        TextView textView4 = (TextView) findViewById(R.id.mTvOfficialDownloadUrl);
        TextView textView5 = (TextView) findViewById(R.id.mTvCurrentVersion);
        TextView textView6 = (TextView) findViewById(R.id.mTvUserId);
        TextView textView7 = (TextView) findViewById(R.id.mTvServiceEmail);
        Button button = (Button) findViewById(R.id.mBtnCancel);
        Button button2 = (Button) findViewById(R.id.mBtnUpgrade);
        textView.setText(c());
        textView2.setText(b());
        textView4.setPaintFlags(8);
        textView4.getPaint().setAntiAlias(true);
        textView5.setText(String.format(getContext().getString(R.string.update_current_version), this.b.a()));
        if (this.b.j()) {
            strH = this.b.i();
            if (strH.isEmpty()) {
                strH = this.b.h();
            }
        } else {
            strH = this.b.h();
        }
        if (strH.isEmpty()) {
            textView6.setVisibility(8);
        } else {
            textView6.setVisibility(0);
            textView6.setText(String.format(getContext().getString(R.string.update_account), strH));
        }
        textView7.setText(String.format(getContext().getString(R.string.update_service_email), this.b.d()));
        if (TextUtils.isEmpty(this.b.b())) {
            textView3.setText(R.string.normal_upgrade_goto_app_store);
            textView4.setVisibility(8);
        } else {
            textView3.setText(R.string.normal_upgrade_click_download_url);
            textView4.setVisibility(0);
            textView4.setText(this.b.b());
        }
        textView4.setOnClickListener(this);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
    }
}
