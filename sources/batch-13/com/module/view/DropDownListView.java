package com.module.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DropDownListView extends AutoLinearLayout {
    private TextView a;
    private ImageView b;
    private final ia.e c;
    private ArrayList<String> d;
    public Map<Integer, View> e;

    static final class a extends l implements ee.l<Integer, t> {
        a() {
            super(1);
        }

        public final void b(int i) {
            TextView textView = DropDownListView.this.a;
            if (textView == null) {
                k.u("mTextView");
                textView = null;
            }
            textView.setText((CharSequence) DropDownListView.this.d.get(i));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    private final void i() {
        setFocusable(true);
        setClickable(true);
        setOrientation(0);
        setGravity(16);
        setBackgroundResource(R.drawable.bg_pop_rounded_rectangle_gray);
        int iJ = bd.b.j(20);
        setPadding(iJ, 0, iJ, 0);
        TextView textView = new TextView(getContext());
        this.a = textView;
        textView.setTextColor(-1);
        TextView textView2 = this.a;
        View view = null;
        if (textView2 == null) {
            k.u("mTextView");
            textView2 = null;
        }
        textView2.setSingleLine();
        TextView textView3 = this.a;
        if (textView3 == null) {
            k.u("mTextView");
            textView3 = null;
        }
        textView3.setGravity(16);
        TextView textView4 = this.a;
        if (textView4 == null) {
            k.u("mTextView");
            textView4 = null;
        }
        textView4.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        TextView textView5 = this.a;
        if (textView5 == null) {
            k.u("mTextView");
            textView5 = null;
        }
        textView5.setTextSize(0, bd.b.j(32));
        AutoLinearLayout.a aVar = new AutoLinearLayout.a(0, -2);
        ((LinearLayout.LayoutParams) aVar).weight = 1.0f;
        View view2 = this.a;
        if (view2 == null) {
            k.u("mTextView");
            view2 = null;
        }
        addView(view2, aVar);
        View view3 = new View(getContext());
        AutoLinearLayout.a aVar2 = new AutoLinearLayout.a(bd.b.j(1), bd.b.g(38));
        ((LinearLayout.LayoutParams) aVar2).leftMargin = bd.b.j(15);
        ((LinearLayout.LayoutParams) aVar2).rightMargin = bd.b.j(15);
        view3.setBackgroundColor(Color.parseColor("#5c6066"));
        addView(view3, aVar2);
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        imageView.setImageResource(R.drawable.icon_dropdown_arrow);
        ViewGroup.LayoutParams aVar3 = new AutoLinearLayout.a(bd.b.j(20), bd.b.g(14));
        View view4 = this.b;
        if (view4 == null) {
            k.u("mArrowImg");
        } else {
            view = view4;
        }
        addView(view, aVar3);
    }

    private final void j(boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.b;
            if (imageView2 == null) {
                k.u("mArrowImg");
            } else {
                imageView = imageView2;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 180.0f);
        } else {
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                k.u("mArrowImg");
            } else {
                imageView = imageView3;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 180.0f, 0.0f);
        }
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    @Override // android.view.View
    public boolean performClick() {
        j(true);
        setBackgroundResource(R.drawable.bg_pop_rounded_rectangle_gray);
        this.c.showAsDropDown(this, bd.b.j(-20), 0);
        return super.performClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDownListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        k.f(context, "context");
        k.f(attributeSet, "attr");
        this.e = new LinkedHashMap();
        this.c = new ia.e(context);
        this.d = new ArrayList<>();
        i();
        g();
    }

    private final void g() {
        this.c.e(new a());
        this.c.setOnDismissListener(new ia.c(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(DropDownListView dropDownListView) {
        k.f(dropDownListView, "this$0");
        dropDownListView.j(false);
        dropDownListView.setBackgroundResource(R.drawable.bg_pop_rounded_rectangle_red);
    }

    public final void f(ArrayList<String> arrayList) {
        k.f(arrayList, "data");
        this.d.clear();
        this.d.addAll(arrayList);
        this.c.d(arrayList);
    }

    public final String getText() {
        TextView textView = this.a;
        if (textView == null) {
            k.u("mTextView");
            textView = null;
        }
        CharSequence text = textView.getText();
        k.e(text, "mTextView.text");
        return me.l.f0(text).toString();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            setBackgroundResource(R.drawable.bg_pop_rounded_rectangle_red);
        } else {
            setBackgroundResource(R.drawable.bg_pop_rounded_rectangle_gray);
        }
        super.onFocusChanged(z, i, rect);
    }

    public final void setText(String str) {
        k.f(str, "content");
        TextView textView = this.a;
        if (textView == null) {
            k.u("mTextView");
            textView = null;
        }
        textView.setText(str);
    }
}
