package k3;

import g3.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static final a e = new C0034a().b();
    private final f a;
    private final List<d> b;
    private final b c;
    private final String d;

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    public static final class C0034a {
        private f a = null;
        private List<d> b = new ArrayList();
        private b c = null;
        private String d = "";

        public C0034a a(d dVar) {
            this.b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public C0034a c(String str) {
            this.d = str;
            return this;
        }

        public C0034a d(b bVar) {
            this.c = bVar;
            return this;
        }

        public C0034a e(f fVar) {
            this.a = fVar;
            return this;
        }

        C0034a() {
        }
    }

    public static C0034a e() {
        return new C0034a();
    }

    @t5.d(tag = 4)
    public String a() {
        return this.d;
    }

    @t5.d(tag = 3)
    public b b() {
        return this.c;
    }

    @t5.d(tag = 2)
    public List<d> c() {
        return this.b;
    }

    @t5.d(tag = 1)
    public f d() {
        return this.a;
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.a = fVar;
        this.b = list;
        this.c = bVar;
        this.d = str;
    }

    public byte[] f() {
        return l.a(this);
    }
}
