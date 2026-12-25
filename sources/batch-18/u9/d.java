package u9;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements b {
    private ArrayList<String> a = new ArrayList<>();

    @Override // u9.b
    public int getType() {
        return 5;
    }

    public final ArrayList<String> a() {
        return this.a;
    }

    public final void b(ArrayList<String> arrayList) {
        k.f(arrayList, "list");
        this.a = arrayList;
    }
}
