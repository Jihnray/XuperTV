package ia;

import android.view.MotionEvent;
import android.view.View;
import com.module.view.MFInfoBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a0 implements View.OnTouchListener {
    public final /* synthetic */ MFInfoBar a;

    public /* synthetic */ a0(MFInfoBar mFInfoBar) {
        this.a = mFInfoBar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return MFInfoBar.i(this.a, view, motionEvent);
    }
}
