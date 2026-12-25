package pb;

import kotlin.jvm.internal.k;
import ob.i;
import ob.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f extends e {
    private volatile boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, String str2) {
        super(true, str, str2, null);
        k.f(str, "taskName");
        k.f(str2, "dependsOn");
    }

    @Override // pb.e
    public void k() {
        this.f = true;
        if (e() == 2 || !m()) {
            return;
        }
        j.d("FlowTask", "Virtual Flow Task " + f() + " done", null, 4, null);
        l(2);
        i iVar = i.a;
        iVar.f().j();
        iVar.f().i(f());
    }

    public /* synthetic */ f(String str, String str2, int i, kotlin.jvm.internal.g gVar) {
        this(str, (i & 2) != 0 ? "" : str2);
    }

    public final void n() {
        if (this.f) {
            k();
        }
    }

    private final boolean m() {
        while (true) {
            boolean z = true;
            for (String str : d()) {
                if (!z || !i.a.f().f(str).g()) {
                    z = false;
                }
            }
            return z;
        }
    }
}
