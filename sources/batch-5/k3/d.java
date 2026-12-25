package k3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    private static final d c = new a().a();
    private final String a;
    private final List<c> b;

    public static final class a {
        private String a = "";
        private List<c> b = new ArrayList();

        public d a() {
            return new d(this.a, Collections.unmodifiableList(this.b));
        }

        public a b(List<c> list) {
            this.b = list;
            return this;
        }

        public a c(String str) {
            this.a = str;
            return this;
        }

        a() {
        }
    }

    public static a c() {
        return new a();
    }

    @t5.d(tag = 2)
    public List<c> a() {
        return this.b;
    }

    @t5.d(tag = 1)
    public String b() {
        return this.a;
    }

    d(String str, List<c> list) {
        this.a = str;
        this.b = list;
    }
}
