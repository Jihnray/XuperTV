package q1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class s<Model, Data> implements p<Model, Data> {
    private final List<p<Model, Data>> a;
    private final w.d<List<Throwable>> b;

    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {
        private final List<com.bumptech.glide.load.data.d<Data>> a;
        private final w.d<List<Throwable>> b;
        private int c;
        private com.bumptech.glide.h d;
        private com.bumptech.glide.load.data.d.a<? super Data> e;
        private List<Throwable> f;
        private boolean g;

        public void cancel() {
            this.g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        private void f() {
            if (this.g) {
                return;
            }
            if (this.c < this.a.size() - 1) {
                this.c++;
                d(this.d, this.e);
            } else {
                f2.k.d(this.f);
                this.e.c(new m1.q("Fetch failed", new ArrayList(this.f)));
            }
        }

        public Class<Data> a() {
            return this.a.get(0).a();
        }

        public void b() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.b.a(list);
            }
            this.f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        public void c(Exception exc) {
            ((List) f2.k.d(this.f)).add(exc);
            f();
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            this.d = hVar;
            this.e = aVar;
            this.f = (List) this.b.b();
            this.a.get(this.c).d(hVar, this);
            if (this.g) {
                cancel();
            }
        }

        public void e(Data data) {
            if (data != null) {
                this.e.e(data);
            } else {
                f();
            }
        }

        public k1.a getDataSource() {
            return this.a.get(0).getDataSource();
        }

        a(List<com.bumptech.glide.load.data.d<Data>> list, w.d<List<Throwable>> dVar) {
            this.b = dVar;
            f2.k.c(list);
            this.a = list;
            this.c = 0;
        }
    }

    public boolean a(Model model) {
        Iterator<p<Model, Data>> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    public p.a<Data> b(Model model, int i, int i2, k1.h hVar) {
        p.a aVarB;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        k1.f fVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            p<Model, Data> pVar = this.a.get(i3);
            if (pVar.a(model) && (aVarB = pVar.b(model, i, i2, hVar)) != null) {
                fVar = aVarB.a;
                arrayList.add(aVarB.c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new p.a<>(fVar, new a(arrayList, this.b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }

    s(List<p<Model, Data>> list, w.d<List<Throwable>> dVar) {
        this.a = list;
        this.b = dVar;
    }
}
