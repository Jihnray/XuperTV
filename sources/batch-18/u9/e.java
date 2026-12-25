package u9;

import com.module.bean.VodQualityBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements b {
    private List<VodQualityBean> a = new ArrayList();
    private int b;

    @Override // u9.b
    public int getType() {
        return 3;
    }

    public final List<VodQualityBean> a() {
        return this.a;
    }

    public final void b(List<VodQualityBean> list) {
        k.f(list, "list");
        this.b = 0;
        this.a.clear();
        this.a.addAll(list);
    }
}
