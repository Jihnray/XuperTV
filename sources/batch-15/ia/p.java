package ia;

import android.view.View;
import com.module.view.LeftkeybordView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class p implements View.OnClickListener {
    public final /* synthetic */ LeftkeybordView a;

    public /* synthetic */ p(LeftkeybordView leftkeybordView) {
        this.a = leftkeybordView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LeftkeybordView.b(this.a, view);
    }
}
