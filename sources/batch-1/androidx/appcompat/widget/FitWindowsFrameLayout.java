package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FitWindowsFrameLayout extends FrameLayout implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r1.a f727a;

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        r1.a aVar = this.f727a;
        if (aVar != null) {
            aVar.a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.r1
    public void setOnFitSystemWindowsListener(r1.a aVar) {
        this.f727a = aVar;
    }

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
