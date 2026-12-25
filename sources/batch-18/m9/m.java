package m9;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import ca.l1;
import com.module.R;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m extends e9.e implements View.OnClickListener {
    private View F0;
    public n G0;
    public Map<Integer, View> H0 = new LinkedHashMap();

    public void C9() {
        this.H0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.H0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ParseException {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mBtnCancel;
        if (numValueOf == null || numValueOf.intValue() != i) {
            int i2 = R.id.mBtnGet;
            if (numValueOf == null || numValueOf.intValue() != i2 || ca.j.a.a() || F9() == null) {
                return;
            }
            F9().a();
            return;
        }
        String str = eb.e0.a.o() + k9.d.a.n();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        kotlin.jvm.internal.k.c(data);
        Date date = simpleDateFormat.parse(data.getNowTime());
        l1.b.b().h(str, date != null ? Long.valueOf(date.getTime()) : null);
        m9();
    }

    private final void G9() {
        ((Button) E9(R.id.mBtnCancel)).setOnClickListener(this);
        ((Button) E9(R.id.mBtnGet)).setOnClickListener(this);
        w9(false);
        ((TextView) E9(R.id.mDialogTipsOne)).setText(g7(R.string.dialog_show_coupon_tips_congratulation));
        Drawable drawable = a7().getDrawable(R.mipmap.icon_coupon_dialog_person);
        String strG7 = g7(R.string.dialog_show_coupon_tips_one);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.dialog_show_coupon_tips_one)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strG7 + g7(R.string.dialog_show_coupon_tips_two));
        drawable.setBounds(0, 0, bd.b.j(36), bd.b.j(36));
        spannableStringBuilder.setSpan(new ImageSpan(drawable), strG7.length(), strG7.length() + 1, 33);
        ((TextView) E9(R.id.mDialogTipsTwo)).setText(spannableStringBuilder);
    }

    public final n F9() {
        n nVar = this.G0;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.k.u("mReceiveListener");
        return null;
    }

    public final void H9(n nVar) {
        kotlin.jvm.internal.k.f(nVar, "<set-?>");
        this.G0 = nVar;
    }

    public final void I9(n nVar) {
        kotlin.jvm.internal.k.f(nVar, "couponReceiveListener");
        H9(nVar);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_coupon, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        G9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        ((Button) E9(R.id.mBtnGet)).requestFocus();
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(861), bd.b.g(700));
        }
    }
}
