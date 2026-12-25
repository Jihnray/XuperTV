package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p extends j {
    protected final List c;
    protected final List d;
    protected w4 e;

    private p(p pVar) {
        super(pVar.a);
        ArrayList arrayList = new ArrayList(pVar.c.size());
        this.c = arrayList;
        arrayList.addAll(pVar.c);
        ArrayList arrayList2 = new ArrayList(pVar.d.size());
        this.d = arrayList2;
        arrayList2.addAll(pVar.d);
        this.e = pVar.e;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        w4 w4VarA = this.e.a();
        for (int i = 0; i < this.c.size(); i++) {
            if (i < list.size()) {
                w4VarA.e((String) this.c.get(i), w4Var.b((q) list.get(i)));
            } else {
                w4VarA.e((String) this.c.get(i), q.N);
            }
        }
        for (q qVar : this.d) {
            q qVarB = w4VarA.b(qVar);
            if (qVarB instanceof r) {
                qVarB = w4VarA.b(qVar);
            }
            if (qVarB instanceof h) {
                return ((h) qVarB).b();
            }
        }
        return q.N;
    }

    @Override // com.google.android.gms.internal.measurement.j, com.google.android.gms.internal.measurement.q
    public final q e() {
        return new p(this);
    }

    public p(String str, List list, List list2, w4 w4Var) {
        super(str);
        this.c = new ArrayList();
        this.e = w4Var;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.c.add(((q) it.next()).f());
            }
        }
        this.d = new ArrayList(list2);
    }
}
