package f7;

import androidx.fragment.app.Fragment;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r extends androidx.fragment.app.t {
    private List<? extends Fragment> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.fragment.app.o fm, List<? extends Fragment> fragments) {
        super(fm);
        kotlin.jvm.internal.k.f(fm, "fm");
        kotlin.jvm.internal.k.f(fragments, "fragments");
        this.f = fragments;
    }

    public Fragment a(int i8) {
        return this.f.get(i8);
    }

    public final List<Fragment> d() {
        return this.f;
    }

    public int getCount() {
        return this.f.size();
    }
}
