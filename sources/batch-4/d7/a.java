package d7;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements Serializable {
    private transient x6.b a;
    private e7.a b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f461f;
    private String g;
    private long h;
    private long i;
    private int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f462k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f463l = -1;
    private int m;
    private List<b> n;

    /* JADX INFO: renamed from: d7.a$a, reason: collision with other inner class name */
    public static final class C0004a {
        private String a;
        private long b = -1L;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f465e;

        public a a() {
            a aVar = new a();
            if (TextUtils.isEmpty(this.c)) {
                throw new e7.a(0, "uri cannot be null.");
            }
            aVar.G(this.c);
            if (TextUtils.isEmpty(this.f465e)) {
                throw new e7.a(1, "path cannot be null.");
            }
            aVar.A(this.f465e);
            if (this.b == -1) {
                aVar.u(System.currentTimeMillis());
            }
            aVar.s(this.f464d);
            if (TextUtils.isEmpty(this.a)) {
                aVar.z(this.c);
            } else {
                aVar.z(this.a);
            }
            return aVar;
        }

        public C0004a b(String str) {
            this.f464d = str;
            return this;
        }

        public C0004a c(String str) {
            this.a = str;
            return this;
        }

        public C0004a d(String str) {
            this.f465e = str;
            return this;
        }

        public C0004a e(String str) {
            this.c = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.c == ((a) obj).c;
    }

    public void A(String str) {
        this.g = str;
    }

    public void B(long j) {
        this.i = j;
    }

    public void C(long j) {
        this.h = j;
    }

    public void D(int i) {
        this.j = i;
    }

    public void E(int i) {
        this.m = i;
    }

    public void F(boolean z) {
        this.m = !z ? 1 : 0;
    }

    public void G(String str) {
        this.f460e = str;
    }

    public String a() {
        return this.f461f;
    }

    public int b() {
        return this.f463l;
    }

    public long c() {
        return this.f459d;
    }

    public x6.b d() {
        return this.a;
    }

    public List<b> e() {
        return this.n;
    }

    public String f() {
        return this.f462k;
    }

    public e7.a g() {
        return this.b;
    }

    public String h() {
        return this.c;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String i() {
        return this.g;
    }

    public long j() {
        return this.i;
    }

    public long k() {
        return this.h;
    }

    public int l() {
        return this.j;
    }

    public int m() {
        return this.m;
    }

    public String n() {
        return this.f460e;
    }

    public boolean o() {
        return this.j == 5;
    }

    public boolean p() {
        int i = this.j;
        return i == 2 || i == 1 || i == 3;
    }

    public boolean q() {
        int i = this.j;
        return i == 4 || i == 6 || i == 7;
    }

    public boolean r() {
        return this.m == 0;
    }

    public void s(String str) {
        this.f461f = str;
    }

    public void t(int i) {
        this.f463l = i;
    }

    public void u(long j) {
        this.f459d = j;
    }

    public void v(x6.b bVar) {
        this.a = bVar;
    }

    public void w(List<b> list) {
        this.n = list;
    }

    public void x(String str) {
        this.f462k = str;
    }

    public void y(e7.a aVar) {
        this.b = aVar;
    }

    public void z(String str) {
        this.c = str;
    }
}
