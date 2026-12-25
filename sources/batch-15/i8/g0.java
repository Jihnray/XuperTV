package i8;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import core.request.result.CouponCodeList;
import core.request.result.PackageInfo;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g0 extends c9.c<PackageInfo> {
    private final td.f e;
    private ee.l<? super PackageInfo, td.t> f;
    private int g;
    private final ca.b h;

    static final class a extends kotlin.jvm.internal.l implements ee.a<NumberFormat> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final NumberFormat invoke() {
            NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.ENGLISH);
            numberInstance.setMaximumFractionDigits(2);
            return numberInstance;
        }
    }

    public long getItemId(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"StringFormatMatches"})
    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final PackageInfo packageInfo) {
        Collection collectionE;
        String strC;
        double d;
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(packageInfo, "bean");
        k9.a aVar = k9.a.a;
        if (wa.b.g(aVar.a())) {
            HashMap map = new HashMap();
            List listA = aVar.a();
            if (listA != null) {
                collectionE = new ArrayList();
                for (Object obj : listA) {
                    if (kotlin.jvm.internal.k.a(((CouponCodeList) obj).getStatus(), "0")) {
                        collectionE.add(obj);
                    }
                }
            } else {
                collectionE = ud.j.e();
            }
            if (collectionE != null) {
                int i = 0;
                for (Object obj2 : collectionE) {
                    int i2 = i + 1;
                    if (i < 0) {
                        ud.j.l();
                    }
                    CouponCodeList couponCodeList = (CouponCodeList) obj2;
                    if (map.containsKey(couponCodeList.getPackageCode())) {
                        Set setEntrySet = map.entrySet();
                        kotlin.jvm.internal.k.e(setEntrySet, "dataMap.entries");
                        int i3 = 0;
                        for (Object obj3 : setEntrySet) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                ud.j.l();
                            }
                            Map.Entry entry = (Map.Entry) obj3;
                            if (kotlin.jvm.internal.k.a(entry.getKey(), couponCodeList.getPackageCode())) {
                                Object value = entry.getValue();
                                kotlin.jvm.internal.k.e(value, "set.value");
                                float fFloatValue = ((Number) value).floatValue();
                                Object obj4 = couponCodeList.getCouponAmount().get(packageInfo.getCurrency());
                                kotlin.jvm.internal.k.c(obj4);
                                if (fFloatValue < ((Number) obj4).floatValue()) {
                                    Object obj5 = couponCodeList.getCouponAmount().get(packageInfo.getCurrency());
                                    kotlin.jvm.internal.k.c(obj5);
                                    entry.setValue(obj5);
                                }
                            }
                            i3 = i4;
                        }
                    } else {
                        Float f = (Float) couponCodeList.getCouponAmount().get(packageInfo.getCurrency());
                        if (f != null) {
                        }
                    }
                    i = i2;
                }
            }
            if (map.containsKey(packageInfo.getPackageCode())) {
                Float f2 = (Float) map.get(packageInfo.getPackageCode());
                double currentPrice = packageInfo.getCurrentPrice();
                kotlin.jvm.internal.k.c(f2);
                double dFloatValue = f2.floatValue();
                Double.isNaN(dFloatValue);
                if (currentPrice - dFloatValue >= 0.0d) {
                    double currentPrice2 = packageInfo.getCurrentPrice();
                    double dFloatValue2 = f2.floatValue();
                    Double.isNaN(dFloatValue2);
                    strC = C(currentPrice2 - dFloatValue2);
                } else {
                    strC = C(0.0d);
                }
                double currentPrice3 = packageInfo.getCurrentPrice();
                double dFloatValue3 = f2.floatValue();
                Double.isNaN(dFloatValue3);
                if (currentPrice3 - dFloatValue3 >= 0.0d) {
                    double currentPrice4 = packageInfo.getCurrentPrice();
                    double dFloatValue4 = f2.floatValue();
                    Double.isNaN(dFloatValue4);
                    d = currentPrice4 - dFloatValue4;
                } else {
                    d = 0.0d;
                }
                c9.g gVarC = gVar.c(R.id.mTvName, packageInfo.getPackagePlanName()).c(R.id.mTvPrice, strC).c(R.id.mTvPriceType, packageInfo.getCurrency());
                int i5 = R.id.mTvPerDayPrice;
                double authorizedDays = packageInfo.getAuthorizedDays();
                Double.isNaN(authorizedDays);
                c9.g gVarE = gVarC.c(i5, C(d / authorizedDays) + "/" + h().getString(R.string.purchase_day)).e(R.id.mIvHot, packageInfo.isRecommend() == 1);
                int i6 = R.id.mTvCouponPrice;
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String string = h().getString(R.string.purchase_coupon_price);
                kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.purchase_coupon_price)");
                Object[] objArr = new Object[1];
                Float f3 = (Float) map.get(packageInfo.getPackageCode());
                objArr[0] = C(f3 != null ? f3.floatValue() : 0.0d);
                String str = String.format(string, Arrays.copyOf(objArr, 1));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                c9.g gVarC2 = gVarE.c(i6, str + " " + packageInfo.getCurrency());
                int i7 = R.id.mTvOriginalPrice;
                gVarC2.e(i7, true).e(R.id.mLayoutCoupon, true).c(i7, C(packageInfo.getCurrentPrice()) + " " + packageInfo.getCurrency());
                ((View) gVar.a(R.id.mRlPackage)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.a0
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        g0.w(gVar, this, packageInfo, view, z);
                    }
                });
            } else {
                c9.g gVarC3 = gVar.c(R.id.mTvName, packageInfo.getPackagePlanName()).c(R.id.mTvPrice, String.valueOf(C(packageInfo.getCurrentPrice()))).c(R.id.mTvPriceType, packageInfo.getCurrency());
                int i10 = R.id.mTvPerDayPrice;
                double currentPrice5 = packageInfo.getCurrentPrice();
                double authorizedDays2 = packageInfo.getAuthorizedDays();
                Double.isNaN(authorizedDays2);
                gVarC3.c(i10, C(currentPrice5 / authorizedDays2) + "/" + h().getString(R.string.purchase_day)).e(R.id.mIvHot, packageInfo.isRecommend() == 1).e(R.id.mTvOriginalPrice, false).e(R.id.mLayoutCoupon, false);
                ((View) gVar.a(R.id.mRlPackage)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.b0
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        g0.x(gVar, this, packageInfo, view, z);
                    }
                });
            }
        } else {
            c9.g gVarC4 = gVar.c(R.id.mTvName, packageInfo.getPackagePlanName()).c(R.id.mTvPrice, String.valueOf(C(packageInfo.getCurrentPrice()))).c(R.id.mTvPriceType, packageInfo.getCurrency());
            int i11 = R.id.mTvPerDayPrice;
            double currentPrice6 = packageInfo.getCurrentPrice();
            double authorizedDays3 = packageInfo.getAuthorizedDays();
            Double.isNaN(authorizedDays3);
            gVarC4.c(i11, C(currentPrice6 / authorizedDays3) + "/" + h().getString(R.string.purchase_day)).e(R.id.mIvHot, packageInfo.isRecommend() == 1).e(R.id.mTvOriginalPrice, false).e(R.id.mLayoutCoupon, false);
            ((View) gVar.a(R.id.mRlPackage)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.c0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    g0.y(gVar, this, packageInfo, view, z);
                }
            });
        }
        TextView textView = (TextView) gVar.a(R.id.mTvOriginalPrice);
        textView.setPaintFlags(textView.getPaintFlags() | 16);
        ((View) gVar.a(R.id.mRlPackage)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.d0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                g0.z(this.a, packageInfo, gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: i8.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g0.A(this.a, gVar, packageInfo, view);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.f0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                return g0.B(gVar, this, view, i12, keyEvent);
            }
        });
    }

    public g0() {
        super(R.layout.item_package_purchase_list, null, 2, null);
        this.e = td.g.a(a.e);
        this.h = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(g0 g0Var, c9.g gVar, PackageInfo packageInfo, View view) {
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(packageInfo, "$bean");
        g0Var.E(gVar.getAdapterPosition());
        ee.l<? super PackageInfo, td.t> lVar = g0Var.f;
        if (lVar != null) {
            lVar.invoke(packageInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(c9.g gVar, g0 g0Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        return keyEvent.getAction() == 0 && i == 20 && gVar.getAdapterPosition() == g0Var.g().size() - 1;
    }

    private final String C(double d) {
        String str = new DecimalFormat("0.00").format(d);
        kotlin.jvm.internal.k.e(str, "format.format(number)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(c9.g gVar, g0 g0Var, PackageInfo packageInfo, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        kotlin.jvm.internal.k.f(packageInfo, "$bean");
        if (!z) {
            ((RecyclerView.f0) gVar).itemView.setSelected(false);
            ca.b bVar = g0Var.h;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.03f);
            return;
        }
        ((RecyclerView.f0) gVar).itemView.setSelected(true);
        ca.b bVar2 = g0Var.h;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.03f);
        ee.l<? super PackageInfo, td.t> lVar = g0Var.f;
        if (lVar != null) {
            lVar.invoke(packageInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(c9.g gVar, g0 g0Var, PackageInfo packageInfo, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        kotlin.jvm.internal.k.f(packageInfo, "$bean");
        if (!z) {
            ((RecyclerView.f0) gVar).itemView.setSelected(false);
            ca.b bVar = g0Var.h;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.03f);
            return;
        }
        ((RecyclerView.f0) gVar).itemView.setSelected(true);
        ca.b bVar2 = g0Var.h;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.03f);
        ee.l<? super PackageInfo, td.t> lVar = g0Var.f;
        if (lVar != null) {
            lVar.invoke(packageInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(c9.g gVar, g0 g0Var, PackageInfo packageInfo, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        kotlin.jvm.internal.k.f(packageInfo, "$bean");
        if (!z) {
            ((RecyclerView.f0) gVar).itemView.setSelected(false);
            ca.b bVar = g0Var.h;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.03f);
            return;
        }
        ((RecyclerView.f0) gVar).itemView.setSelected(true);
        ca.b bVar2 = g0Var.h;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.03f);
        ee.l<? super PackageInfo, td.t> lVar = g0Var.f;
        if (lVar != null) {
            lVar.invoke(packageInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(g0 g0Var, PackageInfo packageInfo, c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        kotlin.jvm.internal.k.f(packageInfo, "$bean");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (!z) {
            ((RecyclerView.f0) gVar).itemView.setSelected(false);
            return;
        }
        ee.l<? super PackageInfo, td.t> lVar = g0Var.f;
        if (lVar != null) {
            lVar.invoke(packageInfo);
        }
        ((RecyclerView.f0) gVar).itemView.setSelected(true);
    }

    public final void D(ee.l<? super PackageInfo, td.t> lVar) {
        this.f = lVar;
    }

    public final void E(int i) {
        this.g = i;
        notifyDataSetChanged();
    }
}
