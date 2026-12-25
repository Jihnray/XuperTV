package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R$drawable;
import com.live.R$id;
import com.live.R$layout;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g0 extends RecyclerView.h<b> {
    private Context a;
    private List<String> b;
    private a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f587e;

    public interface a {
        void a(int i, String str);
    }

    public static final class b extends RecyclerView.f0 {
        private AutoLinearLayout a;
        private ImageView b;
        private TextView c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            kotlin.jvm.internal.k.f(view, "itemView");
            bd.b.e(view);
            View viewFindViewById = view.findViewById(R$id.mLlPipSwitch);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type com.zhy.autolayout.AutoLinearLayout");
            this.a = (AutoLinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.mIvPipSwitch);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.b = (ImageView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.mTextPipOperate);
            kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.c = (TextView) viewFindViewById3;
        }

        public final ImageView a() {
            return this.b;
        }

        public final AutoLinearLayout b() {
            return this.a;
        }

        public final TextView c() {
            return this.c;
        }
    }

    public long getItemId(int i) {
        return i;
    }

    public g0(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        this.b = new ArrayList();
        this.f587e = "PopPipAdapter";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(g0 g0Var, int i, b bVar, String str, View view) {
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        kotlin.jvm.internal.k.f(bVar, "$holder");
        kotlin.jvm.internal.k.f(str, "$language");
        if (i != 0) {
            a aVar = g0Var.c;
            if (aVar != null) {
                aVar.a(i, str);
                return;
            }
            return;
        }
        if (k9.a.a.c()) {
            bVar.a().setImageResource(R$drawable.live_info_pip_off);
            a aVar2 = g0Var.c;
            if (aVar2 != null) {
                aVar2.a(i, "Off");
                return;
            }
            return;
        }
        bVar.a().setImageResource(R$drawable.live_info_pip_on);
        a aVar3 = g0Var.c;
        if (aVar3 != null) {
            aVar3.a(i, "On");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b bVar, g0 g0Var, int i, View view, boolean z) {
        kotlin.jvm.internal.k.f(bVar, "$holder");
        kotlin.jvm.internal.k.f(g0Var, "this$0");
        bVar.c().setSelected(z);
        g0Var.getClass();
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        kotlin.jvm.internal.k.f(bVar, "holder");
        String str = this.b.get(i);
        if (kotlin.jvm.internal.k.a(str, "Off")) {
            bVar.b().setVisibility(0);
            bVar.c().setVisibility(8);
        } else {
            bVar.b().setVisibility(8);
            bVar.c().setVisibility(0);
            bVar.c().setText(str);
        }
        ((RecyclerView.f0) bVar).itemView.setOnClickListener(new e0(this, i, bVar, str));
        ((RecyclerView.f0) bVar).itemView.setOnFocusChangeListener(new f0(bVar, this, i));
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.a).inflate(R$layout.layout_item_pop_pip, viewGroup, false);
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
        this.f586d = i;
    }

    public final void i(List<String> list) {
        kotlin.jvm.internal.k.f(list, "data");
        this.b = list;
        notifyDataSetChanged();
    }
}
