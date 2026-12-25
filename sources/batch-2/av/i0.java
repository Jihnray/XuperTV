package av;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i0 extends View {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f236b;

    public i0(Activity activity, boolean z, int i) {
        super(activity);
        this.a = z;
        Paint paint = new Paint(1);
        this.f236b = paint;
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        Path path = new Path();
        if (this.a) {
            path.moveTo(0.94f * width, 0.14f * height);
            path.lineTo(0.08f * width, 0.48f * height);
            path.lineTo(0.36f * width, 0.6f * height);
            path.lineTo(0.78f * width, 0.3f * height);
            float f = 0.44f * width;
            path.lineTo(f, 0.66f * height);
            path.lineTo(f, 0.88f * height);
            path.lineTo(0.58f * width, 0.74f * height);
            path.lineTo(width * 0.79f, height * 0.86f);
            path.close();
        } else {
            float f2 = 0.5f * width;
            float f3 = height * 0.88f;
            path.moveTo(f2, f3);
            float f4 = height * 0.62f;
            float f5 = 0.3f * height;
            float f6 = 0.18f * height;
            path.cubicTo(0.1f * width, f4, 0.06f * width, f5, 0.28f * width, f6);
            float f7 = height * 0.11f;
            float f8 = height * 0.22f;
            path.cubicTo(0.4f * width, f7, f2, f8, f2, f5);
            path.cubicTo(f2, f8, width * 0.6f, f7, width * 0.72f, f6);
            path.cubicTo(0.94f * width, f5, width * 0.9f, f4, f2, f3);
            path.close();
        }
        canvas.drawPath(path, this.f236b);
    }
}
