package av;

import core.request.result.SnTokenResult;
import va.k1;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s0 implements k1 {
    public final cb.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final va.d f274b;

    public s0(va.d dVar, cb.a aVar) {
        this.f274b = dVar;
        this.a = aVar;
    }

    public final void H5(String str) {
        String strV = eb.e0.a.v();
        if (strV != null && !strV.isEmpty()) {
            this.a.restartActiveAfterRotation();
            return;
        }
        if (str == null || str.isEmpty()) {
            str = "EA19";
        }
        this.f274b.O4(str);
    }

    public final ic.b N3() {
        return this.f274b.N3();
    }

    public final void u3(SnTokenResult snTokenResult) {
        jd.a.a.n(eb.e0.a.v());
        this.a.restartActiveAfterRotation();
    }
}
