package ta;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c<K, V> extends LinkedHashMap<K, V> {
    private int a;

    public c() {
        this(256);
    }

    public c(int i) {
        super(i, 1.0f, true);
        this.a = i;
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.a) {
            return true;
        }
        return false;
    }
}
