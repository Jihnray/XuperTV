package c9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c<T> extends RecyclerView.h<g> {
    private final int a;
    private List<T> b;
    public Context c;
    private boolean d;

    public c(int i, List<T> list) {
        kotlin.jvm.internal.k.f(list, "datas");
        this.a = i;
        this.b = list;
        this.d = true;
    }

    protected abstract void e(g gVar, T t);

    public final void a(T t) {
        this.b.add(t);
        notifyDataSetChanged();
    }

    public final void d() {
        this.b.clear();
        notifyDataSetChanged();
    }

    public final List<T> f() {
        return this.b;
    }

    public final List<T> g() {
        return this.b;
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final Context h() {
        Context context = this.c;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.k.u("mContext");
        return null;
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void onBindViewHolder(g gVar, int i) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        if (i < 0 || i >= getItemCount()) {
            return;
        }
        e(gVar, this.b.get(i));
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public g onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.k.e(context, "parent.context");
        m(context);
        View viewInflate = LayoutInflater.from(h()).inflate(this.a, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate, "from(mContext).inflate(layoutId,parent,false)");
        return new g(viewInflate, this.d);
    }

    public final void k(T t) {
        this.b.remove(t);
        notifyDataSetChanged();
    }

    public final void l(List<T> list) {
        this.b.clear();
        if (list != null) {
            this.b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void m(Context context) {
        kotlin.jvm.internal.k.f(context, "<set-?>");
        this.c = context;
    }

    public final void n(List<T> list) {
        if (kotlin.jvm.internal.k.a(this.b, list) || list == null) {
            return;
        }
        this.b = list;
        notifyDataSetChanged();
    }

    public final void o(boolean z) {
        this.d = z;
    }

    public /* synthetic */ c(int i, List list, int i2, kotlin.jvm.internal.g gVar) {
        this(i, (i2 & 2) != 0 ? new ArrayList() : list);
    }

    public final void b(List<T> list) {
        if (wa.b.d(list)) {
            return;
        }
        List<T> list2 = this.b;
        kotlin.jvm.internal.k.c(list);
        list2.addAll(list);
        notifyItemRangeInserted(this.b.size() - list.size(), this.b.size());
    }

    public final void c(int i, List<T> list) {
        if (!wa.b.d(list) && i >= 0 && i <= this.b.size()) {
            List<T> list2 = this.b;
            kotlin.jvm.internal.k.c(list);
            list2.addAll(0, list);
            notifyItemRangeInserted(i, list.size());
        }
    }

    public long getItemId(int i) {
        if (hasStableIds()) {
            return i;
        }
        return super.getItemId(i);
    }
}
