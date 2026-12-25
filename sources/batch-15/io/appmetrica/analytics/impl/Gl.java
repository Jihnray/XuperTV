package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Gl {
    public final /* synthetic */ Il a;

    public Gl(Il il) {
        this.a = il;
    }

    public final void a(String str, Kl kl, gm gmVar) {
        ArrayList arrayList;
        synchronized (this.a.b) {
            Collection collection = (Collection) this.a.a.a.get(str);
            arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Rl) it.next()).a(kl, gmVar);
        }
    }
}
