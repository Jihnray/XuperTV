package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f1128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1129c;

    public void a(c cVar) {
        if (this.f1128b == null) {
            return;
        }
        c.a aVar = (c.a) getLayoutParams();
        c.a aVar2 = (c.a) this.f1128b.getLayoutParams();
        aVar2.widget.x0(0);
        aVar.widget.y0(aVar2.widget.D());
        aVar.widget.b0(aVar2.widget.r());
        aVar2.widget.x0(8);
    }

    public void b(c cVar) {
        if (this.f1127a == -1 && !isInEditMode()) {
            setVisibility(this.f1129c);
        }
        View viewFindViewById = cVar.findViewById(this.f1127a);
        this.f1128b = viewFindViewById;
        if (viewFindViewById != null) {
            ((c.a) viewFindViewById.getLayoutParams()).isInPlaceholder = true;
            this.f1128b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f1128b;
    }

    public int getEmptyVisibility() {
        return this.f1129c;
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.f1127a == i) {
            return;
        }
        View view = this.f1128b;
        if (view != null) {
            view.setVisibility(0);
            ((c.a) this.f1128b.getLayoutParams()).isInPlaceholder = false;
            this.f1128b = null;
        }
        this.f1127a = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.f1129c = i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }
}
