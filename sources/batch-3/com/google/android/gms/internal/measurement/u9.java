package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u9 extends y9 {
    private static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ u9(t9 t9Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.y9
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) yb.k(obj, j);
        if (list instanceof s9) {
            objUnmodifiableList = ((s9) list).g();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof sa) && (list instanceof l9)) {
                l9 l9Var = (l9) list;
                if (l9Var.d()) {
                    l9Var.c();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        yb.x(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.measurement.y9
    final void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listJ;
        List list3 = (List) yb.k(obj2, j);
        int size = list3.size();
        List list4 = (List) yb.k(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof s9) {
                listJ = new r9(size);
            } else if ((list4 instanceof sa) && (list4 instanceof l9)) {
                listJ = ((l9) list4).j(size);
            } else {
                listJ = new ArrayList(size);
            }
            yb.x(obj, j, listJ);
            list2 = listJ;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                yb.x(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof tb) {
                r9 r9Var = new r9(list4.size() + size);
                r9Var.addAll(r9Var.size(), (tb) list4);
                yb.x(obj, j, r9Var);
                list = r9Var;
            } else {
                boolean z = list4 instanceof sa;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof l9;
                    list2 = list4;
                    if (z2) {
                        l9 l9Var = (l9) list4;
                        list2 = list4;
                        if (!l9Var.d()) {
                            l9 l9VarJ = l9Var.j(list4.size() + size);
                            yb.x(obj, j, l9VarJ);
                            list2 = l9VarJ;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        yb.x(obj, j, list3);
    }
}
