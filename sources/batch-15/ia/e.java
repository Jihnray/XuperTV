package ia;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends PopupWindow {
    private Context a;
    private ListView b;
    private a c;
    private ee.l<? super Integer, td.t> d;

    public static final class a extends BaseAdapter {
        private Context a;
        private ArrayList<String> b;
        private int c;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public a(Context context) {
            kotlin.jvm.internal.k.f(context, "context");
            this.a = context;
            this.b = new ArrayList<>();
        }

        public final void a(ArrayList<String> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "data");
            this.b.clear();
            this.b.addAll(arrayList);
            notifyDataSetChanged();
        }

        public final void b(int i) {
            this.c = i;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.b.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            String str = this.b.get(i);
            kotlin.jvm.internal.k.e(str, "mData[position]");
            return str;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            AutoLinearLayout autoLinearLayout = new AutoLinearLayout(this.a);
            ViewGroup.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, bd.b.j(48));
            autoLinearLayout.setGravity(16);
            autoLinearLayout.setLayoutParams(layoutParams);
            TextView textView = new TextView(this.a);
            textView.setSingleLine();
            textView.setTextColor(this.a.getResources().getColorStateList(R.color.text_dropdown_item_color));
            textView.setGravity(16);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setTextSize(0, bd.b.j(32));
            textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            textView.setText(this.b.get(i));
            ImageView imageView = new ImageView(this.a);
            imageView.setImageResource(R.drawable.sel_icon_dropdown_arrow);
            AutoLinearLayout.a aVar = new AutoLinearLayout.a(bd.b.j(20), bd.b.g(15));
            ((LinearLayout.LayoutParams) aVar).leftMargin = bd.b.j(16);
            ((LinearLayout.LayoutParams) aVar).rightMargin = bd.b.j(6);
            imageView.setLayoutParams(aVar);
            if (i == this.c) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
            autoLinearLayout.addView(imageView);
            autoLinearLayout.addView(textView);
            return autoLinearLayout;
        }
    }

    private final void b() {
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setWidth(bd.b.j(360));
        setHeight(bd.b.g(295));
        ListView listView = new ListView(this.a);
        this.b = listView;
        listView.setFocusable(true);
        AutoLinearLayout.a aVar = new AutoLinearLayout.a(-1, -1);
        ListView listView2 = this.b;
        ListView listView3 = null;
        if (listView2 == null) {
            kotlin.jvm.internal.k.u("mListView");
            listView2 = null;
        }
        listView2.setLayoutParams(aVar);
        ListView listView4 = this.b;
        if (listView4 == null) {
            kotlin.jvm.internal.k.u("mListView");
            listView4 = null;
        }
        listView4.setBackgroundResource(R.drawable.bg_dropdown_list);
        ListView listView5 = this.b;
        if (listView5 == null) {
            kotlin.jvm.internal.k.u("mListView");
            listView5 = null;
        }
        listView5.setSelector(R.drawable.sel_dropdown_item);
        ListView listView6 = this.b;
        if (listView6 == null) {
            kotlin.jvm.internal.k.u("mListView");
            listView6 = null;
        }
        listView6.setDividerHeight(0);
        ListView listView7 = this.b;
        if (listView7 == null) {
            kotlin.jvm.internal.k.u("mListView");
            listView7 = null;
        }
        setContentView(listView7);
        this.c = new a(this.a);
        ListView listView8 = this.b;
        if (listView8 == null) {
            kotlin.jvm.internal.k.u("mListView");
            listView8 = null;
        }
        a aVar2 = this.c;
        if (aVar2 == null) {
            kotlin.jvm.internal.k.u("mAdapter");
            aVar2 = null;
        }
        listView8.setAdapter((ListAdapter) aVar2);
        ListView listView9 = this.b;
        if (listView9 == null) {
            kotlin.jvm.internal.k.u("mListView");
        } else {
            listView3 = listView9;
        }
        listView3.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ia.d
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                e.c(this.a, adapterView, view, i, j);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(e eVar, AdapterView adapterView, View view, int i, long j) {
        kotlin.jvm.internal.k.f(eVar, "this$0");
        ee.l<? super Integer, td.t> lVar = eVar.d;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i));
        }
        a aVar = eVar.c;
        if (aVar == null) {
            kotlin.jvm.internal.k.u("mAdapter");
            aVar = null;
        }
        aVar.b(i);
        eVar.dismiss();
    }

    public final void d(ArrayList<String> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "data");
        a aVar = this.c;
        if (aVar == null) {
            kotlin.jvm.internal.k.u("mAdapter");
            aVar = null;
        }
        aVar.a(arrayList);
    }

    public final void e(ee.l<? super Integer, td.t> lVar) {
        kotlin.jvm.internal.k.f(lVar, "listener");
        this.d = lVar;
    }
}
