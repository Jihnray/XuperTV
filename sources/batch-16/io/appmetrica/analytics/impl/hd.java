package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleServiceEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hd extends Sg {
    public final ArrayList b;

    public final boolean a(Q5 q5) {
        if (!((Sg) this).a.t.c()) {
            return false;
        }
        ArrayList<td.l> arrayList = this.b;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        for (td.l lVar : arrayList) {
            ModuleServiceEventHandler moduleServiceEventHandler = (ModuleServiceEventHandler) lVar.a();
            Uc uc = (Uc) lVar.b();
            if (moduleServiceEventHandler.handle(new Xc(uc.b, uc.a, new Wc(uc.d, uc.c, q5)), q5)) {
                return true;
            }
        }
        return false;
    }

    public hd(Y4 y4) {
        super(y4);
        String strB = y4.b().b();
        strB = strB == null ? "empty" : strB;
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String.format("[ModulesEventHandler-%s]", Arrays.copyOf(new Object[]{strB}, 1));
        LinkedHashMap linkedHashMapA = C0026oa.k().o().a(strB);
        ArrayList arrayList = new ArrayList(linkedHashMapA.size());
        for (Map.Entry entry : linkedHashMapA.entrySet()) {
            arrayList.add(td.q.a(entry.getValue(), new Uc(y4, (String) entry.getKey())));
        }
        this.b = arrayList;
    }
}
