package pb;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(List<? extends e> list, e eVar) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<? extends e> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().f());
            sb.append("-->");
        }
        if (eVar != null) {
            sb.append(eVar.f());
        }
        String string = sb.toString();
        k.e(string, "stringBuilder.toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Set<? extends e> set) {
        return set != null && (set.isEmpty() ^ true);
    }
}
