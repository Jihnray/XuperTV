package a;

import android.content.Context;
import androidx.annotation.Keep;
import n2.e;
import n2.g;
import p8.a;
import pb.Digraph;
import rb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class ServiceProvider__TheRouter__1193931219 implements b {
    public static final String FLOW_TASK_JSON = "{}";
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void addFlowTask(Context context, Digraph digraph) {
    }

    @Override // rb.b
    public <T> T interception(Class<T> cls, Object... objArr) {
        if (e.class.equals(cls) && objArr.length == 0) {
            return (T) a.b();
        }
        if (g.class.equals(cls) && objArr.length == 0) {
            return (T) a.c();
        }
        return null;
    }
}
