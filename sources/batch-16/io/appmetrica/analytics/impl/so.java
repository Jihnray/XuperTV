package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class so implements to {
    public final ro a(List<ro> list) {
        LinkedList linkedList = new LinkedList();
        boolean z = true;
        for (ro roVar : list) {
            if (!roVar.a) {
                linkedList.add(roVar.b);
                z = false;
            }
        }
        return z ? new ro(this, true, "") : new ro(this, false, TextUtils.join(", ", linkedList));
    }
}
