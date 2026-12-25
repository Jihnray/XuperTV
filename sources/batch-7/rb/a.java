package rb;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a<T> {
    private final Class<T> a;
    private String b;

    public a(Class<T> cls, Object... objArr) {
        k.f(cls, "clazz");
        k.f(objArr, "params");
        this.a = cls;
        for (Object obj : objArr) {
            if (obj != null) {
                this.b += obj;
            }
        }
    }

    public final Class<T> a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return super.equals(obj);
        }
        a aVar = (a) obj;
        return k.a(a(), aVar.a()) && k.a(this.b, aVar.b);
    }

    public int hashCode() {
        StringBuilder sb = new StringBuilder();
        sb.append(a().hashCode());
        sb.append("");
        String str = this.b;
        sb.append((str != null ? str : "").hashCode());
        return sb.toString().hashCode();
    }
}
