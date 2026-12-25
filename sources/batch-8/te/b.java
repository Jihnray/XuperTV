package te;

import re.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends a {
    private final e[] d;

    public b(Class cls, boolean z, e[] eVarArr) {
        super(cls, null, z);
        this.d = eVarArr;
    }

    @Override // te.c
    public synchronized o[] a() {
        o[] oVarArr;
        int length = this.d.length;
        oVarArr = new o[length];
        for (int i = 0; i < length; i++) {
            e eVar = this.d[i];
            oVarArr[i] = d(eVar.a, eVar.c, eVar.b, eVar.d, eVar.e);
        }
        return oVarArr;
    }
}
