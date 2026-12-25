package r8;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.o;
import com.mine.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m extends e9.e implements View.OnClickListener, View.OnFocusChangeListener {
    private View F0;
    public Map<Integer, View> H0 = new LinkedHashMap();
    private final ca.b G0 = new ca.b();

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

    static final class a extends kotlin.jvm.internal.l implements ee.a<t> {
        public static final a e = new a();

        a() {
            super(0);
        }

        public final void b() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    private final void F9() {
        int i = R.id.mLLEmail;
        ((AutoLinearLayout) E9(i)).setOnClickListener(this);
        ((AutoLinearLayout) E9(i)).setOnFocusChangeListener(this);
        int i2 = R.id.mLLPhone;
        ((AutoLinearLayout) E9(i2)).setOnClickListener(this);
        ((AutoLinearLayout) E9(i2)).setOnFocusChangeListener(this);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_select_bind_method, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        F9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mLLEmail;
        if (numValueOf != null && numValueOf.intValue() == i) {
            n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar != null) {
                o oVarU6 = U6();
                kotlin.jvm.internal.k.e(oVarU6, "parentFragmentManager");
                n2.c.a.a(cVar, oVarU6, a.e, false, 4, null);
            }
            n9();
            return;
        }
        int i2 = R.id.mLLPhone;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            n2.c cVar2 = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar2 != null) {
                o oVarU7 = U6();
                kotlin.jvm.internal.k.e(oVarU7, "parentFragmentManager");
                n2.c.a.b(cVar2, oVarU7, false, null, 6, null);
            }
            n9();
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        kotlin.jvm.internal.k.f(view, "v");
        if (z) {
            this.G0.c(view, 1.1f);
        } else {
            this.G0.f(view, 1.1f);
        }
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
            window.setLayout(bd.b.j(980), bd.b.g(700));
        }
    }
}
