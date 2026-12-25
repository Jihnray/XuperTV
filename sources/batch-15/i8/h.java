package i8;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.widget.TextView;
import com.mine.R;
import core.request.result.AvailableCouponCodeList;
import java.text.DecimalFormat;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends c9.c<AvailableCouponCodeList> {
    public h() {
        super(R.layout.item_coupons_available, null, 2, null);
    }

    private final String q(float f) {
        String str = new DecimalFormat("0.00").format(f);
        kotlin.jvm.internal.k.e(str, "format.format(number.toDouble())");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public void e(c9.g gVar, AvailableCouponCodeList availableCouponCodeList) {
        kotlin.jvm.internal.k.f(gVar, "helper");
        kotlin.jvm.internal.k.f(availableCouponCodeList, "item");
        r((TextView) gVar.a(R.id.tvPrice), availableCouponCodeList);
        String string = h().getString(R.string.coupons_use_on, availableCouponCodeList.getPackageLabel(), availableCouponCodeList.getPackageName());
        kotlin.jvm.internal.k.e(string, "mContext.getString(R.str…eLabel, item.packageName)");
        gVar.c(R.id.tvCouponsTitle, availableCouponCodeList.getCouponTitle()).c(R.id.tvUseOn, string);
    }

    private final void r(TextView textView, AvailableCouponCodeList availableCouponCodeList) {
        float fFloatValue;
        Float f;
        String couponCurrency = availableCouponCodeList.getCouponCurrency();
        if (couponCurrency == null) {
            couponCurrency = "";
        }
        Map couponAmount = availableCouponCodeList.getCouponAmount();
        if (couponAmount != null && (f = (Float) couponAmount.get(couponCurrency)) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        String strQ = q(fFloatValue);
        String str = strQ + couponCurrency;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(bd.b.j(24)), strQ.length(), str.length(), 34);
        textView.setText(spannableStringBuilder);
    }
}
