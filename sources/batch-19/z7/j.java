package z7;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.w;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.module.R;
import com.module.bean.TabBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.l;
import p7.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j extends FragmentStateAdapter {
    private androidx.fragment.app.e a;
    private ArrayList<String> b;
    private List<? extends f9.b> c;
    private HashMap<String, f9.b> d;
    private List<TabBean> e;
    private HashSet<Long> f;
    private t g;
    private ee.a<td.t> h;
    private ee.a<td.t> i;
    private final td.f j;

    static final class a extends l implements ee.a<td.t> {
        a() {
            super(0);
        }

        public final void b() {
            j.this.h.invoke();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class b extends l implements ee.a<td.t> {
        b() {
            super(0);
        }

        public final void b() {
            j.this.i.invoke();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class c extends l implements ee.a<g8.c> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final g8.c invoke() {
            return new g8.c();
        }
    }

    static final class d extends l implements ee.a<td.t> {
        public static final d e = new d();

        d() {
            super(0);
        }

        public final void b() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class e extends l implements ee.a<td.t> {
        public static final e e = new e();

        e() {
            super(0);
        }

        public final void b() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.fragment.app.e eVar) {
        super(eVar);
        kotlin.jvm.internal.k.f(eVar, "activity");
        this.a = eVar;
        this.b = new ArrayList<>();
        this.c = new ArrayList();
        this.d = new HashMap<>();
        this.e = new ArrayList();
        this.f = new HashSet<>();
        this.h = e.e;
        this.i = d.e;
        this.j = td.g.a(c.e);
    }

    private final g8.c e() {
        return (g8.c) this.j.getValue();
    }

    public final boolean c(int i) {
        f9.b bVar;
        if (i < this.e.size()) {
            w wVarH0 = this.a.a4().h0("f" + getItemId(i));
            if (wVarH0 instanceof f9.b) {
                return ((f9.b) wVarH0).X4();
            }
        }
        return i < this.d.size() && (bVar = this.d.get(this.b.get(i))) != null && bVar.X4();
    }

    public boolean containsItem(long j) {
        return this.f.contains(Long.valueOf(j));
    }

    public Fragment createFragment(int i) {
        f9.b bVarA;
        String str = this.b.get(i);
        k9.d dVar = k9.d.a;
        if (kotlin.jvm.internal.k.a(str, dVar.J())) {
            bVarA = this.g;
            if (bVarA == null) {
                kotlin.jvm.internal.k.u("mHomeLiveFragment");
                bVarA = null;
            }
        } else if (kotlin.jvm.internal.k.a(str, dVar.H())) {
            bVarA = e();
        } else {
            wc.k.a aVar = wc.k.F0;
            String str2 = this.b.get(i);
            kotlin.jvm.internal.k.e(str2, "mTitleList[position]");
            bVarA = aVar.a(str2);
        }
        HashMap<String, f9.b> map = this.d;
        String str3 = this.b.get(i);
        kotlin.jvm.internal.k.e(str3, "mTitleList.get(position)");
        map.put(str3, bVarA);
        bVarA.c5(new a());
        bVarA.h6(new b());
        this.f.add(Long.valueOf(getItemId(i)));
        return bVarA.t2();
    }

    public final f9.b d(int i) {
        if (i >= this.e.size()) {
            return null;
        }
        w wVarH0 = this.a.a4().h0("f" + getItemId(i));
        if (wVarH0 instanceof f9.b) {
            return (f9.b) wVarH0;
        }
        return null;
    }

    public final boolean f(int i) {
        if (i < this.e.size()) {
            w wVarH0 = this.a.a4().h0("f" + getItemId(i));
            if (wVarH0 instanceof f9.b) {
                return ((f9.b) wVarH0).T2();
            }
        }
        if (i >= this.d.size()) {
            return false;
        }
        f9.b bVar = this.d.get(this.b.get(i));
        kotlin.jvm.internal.k.c(bVar);
        return bVar.T2();
    }

    public final void g(List<? extends f9.b> list, List<TabBean> list2, ArrayList<String> arrayList, t tVar) {
        kotlin.jvm.internal.k.f(list, "list");
        kotlin.jvm.internal.k.f(list2, "titles");
        kotlin.jvm.internal.k.f(arrayList, "titleList");
        kotlin.jvm.internal.k.f(tVar, "homeLiveFragment");
        this.c = list;
        this.e = list2;
        this.b = arrayList;
        this.g = tVar;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.b.size();
    }

    public long getItemId(int i) {
        String titleStr = this.e.get(i).getTitleStr();
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_live))) {
            return 101L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_free))) {
            return 102L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_movies))) {
            return 103L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_series))) {
            return 104L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_kids))) {
            return 105L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_showtime))) {
            return 106L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_ranking))) {
            return 107L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_special))) {
            return 108L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_personal))) {
            return 109L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_featured))) {
            return 110L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_match))) {
            return 111L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_anime))) {
            return 112L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.a.getResources().getString(R.string.home_category_uhd))) {
            return 113L;
        }
        return i;
    }

    public final void h(ee.a<td.t> aVar, ee.a<td.t> aVar2) {
        kotlin.jvm.internal.k.f(aVar, "onKeyEdgeUpListener");
        kotlin.jvm.internal.k.f(aVar2, "onFocusSearchListener");
        this.h = aVar;
        this.i = aVar2;
    }
}
