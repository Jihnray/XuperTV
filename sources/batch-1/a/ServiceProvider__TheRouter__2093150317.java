package a;

import android.content.Context;
import androidx.annotation.Keep;
import n2.f;
import n2.h;
import n2.i;
import n2.j;
import pb.Digraph;
import rb.b;
import tc.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class ServiceProvider__TheRouter__2093150317 implements b {
    public static final String FLOW_TASK_JSON = "{}";
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void addFlowTask(Context context, Digraph digraph) {
    }

    @Override // rb.b
    public <T> T interception(Class<T> cls, Object... objArr) {
        if (f.class.equals(cls) && objArr.length == 0) {
            return (T) a.a();
        }
        if (h.class.equals(cls) && objArr.length == 0) {
            return (T) a.b();
        }
        if (i.class.equals(cls) && objArr.length == 0) {
            return (T) a.c();
        }
        if (j.class.equals(cls) && objArr.length == 0) {
            return (T) a.d();
        }
        return null;
    }
}
