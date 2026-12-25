package z7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.main.R;
import core.request.result.AssetList;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import me.jessyan.autosize.utils.AutoSizeUtils;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends RecyclerView.h<k> {
    private ee.a<Boolean> a;
    private List<ChildColumn> b;
    private final String c;
    private Context d;
    private final int e;
    private final int f;
    private List<Channel> g;
    private HashMap<Integer, List<AssetList>> h;
    private View i;
    private boolean j;
    private RecyclerView k;
    private final td.f l;

    /* JADX INFO: renamed from: z7.a$a, reason: collision with other inner class name */
    static final class C0001a extends l implements ee.a<List<Drawable>> {
        C0001a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Drawable> invoke() {
            Resources resources;
            Resources resources2;
            Resources resources3;
            Resources resources4;
            Drawable[] drawableArr = new Drawable[4];
            Context context = a.this.d;
            Drawable drawable = null;
            drawableArr[0] = (context == null || (resources4 = context.getResources()) == null) ? null : resources4.getDrawable(R.mipmap.icon_free_live);
            Context context2 = a.this.d;
            drawableArr[1] = (context2 == null || (resources3 = context2.getResources()) == null) ? null : resources3.getDrawable(R.mipmap.icon_free_movie);
            Context context3 = a.this.d;
            drawableArr[2] = (context3 == null || (resources2 = context3.getResources()) == null) ? null : resources2.getDrawable(R.mipmap.icon_free_tv);
            Context context4 = a.this.d;
            if (context4 != null && (resources = context4.getResources()) != null) {
                drawable = resources.getDrawable(R.mipmap.icon_free_kids);
            }
            drawableArr[3] = drawable;
            return ud.j.i(drawableArr);
        }
    }

    static final class b extends l implements ee.l<View, t> {
        final /* synthetic */ k f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar) {
            super(1);
            this.f = kVar;
        }

        public final void b(View view) {
            kotlin.jvm.internal.k.f(view, "it");
            a.this.i = view;
            RecyclerView recyclerView = a.this.k;
            boolean z = false;
            int childAdapterPosition = recyclerView != null ? recyclerView.getChildAdapterPosition(((RecyclerView.f0) this.f).itemView) : 0;
            View view2 = a.this.i;
            ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
            RecyclerView.q qVar = layoutParams instanceof RecyclerView.q ? (RecyclerView.q) layoutParams : null;
            int iA = qVar != null ? qVar.a() : 0;
            a aVar = a.this;
            if (childAdapterPosition == 0 && iA < 6) {
                z = true;
            }
            aVar.j = z;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((View) obj);
            return t.a;
        }
    }

    static final class c extends l implements ee.l<View, t> {
        final /* synthetic */ k f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k kVar) {
            super(1);
            this.f = kVar;
        }

        public final void b(View view) {
            kotlin.jvm.internal.k.f(view, "it");
            a.this.i = view;
            RecyclerView recyclerView = a.this.k;
            boolean z = false;
            int childAdapterPosition = recyclerView != null ? recyclerView.getChildAdapterPosition(((RecyclerView.f0) this.f).itemView) : 0;
            View view2 = a.this.i;
            ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
            RecyclerView.q qVar = layoutParams instanceof RecyclerView.q ? (RecyclerView.q) layoutParams : null;
            int iA = qVar != null ? qVar.a() : 0;
            a aVar = a.this;
            if (childAdapterPosition == 0 && iA < 9) {
                z = true;
            }
            aVar.j = z;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((View) obj);
            return t.a;
        }
    }

    public a(ee.a<Boolean> aVar, List<ChildColumn> list) {
        kotlin.jvm.internal.k.f(aVar, "mPressUpListener");
        kotlin.jvm.internal.k.f(list, "datas");
        this.a = aVar;
        this.b = list;
        this.c = "FreeAreaAdapter";
        this.f = 1;
        this.g = new ArrayList();
        this.h = new HashMap<>();
        this.j = true;
        this.l = td.g.a(new C0001a());
    }

    private final List<Drawable> f() {
        return (List) this.l.getValue();
    }

    private final boolean i() {
        return this.g.size() > 0;
    }

    public final boolean g() {
        return this.b.size() > 0 && this.g.size() > 0 && this.h.size() > 0;
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final boolean h() {
        View view = this.i;
        if (view != null) {
            return view.hasFocus();
        }
        return false;
    }

    public final boolean j() {
        return this.j;
    }

    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public void onBindViewHolder(k kVar, int i) {
        kotlin.jvm.internal.k.f(kVar, "holder");
        ChildColumn childColumn = this.b.get(i);
        kVar.c().setText(m2.i.c(childColumn.getName(), childColumn.getAlias()));
        kVar.a().setImageDrawable(f().get(i));
        int itemViewType = kVar.getItemViewType();
        boolean z = true;
        if (itemViewType == this.e) {
            e eVar = new e(this.a);
            eVar.o(false);
            eVar.x(new b(kVar));
            eVar.w(childColumn.getId());
            eVar.l(this.g);
            ViewGroup.LayoutParams layoutParams = kVar.b().getLayoutParams();
            int itemCount = eVar.getItemCount() / 6;
            if (eVar.getItemCount() % 6 != 0) {
                itemCount++;
            }
            layoutParams.height = (AutoSizeUtils.dp2px(this.d, 173.0f) * itemCount) + ((itemCount - 1) * 10) + AutoSizeUtils.dp2px(this.d, 27.0f);
            kVar.b().setLayoutParams(layoutParams);
            kVar.b().setAdapter(eVar);
            List<Channel> list = this.g;
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            if (z) {
                kVar.b().setVisibility(8);
                return;
            } else {
                kVar.b().setVisibility(0);
                return;
            }
        }
        if (itemViewType == this.f) {
            String strC = m2.i.c(childColumn.getAlias(), childColumn.getName());
            kotlin.jvm.internal.k.e(strC, "getTitleByLang(childColu….alias, childColumn.name)");
            Integer parentId = childColumn.getParentId();
            i iVar = new i(strC, parentId != null ? parentId.intValue() : -1, this.a);
            iVar.o(false);
            iVar.E(new c(kVar));
            kVar.b().setFocusScrollStrategy(1);
            iVar.D(childColumn.getId());
            iVar.C(childColumn.getCode());
            String alias = childColumn.getAlias();
            if (alias == null) {
                alias = "";
            }
            iVar.B(alias);
            List<AssetList> list2 = this.h.get(Integer.valueOf(childColumn.getId()));
            kVar.b().setAdapter(iVar);
            iVar.l(list2);
            i2.b.b(this.c, "col: " + childColumn.getId() + " and size: " + (list2 != null ? list2.size() : 0), new Object[0]);
            if (list2 != null && !list2.isEmpty()) {
                z = false;
            }
            if (z) {
                kVar.b().setVisibility(8);
            } else {
                kVar.b().setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public k onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        this.d = context;
        if (i == this.e) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_free_live_area_outer, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate, "view");
            return new k(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.item_free_vod_area_outer, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate2, "view");
        return new k(viewInflate2);
    }

    public final void m(List<ChildColumn> list, List<Channel> list2, HashMap<Integer, List<AssetList>> map) {
        kotlin.jvm.internal.k.f(list, "freeColumnList");
        kotlin.jvm.internal.k.f(list2, "freeChannelList");
        kotlin.jvm.internal.k.f(map, "freeAssetMap");
        this.b = list;
        this.g = list2;
        this.h = map;
        notifyDataSetChanged();
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.k = recyclerView;
    }

    public int getItemViewType(int i) {
        if (i() && i == 0) {
            return this.e;
        }
        return this.f;
    }

    public /* synthetic */ a(ee.a aVar, List list, int i, kotlin.jvm.internal.g gVar) {
        this(aVar, (i & 2) != 0 ? new ArrayList() : list);
    }
}
