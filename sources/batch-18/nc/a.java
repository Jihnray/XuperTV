package nc;

import com.module.bean.SourceBean;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements u9.b {
    private SourceBean a;
    private int b;
    private boolean c;

    @Override // u9.b
    public int getType() {
        return 2;
    }

    public a(SourceBean sourceBean, int i, boolean z) {
        k.f(sourceBean, "sourceBean");
        this.a = sourceBean;
        this.b = i;
        this.c = z;
    }

    public final int a() {
        return this.b;
    }

    public final SourceBean b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }
}
