package wc;

import android.widget.TextView;
import com.module.view.MFInfoBar;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1$y implements Runnable {
    final /* synthetic */ n1 a;
    final /* synthetic */ kotlin.jvm.internal.u b;

    n1$y(n1 n1Var, kotlin.jvm.internal.u uVar) {
        this.a = n1Var;
        this.b = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = (TextView) this.a.sa(R.id.mTvSubtitle);
        if (((MFInfoBar) this.a.sa(R.id.mInfoBar)) == null || textView == null || n1.Qa(this.a) == null) {
            return;
        }
        int currentProgress = this.b.a;
        if (currentProgress == -1) {
            hc.e eVarRa = n1.Ra(this.a);
            if (eVarRa == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVarRa = null;
            }
            currentProgress = (int) eVarRa.getCurrentProgress();
        }
        long jT = n1.Qa(this.a).t(textView, currentProgress);
        this.b.a = -1;
        boolean z = false;
        if (0 <= jT && jT < 20) {
            z = true;
        }
        if (z) {
            jT = 20;
        }
        if (jT >= 0) {
            n1.Qa(this.a).o(jT, this);
        }
    }
}
