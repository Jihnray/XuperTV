package z3;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    private final Object a;

    public final Activity a() {
        return (Activity) this.a;
    }

    public final androidx.fragment.app.e b() {
        return (androidx.fragment.app.e) this.a;
    }

    public final boolean c() {
        return this.a instanceof Activity;
    }

    public final boolean d() {
        return this.a instanceof androidx.fragment.app.e;
    }

    public d(Activity activity) {
        a4.n.j(activity, "Activity must not be null");
        this.a = activity;
    }
}
