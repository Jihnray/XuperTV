package o8;

import cb.n0;
import com.module.bean.Album;
import core.request.result.FavIdDataItem;
import core.request.result.FavoriteList;
import core.request.result.GetFavoritesResultData;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import va.g0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n implements m8.i, g0, va.t, va.e {
    private e9.c a;
    private m8.j b;
    private Map<Integer, Boolean> c;
    private final td.f d;
    private final td.f e;
    private final td.f f;
    private final td.f g;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.b> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.b invoke() {
            return new cb.b(n.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<cb.w> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.w invoke() {
            return new cb.w(n.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<n0> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final n0 invoke() {
            return new n0(n.this);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<List<Album>, HashMap<String, ArrayList<String>>> {
        public static final d e = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final HashMap<String, ArrayList<String>> invoke(List<Album> list) {
            kotlin.jvm.internal.k.f(list, "list");
            ArrayList<String> arrayList = new ArrayList<>();
            ArrayList<String> arrayList2 = new ArrayList<>();
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Album album : list) {
                if (kotlin.jvm.internal.k.a(album.getAlbumType(), "topic")) {
                    arrayList3.add(album.getContentId());
                } else if (kotlin.jvm.internal.k.a(album.getShelveType(), "0")) {
                    arrayList2.add(album.getContentId());
                } else if (kotlin.jvm.internal.k.a(album.getShelveType(), "1")) {
                    arrayList.add(album.getContentId());
                }
            }
            HashMap<String, ArrayList<String>> map = new HashMap<>();
            if (!arrayList2.isEmpty()) {
                map.put("0", arrayList2);
            }
            if (!arrayList.isEmpty()) {
                map.put("1", arrayList);
            }
            if (!arrayList3.isEmpty()) {
                map.put("3", arrayList3);
            }
            return map;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<HashMap<String, ArrayList<String>>, td.t> {
        e() {
            super(1);
        }

        public final void b(HashMap<String, ArrayList<String>> map) {
            kotlin.jvm.internal.k.e(map, "it");
            for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
                n.this.F3(entry.getKey(), entry.getValue());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((HashMap) obj);
            return td.t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.a<k8.a> {
        public static final f e = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final k8.a invoke() {
            return new k8.a();
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<List<? extends FavIdDataItem>, td.t> {
        g() {
            super(1);
        }

        public final void b(List<FavIdDataItem> list) {
            kotlin.jvm.internal.k.f(list, "it");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String contentId = ((FavIdDataItem) it.next()).getContentId();
                kotlin.jvm.internal.k.c(contentId);
                arrayList.add(contentId);
            }
            n.this.P3().i(3, arrayList);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
            return td.t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<td.t, td.t> {
        h() {
            super(1);
        }

        public final void b(td.t tVar) {
            n.this.t3();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((td.t) obj);
            return td.t.a;
        }
    }

    public void h2() {
    }

    public n(e9.c cVar, m8.j jVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(jVar, "view");
        this.a = cVar;
        this.b = jVar;
        this.c = new LinkedHashMap();
        this.d = td.h.a(f.e);
        this.e = td.h.a(new c());
        this.f = td.h.a(new b());
        this.g = td.h.a(new a());
    }

    private final cb.b G3() {
        return (cb.b) this.g.getValue();
    }

    private final cb.w H3() {
        return (cb.w) this.f.getValue();
    }

    private final n0 I3() {
        return (n0) this.e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap L3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (HashMap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k8.a P3() {
        return (k8.a) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final td.t Q3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (td.t) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Override // m8.i
    public void B(List<String> list, FavoriteList favoriteList) {
        kotlin.jvm.internal.k.f(list, "ids");
        int id = favoriteList != null ? favoriteList.getId() : -1;
        Boolean bool = this.c.get(Integer.valueOf(id));
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.k.a(bool, bool2)) {
            return;
        }
        this.b.c();
        H3().b("1", list, favoriteList);
        this.c.put(Integer.valueOf(id), bool2);
    }

    @Override // va.t
    public void B1(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.c.put(Integer.valueOf(i), Boolean.FALSE);
        this.b.d();
        this.b.v(str);
    }

    @Override // va.g0
    public void C(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.C(str);
    }

    public void F3(String str, List<String> list) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(list, "contentIds");
        this.b.c();
        cb.b.c(G3(), str, list, false, 4, null);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.g0
    public void g0(GetFavoritesResultData getFavoritesResultData) {
        this.b.d();
        this.b.g0(getFavoritesResultData);
    }

    @Override // m8.i
    public void getData() {
        if (k2.a.a.a().s()) {
            J3();
        } else {
            t3();
        }
    }

    @Override // va.t
    public void o(FavoriteList favoriteList) {
        this.c.put(Integer.valueOf(favoriteList != null ? favoriteList.getId() : -1), Boolean.FALSE);
        this.b.d();
        this.b.o(favoriteList);
    }

    @Override // va.e
    public void p(List<FavIdDataItem> list) {
        kotlin.jvm.internal.k.f(list, "favId");
        if (!list.isEmpty()) {
            Observable observableFromArray = Observable.fromArray(new List[]{list});
            final g gVar = new g();
            Observable observableCompose = observableFromArray.map(new Function() { // from class: o8.j
                public final Object apply(Object obj) {
                    return n.Q3(gVar, obj);
                }
            }).compose(v2.f.b());
            final h hVar = new h();
            observableCompose.subscribe(new Consumer() { // from class: o8.k
                public final void accept(Object obj) {
                    n.S3(hVar, obj);
                }
            });
        }
    }

    public void q0() {
        this.b.b4(false);
    }

    @Override // m8.i
    public void t3() {
        boolean zG2 = this.b.G2();
        this.b.c();
        I3().b("vodAndColumn", zG2);
    }

    @Override // va.e
    public void u(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        if (kotlin.jvm.internal.k.a(str, "portal100061")) {
            P3().e();
        }
        t3();
    }

    public void J3() {
        boolean z;
        List<Album> listL = P3().l(3);
        if (listL != null && !listL.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            t3();
            return;
        }
        Observable observableFromArray = Observable.fromArray(new List[]{listL});
        final d dVar = d.e;
        Observable observableCompose = observableFromArray.map(new Function() { // from class: o8.l
            public final Object apply(Object obj) {
                return n.L3(dVar, obj);
            }
        }).compose(v2.f.b());
        final e eVar = new e();
        observableCompose.subscribe(new Consumer() { // from class: o8.m
            public final void accept(Object obj) {
                n.O3(eVar, obj);
            }
        });
    }
}
