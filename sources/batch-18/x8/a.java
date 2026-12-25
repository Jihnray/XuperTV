package x8;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.mobile.autoupdate.R;
import com.mobile.bean.UpdateBean;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a extends Dialog implements View.OnClickListener {
    private final UpdateBean a;
    private final v8.d b;
    private a c;

    public a(Context context, UpdateBean updateBean, v8.d dVar) {
        super(context, R.style.dialog_style);
        this.a = updateBean;
        this.b = dVar;
    }

    private String a() {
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

    private void c() {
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

    public void d() {
        d dVar = new d(getContext(), this.a, this.b);
        dVar.i(this.c);
        dVar.show();
    }

    public void e(a aVar) {
        this.c = aVar;
    }

    private String b() {
        return getContext().getString(R.string.normal_upgrade_version, this.a.getVersionName());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.mTvOfficialDownloadUrl) {
            c();
        } else if (view.getId() == R.id.mBtnUpdateNow) {
            d();
            dismiss();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        String strH;
        super.onCreate(bundle);
        setContentView(R.layout.dialog_force_upgrade);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = AutoSizeUtils.dp2px(getContext(), 656.0f);
        attributes.height = AutoSizeUtils.dp2px(getContext(), 440.0f);
        getWindow().setAttributes(attributes);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(R.id.mTvVersionName);
        TextView textView2 = (TextView) findViewById(R.id.mStvReleaseNote);
        TextView textView3 = (TextView) findViewById(R.id.mTvDownloadHint);
        TextView textView4 = (TextView) findViewById(R.id.mTvOfficialDownloadUrl);
        Button button = (Button) findViewById(R.id.mBtnUpdateNow);
        TextView textView5 = (TextView) findViewById(R.id.mTvCurrentVersion);
        TextView textView6 = (TextView) findViewById(R.id.mTvUserId);
        TextView textView7 = (TextView) findViewById(R.id.mTvServiceEmail);
        textView2.setText(a());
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
        textView.setText(b());
        textView2.setText(a());
        textView4.setPaintFlags(8);
        textView4.getPaint().setAntiAlias(true);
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
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        a aVar;
        if (keyEvent.getAction() == 0 && i == 4 && (aVar = this.c) != null) {
            aVar.a();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
