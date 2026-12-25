package q1;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface p<Model, Data> {

    public static class a<Data> {
        public final k1.f a;
        public final List<k1.f> b;
        public final com.bumptech.glide.load.data.d<Data> c;

        public a(k1.f fVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(fVar, Collections.emptyList(), dVar);
        }

        public a(k1.f fVar, List<k1.f> list, com.bumptech.glide.load.data.d<Data> dVar) {
            this.a = (k1.f) f2.k.d(fVar);
            this.b = (List) f2.k.d(list);
            this.c = (com.bumptech.glide.load.data.d) f2.k.d(dVar);
        }
    }

    boolean a(Model model);

    a<Data> b(Model model, int i, int i2, k1.h hVar);
}
