package eb;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final a a = new a();
    private static List<Activity> b = new ArrayList();

    private a() {
    }

    public final void a(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        b.add(activity);
    }

    public final void b() {
        for (Activity activity : b) {
            if (!activity.isFinishing()) {
                activity.finish();
            }
        }
    }

    public final List<Activity> c() {
        return b;
    }

    public final Activity d(Class<? extends Activity> cls) {
        kotlin.jvm.internal.k.f(cls, "targetClass");
        List<Activity> list = b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Activity activity = (Activity) next;
            if ((activity.isFinishing() || activity.isDestroyed()) ? false : true) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Activity activity2 = (Activity) arrayList.get(b.size() - 1);
        if (!kotlin.jvm.internal.k.a(activity2.getClass(), cls)) {
            return activity2;
        }
        if (arrayList.size() > 1) {
            return (Activity) arrayList.get(b.size() - 2);
        }
        return null;
    }

    public final void e(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        b.remove(activity);
    }
}
