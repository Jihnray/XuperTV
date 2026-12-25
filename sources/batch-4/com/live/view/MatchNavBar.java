package com.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.live.R$color;
import com.live.R$drawable;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchNavBar extends AutoLinearLayout {
    private int a;
    private final ArrayList<View> b;
    private v c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f383d = new LinkedHashMap();

    public MatchNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.b = new ArrayList<>();
    }

    private final View e(final int i, u uVar) {
        AutoFrameLayout autoFrameLayout = new AutoFrameLayout(getContext());
        autoFrameLayout.setBackgroundResource(R$drawable.bg_match_nav);
        autoFrameLayout.setDescendantFocusability(393216);
        autoFrameLayout.setFocusable(true);
        autoFrameLayout.setFocusableInTouchMode(true);
        int iJ = bd.b.j(30);
        autoFrameLayout.setPadding(iJ, 0, iJ, 0);
        TextView textView = new TextView(getContext());
        textView.setDuplicateParentStateEnabled(true);
        textView.setText(uVar.a());
        textView.setTextColor(androidx.core.content.a.e(getContext(), R$color.selector_match_nav_text));
        textView.setTextSize(0, bd.b.j(32));
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-2, -2);
        ((FrameLayout.LayoutParams) aVar).gravity = 17;
        autoFrameLayout.addView(textView, aVar);
        View view = new View(getContext());
        view.setBackgroundResource(R$drawable.bg_match_nav_indicator);
        view.setDuplicateParentStateEnabled(true);
        AutoFrameLayout.a aVar2 = new AutoFrameLayout.a(bd.b.j(48), bd.b.j(6));
        ((FrameLayout.LayoutParams) aVar2).gravity = 81;
        autoFrameLayout.addView(view, aVar2);
        autoFrameLayout.setOnKeyListener(new View.OnKeyListener() { // from class: com.live.view.s
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i2, KeyEvent keyEvent) {
                return MatchNavBar.f(i, this, view2, i2, keyEvent);
            }
        });
        autoFrameLayout.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.live.view.t
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                MatchNavBar.g(this.a, i, view2, z);
            }
        });
        return autoFrameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean f(int i, MatchNavBar matchNavBar, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(matchNavBar, "this$0");
        if (keyEvent != null && keyEvent.getAction() == 0) {
            switch (i2) {
                case 19:
                    v vVar = matchNavBar.c;
                    if (vVar != null && vVar.w2(i)) {
                        matchNavBar.j(i);
                        return true;
                    }
                    break;
                case 20:
                    v vVar2 = matchNavBar.c;
                    if (vVar2 != null && vVar2.R(i)) {
                        matchNavBar.j(i);
                        return true;
                    }
                    break;
                case 21:
                    if (i <= 0) {
                        return true;
                    }
                    matchNavBar.j(-1);
                    break;
                case 22:
                    if (i >= matchNavBar.b.size() - 1) {
                        return true;
                    }
                    matchNavBar.j(-1);
                    break;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(MatchNavBar matchNavBar, int i, View view, boolean z) {
        kotlin.jvm.internal.k.f(matchNavBar, "this$0");
        if (!z || matchNavBar.a == i) {
            return;
        }
        matchNavBar.a = i;
        view.setSelected(false);
        v vVar = matchNavBar.c;
        if (vVar != null) {
            vVar.W(i);
        }
    }

    public final void h() {
        int i = 0;
        for (Object obj : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            View view = (View) obj;
            view.setSelected(false);
            if (this.a == i) {
                view.requestFocus();
            }
            i = i2;
        }
    }

    public final void j(int i) {
        int i2 = 0;
        for (Object obj : this.b) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ud.j.l();
            }
            ((View) obj).setSelected(i == i2);
            i2 = i3;
        }
    }

    public final void setNavData(List<u> list) {
        kotlin.jvm.internal.k.f(list, "navDatas");
        if (wa.b.d(list)) {
            return;
        }
        this.b.clear();
        removeAllViews();
        i(list);
    }

    public final void setOnMatchNavListener(v vVar) {
        kotlin.jvm.internal.k.f(vVar, "listener");
        this.c = vVar;
    }

    private final void i(List<u> list) {
        if (wa.b.d(list)) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            View viewE = e(i, (u) obj);
            addView(viewE, -2, -1);
            this.b.add(viewE);
            i = i2;
        }
        j(0);
        this.a = 0;
    }
}
