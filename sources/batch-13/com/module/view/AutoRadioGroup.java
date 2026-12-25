package com.module.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AutoRadioGroup extends RadioGroup {
    private final bd.a a;
    public Map<Integer, View> b = new LinkedHashMap();

    public static final class a extends RadioGroup.LayoutParams implements bd.a.a {
        private com.zhy.autolayout.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            k.f(context, "c");
            k.f(attributeSet, "attrs");
            com.zhy.autolayout.a aVarB = bd.a.b(context, attributeSet);
            k.e(aVarB, "getAutoLayoutInfo(c, attrs)");
            this.a = aVarB;
        }

        public com.zhy.autolayout.a getAutoLayoutInfo() {
            com.zhy.autolayout.a aVar = this.a;
            if (aVar != null) {
                return aVar;
            }
            k.u("mAutoLayoutInfo");
            return null;
        }
    }

    public AutoRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new bd.a(this);
    }

    @Override // android.widget.RadioGroup, android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public a generateLayoutParams(AttributeSet attributeSet) {
        k.f(attributeSet, "attrs");
        Context context = getContext();
        k.e(context, "context");
        return new a(context, attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!isInEditMode()) {
            this.a.a();
        }
        super.onMeasure(i, i2);
    }
}
