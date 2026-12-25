package com.module.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoLinearLayout;
import ia.o0;
import ia.p0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NationSelectView extends AutoLinearLayout implements View.OnClickListener, View.OnKeyListener, View.OnFocusChangeListener {
    private View a;
    private TextView b;
    private ImageView c;
    private o0 d;
    private b e;
    private View.OnClickListener f;
    private int g;
    private int h;
    public Map<Integer, View> i;

    public static final class a implements o0.a {
        a() {
        }

        @Override // ia.o0.a
        public void a(int i, String str, String str2) {
            k.f(str, "nation");
            k.f(str2, "nationCode");
            TextView textView = NationSelectView.this.b;
            if (textView != null) {
                textView.setText(str);
            }
            b bVar = NationSelectView.this.e;
            if (bVar != null) {
                bVar.a(i, str, str2);
            }
            NationSelectView.this.getNationPopupWindow().dismiss();
        }
    }

    public interface b {
        void a(int i, String str, String str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NationSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        this.i = new LinkedHashMap();
        this.d = new o0(context);
        this.g = 360;
        this.h = 640;
        setFocusable(true);
        setFocusableInTouchMode(true);
        setClickable(true);
        setOnFocusChangeListener(this);
        setOnClickListener(this);
        setOnKeyListener(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.b0);
        k.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…yleable.NationSelectView)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.NationSelectView_popWidth) {
                this.g = typedArrayObtainStyledAttributes.getInt(index, 360);
            } else if (index == R.styleable.NationSelectView_popHeight) {
                this.h = typedArrayObtainStyledAttributes.getInt(index, 640);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_nation_selecte_view, (ViewGroup) this, true);
        this.a = viewInflate;
        k.c(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.mTextNationName);
        k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.b = (TextView) viewFindViewById;
        View view = this.a;
        k.c(view);
        View viewFindViewById2 = view.findViewById(R.id.mImageLine);
        k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        this.c = (ImageView) viewFindViewById2;
        this.d.j(new a());
        this.d.setWidth(bd.b.j(this.g));
        this.d.setHeight(bd.b.j(this.h));
        this.d.setOnDismissListener(new p0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(NationSelectView nationSelectView) {
        k.f(nationSelectView, "this$0");
        nationSelectView.g(true);
    }

    public final void g(boolean z) {
        if (z) {
            setBackgroundResource(R.drawable.bg_dialog_rounded_rectangle_red);
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setImageResource(R.color.color_ffffff);
                return;
            }
            return;
        }
        setBackgroundResource(R.mipmap.bg_dialog_edit);
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setImageResource(R.color.color_5c6066);
        }
    }

    public final o0 getNationPopupWindow() {
        return this.d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        this.d.showAsDropDown(view, 0, 0);
        g(false);
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        if (keyEvent.getAction() != 0 || i != 4) {
            return false;
        }
        this.d.dismiss();
        return false;
    }

    public final void setNationName(String str) {
        k.f(str, "nation");
        TextView textView = this.b;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void setNationPopupWindow(o0 o0Var) {
        k.f(o0Var, "<set-?>");
        this.d = o0Var;
    }

    public final void setOnClickCallback(View.OnClickListener onClickListener) {
        k.f(onClickListener, "listener");
        this.f = onClickListener;
    }

    public final void setOnItemClickListener(b bVar) {
        k.f(bVar, "listener");
        this.e = bVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        g(z);
    }
}
