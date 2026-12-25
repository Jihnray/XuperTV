package q1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class y<Model> implements p<Model, Model> {
    private static final y<?> a = new y<>();

    public static class a<Model> implements q<Model, Model> {
        private static final a<?> a = new a<>();

        public void e() {
        }

        public static <T> a<T> a() {
            return (a<T>) a;
        }

        @Deprecated
        public a() {
        }

        public p<Model, Model> c(t tVar) {
            return y.c();
        }
    }

    private static class b<Model> implements com.bumptech.glide.load.data.d<Model> {
        private final Model a;

        public void b() {
        }

        public void cancel() {
        }

        public Class<Model> a() {
            return (Class<Model>) this.a.getClass();
        }

        public void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Model> aVar) {
            aVar.e(this.a);
        }

        public k1.a getDataSource() {
            return k1.a.a;
        }

        b(Model model) {
            this.a = model;
        }
    }

    public boolean a(Model model) {
        return true;
    }

    public static <T> y<T> c() {
        return (y<T>) a;
    }

    public p.a<Model> b(Model model, int i, int i2, k1.h hVar) {
        return new p.a<>(new e2.b(model), new b(model));
    }

    @Deprecated
    public y() {
    }
}
