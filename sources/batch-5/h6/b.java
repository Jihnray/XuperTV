package h6;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import z4.d;
import z4.e;
import z4.h;
import z4.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements j {
    @Override // z4.j
    public List<d<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final d dVarR : componentRegistrar.getComponents()) {
            final String strG = dVarR.g();
            if (strG != null) {
                dVarR = dVarR.r(new h() { // from class: h6.a
                    public final Object a(e eVar) {
                        return b.c(strG, dVarR, eVar);
                    }
                });
            }
            arrayList.add(dVarR);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c(String str, d dVar, e eVar) {
        try {
            c.b(str);
            return dVar.f().a(eVar);
        } finally {
            c.a();
        }
    }
}
