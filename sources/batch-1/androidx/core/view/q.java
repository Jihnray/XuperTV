package androidx.core.view;

import android.os.Build;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1295a;

    static q e(Object obj) {
        if (obj == null) {
            return null;
        }
        return new q(obj);
    }

    public int a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return l.a(this.f1295a).getSafeInsetBottom();
        }
        return 0;
    }

    public int b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return l.a(this.f1295a).getSafeInsetLeft();
        }
        return 0;
    }

    public int c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return l.a(this.f1295a).getSafeInsetRight();
        }
        return 0;
    }

    public int d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return l.a(this.f1295a).getSafeInsetTop();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        return w.c.a(this.f1295a, ((q) obj).f1295a);
    }

    public int hashCode() {
        Object obj = this.f1295a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f1295a + "}";
    }

    private q(Object obj) {
        this.f1295a = obj;
    }
}
