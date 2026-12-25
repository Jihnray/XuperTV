package mc;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import core.request.result.AssetList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z extends RecyclerView.h<y> {
    private Context a;
    private ee.l<? super KeyEvent, Boolean> b;
    private boolean c;
    private String d;
    private int e;
    private String f;
    private int g;
    private String h;
    private final ca.b i;
    private ArrayList<AssetList> j;

    public z(Context context, ee.l<? super KeyEvent, Boolean> lVar) {
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(lVar, "mPressUpListener");
        this.a = context;
        this.b = lVar;
        this.d = "";
        this.f = "";
        this.h = "";
        this.i = new ca.b();
        this.j = new ArrayList<>();
    }

    public final String a() {
        return this.d;
    }

    public final ca.b b() {
        return this.i;
    }

    public final String c() {
        return this.f;
    }

    public final int d() {
        return this.e;
    }

    public final String e() {
        return this.h;
    }

    public final int f() {
        return this.g;
    }

    public final ee.l<KeyEvent, Boolean> g() {
        return this.b;
    }

    public int getItemCount() {
        if (this.c) {
            return 10;
        }
        if (this.j.size() <= 10) {
            return this.j.size() + 1;
        }
        return 11;
    }

    public int getItemViewType(int i) {
        return (!this.c && i + 1 == getItemCount()) ? 1 : 0;
    }

    public final boolean h() {
        return this.c;
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void onBindViewHolder(y yVar, int i) {
        kotlin.jvm.internal.k.f(yVar, "holder");
        yVar.a(this, this.a, this.j, i);
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public y onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_column_vertical, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate, "inflater.inflate(R.layou…_vertical, parent, false)");
            return new e0(viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.item_asset_vertical_more, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate2, "inflater.inflate(R.layou…ical_more, parent, false)");
        return new i0(viewInflate2);
    }

    public final void k(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.d = str;
    }

    public final void l(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.f = str;
    }

    public final void m(int i) {
        this.e = i;
    }

    public final void n(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.h = str;
    }

    public final void o(int i) {
        this.g = i;
    }

    public final void p(boolean z) {
        this.c = z;
    }

    public final void q(List<AssetList> list) {
        if (wa.b.d(list)) {
            return;
        }
        this.j.clear();
        ArrayList<AssetList> arrayList = this.j;
        kotlin.jvm.internal.k.c(list);
        arrayList.addAll(list);
        notifyDataSetChanged();
    }
}
