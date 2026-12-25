package s8;

import android.view.View;
import android.widget.TextView;
import com.mine.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends c<m8.a> implements m8.b {
    private boolean B0;
    public Map<Integer, View> C0 = new LinkedHashMap();

    /* JADX INFO: renamed from: s8.a$a, reason: collision with other inner class name */
    static final class C0017a extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        C0017a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            TextView textView;
            kotlin.jvm.internal.k.f(str, "it");
            if (a.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = a.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing() || (textView = (TextView) a.this.Q9(R.id.tvEmail)) == null) {
                    return;
                }
                textView.setText(str);
            }
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        b() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (a.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = a.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing()) {
                    return;
                }
                AutoLinearLayout autoLinearLayout = (AutoLinearLayout) a.this.Q9(R.id.mLlServiceWeb);
                if (autoLinearLayout != null) {
                    autoLinearLayout.setVisibility(0);
                }
                TextView textView = (TextView) a.this.Q9(R.id.tvWeb);
                if (textView == null) {
                    return;
                }
                textView.setText(str);
            }
        }
    }

    @Override // s8.c
    protected boolean F9() {
        return false;
    }

    @Override // s8.c
    public boolean J9() {
        return false;
    }

    @Override // s8.c
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View Q9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.C0;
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

    @Override // s8.c
    public void k9() {
        this.C0.clear();
    }

    protected void o9() {
    }

    /* JADX INFO: renamed from: R9, reason: from bridge method before code generation */
    public m8.a w9() {
        return new o8.a(this, this);
    }

    public void l9() {
        ca.w.w(ca.w.a, new C0017a(), new b(), null, 4, null);
        if (k2.a.a.a().G()) {
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(R.id.mLlServiceEmail);
            if (autoLinearLayout == null) {
                return;
            }
            autoLinearLayout.setVisibility(0);
            return;
        }
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) Q9(R.id.mLlServiceEmail);
        if (autoLinearLayout2 == null) {
            return;
        }
        autoLinearLayout2.setVisibility(8);
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_aboutus;
    }
}
