package z3;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface e {
    void a1(String str, LifecycleCallback lifecycleCallback);

    <T extends LifecycleCallback> T e3(String str, Class<T> cls);

    Activity m3();

    void startActivityForResult(Intent intent, int i);
}
