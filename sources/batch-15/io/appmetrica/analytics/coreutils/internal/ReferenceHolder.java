package io.appmetrica.analytics.coreutils.internal;

import java.util.LinkedHashSet;
import java.util.Set;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ReferenceHolder {
    private final LinkedHashSet a = new LinkedHashSet();

    public final Set<Object> peekReferences() {
        return j.W(this.a);
    }

    public final void removeReference(Object obj) {
        this.a.remove(obj);
    }

    public final void storeReference(Object obj) {
        this.a.add(obj);
    }
}
