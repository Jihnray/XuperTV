package com.module.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CustomImageTextView extends AutoLinearLayout {
    private int a;
    private ImageView b;
    private TextView c;
    public Map<Integer, View> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomImageTextView(Context context, AttributeSet attributeSet) {
        ImageView imageView;
        super(context, attributeSet, 0);
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        this.d = new LinkedHashMap();
        this.a = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.C);
        k.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…able.CustomImageTextView)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.CustomImageTextView_src) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(index, R.drawable.icon_nation_add);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_image_textview, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.mImageIcon);
        k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.b = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.mText);
        k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.c = (TextView) viewFindViewById2;
        int i2 = this.a;
        if (i2 == -1 || (imageView = this.b) == null) {
            return;
        }
        imageView.setImageResource(i2);
    }

    public final void setViewText(String str) {
        k.f(str, "text");
        TextView textView = this.c;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }
}
