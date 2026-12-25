package io.appmetrica.analytics.ndkcrashesapi.internal;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class NativeCrashServiceModule {
    public abstract void deleteCompletedCrashes();

    public abstract List<NativeCrash> getAllCrashes();

    public abstract void init(Context context, NativeCrashServiceConfig nativeCrashServiceConfig);

    public abstract void markCrashCompleted(String str);

    public abstract void setDefaultCrashHandler(NativeCrashHandler nativeCrashHandler);
}
