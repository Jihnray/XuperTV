package a4;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class u implements y3.a.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f187c = c().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f188b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f189a;

        /* synthetic */ a(w wVar) {
        }

        public u a() {
            return new u(this.f189a, null);
        }
    }

    /* synthetic */ u(String str, x xVar) {
        this.f188b = str;
    }

    public static a c() {
        return new a(null);
    }

    public final int hashCode() {
        return m.b(this.f188b);
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        String str = this.f188b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return m.a(this.f188b, ((u) obj).f188b);
        }
        return false;
    }
}
