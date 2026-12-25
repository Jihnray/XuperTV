package yc;

import com.vod.view.VodDetailBottomScrollView;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class z implements Comparator {
    public final /* synthetic */ ee.p a;

    public /* synthetic */ z(ee.p pVar) {
        this.a = pVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return VodDetailBottomScrollView.T(this.a, obj, obj2);
    }
}
