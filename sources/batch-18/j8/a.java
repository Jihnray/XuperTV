package j8;

import com.module.bean.Album;
import com.module.bean.Link;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private final Album a;
    private Link b;

    public a(Album album, Link link) {
        k.f(album, "album");
        this.a = album;
        this.b = link;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(this.a, aVar.a) && k.a(this.b, aVar.b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Link link = this.b;
        return iHashCode + (link == null ? 0 : link.hashCode());
    }

    public String toString() {
        return "HistoryWrapperBean(album=" + this.a + ", link=" + this.b + ")";
    }

    public /* synthetic */ a(Album album, Link link, int i, g gVar) {
        this(album, (i & 2) != 0 ? null : link);
    }

    public final Album a() {
        return this.a;
    }

    public final Link b() {
        return this.b;
    }
}
