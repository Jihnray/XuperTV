package ia;

import android.view.View;
import com.advertlib.bean.AdInfo;
import com.module.view.MFInfoBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class j0 implements View.OnClickListener {
    public final /* synthetic */ AdInfo a;
    public final /* synthetic */ MFInfoBar b;

    public /* synthetic */ j0(AdInfo adInfo, MFInfoBar mFInfoBar) {
        this.a = adInfo;
        this.b = mFInfoBar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MFInfoBar.r(this.a, this.b, view);
    }
}
