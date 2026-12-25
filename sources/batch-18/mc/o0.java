package mc;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o0 extends RecyclerView.h<y0> {
    private Context a;
    private ee.a<Boolean> b;
    private String c;
    private RecyclerView d;
    private ArrayList<nc.d> e;

    public long getItemId(int i) {
        return i;
    }

    public o0(Context context, ee.a<Boolean> aVar) {
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(aVar, "mPressUpListener");
        this.a = context;
        this.b = aVar;
        setHasStableIds(true);
        this.c = "";
        this.e = new ArrayList<>();
    }

    public final void a(ArrayList<nc.d> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "beans");
        this.e.addAll(arrayList);
        int i = 0;
        for (Object obj : this.e) {
            int i2 = i + 1;
            if (i < 0) {
                ud.l.l();
            }
            nc.d dVar = (nc.d) obj;
            dVar.h(i);
            notifyItemChanged(dVar.d());
            i = i2;
        }
    }

    public final String b() {
        return this.c;
    }

    public final Context c() {
        return this.a;
    }

    public final ee.a<Boolean> d() {
        return this.b;
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public void onBindViewHolder(y0 y0Var, int i) {
        kotlin.jvm.internal.k.f(y0Var, "holder");
        Context context = this.a;
        nc.d dVar = this.e.get(i);
        kotlin.jvm.internal.k.e(dVar, "mDatas[position]");
        y0Var.a(this, context, dVar, i, this.d);
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public y0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        if (i == nc.e.c()) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_recommend4, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate, "inflater.inflate(R.layou…ecommend4, parent, false)");
            return new t0(viewInflate);
        }
        if (i == nc.e.d()) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.item_recommend5, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate2, "inflater.inflate(R.layou…ecommend5, parent, false)");
            return new v0(viewInflate2);
        }
        if (i == nc.e.e()) {
            View viewInflate3 = layoutInflaterFrom.inflate(R.layout.item_recommend6, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate3, "inflater.inflate(R.layou…ecommend6, parent, false)");
            return new x0(viewInflate3);
        }
        if (i == nc.e.b()) {
            View viewInflate4 = layoutInflaterFrom.inflate(R.layout.item_column_person_list, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate4, "inflater.inflate(R.layou…rson_list, parent, false)");
            return new p0(viewInflate4);
        }
        if (i == nc.e.a()) {
            View viewInflate5 = layoutInflaterFrom.inflate(R.layout.item_column_horizon_list, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate5, "inflater.inflate(R.layou…izon_list, parent, false)");
            return new z0(viewInflate5);
        }
        View viewInflate6 = layoutInflaterFrom.inflate(R.layout.item_column_vertical_list, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate6, "inflater.inflate(R.layou…ical_list, parent, false)");
        return new t1(viewInflate6);
    }

    public final void g(nc.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "homeVodExtra");
        int size = this.e.size();
        int iD = dVar.d();
        if (size > 0) {
            int i = 0;
            if (iD >= 0 && iD < size) {
                this.e.remove(iD);
                for (Object obj : this.e) {
                    int i2 = i + 1;
                    if (i < 0) {
                        ud.l.l();
                    }
                    ((nc.d) obj).h(i);
                    i = i2;
                }
                notifyDataSetChanged();
            }
        }
    }

    public int getItemCount() {
        return this.e.size();
    }

    public int getItemViewType(int i) {
        return this.e.get(i).c();
    }

    public final void h(String str) {
        kotlin.jvm.internal.k.f(str, "concreteColumnCode");
        this.c = str;
    }

    public final void i(ArrayList<nc.d> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "beans");
        this.e.clear();
        this.e.addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void j(nc.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "homeVodExtra");
        dVar.i(false);
        notifyItemChanged(dVar.d());
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.d = recyclerView;
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.d = null;
    }
}
