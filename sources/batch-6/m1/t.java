package m1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class t<Data, ResourceType, Transcode> {
    private final Class<Data> a;
    private final w.d<List<Throwable>> b;
    private final List<? extends i<Data, ResourceType, Transcode>> c;
    private final String d;

    private v<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, k1.h hVar, int i, int i2, i.a<ResourceType> aVar, List<Throwable> list) throws q {
        int size = this.c.size();
        v<Transcode> vVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                vVarA = this.c.get(i3).a(eVar, i, i2, hVar, aVar);
            } catch (q e) {
                list.add(e);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.d, new ArrayList(list));
    }

    public v<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, k1.h hVar, int i, int i2, i.a<ResourceType> aVar) {
        List<Throwable> list = (List) f2.k.d(this.b.b());
        try {
            return b(eVar, hVar, i, i2, aVar, list);
        } finally {
            this.b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.c.toArray()) + '}';
    }

    public t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, w.d<List<Throwable>> dVar) {
        this.a = cls;
        this.b = dVar;
        this.c = (List) f2.k.c(list);
        this.d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }
}
