package r8;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import ca.y;
import com.mine.R;
import com.mine.ui.activity.UserCenterActivity;
import com.module.event.CloseDialogEvent;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n extends e9.e implements View.OnClickListener {
    private View F0;
    public Map<Integer, View> G0 = new LinkedHashMap();

    public void C9() {
        this.G0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.G0;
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

    private final void F9() {
        ((Button) E9(R.id.vipOverToBind)).setOnClickListener(this);
        ((Button) E9(R.id.vipOverToCode)).setOnClickListener(this);
        ((Button) E9(R.id.vipOverToPurchase)).setOnClickListener(this);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_viptime_over, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void OnEventCloseDialog(CloseDialogEvent closeDialogEvent) {
        kotlin.jvm.internal.k.f(closeDialogEvent, "event");
        m9();
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        TextView textView = (TextView) E9(R.id.tx_vip_over);
        androidx.fragment.app.e eVarZ6 = z6();
        textView.setText(eVarZ6 != null ? eVarZ6.getString(R.string.dialog_vip_over, Integer.valueOf(ab.a.a.d())) : null);
        F9();
        re.c.d().r(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        androidx.fragment.app.e eVarZ6;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.vipOverToCode;
        if (numValueOf != null && numValueOf.intValue() == i) {
            new ib.d(z6(), R.style.dialog, e0.a.o()).show();
            return;
        }
        int i2 = R.id.vipOverToPurchase;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            return;
        }
        int i3 = R.id.vipOverToBind;
        if (numValueOf == null || numValueOf.intValue() != i3 || (eVarZ6 = z6()) == null) {
            return;
        }
        y.a.b(eVarZ6, UserCenterActivity.class);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.requestWindowFeature(1);
        }
    }

    public void O7() {
        super.O7();
        re.c.d().v(this);
    }

    public void e8() {
        int i;
        int i2;
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(980), bd.b.g(620));
        }
        Button button = (Button) E9(R.id.vipOverToPurchase);
        k2.a aVar = k2.a.a;
        int i3 = 0;
        if (aVar.a().D()) {
            i = 0;
        } else {
            i = 8;
        }
        button.setVisibility(i);
        Button button2 = (Button) E9(R.id.vipOverToBind);
        if (aVar.a().D()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        button2.setVisibility(i2);
        Button button3 = (Button) E9(R.id.vipOverToCancel);
        if (aVar.a().D()) {
            i3 = 8;
        }
        button3.setVisibility(i3);
    }
}
