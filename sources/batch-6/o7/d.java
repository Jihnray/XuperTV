package o7;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.o;
import com.live.R;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends androidx.fragment.app.d implements View.OnClickListener {
    private TextView C0;
    private Button D0;
    private Button E0;
    private int F0 = -1;
    private String G0 = BuildConfig.FLAVOR;
    private b H0;
    private DialogInterface.OnDismissListener I0;
    private boolean J0;

    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (d.this.I0 != null) {
                d.this.I0.onDismiss(dialogInterface);
            }
        }
    }

    public interface b {
        void a();
    }

    private void D9(View view) {
        this.C0 = (TextView) view.findViewById(R.id.tv_tip_1);
        this.D0 = (Button) view.findViewById(R.id.btn_positive);
        this.E0 = (Button) view.findViewById(R.id.btn_negative);
        this.C0.setText(this.G0);
        int i = this.F0;
        if (i == 0) {
            this.D0.setText(R.string.dialog_exist_positive);
            this.E0.setText(R.string.dialog_exist_negative);
        } else if (i == 1) {
            this.D0.setText(R.string.dialog_time_positive);
            this.E0.setText(R.string.dialog_time_negative);
        } else if (i == 2) {
            this.D0.setText(R.string.dialog_clear_positive);
            this.E0.setText(R.string.dialog_clear_negative);
        }
        this.D0.setOnClickListener(this);
        this.E0.setOnClickListener(this);
        p9().setOnDismissListener(new a());
        if (this.J0) {
            this.D0.requestFocus();
        }
    }

    public static d E9(int i, String str, boolean z) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putString("tipMsg", str);
        bundle.putBoolean("isRequest", z);
        dVar.T8(bundle);
        return dVar;
    }

    public void F9(b bVar) {
        this.H0 = bVar;
    }

    public void G9(DialogInterface.OnDismissListener onDismissListener) {
        this.I0 = onDismissListener;
    }

    public void H9(String str) {
        this.C0.setText(str);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_reservation, viewGroup, false);
        D9(viewInflate);
        return viewInflate;
    }

    public void I9(o oVar, String str) {
        B9(oVar, str);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        if (E6() != null) {
            this.F0 = E6().getInt("type");
            this.G0 = E6().getString("tipMsg");
            this.J0 = E6().getBoolean("isRequest");
        }
        y9(1, R.style.ReserveDialog);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        m9();
        DialogInterface.OnDismissListener onDismissListener = this.I0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_negative) {
            m9();
            DialogInterface.OnDismissListener onDismissListener = this.I0;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(null);
                return;
            }
            return;
        }
        if (id == R.id.btn_positive) {
            this.H0.a();
        }
    }
}
