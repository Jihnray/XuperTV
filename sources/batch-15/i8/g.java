package i8;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import core.request.result.CouponCodeList;
import java.text.DecimalFormat;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends c9.c<CouponCodeList> {
    private int e;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(View view, boolean z) {
    }

    public g() {
        super(R.layout.item_coupon_already_get, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(g gVar, c9.g gVar2, View view) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        kotlin.jvm.internal.k.f(gVar2, "$holder");
        gVar.v(gVar2.getAdapterPosition());
    }

    private final String u(float f) {
        String str = new DecimalFormat("0.00").format(f);
        kotlin.jvm.internal.k.e(str, "format.format(number.toDouble())");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, CouponCodeList couponCodeList) {
        String string;
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(couponCodeList, "bean");
        if (kotlin.jvm.internal.k.a(couponCodeList.getStatus(), "0")) {
            ((RecyclerView.f0) gVar).itemView.setSelected(true);
        }
        w((TextView) gVar.a(R.id.tvPrice), couponCodeList);
        if (!equals(couponCodeList.getCouponEffectType()) || TextUtils.isEmpty(couponCodeList.getEffectTime())) {
            string = h().getString(R.string.benefits_valid_until, eb.d0.a.f(couponCodeList.getInvalidTime(), "dd-MM-yyyy"));
            kotlin.jvm.internal.k.e(string, "{\n            mContext.g…,\"dd-MM-yyyy\"))\n        }");
        } else {
            eb.d0 d0Var = eb.d0.a;
            String effectTime = couponCodeList.getEffectTime();
            if (effectTime == null) {
                effectTime = "";
            }
            string = d0Var.f(effectTime, "dd-MM-yyyy") + " to " + d0Var.f(couponCodeList.getInvalidTime(), "dd-MM-yyyy") + "(" + h().getString(R.string.date_format) + ")";
        }
        String string2 = h().getString(R.string.coupons_use_on, couponCodeList.getPackageLabel(), couponCodeList.getPackageName());
        kotlin.jvm.internal.k.e(string2, "mContext.getString(R.str…eLabel, bean.packageName)");
        gVar.c(R.id.tvCouponsTitle, couponCodeList.getCouponTitle()).c(R.id.tvDate, string).c(R.id.tvUseOn, string2);
        ((View) gVar.a(R.id.mLlCoupon)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                g.s(view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: i8.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.t(this.a, gVar, view);
            }
        });
    }

    public final void v(int i) {
        this.e = i;
        notifyDataSetChanged();
    }

    private final void w(TextView textView, CouponCodeList couponCodeList) {
        float fFloatValue;
        Float f;
        String couponCurrency = couponCodeList.getCouponCurrency();
        if (couponCurrency == null) {
            couponCurrency = "";
        }
        Map couponAmount = couponCodeList.getCouponAmount();
        if (couponAmount != null && (f = (Float) couponAmount.get(couponCurrency)) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        String strU = u(fFloatValue);
        String str = strU + couponCurrency;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(bd.b.j(24)), strU.length(), str.length(), 34);
        textView.setText(spannableStringBuilder);
    }
}
