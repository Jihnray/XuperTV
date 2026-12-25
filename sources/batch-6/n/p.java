package n;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p {
    private int a;
    private int b;
    private int c;
    private int d;
    private ArrayList<a> e = new ArrayList<>();

    static class a {
        private e a;
        private e b;
        private int c;
        private e.c d;
        private int e;

        public void a(f fVar) {
            fVar.h(this.a.j()).b(this.b, this.c, this.d, this.e);
        }

        public void b(f fVar) {
            e eVarH = fVar.h(this.a.j());
            this.a = eVarH;
            if (eVarH != null) {
                this.b = eVarH.i();
                this.c = this.a.d();
                this.d = this.a.h();
                this.e = this.a.c();
                return;
            }
            this.b = null;
            this.c = 0;
            this.d = e.c.STRONG;
            this.e = 0;
        }

        public a(e eVar) {
            this.a = eVar;
            this.b = eVar.i();
            this.c = eVar.d();
            this.d = eVar.h();
            this.e = eVar.c();
        }
    }

    public void a(f fVar) {
        fVar.C0(this.a);
        fVar.D0(this.b);
        fVar.y0(this.c);
        fVar.b0(this.d);
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).a(fVar);
        }
    }

    public p(f fVar) {
        this.a = fVar.G();
        this.b = fVar.H();
        this.c = fVar.D();
        this.d = fVar.r();
        ArrayList<e> arrayListI = fVar.i();
        int size = arrayListI.size();
        for (int i = 0; i < size; i++) {
            this.e.add(new a(arrayListI.get(i)));
        }
    }

    public void b(f fVar) {
        this.a = fVar.G();
        this.b = fVar.H();
        this.c = fVar.D();
        this.d = fVar.r();
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).b(fVar);
        }
    }
}
