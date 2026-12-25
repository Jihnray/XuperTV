package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ListConverter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Cl implements ListConverter {
    public final Dl a = new Dl();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final a6[] fromModel(List<El> list) {
        a6[] a6VarArr = new a6[list.size()];
        Iterator<El> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            a6VarArr[i] = this.a.fromModel(it.next());
            i++;
        }
        return a6VarArr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final List<El> a(a6[] a6VarArr) {
        throw new UnsupportedOperationException();
    }
}
