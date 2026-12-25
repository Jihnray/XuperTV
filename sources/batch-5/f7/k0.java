package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.live.R;
import com.live.bean.ReserveDate;
import com.widget.custom.adapter.BaseAdapterImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k0 extends BaseAdapter implements BaseAdapterImpl {
    private ListView a;
    private Context b;
    private ArrayList<ReserveDate> c;
    private int d;

    private final class a {
        private TextView a;
        private TextView b;

        public a() {
        }

        public final TextView a() {
            return this.a;
        }

        public final TextView b() {
            return this.b;
        }

        public final void c(TextView textView) {
            this.a = textView;
        }

        public final void d(TextView textView) {
            this.b = textView;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    public void setSecondPosition(int i8) {
    }

    public void setSelectPosition(int i8) {
    }

    public k0(Context context, ListView mListView) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(mListView, "mListView");
        this.a = mListView;
        this.b = context;
        this.c = new ArrayList<>();
        this.d = -1;
    }

    public final String a(int i8) {
        return this.c.get(i8).getYearInfo();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public String getItem(int i8) {
        return this.c.get(i8).getMonthInfo();
    }

    public final void c(List<ReserveDate> datas) {
        kotlin.jvm.internal.k.f(datas, "datas");
        this.c.clear();
        this.c.addAll(datas);
        notifyDataSetChanged();
    }

    public final void d(int i8) {
        this.d = i8;
        int firstVisiblePosition = this.a.getFirstVisiblePosition();
        View childAt = this.a.getChildAt(this.a.getSelectedItemPosition() - firstVisiblePosition);
        if (childAt != null) {
            if (this.d == -1) {
                childAt.setBackgroundResource(R.color.transparent);
            } else {
                childAt.setBackgroundResource(R.drawable.reservation_date_select);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup parent) {
        View viewInflate;
        a aVar;
        kotlin.jvm.internal.k.f(parent, "parent");
        if (view == null) {
            aVar = new a();
            viewInflate = LayoutInflater.from(this.b).inflate(R.layout.layout_reverse_date, parent, false);
            View viewFindViewById = viewInflate.findViewById(R.id.mTvDate);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            aVar.c((TextView) viewFindViewById);
            View viewFindViewById2 = viewInflate.findViewById(R.id.mTvWeekday);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            aVar.d((TextView) viewFindViewById2);
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.ReserveDateAdapter.ViewHolder");
            a aVar2 = (a) tag;
            viewInflate = view;
            aVar = aVar2;
        }
        if (m2.d.l(this.c.get(i8).getYearInfo(), "yyyy-MM-dd")) {
            TextView textViewA = aVar.a();
            kotlin.jvm.internal.k.c(textViewA);
            textViewA.setText(this.b.getResources().getString(R.string.today));
        } else {
            TextView textViewA2 = aVar.a();
            kotlin.jvm.internal.k.c(textViewA2);
            textViewA2.setText(this.c.get(i8).getMonthInfo());
        }
        TextView textViewB = aVar.b();
        kotlin.jvm.internal.k.c(textViewB);
        textViewB.setText(m2.d.d(this.c.get(i8).getYearInfo()));
        if (this.d == i8) {
            kotlin.jvm.internal.k.c(viewInflate);
            viewInflate.setBackgroundResource(R.drawable.reservation_date_select);
        } else {
            kotlin.jvm.internal.k.c(viewInflate);
            viewInflate.setBackgroundResource(R.color.transparent);
        }
        return viewInflate;
    }
}
