package ia;

import android.view.KeyEvent;
import android.view.View;
import com.module.view.LeftkeybordView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q implements View.OnKeyListener {
    public final /* synthetic */ LeftkeybordView a;

    public /* synthetic */ q(LeftkeybordView leftkeybordView) {
        this.a = leftkeybordView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return LeftkeybordView.a(this.a, view, i, keyEvent);
    }
}
