package bd;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import zc.f;
import zc.g;
import zc.h;
import zc.i;
import zc.j;
import zc.k;
import zc.l;
import zc.m;
import zc.n;
import zc.o;
import zc.p;
import zc.q;
import zc.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    private static final int[] b = {R.attr.textSize, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.layout_width, R.attr.layout_height, R.attr.layout_margin, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight};
    private static ad.a c;
    private final ViewGroup a;

    /* JADX INFO: renamed from: bd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0003a {
        com.zhy.autolayout.a getAutoLayoutInfo();
    }

    public static com.zhy.autolayout.a b(Context context, AttributeSet attributeSet) {
        com.zhy.autolayout.a aVar = new com.zhy.autolayout.a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.zhy.autolayout.R.styleable.i);
        int i = typedArrayObtainStyledAttributes.getInt(com.zhy.autolayout.R.styleable.AutoLayout_Layout_layout_auto_basewidth, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(com.zhy.autolayout.R.styleable.AutoLayout_Layout_layout_auto_baseheight, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, b);
        int indexCount = typedArrayObtainStyledAttributes2.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes2.getIndex(i3);
            if (c.b(typedArrayObtainStyledAttributes2.peekValue(index))) {
                try {
                    int dimensionPixelOffset = typedArrayObtainStyledAttributes2.getDimensionPixelOffset(index, 0);
                    switch (index) {
                        case 0:
                            aVar.a(new q(dimensionPixelOffset, i, i2));
                            break;
                        case 1:
                            aVar.a(new l(dimensionPixelOffset, i, i2));
                            break;
                        case 2:
                            aVar.a(new n(dimensionPixelOffset, i, i2));
                            break;
                        case 3:
                            aVar.a(new p(dimensionPixelOffset, i, i2));
                            break;
                        case 4:
                            aVar.a(new o(dimensionPixelOffset, i, i2));
                            break;
                        case 5:
                            aVar.a(new m(dimensionPixelOffset, i, i2));
                            break;
                        case 6:
                            aVar.a(new r(dimensionPixelOffset, i, i2));
                            break;
                        case 7:
                            aVar.a(new zc.b(dimensionPixelOffset, i, i2));
                            break;
                        case 8:
                            aVar.a(new zc.c(dimensionPixelOffset, i, i2));
                            break;
                        case 9:
                            aVar.a(new zc.e(dimensionPixelOffset, i, i2));
                            break;
                        case 10:
                            aVar.a(new g(dimensionPixelOffset, i, i2));
                            break;
                        case 11:
                            aVar.a(new f(dimensionPixelOffset, i, i2));
                            break;
                        case 12:
                            aVar.a(new zc.d(dimensionPixelOffset, i, i2));
                            break;
                        case 13:
                            aVar.a(new i(dimensionPixelOffset, i, i2));
                            break;
                        case 14:
                            aVar.a(new h(dimensionPixelOffset, i, i2));
                            break;
                        case 15:
                            aVar.a(new k(dimensionPixelOffset, i, i2));
                            break;
                        case 16:
                            aVar.a(new j(dimensionPixelOffset, i, i2));
                            break;
                    }
                } catch (Exception unused) {
                }
            }
        }
        typedArrayObtainStyledAttributes2.recycle();
        d.a(" getAutoLayoutInfo " + aVar.toString());
        return aVar;
    }

    public a(ViewGroup viewGroup) {
        this.a = viewGroup;
        if (c == null) {
            c(viewGroup);
        }
    }

    private void c(ViewGroup viewGroup) {
        ad.a aVarD = ad.a.d();
        c = aVarD;
        aVarD.h(viewGroup.getContext());
    }

    public void a() {
        com.zhy.autolayout.a autoLayoutInfo;
        ad.a.d().a();
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.a.getChildAt(i);
            Object layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof InterfaceC0003a) && (autoLayoutInfo = ((InterfaceC0003a) layoutParams).getAutoLayoutInfo()) != null) {
                autoLayoutInfo.b(childAt);
            }
        }
    }
}
