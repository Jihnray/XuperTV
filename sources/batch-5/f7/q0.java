package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.R;
import com.live.bean.TabData;
import com.widget.custom.adapter.BaseAdapterImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q0 extends BaseAdapter implements BaseAdapterImpl {
    private final ee.p<View, Integer, td.t> a;
    private Context b;
    private boolean c;
    private TabData d;
    private int[] e;
    private int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f49g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f50h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51i;

    public final class a {
        private ImageView a;
        private TextView b;
        final /* synthetic */ q0 c;

        public a(q0 q0Var, View itemView) {
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.c = q0Var;
            View viewFindViewById = itemView.findViewById(R.id.mIvTab);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.a = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.mTvTab);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.b = (TextView) viewFindViewById2;
        }

        public final ImageView a() {
            return this.a;
        }

        public final TextView b() {
            return this.b;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public View getView(final int i8, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = LayoutInflater.from(this.b).inflate(R.layout.layout_tab_item, viewGroup, false);
            aVar = new a(this, view);
            view.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.TabListAdapter.TabViewHolder");
            aVar = (a) tag;
        }
        aVar.b().setText(this.e[i8]);
        if (this.c) {
            aVar.b().setVisibility(0);
        } else {
            aVar.b().setVisibility(8);
        }
        aVar.a().setImageResource(this.f[i8]);
        if (this.f50h == i8) {
            aVar.a().setImageResource(this.f49g[i8]);
        } else {
            aVar.a().setImageResource(this.f[i8]);
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: f7.p0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return q0.b(this.a, i8, view2, motionEvent);
            }
        });
        kotlin.jvm.internal.k.c(view);
        return view;
    }

    public void setSelectPosition(int i8) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q0(Context context, ee.p<? super View, ? super Integer, td.t> touchListener) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(touchListener, "touchListener");
        this.a = touchListener;
        this.b = context;
        this.c = true;
        TabData tabData = new TabData();
        this.d = tabData;
        this.e = tabData.getTitles();
        this.f = this.d.getImageNormal();
        this.f49g = this.d.getImageSelect();
        this.f50h = -1;
        this.f51i = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(q0 this$0, int i8, View v, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            this$0.setSecondPosition(i8);
            ee.p<View, Integer, td.t> pVar = this$0.a;
            kotlin.jvm.internal.k.e(v, "v");
            pVar.invoke(v, Integer.valueOf(i8));
        }
        return true;
    }

    public final void c(boolean z) {
        this.f51i = z;
    }

    public final void d(boolean z) {
        this.c = z;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.d.getTitles().length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i8) {
        return Integer.valueOf(this.d.getTitles()[i8]);
    }

    public void setSecondPosition(int i8) {
        if (!this.f51i) {
            this.f51i = true;
        } else {
            this.f50h = i8;
            notifyDataSetChanged();
        }
    }
}
