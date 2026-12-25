package g3;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p implements e3.g {
    private final Set<e3.b> a;
    private final o b;
    private final s c;

    public <T> e3.f<T> a(String str, Class<T> cls, e3.b bVar, e3.e<T, byte[]> eVar) {
        if (this.a.contains(bVar)) {
            return new r(this.b, str, bVar, eVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.a));
    }

    p(Set<e3.b> set, o oVar, s sVar) {
        this.a = set;
        this.b = oVar;
        this.c = sVar;
    }
}
