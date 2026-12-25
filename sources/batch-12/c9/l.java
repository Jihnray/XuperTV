package c9;

import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R$array;
import com.module.R$color;
import com.module.R$drawable;
import com.module.R$id;
import com.module.R$layout;
import com.zhy.autolayout.AutoRelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends RecyclerView.h<RecyclerView.f0> {
    private Context a;
    private String[] b;
    private String[] c;
    private int d;
    private int e;
    private b f;
    private a g;
    private c h;
    private final int i;
    private final int j;

    public interface a {
        void a(int i, String str, String str2);
    }

    public interface b {
        void a(View view, boolean z);
    }

    public interface c {
        boolean a(View view, int i, KeyEvent keyEvent, int i2);
    }

    public static final class d extends RecyclerView.f0 {
        private AutoRelativeLayout a;
        private TextView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            kotlin.jvm.internal.k.f(view, "itemView");
            bd.b.e(view);
            View viewFindViewById = view.findViewById(R$id.mLayoutNationTitle);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type com.zhy.autolayout.AutoRelativeLayout");
            this.a = (AutoRelativeLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.mTextNationTitle);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.b = (TextView) viewFindViewById2;
        }

        public final TextView a() {
            return this.b;
        }
    }

    public static final class e extends RecyclerView.f0 {
        private AutoRelativeLayout a;
        private ImageView b;
        private TextView c;
        private TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            kotlin.jvm.internal.k.f(view, "itemView");
            bd.b.e(view);
            View viewFindViewById = view.findViewById(R$id.mLayoutNation);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type com.zhy.autolayout.AutoRelativeLayout");
            this.a = (AutoRelativeLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.mImageSelected);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.b = (ImageView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.mTextNation);
            kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.mTextNationCode);
            kotlin.jvm.internal.k.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.d = (TextView) viewFindViewById4;
        }

        public final ImageView a() {
            return this.b;
        }

        public final AutoRelativeLayout b() {
            return this.a;
        }

        public final TextView c() {
            return this.c;
        }

        public final TextView d() {
            return this.d;
        }
    }

    public long getItemId(int i) {
        return i;
    }

    public l(Context context) {
        kotlin.jvm.internal.k.f(context, "mContext");
        this.a = context;
        String[] stringArray = context.getResources().getStringArray(R$array.nation);
        kotlin.jvm.internal.k.e(stringArray, "mContext.resources.getStringArray(R.array.nation)");
        this.b = stringArray;
        String[] stringArray2 = this.a.getResources().getStringArray(R$array.code);
        kotlin.jvm.internal.k.e(stringArray2, "mContext.resources.getStringArray(R.array.code)");
        this.c = stringArray2;
        this.d = -1;
        this.e = -1;
        this.j = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(RecyclerView.f0 f0Var, l lVar, int i, View view, boolean z) {
        kotlin.jvm.internal.k.f(f0Var, "$holder");
        kotlin.jvm.internal.k.f(lVar, "this$0");
        if (z) {
            e eVar = (e) f0Var;
            TextView textViewC = eVar.c();
            Resources resources = lVar.a.getResources();
            int i2 = R$color.color_ffffff;
            textViewC.setTextColor(resources.getColor(i2));
            eVar.d().setTextColor(lVar.a.getResources().getColor(i2));
            if (eVar.a().getVisibility() == 0) {
                eVar.a().setImageResource(R$drawable.icon_nation_selected_focus);
            }
            eVar.c().setSelected(true);
            lVar.e = i;
        } else {
            e eVar2 = (e) f0Var;
            TextView textViewC2 = eVar2.c();
            Resources resources2 = lVar.a.getResources();
            int i3 = R$color.color_333333;
            textViewC2.setTextColor(resources2.getColor(i3));
            eVar2.d().setTextColor(lVar.a.getResources().getColor(i3));
            if (eVar2.a().getVisibility() == 0) {
                eVar2.a().setImageResource(R$drawable.icon_nation_selected);
            }
            eVar2.c().setSelected(false);
        }
        b bVar = lVar.f;
        if (bVar != null) {
            kotlin.jvm.internal.k.e(view, "v");
            bVar.a(view, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(l lVar, int i, View view) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        lVar.d = i;
        lVar.notifyDataSetChanged();
        a aVar = lVar.g;
        if (aVar != null) {
            String str = lVar.b[i];
            kotlin.jvm.internal.k.e(str, "nationList[position]");
            String str2 = lVar.c[i];
            kotlin.jvm.internal.k.e(str2, "nationCodeList[position]");
            aVar.a(i, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(l lVar, int i, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        c cVar = lVar.h;
        if (cVar == null) {
            return false;
        }
        kotlin.jvm.internal.k.c(cVar);
        kotlin.jvm.internal.k.e(view, "v");
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return cVar.a(view, i2, keyEvent, i);
    }

    public final int d() {
        return this.e;
    }

    public int getItemCount() {
        return this.b.length;
    }

    public int getItemViewType(int i) {
        String str = this.b[i];
        kotlin.jvm.internal.k.e(str, "nationList[position]");
        return me.l.t(str, "#", false, 2, null) ? this.i : this.j;
    }

    public final void h(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.g = aVar;
    }

    public final void i(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "listener");
        this.f = bVar;
    }

    public final void j(c cVar) {
        kotlin.jvm.internal.k.f(cVar, "listener");
        this.h = cVar;
    }

    public void onBindViewHolder(final RecyclerView.f0 f0Var, final int i) {
        kotlin.jvm.internal.k.f(f0Var, "holder");
        if (f0Var instanceof d) {
            TextView textViewA = ((d) f0Var).a();
            String str = this.b[i];
            kotlin.jvm.internal.k.e(str, "nationList[position]");
            String strSubstring = str.substring(1);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            textViewA.setText(strSubstring);
            return;
        }
        if (f0Var instanceof e) {
            if (i == this.d) {
                ((e) f0Var).a().setVisibility(0);
            } else {
                ((e) f0Var).a().setVisibility(8);
            }
            e eVar = (e) f0Var;
            eVar.c().setText(this.b[i]);
            eVar.d().setText('+' + this.c[i]);
            eVar.b().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: c9.i
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    l.e(f0Var, this, i, view, z);
                }
            });
            eVar.b().setOnClickListener(new View.OnClickListener() { // from class: c9.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l.f(this.a, i, view);
                }
            });
            eVar.b().setOnKeyListener(new View.OnKeyListener() { // from class: c9.k
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return l.g(this.a, i, view, i2, keyEvent);
                }
            });
            if (i == this.d) {
                f0Var.itemView.requestFocus();
                ((e) f0Var).b().requestFocus();
            }
        }
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        if (i == this.i) {
            View viewInflate = LayoutInflater.from(this.a).inflate(R$layout.item_nation_title, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate, "nationView");
            return new d(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(this.a).inflate(R$layout.item_nation, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate2, "nationView");
        return new e(viewInflate2);
    }
}
