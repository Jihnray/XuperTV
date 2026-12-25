package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g {
    public abstract View c(int i);

    public abstract boolean d();

    @Deprecated
    public Fragment b(Context context, String str, Bundle bundle) {
        return Fragment.p7(context, str, bundle);
    }
}
