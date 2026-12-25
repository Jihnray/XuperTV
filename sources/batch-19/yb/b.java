package yb;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum b {
    IJK("ijk"),
    NATIVE("native"),
    EXO("exo"),
    NONE("none");

    public static final a b = new a(null);
    private String a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final b a(String str) {
            k.f(str, "property");
            for (b bVar : b.values()) {
                if (k.a(bVar.e(), str)) {
                    return bVar;
                }
            }
            return null;
        }
    }

    public final String e() {
        return this.a;
    }

    b(String str) {
        this.a = str;
    }
}
