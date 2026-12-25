package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m implements ActivityLifecycleListener {
    public final HashSet a = new HashSet();

    public final synchronized void a(l lVar) {
        this.a.add(lVar);
    }

    public final void a(Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((cj) ((l) it.next())).a(activity);
        }
    }

    public m(C0015o c0015o) {
        c0015o.registerListener(this, new ActivityEvent[0]);
    }

    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        c4.l().c.a().execute(new k(this, activity));
    }
}
