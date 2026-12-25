package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.R;
import com.module.view.FixGifImageView;
import com.widget.custom.adapter.BaseAdapterImpl;
import core.request.result.ChildColumn;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends BaseAdapter implements BaseAdapterImpl {
    private Context a;
    private boolean b;
    private ArrayList<ChildColumn> c;
    private int d;
    private HashMap<Integer, ia.f> e;

    /* JADX INFO: renamed from: f7.a$a, reason: collision with other inner class name */
    public final class C0001a {
        private RelativeLayout a;
        private TextView b;
        private FixGifImageView c;
        private ImageView d;
        final /* synthetic */ a e;

        public C0001a(a aVar, View itemView) {
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.e = aVar;
            View viewFindViewById = itemView.findViewById(R.id.mRlCategoryItem);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
            this.a = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.mTvCategoryName);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.mIvDrawable);
            kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type com.module.view.FixGifImageView");
            this.c = (FixGifImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.mIvLock);
            kotlin.jvm.internal.k.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.d = (ImageView) viewFindViewById4;
        }

        public final FixGifImageView a() {
            return this.c;
        }

        public final ImageView b() {
            return this.d;
        }

        public final RelativeLayout c() {
            return this.a;
        }

        public final TextView d() {
            return this.b;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b */
    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        C0001a c0001a;
        boolean z;
        if (view == null) {
            view = LayoutInflater.from(this.a).inflate(R.layout.layout_tab_category_item, viewGroup, false);
            c0001a = new C0001a(this, view);
            view.setTag(c0001a);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.CategoryAdapter.CategoryViewHolder");
            c0001a = (C0001a) tag;
        }
        ChildColumn childColumn = this.c.get(i8);
        kotlin.jvm.internal.k.e(childColumn, "childColumnList[position]");
        ChildColumn childColumn2 = childColumn;
        if (this.b) {
            c0001a.c().setVisibility(0);
        } else {
            c0001a.c().setVisibility(8);
        }
        HashMap<Integer, ia.f> map = this.e;
        if (map != null) {
            z = map.containsKey(Integer.valueOf(childColumn2.getId()));
        }
        if (z) {
            c0001a.a().setVisibility(0);
            c0001a.d().setVisibility(8);
            FixGifImageView fixGifImageViewA = c0001a.a();
            HashMap<Integer, ia.f> map2 = this.e;
            kotlin.jvm.internal.k.c(map2);
            fixGifImageViewA.setImageDrawable(map2.get(Integer.valueOf(childColumn2.getId())));
        } else {
            c0001a.a().setVisibility(8);
            c0001a.d().setVisibility(0);
            c0001a.d().setText(q7.a.b(childColumn2));
        }
        if (kotlin.jvm.internal.k.a(childColumn2.getRestricted(), "1")) {
            c0001a.b().setVisibility(0);
        } else {
            c0001a.b().setVisibility(4);
        }
        kotlin.jvm.internal.k.c(view);
        return view;
    }

    public void setSecondPosition(int i8) {
    }

    public void setSelectPosition(int i8) {
    }

    public a(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        this.b = true;
        this.c = new ArrayList<>();
        this.d = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public ChildColumn getItem(int i8) {
        ChildColumn childColumn = this.c.get(i8);
        kotlin.jvm.internal.k.e(childColumn, "childColumnList[position]");
        return childColumn;
    }

    public final void b(ArrayList<ChildColumn> liveColumnList) {
        kotlin.jvm.internal.k.f(liveColumnList, "liveColumnList");
        this.c.clear();
        this.c.addAll(liveColumnList);
        this.c.remove(0);
        notifyDataSetChanged();
    }

    public final void c(HashMap<Integer, ia.f> map) {
        kotlin.jvm.internal.k.f(map, "map");
        this.e = map;
        notifyDataSetChanged();
    }

    public final void d(boolean z) {
        this.b = z;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }
}
