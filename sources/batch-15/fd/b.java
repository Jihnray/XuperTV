package fd;

import av.n;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import td.f;
import td.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends fd.a {
    private final f e = g.a(new a());

    static final class a extends l implements ee.a<HashMap<String, String>> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final HashMap<String, String> invoke() {
            return b.this.g();
        }
    }

    public final String f(HashMap<String, String> map) {
        return c3.c.a.e(n.d(e(), map));
    }

    private final HashMap<String, String> e() {
        return (HashMap) this.e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, String> g() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-type", "application/json;charset=utf-8");
        map.put("apk", b());
        map.put("apkVer", a().toString());
        map.put("spkgVer", c());
        return map;
    }
}
