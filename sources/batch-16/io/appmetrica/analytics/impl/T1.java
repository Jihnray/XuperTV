package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class T1 implements ActivityLifecycleListener {
    public final ArrayList a = new ArrayList();
    public volatile C0269z7 b = null;

    public final void a(C0269z7 c0269z7) {
        ArrayList arrayListA;
        synchronized (this) {
            this.b = c0269z7;
            arrayListA = a();
        }
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            ((be) it.next()).consume(c0269z7);
        }
    }

    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        Intent intent = (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new R1());
        String dataString = intent == null ? null : intent.getDataString();
        if (TextUtils.isEmpty(dataString)) {
            return;
        }
        S1 s1 = new S1(dataString);
        synchronized (this) {
            C0269z7 c0269z7 = this.b;
            if (c0269z7 == null) {
                this.a.add(s1);
            } else {
                ((A9) c4.l().c.a()).b.post(new Q1(s1, c0269z7));
            }
        }
    }

    public final void b() {
        c4.l().e.registerListener(this, ActivityEvent.CREATED);
    }

    public final void c() {
        c4.l().e.unregisterListener(this, ActivityEvent.CREATED);
    }

    public final synchronized ArrayList a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.a);
        this.a.clear();
        return arrayList;
    }
}
