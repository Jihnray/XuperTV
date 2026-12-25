package m1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j {
    public static final j a = new a();
    public static final j b = new b();
    public static final j c = new c();
    public static final j d = new d();
    public static final j e = new e();

    class a extends j {
        @Override // m1.j
        public boolean a() {
            return true;
        }

        @Override // m1.j
        public boolean b() {
            return true;
        }

        @Override // m1.j
        public boolean c(k1.a aVar) {
            return aVar == k1.a.b;
        }

        @Override // m1.j
        public boolean d(boolean z, k1.a aVar, k1.c cVar) {
            return (aVar == k1.a.d || aVar == k1.a.e) ? false : true;
        }

        a() {
        }
    }

    class c extends j {
        @Override // m1.j
        public boolean a() {
            return true;
        }

        @Override // m1.j
        public boolean b() {
            return false;
        }

        @Override // m1.j
        public boolean d(boolean z, k1.a aVar, k1.c cVar) {
            return false;
        }

        @Override // m1.j
        public boolean c(k1.a aVar) {
            return (aVar == k1.a.c || aVar == k1.a.e) ? false : true;
        }

        c() {
        }
    }

    class d extends j {
        @Override // m1.j
        public boolean a() {
            return false;
        }

        @Override // m1.j
        public boolean b() {
            return true;
        }

        @Override // m1.j
        public boolean c(k1.a aVar) {
            return false;
        }

        @Override // m1.j
        public boolean d(boolean z, k1.a aVar, k1.c cVar) {
            return (aVar == k1.a.d || aVar == k1.a.e) ? false : true;
        }

        d() {
        }
    }

    class e extends j {
        @Override // m1.j
        public boolean a() {
            return true;
        }

        @Override // m1.j
        public boolean b() {
            return true;
        }

        @Override // m1.j
        public boolean c(k1.a aVar) {
            return aVar == k1.a.b;
        }

        @Override // m1.j
        public boolean d(boolean z, k1.a aVar, k1.c cVar) {
            return ((z && aVar == k1.a.c) || aVar == k1.a.a) && cVar == k1.c.b;
        }

        e() {
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(k1.a aVar);

    public abstract boolean d(boolean z, k1.a aVar, k1.c cVar);

    class b extends j {
        @Override // m1.j
        public boolean a() {
            return false;
        }

        @Override // m1.j
        public boolean b() {
            return false;
        }

        @Override // m1.j
        public boolean c(k1.a aVar) {
            return false;
        }

        @Override // m1.j
        public boolean d(boolean z, k1.a aVar, k1.c cVar) {
            return false;
        }

        b() {
        }
    }
}
