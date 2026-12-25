package i8;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import core.request.result.CouponCodeList;
import java.text.DecimalFormat;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends c9.c<CouponCodeList> {
    private final ca.b e;
    private ee.p<? super Integer, ? super CouponCodeList, td.t> f;
    private int g;

    public long getItemId(int i) {
        return i;
    }

    public d() {
        super(R.layout.item_coupon_list, null, 2, null);
        this.e = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(d dVar, CouponCodeList couponCodeList, c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        kotlin.jvm.internal.k.f(couponCodeList, "$bean");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (!z) {
            ca.b bVar = dVar.e;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.01f);
            gVar.e(R.id.tvGoPurchase, false);
            return;
        }
        ca.b bVar2 = dVar.e;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.01f);
        if (kotlin.jvm.internal.k.a(couponCodeList.getStatus(), "0")) {
            gVar.e(R.id.tvGoPurchase, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(c9.g gVar, d dVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(dVar, "this$0");
        return keyEvent.getAction() == 0 && i == 20 && gVar.getAdapterPosition() == dVar.g().size() - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(d dVar, c9.g gVar, CouponCodeList couponCodeList, View view) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(couponCodeList, "$bean");
        dVar.y(gVar.getAdapterPosition());
        ee.p<? super Integer, ? super CouponCodeList, td.t> pVar = dVar.f;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(dVar.g), couponCodeList);
        }
    }

    private final String w(float f) {
        String str = new DecimalFormat("0.00").format(f);
        kotlin.jvm.internal.k.e(str, "format.format(number.toDouble())");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:11:0x002e */
    /* JADX WARN: Code duplicated, block: B:13:0x0043 */
    /* JADX WARN: Code duplicated, block: B:14:0x0046 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final CouponCodeList couponCodeList) {
        String string;
        int i;
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(couponCodeList, "bean");
        String status = couponCodeList.getStatus();
        switch (status.hashCode()) {
            case 48:
                if (status.equals("0")) {
                    gVar.e(R.id.ivState, false);
                    ((RecyclerView.f0) gVar).itemView.setSelected(true);
                }
                break;
            case 49:
                if (status.equals("1")) {
                    int i2 = R.id.ivState;
                    gVar.e(i2, true);
                    ImageView imageView = (ImageView) gVar.a(i2);
                    if ("1".equals(couponCodeList.getStatus())) {
                        i = R.drawable.icon_coupons_used;
                    } else {
                        i = R.drawable.icon_coupons_expired;
                    }
                    imageView.setImageResource(i);
                    ((RecyclerView.f0) gVar).itemView.setSelected(false);
                }
                break;
            case 50:
                if (status.equals("2")) {
                    int i3 = R.id.ivState;
                    gVar.e(i3, true);
                    ImageView imageView2 = (ImageView) gVar.a(i3);
                    if ("1".equals(couponCodeList.getStatus())) {
                        i = R.drawable.icon_coupons_used;
                    } else {
                        i = R.drawable.icon_coupons_expired;
                    }
                    imageView2.setImageResource(i);
                    ((RecyclerView.f0) gVar).itemView.setSelected(false);
                }
                break;
        }
        z((TextView) gVar.a(R.id.tvPrice), couponCodeList);
        if (!equals(couponCodeList.getCouponEffectType()) || TextUtils.isEmpty(couponCodeList.getEffectTime())) {
            string = h().getString(R.string.benefits_valid_until, eb.d0.a.f(couponCodeList.getInvalidTime(), "dd-MM-yyyy HH:mm"));
            kotlin.jvm.internal.k.e(string, "{\n            mContext.g…M-yyyy HH:mm\"))\n        }");
        } else {
            eb.d0 d0Var = eb.d0.a;
            String effectTime = couponCodeList.getEffectTime();
            if (effectTime == null) {
                effectTime = "";
            }
            string = d0Var.f(effectTime, "dd-MM-yyyy HH:mm") + " to " + d0Var.f(couponCodeList.getInvalidTime(), "dd-MM-yyyy HH:mm") + "(" + h().getString(R.string.date_format) + ")";
        }
        String string2 = h().getString(R.string.coupons_use_on, couponCodeList.getPackageLabel(), couponCodeList.getPackageName());
        kotlin.jvm.internal.k.e(string2, "mContext.getString(R.str…eLabel, bean.packageName)");
        gVar.c(R.id.tvCouponsTitle, couponCodeList.getCouponTitle()).c(R.id.tvDate, string).c(R.id.tvUseOn, string2);
        ((View) gVar.a(R.id.mLlCoupon)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                d.t(this.a, couponCodeList, gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                return d.u(gVar, this, view, i4, keyEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: i8.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.v(this.a, gVar, couponCodeList, view);
            }
        });
    }

    public final void x(ee.p<? super Integer, ? super CouponCodeList, td.t> pVar) {
        this.f = pVar;
    }

    public final void y(int i) {
        this.g = i;
        notifyDataSetChanged();
    }

    private final void z(TextView textView, CouponCodeList couponCodeList) {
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
        String strW = w(fFloatValue);
        String str = strW + couponCurrency;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(bd.b.j(29)), strW.length(), str.length(), 34);
        textView.setText(spannableStringBuilder);
    }
}
