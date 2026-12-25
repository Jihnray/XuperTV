package e9;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.module.R;
import h9.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import me.jessyan.autosize.utils.AutoSizeUtils;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class f<P extends h9.a> extends g9.d<P> implements f9.b {
    public Map<Integer, View> A0 = new LinkedHashMap();
    private ee.a<t> y0;
    private ee.a<t> z0;

    @Override // g9.d, e9.c, kc.b
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    @Override // g9.d, e9.c
    public void k9() {
        this.A0.clear();
    }

    @Override // f9.b
    public Fragment t2() {
        return this;
    }

    protected final ee.a<t> E9() {
        return this.y0;
    }

    protected final ee.a<t> F9() {
        return this.z0;
    }

    protected final void G9(View view, boolean z, View view2) {
        k.f(view, "view");
        k.f(view2, "focusBorderView");
        if (!z) {
            ca.b.h(t9(), view2, 0.0f, 2, null);
            view2.setVisibility(8);
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
        layoutParams.leftMargin = view.getLeft() - AutoSizeUtils.dp2px(G6(), 60.0f);
        layoutParams.topMargin = view.getTop();
        view2.setBackgroundResource(R.drawable.poster_focus_nohalo);
        view2.setLayoutParams(layoutParams);
        view2.setVisibility(0);
        view2.bringToFront();
        ca.b.e(t9(), view2, 0.0f, 2, null);
    }

    @Override // f9.b
    public void c5(ee.a<t> aVar) {
        k.f(aVar, "listener");
        this.y0 = aVar;
    }

    @Override // f9.b
    public void h6(ee.a<t> aVar) {
        k.f(aVar, "listener");
        this.z0 = aVar;
    }

    @Override // f9.b
    public boolean X4() {
        return f9.b.a.a(this);
    }
}
