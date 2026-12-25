package t9;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import ee.p;
import java.util.ArrayList;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends RecyclerView.h<v9.b> {
    private ArrayList<u9.b> a;
    private Context b;
    private p<? super Integer, ? super Integer, t> c;
    private int d;

    static final class a extends kotlin.jvm.internal.l implements p<Integer, Integer, t> {
        a() {
            super(2);
        }

        public final void b(int i, int i2) {
            p pVar = d.this.c;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i), Integer.valueOf(i2));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), ((Number) obj2).intValue());
            return t.a;
        }
    }

    public long getItemId(int i) {
        return i;
    }

    public d(ArrayList<u9.b> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "mDataList");
        this.a = arrayList;
        this.d = 1;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void onBindViewHolder(v9.b bVar, int i) {
        kotlin.jvm.internal.k.f(bVar, "holder");
        u9.b bVar2 = this.a.get(i);
        kotlin.jvm.internal.k.e(bVar2, "mDataList[position]");
        bVar.b(bVar2);
        bVar.c(new a());
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public v9.b onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.k.e(context, "parent.context");
        this.b = context;
        return w9.a.a.a(viewGroup, i, this.d);
    }

    public final void d(p<? super Integer, ? super Integer, t> pVar) {
        kotlin.jvm.internal.k.f(pVar, "listener");
        this.c = pVar;
    }

    public final void e(int i) {
        this.d = i;
    }

    public int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int i) {
        return this.a.get(i).getType();
    }
}
