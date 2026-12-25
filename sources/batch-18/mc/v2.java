package mc;

import android.annotation.SuppressLint;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@SuppressLint({"WrongConstant"})
public final class v2 extends androidx.fragment.app.t {
    private List<Fragment> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(androidx.fragment.app.o oVar) {
        super(oVar, 1);
        kotlin.jvm.internal.k.f(oVar, "fm");
        this.f = new ArrayList();
    }

    public Fragment a(int i) {
        return this.f.get(i);
    }

    public final void d(List<Fragment> list) {
        kotlin.jvm.internal.k.f(list, "list");
        this.f = list;
        notifyDataSetChanged();
    }

    public int getCount() {
        return this.f.size();
    }
}
