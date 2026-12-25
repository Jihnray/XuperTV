package com.module.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.module.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MaxHeightLinearLayout extends AutoLinearLayout {
    private int a;
    public Map<Integer, View> b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxHeightLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxHeightLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        this.b = new LinkedHashMap();
        this.a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.V);
            k.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…le.MaxHeightLinearLayout)");
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MaxHeightLinearLayout_forceMaxHeight, -1.0f);
            this.a = dimension;
            if (dimension > 0) {
                this.a = bd.b.g(dimension);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.zhy.autolayout.AutoLinearLayout, android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int i3 = this.a;
        if (i3 > 0 && size > i3 && mode != 1073741824) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, mode));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public /* synthetic */ MaxHeightLinearLayout(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
