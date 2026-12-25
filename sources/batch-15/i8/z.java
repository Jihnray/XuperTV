package i8;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import core.request.result.ExchangeOrderInfo;
import core.request.result.OrderInfo;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z extends c9.c<Object> {
    private final String e;
    private final String f;
    private ca.b g;
    private ee.l<? super Boolean, td.t> h;

    public long getItemId(int i) {
        return i;
    }

    public z() {
        super(R.layout.item_order_history_list, null, 2, null);
        this.e = "MM-dd-yyyy HH:mm:SS";
        this.f = "dd-MM-yyyy HH:mm:SS";
        this.g = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(z zVar, c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(zVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (z) {
            ca.b bVar = zVar.g;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.c(view, 1.04f);
        } else {
            ca.b bVar2 = zVar.g;
            kotlin.jvm.internal.k.e(view, "v");
            bVar2.f(view, 1.04f);
        }
        if (gVar.getBindingAdapterPosition() == 0 && z) {
            ee.l<? super Boolean, td.t> lVar = zVar.h;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        ee.l<? super Boolean, td.t> lVar2 = zVar.h;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(c9.g gVar, z zVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(zVar, "this$0");
        return keyEvent.getAction() == 0 && i == 20 && gVar.getBindingAdapterPosition() == zVar.g().size() - 1;
    }

    protected void e(final c9.g gVar, Object obj) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(obj, "bean");
        if (obj instanceof OrderInfo) {
            OrderInfo orderInfo = (OrderInfo) obj;
            c9.g gVarC = gVar.c(R.id.mTextPackageName, orderInfo.getPackagePlanName() + "(" + orderInfo.getAuthorizedDays() + ")").c(R.id.mTextOrderNumber, orderInfo.getTransactionId());
            int i = R.id.mTextPrice;
            c9.g gVarE = gVarC.c(i, orderInfo.getAmountLocal()).e(i, true);
            int i2 = R.id.mTextPriceType;
            gVarE.e(i2, true);
            if (orderInfo.getAmountLocal() != null && orderInfo.getCurrencyLocal() != null) {
                String currencyLocal = orderInfo.getCurrencyLocal();
                kotlin.jvm.internal.k.c(currencyLocal);
                gVar.c(i2, u(currencyLocal));
            }
            if (orderInfo.getAmountLocal() == null && orderInfo.getCurrencyLocal() == null) {
                gVar.c(i, orderInfo.getPaymentAmount()).c(i2, u(orderInfo.getPaymentCurrency()));
            }
            gVar.c(R.id.mTextPurchaseTime, w(orderInfo.getCreateTime(), t()));
            int i3 = R.string.order_history_unpaid;
            if (!orderInfo.getState().equals("0")) {
                if (orderInfo.getState().equals("1") || orderInfo.getState().equals("2")) {
                    i3 = R.string.order_history_paid;
                } else if (orderInfo.getState().equals("4")) {
                    i3 = R.string.order_history_refunded;
                } else if (orderInfo.getState().equals("3") || orderInfo.getState().equals("5")) {
                    i3 = R.string.order_history_trading_close;
                }
            }
            int i4 = R.id.mTextStatus;
            Context contextH = h();
            gVar.c(i4, contextH != null ? contextH.getString(i3) : null);
        } else if (obj instanceof ExchangeOrderInfo) {
            ExchangeOrderInfo exchangeOrderInfo = (ExchangeOrderInfo) obj;
            c9.g gVarC2 = gVar.c(R.id.mTextPackageName, exchangeOrderInfo.getProductName()).c(R.id.mTextPurchaseTime, w(exchangeOrderInfo.getUsingTime(), t()));
            int i5 = R.id.mTextPurchaseTimeTitle;
            Context contextH2 = h();
            c9.g gVarC3 = gVarC2.c(i5, contextH2 != null ? contextH2.getString(R.string.order_history_use_time) : null);
            int i6 = R.id.mTextOrderNumberTitle;
            Context contextH3 = h();
            c9.g gVarC4 = gVarC3.c(i6, contextH3 != null ? contextH3.getString(R.string.order_history_active_code) : null).c(R.id.mTextOrderNumber, exchangeOrderInfo.getExchangeCode());
            int i7 = R.id.mTextStatus;
            Context contextH4 = h();
            gVarC4.c(i7, contextH4 != null ? contextH4.getString(R.string.order_history_exchange_success) : null).e(R.id.mImgStatus, false).e(R.id.mTextPrice, false).e(R.id.mTextPriceType, false);
        }
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.x
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                z.r(this.a, gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.y
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return z.s(gVar, this, view, i10, keyEvent);
            }
        });
    }

    public final void v(ee.l<? super Boolean, td.t> lVar) {
        this.h = lVar;
    }

    public final String w(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "utcTime");
        kotlin.jvm.internal.k.f(str2, "localPattern");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = simpleDateFormat.parse(str);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str2);
            simpleDateFormat2.setTimeZone(TimeZone.getDefault());
            String str3 = simpleDateFormat2.format(Long.valueOf(date.getTime()));
            kotlin.jvm.internal.k.e(str3, "localFormat.format(utcDate.time)");
            return str3;
        } catch (ParseException e) {
            e.printStackTrace();
            return "";
        }
    }

    private final String t() {
        if (m2.i.f()) {
            return this.f;
        }
        return this.e;
    }

    private final String u(String str) {
        switch (str) {
            case "BRL":
                return "R$";
            case "EUR":
                return "€";
            case "GBP":
                return "￡";
            case "JPY":
                return "J￥";
            case "USD":
                return "$";
            default:
                return str;
        }
    }
}
