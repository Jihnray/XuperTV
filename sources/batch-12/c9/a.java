package c9;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a extends androidx.fragment.app.t {
    private final androidx.fragment.app.o f;
    private SparseArray<String> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.fragment.app.o oVar) {
        super(oVar);
        kotlin.jvm.internal.k.f(oVar, "mFragmentManager");
        this.f = oVar;
        this.g = new SparseArray<>();
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "container");
        Object objInstantiateItem = super.instantiateItem(viewGroup, i);
        kotlin.jvm.internal.k.d(objInstantiateItem, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) objInstantiateItem;
        this.g.put(i, fragment.i7());
        return fragment;
    }
}
