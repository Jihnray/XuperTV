package nc;

import core.request.result.RecommendList;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    private final boolean a;
    private final ArrayList<RecommendList> b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && k.a(this.b, bVar.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.b.hashCode();
    }

    public String toString() {
        return "ColumnRecommend(isCached=" + this.a + ", recommendList=" + this.b + ')';
    }

    public b(boolean z, ArrayList<RecommendList> arrayList) {
        k.f(arrayList, "recommendList");
        this.a = z;
        this.b = arrayList;
    }

    public final ArrayList<RecommendList> a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }
}
