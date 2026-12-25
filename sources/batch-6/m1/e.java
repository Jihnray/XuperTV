package m1;

import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e<DataType> implements o1.a.b {
    private final k1.d<DataType> a;
    private final DataType b;
    private final k1.h c;

    @Override // o1.a.b
    public boolean a(File file) {
        return this.a.a(this.b, file, this.c);
    }

    e(k1.d<DataType> dVar, DataType datatype, k1.h hVar) {
        this.a = dVar;
        this.b = datatype;
        this.c = hVar;
    }
}
