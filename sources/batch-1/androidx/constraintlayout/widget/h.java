package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h extends View {
    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }

    public h(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public void setGuidelineBegin(int i) {
        c.a aVar = (c.a) getLayoutParams();
        aVar.guideBegin = i;
        setLayoutParams(aVar);
    }

    public void setGuidelineEnd(int i) {
        c.a aVar = (c.a) getLayoutParams();
        aVar.guideEnd = i;
        setLayoutParams(aVar);
    }

    public void setGuidelinePercent(float f2) {
        c.a aVar = (c.a) getLayoutParams();
        aVar.guidePercent = f2;
        setLayoutParams(aVar);
    }
}
