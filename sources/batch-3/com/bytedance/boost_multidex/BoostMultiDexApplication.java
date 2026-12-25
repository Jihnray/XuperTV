package com.bytedance.boost_multidex;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class BoostMultiDexApplication extends Application {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        if (BoostMultiDex.isOptimizeProcess(Utility.getCurProcessName(context))) {
            BoostMultiDex.install(context);
        }
    }
}
