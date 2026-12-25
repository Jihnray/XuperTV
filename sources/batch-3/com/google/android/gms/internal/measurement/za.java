package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class za extends kb {
    za(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.kb
    public final void a() {
        if (!j()) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryG = g(i);
                if (((v8) entryG.getKey()).d()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry entry : c()) {
                if (((v8) entry.getKey()).d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
