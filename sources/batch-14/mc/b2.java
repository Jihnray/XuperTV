package mc;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R$id;
import com.vod.R$layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b2 extends RecyclerView.h<b> {
    private Context a;
    private ArrayList<String> b;
    private a c;

    public interface a {
        void a(String str, int i);
    }

    public final class b extends RecyclerView.f0 {
        private TextView a;
        final /* synthetic */ b2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(b2 b2Var, View view) {
            super(view);
            kotlin.jvm.internal.k.f(view, "itemView");
            this.b = b2Var;
            bd.b.e(view);
            View viewFindViewById = view.findViewById(R$id.mTvGenre);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }

        public final TextView a() {
            return this.a;
        }
    }

    public long getItemId(int i) {
        return i;
    }

    public b2(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        this.b = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b bVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(bVar, "$holder");
        bVar.a().setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b2 b2Var, int i, View view) {
        kotlin.jvm.internal.k.f(b2Var, "this$0");
        a aVar = b2Var.c;
        if (aVar != null) {
            String str = b2Var.b.get(i);
            kotlin.jvm.internal.k.e(str, "mGenreList[position]");
            aVar.a(str, i);
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        kotlin.jvm.internal.k.f(bVar, "holder");
        bVar.a().setText(this.b.get(i));
        ((RecyclerView.f0) bVar).itemView.setOnFocusChangeListener(new z1(bVar));
        ((RecyclerView.f0) bVar).itemView.setOnClickListener(new a2(this, i));
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.a).inflate(R$layout.layout_item_vod_genre, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate, "view");
        return new b(this, viewInflate);
    }

    public final void g(ArrayList<String> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "genreList");
        this.b.clear();
        this.b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        if (this.b.size() < 5) {
            return this.b.size();
        }
        return 5;
    }

    public final void h(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.c = aVar;
    }
}
