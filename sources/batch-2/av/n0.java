package av;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n0 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ n0(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                q0 q0Var = (q0) obj;
                q0 q0Var2 = (q0) obj2;
                int i = q0Var2.f268b;
                int i2 = q0Var.f268b;
                return i != i2 ? Integer.compare(i, i2) : Integer.compare(q0Var.f269c, q0Var2.f269c);
            default:
                q0 q0Var3 = (q0) obj;
                q0 q0Var4 = (q0) obj2;
                int i3 = q0Var4.f268b;
                int i4 = q0Var3.f268b;
                return i3 != i4 ? Integer.compare(i3, i4) : Integer.compare(q0Var3.f269c, q0Var4.f269c);
        }
    }
}
