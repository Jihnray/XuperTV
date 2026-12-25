package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b4 {
    public final Object a;
    public final e5 b;
    public final HashMap c;
    public final qa d;
    public final Context e;
    public final j4 f;

    public b4(Context context, e5 e5Var) {
        this(context, e5Var, new j4());
    }

    public final g4 a(Q3 q3, C0066q4 c0066q4) {
        g4 g4VarA;
        synchronized (this.a) {
            g4VarA = (g4) this.c.get(q3);
            if (g4VarA == null) {
                this.f.getClass();
                g4VarA = j4.a(q3).a(this.e, this.b, q3, c0066q4);
                this.c.put(q3, g4VarA);
                this.d.a(new a4(q3.b, q3.c, q3.d), q3);
            }
        }
        return g4VarA;
    }

    public b4(Context context, e5 e5Var, j4 j4Var) {
        this.a = new Object();
        this.c = new HashMap();
        this.d = new qa();
        this.e = context.getApplicationContext();
        this.b = e5Var;
        this.f = j4Var;
    }

    public final void a(String str, Integer num, String str2) {
        synchronized (this.a) {
            qa qaVar = this.d;
            Collection collection = (Collection) qaVar.a.remove(new a4(str, num, str2));
            if (!mo.a(collection)) {
                collection.size();
                ArrayList arrayList = new ArrayList(collection.size());
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add((g4) this.c.remove((Q3) it.next()));
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((g4) it2.next()).a();
                }
            }
        }
    }
}
