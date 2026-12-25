package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R$color;
import com.live.R$id;
import com.live.R$layout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j0 extends RecyclerView.h<b> {
    private Context a;
    private List<String> b;
    private a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f589e;

    public interface a {
        void a(int i);
    }

    public static final class b extends RecyclerView.f0 {
        private TextView a;
        private ImageView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            kotlin.jvm.internal.k.f(view, "itemView");
            bd.b.e(view);
            View viewFindViewById = view.findViewById(R$id.mSubTitleText);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.mChooseImg);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.b = (ImageView) viewFindViewById2;
        }

        public final ImageView a() {
            return this.b;
        }

        public final TextView b() {
            return this.a;
        }
    }

    public long getItemId(int i) {
        return i;
    }

    public j0(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        this.b = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(j0 j0Var, int i, View view) {
        kotlin.jvm.internal.k.f(j0Var, "this$0");
        if (j0Var.f588d != i) {
            a aVar = j0Var.c;
            if (aVar != null) {
                aVar.a(i);
            }
            j0Var.h(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b bVar, j0 j0Var, int i, View view, boolean z) {
        kotlin.jvm.internal.k.f(bVar, "$holder");
        kotlin.jvm.internal.k.f(j0Var, "this$0");
        bVar.b().setSelected(z);
        j0Var.getClass();
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        kotlin.jvm.internal.k.f(bVar, "holder");
        String str = this.b.get(i);
        if (kotlin.jvm.internal.k.a(str, "UHD")) {
            bVar.b().setTextColor(this.a.getResources().getColor(R$color.color_ff9500));
        } else {
            bVar.b().setTextColor(this.a.getResources().getColor(R$color.color_f5f5f5));
        }
        bVar.b().setText(str);
        bVar.a().setVisibility(this.f588d == i ? 0 : 8);
        ((RecyclerView.f0) bVar).itemView.setOnClickListener(new h0(this, i));
        ((RecyclerView.f0) bVar).itemView.setOnFocusChangeListener(new i0(bVar, this, i));
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.a).inflate(R$layout.layout_item_pop_vertical, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate, "view");
        return new b(viewInflate);
    }

    public final void g(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.c = aVar;
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final void h(int i) {
        this.f588d = i;
        this.f589e = 0;
        notifyDataSetChanged();
    }

    public final void i(List<String> list) {
        kotlin.jvm.internal.k.f(list, "data");
        this.b = list;
        notifyDataSetChanged();
    }
}
