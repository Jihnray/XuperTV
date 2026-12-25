package o7;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.live.R;
import e9.e;
import ee.l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends e implements View.OnClickListener {
    public static final C0008a H0 = new C0008a(null);
    private l<? super Integer, t> F0;
    public Map<Integer, View> G0 = new LinkedHashMap();

    /* JADX INFO: renamed from: o7.a$a, reason: collision with other inner class name */
    public static final class C0008a {
        private C0008a() {
        }

        public /* synthetic */ C0008a(g gVar) {
            this();
        }
    }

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

    public final void F9(l<? super Integer, t> lVar) {
        this.F0 = lVar;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_live_menu, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        ((TextView) E9(R.id.tvFav)).setOnClickListener(this);
        ((TextView) E9(R.id.tvSort)).setOnClickListener(this);
        ((TextView) E9(R.id.tvPrev)).setOnClickListener(this);
        ((TextView) E9(R.id.tvBlock)).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        k.f(view, "v");
        m9();
        if (k.a(view, (TextView) E9(R.id.tvFav))) {
            i = 1;
        } else if (k.a(view, (TextView) E9(R.id.tvSort))) {
            i = 2;
        } else {
            i = k.a(view, (TextView) E9(R.id.tvPrev)) ? 3 : 4;
        }
        l<? super Integer, t> lVar = this.F0;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i));
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }
}
