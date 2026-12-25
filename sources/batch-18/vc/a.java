package vc;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ScrollView;
import android.widget.TextView;
import com.vod.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends androidx.fragment.app.d {
    public static final C0032a F0 = new C0032a(null);
    private String C0;
    private String D0;
    public Map<Integer, View> E0 = new LinkedHashMap();

    /* JADX INFO: renamed from: vc.a$a, reason: collision with other inner class name */
    public static final class C0032a {
        private C0032a() {
        }

        public /* synthetic */ C0032a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void C9() {
        this.E0.clear();
    }

    public View D9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.E0;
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

    private final void G9(String str) {
        ((TextView) D9(R.id.mTextContent)).setText(E9(str));
    }

    public final void F9(String str, String str2) {
        k.f(str, "detailType");
        this.D0 = str;
        this.C0 = str2;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_actor_detail_explain, viewGroup, false);
        viewInflate.setBackgroundDrawable(v2.c.a(G6(), R.color.color_0b0b0b));
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        String str = this.D0;
        if (str != null) {
            if (k.a(str, "awards")) {
                ((TextView) D9(R.id.mTvDetailType)).setText(g7(R.string.string_awards));
            } else if (k.a(str, "introduction")) {
                ((TextView) D9(R.id.mTvDetailType)).setText(g7(R.string.string_introduction));
            }
            G9(this.C0);
        }
        ((ScrollView) D9(R.id.mScrollView)).scrollTo(0, 0);
    }

    private final String E9(String str) {
        if (wa.b.f(str)) {
            k.c(str);
            return str;
        }
        String strG7 = g7(R.string.unknown);
        k.e(strG7, "{\n            getString(…string.unknown)\n        }");
        return strG7;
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
            window.setLayout(-1, -1);
        }
    }
}
