package s3;

import android.util.SparseArray;
import e3.d;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static SparseArray<d> a = new SparseArray<>();
    private static HashMap<d, Integer> b;

    static {
        HashMap<d, Integer> map = new HashMap<>();
        b = map;
        map.put(d.a, 0);
        b.put(d.b, 1);
        b.put(d.c, 2);
        for (d dVar : b.keySet()) {
            a.append(b.get(dVar).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i) {
        d dVar = a.get(i);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
