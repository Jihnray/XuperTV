package com.mine.ui.activity;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.mine.R$color;
import com.mine.R$id;
import com.mine.R$layout;
import com.mine.R$mipmap;
import com.mine.R$string;
import com.module.basemvp.a;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import l8.b;
import n8.f;
import v2.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DisplayQRCodeActivity extends a<l8.a> implements b {
    public Map<Integer, View> G = new LinkedHashMap();
    private String F = "";

    public View P5(int i) {
        Map<Integer, View> map = this.G;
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

    @Override // l8.b
    public void I() {
        LoadingView loadingView = (LoadingView) P5(R$id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(8);
    }

    protected void U4() {
        ((AutoLinearLayout) P5(R$id.mRootView)).setBackgroundDrawable(c.a(this, R$color.color_0b0b0b));
        String strJ = na.a.j();
        k.e(strJ, "getScanQRLoginDomain()");
        this.F = strJ;
        String string = getString(R$string.qr_des_one_pref);
        k.e(string, "getString(R.string.qr_des_one_pref)");
        String strC = k2.a.a.a().c();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + strC + getString(R$string.qr_des_one_suff));
        spannableStringBuilder.setSpan(new UnderlineSpan(), string.length(), string.length() + strC.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(R$color.color_download_apk_url)), string.length(), string.length() + strC.length(), 33);
        ((TextView) P5(R$id.tvDesOne)).setText(spannableStringBuilder);
        Drawable drawable = getResources().getDrawable(R$mipmap.vod_icon_qr_code_scan);
        String string2 = getString(R$string.qr_des_two_perf);
        k.e(string2, "getString(R.string.qr_des_two_perf)");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string2 + getString(R$string.qr_des_two_suff));
        drawable.setBounds(0, 0, bd.b.j(40), bd.b.j(40));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable), string2.length(), string2.length() + 1, 33);
        ((TextView) P5(R$id.tvDesTwo)).setText(spannableStringBuilder2);
    }

    /* JADX INFO: renamed from: U5, reason: from bridge method before code generation */
    public l8.a i5() {
        return new f(this, this);
    }

    @Override // l8.b
    public void a() {
        LoadingView loadingView = (LoadingView) P5(R$id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(0);
    }

    @Override // l8.b
    public void k(Bitmap bitmap) {
        if (bitmap != null) {
            int i = R$id.mImgQrCode;
            ((ImageView) P5(i)).setVisibility(0);
            if (bitmap.isRecycled()) {
                return;
            }
            ((ImageView) P5(i)).setImageBitmap(bitmap);
        }
    }

    protected int l5() {
        return R$layout.activity_displayqrcode;
    }

    @Override // l8.b
    public void p0(String str) {
        k.f(str, "errorCode");
        if (k.a(str, "aaa100094") || ((ImageView) P5(R$id.mImgQrCode)).getVisibility() != 8) {
            return;
        }
        ((TextView) P5(R$id.mTvError)).setVisibility(0);
    }

    @Override // l8.b
    public String r2() {
        return "http://" + this.F + "/#/download";
    }
}
