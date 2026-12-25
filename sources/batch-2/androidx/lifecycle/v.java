package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class v {
    private final Map<String, s> a = new LinkedHashMap();

    public final void a() {
        Iterator<s> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.a.clear();
    }

    public final s b(String str) {
        kotlin.jvm.internal.k.f(str, "key");
        return this.a.get(str);
    }

    public final Set<String> c() {
        return new HashSet(this.a.keySet());
    }

    public final void d(String str, s sVar) {
        kotlin.jvm.internal.k.f(str, "key");
        kotlin.jvm.internal.k.f(sVar, "viewModel");
        s sVarPut = this.a.put(str, sVar);
        if (sVarPut != null) {
            sVarPut.d();
        }
    }
}
