package c9;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R$id;
import com.module.R$layout;
import com.module.bean.TabBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y extends RecyclerView.h<b> {
    private Context a;
    private final ArrayList<TabBean> b;
    private a c;
    private boolean d;
    private int e;
    private boolean f;

    public interface a {
        void a(int i);

        void b(int i, boolean z);
    }

    public final class b extends RecyclerView.f0 {
        private FrameLayout a;
        private FrameLayout b;
        private TextView c;
        private ImageView d;
        final /* synthetic */ y e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(y yVar, View view) {
            super(view);
            kotlin.jvm.internal.k.f(view, "itemView");
            this.e = yVar;
            View viewFindViewById = view.findViewById(R$id.mRlTabItem);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.a = (FrameLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.mRlTitle);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.b = (FrameLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.mTextTitle);
            kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.mIvTitle);
            kotlin.jvm.internal.k.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.d = (ImageView) viewFindViewById4;
        }

        public final ImageView a() {
            return this.d;
        }

        public final TextView b() {
            return this.c;
        }
    }

    public y(Context context) {
        kotlin.jvm.internal.k.f(context, "mContext");
        this.a = context;
        this.b = new ArrayList<>();
    }

    private final boolean e(b bVar, String str) {
        ia.f fVarD = ca.l.a.d(this.a, str);
        if (fVarD == null) {
            bVar.a().setVisibility(8);
            this.f = false;
            return false;
        }
        bVar.a().setVisibility(0);
        bVar.a().setImageDrawable(fVarD);
        this.f = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(y yVar, int i, b bVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(yVar, "this$0");
        kotlin.jvm.internal.k.f(bVar, "$holder");
        a aVar = yVar.c;
        if (aVar != null) {
            aVar.b(i, z);
        }
        boolean z2 = false;
        if (z) {
            yVar.d = false;
            yVar.e = i;
            view.setSelected(false);
            return;
        }
        if (yVar.d && yVar.e == i) {
            z2 = true;
        }
        view.setSelected(z2);
        if (bVar.a().getVisibility() == 0) {
            bVar.a().setSelected(view.isSelected());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(y yVar, int i, View view) {
        kotlin.jvm.internal.k.f(yVar, "this$0");
        a aVar = yVar.c;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public final boolean d() {
        return this.f;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public void onBindViewHolder(final b bVar, final int i) {
        kotlin.jvm.internal.k.f(bVar, "holder");
        TabBean tabBean = this.b.get(i);
        kotlin.jvm.internal.k.e(tabBean, "mTabTitles[position]");
        TabBean tabBean2 = tabBean;
        bVar.b().setText(tabBean2.getTitleStr());
        boolean z = false;
        if (!e(bVar, tabBean2.getTitleStr())) {
            if (tabBean2.getDefaultIconResId() != -1) {
                bVar.a().setVisibility(0);
                bVar.a().setImageDrawable(null);
                bVar.a().setImageResource(tabBean2.getDefaultIconResId());
            } else {
                bVar.a().setVisibility(8);
            }
        }
        View view = ((RecyclerView.f0) bVar).itemView;
        if (this.d && this.e == i) {
            z = true;
        }
        view.setSelected(z);
        ((RecyclerView.f0) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: c9.v
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z2) {
                y.g(this.a, i, bVar, view2, z2);
            }
        });
        if (i == getItemCount() - 1) {
            ((RecyclerView.f0) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: c9.w
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i2, KeyEvent keyEvent) {
                    return y.h(view2, i2, keyEvent);
                }
            });
        } else {
            ((RecyclerView.f0) bVar).itemView.setOnKeyListener(null);
        }
        ((RecyclerView.f0) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: c9.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                y.i(this.a, i, view2);
            }
        });
    }

    public int getItemCount() {
        return this.b.size();
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.a).inflate(R$layout.item_tab_recyclerview, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate, "from(mContext).inflate(R…yclerview, parent, false)");
        return new b(this, viewInflate);
    }

    public final void k(ArrayList<TabBean> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "list");
        this.b.clear();
        this.b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void l(int i) {
        this.e = i;
        notifyDataSetChanged();
    }

    public final void m(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.c = aVar;
    }

    public final void n(boolean z) {
        this.d = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i == 22) {
            return true;
        }
        return false;
    }
}
