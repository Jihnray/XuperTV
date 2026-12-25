package x8;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.mobile.autoupdate.R;
import com.mobile.bean.UpdateBean;
import com.mobile.view.ScrollTextView;
import com.mobile.view.UpgradeProgressView;
import com.zhy.autolayout.AutoLinearLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends Dialog implements w8.c {
    private long a;
    private long b;
    private final UpdateBean c;
    private final v8.d d;
    private UpgradeProgressView e;
    private TextView f;
    private x8.a.a g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.g();
        }
    }

    class b implements z8.d.a {
        b() {
        }

        public void a(String str) {
            d.this.d.p(str);
            t8.a.f().l(d.this.getContext(), d.this.d, false);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.h();
        }
    }

    /* JADX INFO: renamed from: x8.d$d, reason: collision with other inner class name */
    class ViewOnClickListenerC0000d implements View.OnClickListener {
        ViewOnClickListenerC0000d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.dismiss();
        }
    }

    private String d() {
        String str;
        try {
            str = getContext().getPackageManager().getPackageInfo(getContext().getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            str = "";
        }
        return getContext().getString(R.string.force_upgrade_current_version, str);
    }

    private void j() {
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) findViewById(R.id.mTvUpdating);
        TextView textView2 = (TextView) findViewById(R.id.mTvDontCloseApp);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        ((TextView) findViewById(R.id.mTvDownloadFail)).setVisibility(0);
        TextView textView3 = (TextView) findViewById(R.id.mTvDownloadHint);
        textView3.setVisibility(0);
        textView3.setText(R.string.force_upgrade_goto_app_store);
        if (!TextUtils.isEmpty(this.d.b())) {
            ((AutoLinearLayout) findViewById(R.id.mAllDownloadLink)).setVisibility(0);
            ((TextView) findViewById(R.id.mTvDownloadLinkDesc)).setText(R.string.force_upgrade_download_link);
            ((TextView) findViewById(R.id.mTvDownloadLink)).setText(this.d.b());
        }
        TextView textView4 = (TextView) findViewById(R.id.mTvContract);
        textView4.setVisibility(0);
        textView4.setText(getContext().getString(R.string.force_upgrade_contract_email, this.d.d()));
        Button button = (Button) findViewById(R.id.mBtnClose);
        button.setText(R.string.force_upgrade_close);
        button.setVisibility(0);
        button.requestFocus();
        button.setOnClickListener(new ViewOnClickListenerC0000d());
    }

    d(Context context, UpdateBean updateBean, v8.d dVar) {
        super(context, R.style.dialog_style);
        this.a = 0L;
        this.b = 0L;
        this.c = updateBean;
        this.d = dVar;
    }

    private String e() {
        if (TextUtils.isEmpty(this.c.getNote())) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = this.c.getNote().split(";");
        int i = 0;
        while (i < strArrSplit.length) {
            int i2 = i + 1;
            sb.append(i2);
            sb.append(".");
            sb.append(strArrSplit[i]);
            sb.append("<br>");
            i = i2;
        }
        return sb.toString();
    }

    private String f() {
        return "(" + getContext().getString(R.string.normal_upgrade_version, this.c.getVersionName()) + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268697600);
        intent.setData(Uri.parse(this.d.b()));
        try {
            getContext().startActivity(intent);
        } catch (Exception unused) {
            a9.a.a(getContext().getApplicationContext(), getContext().getApplicationContext().getString(R.string.error_hint_no_browser), 1);
        }
    }

    private void k() {
        Button button = (Button) findViewById(R.id.mBtnClose);
        button.setText(R.string.force_upgrade_install);
        button.setVisibility(0);
        button.requestFocus();
        button.setOnClickListener(new c());
    }

    private void l() {
        TextView textView = (TextView) findViewById(R.id.mTvDownloadLink);
        textView.getPaint().setAntiAlias(true);
        textView.getPaint().setFlags(8);
        textView.setOnClickListener(new a());
        if (TextUtils.isEmpty(this.d.b())) {
            TextView textView2 = (TextView) findViewById(R.id.mTvDownloadHint);
            textView2.setVisibility(0);
            textView2.setText(R.string.normal_upgrade_goto_app_store);
        } else {
            ((AutoLinearLayout) findViewById(R.id.mAllDownloadLink)).setVisibility(0);
            ((TextView) findViewById(R.id.mTvDownloadLinkDesc)).setText(R.string.normal_upgrade_click_download_url);
            textView.setText(this.d.b());
        }
    }

    public void P2() {
        this.f.setText("");
        this.e.setProgress(100);
        t8.a.f().m(this);
        k();
    }

    public void h1(long j, long j2) {
        this.e.setProgress((int) ((100 * j) / j2));
        m(j);
    }

    public void i(x8.a.a aVar) {
        this.g = aVar;
    }

    public void r0(Exception exc) {
        this.f.setText("");
        this.e.setInvalid(true);
        t8.a.f().m(this);
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        t8.a.f().i(this);
        new z8.d(new b()).execute(this.d.g(), this.d.f());
    }

    private void m(long j) {
        long j2;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = jCurrentTimeMillis - this.b;
        if (j3 > 0) {
            j2 = ((j - this.a) * 1000) / j3;
        } else {
            j2 = 0;
        }
        if (j2 <= 0) {
            str = "0B/S";
        } else if (j2 < 1024) {
            str = j2 + "B/S";
        } else if (j2 >= 1048576) {
            str = (j2 / 1048576) + "M/S";
        } else {
            str = (j2 / 1024) + "KB/S";
        }
        this.f.setText(str);
        this.a = j;
        this.b = jCurrentTimeMillis;
    }

    public void S() {
        this.a = t8.a.f().h(getContext(), this.d);
        this.b = System.currentTimeMillis();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_upgrade_progress);
        getWindow().setLayout(-1, -1);
        getWindow().addFlags(2);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.dimAmount = 0.95f;
        getWindow().setAttributes(attributes);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(R.id.mTvVersion);
        ScrollTextView scrollTextView = (ScrollTextView) findViewById(R.id.mStvReleaseNote);
        TextView textView2 = (TextView) findViewById(R.id.mTvCurrentVersion);
        this.e = (UpgradeProgressView) findViewById(R.id.mUpvProgress);
        this.f = (TextView) findViewById(R.id.mTvNetSpeed);
        textView.setText(f());
        scrollTextView.setText(Html.fromHtml(e()));
        textView2.setText(d());
        l();
        h();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        x8.a.a aVar;
        if (keyEvent.getAction() == 0 && i == 4 && (aVar = this.g) != null) {
            aVar.a();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
