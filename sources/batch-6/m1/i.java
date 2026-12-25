package m1;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i<DataType, ResourceType, Transcode> {
    private final Class<DataType> a;
    private final List<? extends k1.j<DataType, ResourceType>> b;
    private final y1.e<ResourceType, Transcode> c;
    private final w.d<List<Throwable>> d;
    private final String e;

    interface a<ResourceType> {
        v<ResourceType> a(v<ResourceType> vVar);
    }

    private v<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, k1.h hVar) {
        List<Throwable> list = (List) f2.k.d(this.d.b());
        try {
            return c(eVar, i, i2, hVar, list);
        } finally {
            this.d.a(list);
        }
    }

    private v<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, k1.h hVar, List<Throwable> list) throws q {
        int size = this.b.size();
        v vVarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            k1.j jVar = (k1.j<DataType, ResourceType>) this.b.get(i3);
            try {
                if (jVar.a(eVar.a(), hVar)) {
                    vVarB = jVar.b(eVar.a(), i, i2, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + jVar, e);
                }
                list.add(e);
            }
            if (vVarB != null) {
                break;
            }
        }
        if (vVarB != null) {
            return vVarB;
        }
        throw new q(this.e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends k1.j<DataType, ResourceType>> list, y1.e<ResourceType, Transcode> eVar, w.d<List<Throwable>> dVar) {
        this.a = cls;
        this.b = list;
        this.c = eVar;
        this.d = dVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public v<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, k1.h hVar, a<ResourceType> aVar) {
        return this.c.a(aVar.a(b(eVar, i, i2, hVar)), hVar);
    }
}
