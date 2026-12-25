package ia;

import android.view.MotionEvent;
import android.view.View;
import com.module.view.HorizontalNavBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class o implements View.OnTouchListener {
    public final /* synthetic */ HorizontalNavBar a;
    public final /* synthetic */ View b;

    public /* synthetic */ o(HorizontalNavBar horizontalNavBar, View view) {
        this.a = horizontalNavBar;
        this.b = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return HorizontalNavBar.a(this.a, this.b, view, motionEvent);
    }
}
