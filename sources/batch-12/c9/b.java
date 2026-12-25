package c9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class b<T> extends BaseAdapter {
    private final int a;
    private List<T> b;
    private Context c;

    public b(int i, List<T> list) {
        kotlin.jvm.internal.k.f(list, "datas");
        this.a = i;
        this.b = list;
    }

    public abstract void b(h hVar, T t);

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public /* synthetic */ b(int i, List list, int i2, kotlin.jvm.internal.g gVar) {
        this(i, (i2 & 2) != 0 ? new ArrayList() : list);
    }

    public final void a() {
        this.b.clear();
        notifyDataSetChanged();
    }

    public final List<T> c() {
        return this.b;
    }

    public final List<T> d() {
        return this.b;
    }

    protected final Context e() {
        return this.c;
    }

    public final void f(List<T> list) {
        if (!kotlin.jvm.internal.k.a(this.b, list)) {
            this.b.clear();
            if (list != null) {
                this.b.addAll(list);
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int i) {
        return this.b.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        h hVar;
        if (this.c == null) {
            this.c = viewGroup != null ? viewGroup.getContext() : null;
        }
        if (view != null) {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.module.adapter.ListItemViewHolder");
            hVar = (h) tag;
        } else {
            Context context = this.c;
            kotlin.jvm.internal.k.c(context);
            View viewInflate = LayoutInflater.from(context).inflate(this.a, viewGroup, false);
            h hVar2 = new h(viewInflate);
            viewInflate.setTag(hVar2);
            hVar = hVar2;
        }
        hVar.d(i);
        b(hVar, this.b.get(i));
        return hVar.a();
    }
}
