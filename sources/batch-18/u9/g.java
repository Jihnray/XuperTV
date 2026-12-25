package u9;

import core.request.result.SimpleProgramList;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g implements b {
    private ArrayList<SimpleProgramList> a = new ArrayList<>();

    @Override // u9.b
    public int getType() {
        return 0;
    }

    public final ArrayList<SimpleProgramList> a() {
        return this.a;
    }

    public final void b(ArrayList<SimpleProgramList> arrayList) {
        k.f(arrayList, "list");
        this.a = arrayList;
    }
}
