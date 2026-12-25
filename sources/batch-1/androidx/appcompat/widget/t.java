package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class t extends PopupWindow {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f969b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f970a;

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (f969b && this.f970a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    static {
        f969b = Build.VERSION.SDK_INT < 21;
    }

    private void a(Context context, AttributeSet attributeSet, int i, int i2) {
        s2 s2VarU = s2.u(context, attributeSet, R$styleable.F, i, i2);
        int i3 = R$styleable.PopupWindow_overlapAnchor;
        if (s2VarU.r(i3)) {
            b(s2VarU.a(i3, false));
        }
        setBackgroundDrawable(s2VarU.f(R$styleable.PopupWindow_android_popupBackground));
        s2VarU.v();
    }

    private void b(boolean z2) {
        if (f969b) {
            this.f970a = z2;
        } else {
            androidx.core.widget.q.a(this, z2);
        }
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (f969b && this.f970a) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    public t(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context, attributeSet, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (f969b && this.f970a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }
}
