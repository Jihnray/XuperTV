package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.live.R;
import com.live.bean.EpgDate;
import com.widget.custom.adapter.BaseAdapterImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends BaseAdapter implements BaseAdapterImpl {
    private Context a;
    private ListView b;
    private ArrayList<EpgDate> c;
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

    public d(Context mContext, ListView mListView) {
        kotlin.jvm.internal.k.f(mContext, "mContext");
        kotlin.jvm.internal.k.f(mListView, "mListView");
        this.a = mContext;
        this.b = mListView;
        this.c = new ArrayList<>();
        this.d = -1;
    }

    public final boolean a(int i8) {
        if (i8 < 0) {
            return false;
        }
        return m2.d.l(this.c.get(i8).getYearInfo(), "yyyy-MM-dd");
    }

    public final ArrayList<EpgDate> b() {
        return this.c;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public EpgDate getItem(int i8) {
        EpgDate epgDate = this.c.get(i8);
        kotlin.jvm.internal.k.e(epgDate, "mEpgDate[position]");
        return epgDate;
    }

    public final void d(List<EpgDate> data) {
        kotlin.jvm.internal.k.f(data, "data");
        this.c.clear();
        this.c.addAll(data);
        notifyDataSetChanged();
    }

    public final void e(int i8) {
        this.d = i8;
        int firstVisiblePosition = this.b.getFirstVisiblePosition();
        View childAt = this.b.getChildAt(this.b.getSelectedItemPosition() - firstVisiblePosition);
        if (childAt != null) {
            Object tag = childAt.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.EpgDateAdapter.ViewHolder");
            a aVar = (a) tag;
            if (this.d == -1) {
                TextView textViewA = aVar.a();
                if (textViewA != null) {
                    textViewA.setTextColor(this.a.getResources().getColor(R.color.color_c4c4c4));
                }
                TextView textViewB = aVar.b();
                if (textViewB != null) {
                    textViewB.setTextColor(this.a.getResources().getColor(R.color.color_c4c4c4));
                }
                childAt.setBackgroundResource(R.color.transparent);
                return;
            }
            TextView textViewA2 = aVar.a();
            if (textViewA2 != null) {
                textViewA2.setTextColor(this.a.getResources().getColor(R.color.color_main));
            }
            TextView textViewB2 = aVar.b();
            if (textViewB2 != null) {
                textViewB2.setTextColor(this.a.getResources().getColor(R.color.color_main));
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
            viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_epg_date, parent, false);
            View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.mTvDate) : null;
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            aVar.c((TextView) viewFindViewById);
            View viewFindViewById2 = viewInflate.findViewById(R.id.mTvWeekday);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            aVar.d((TextView) viewFindViewById2);
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.EpgDateAdapter.ViewHolder");
            a aVar2 = (a) tag;
            viewInflate = view;
            aVar = aVar2;
        }
        if (m2.d.l(this.c.get(i8).getYearInfo(), "yyyy-MM-dd")) {
            TextView textViewA = aVar.a();
            kotlin.jvm.internal.k.c(textViewA);
            textViewA.setText(this.a.getResources().getString(R.string.today));
        } else {
            TextView textViewA2 = aVar.a();
            kotlin.jvm.internal.k.c(textViewA2);
            textViewA2.setText(this.c.get(i8).getMonthInfo());
        }
        TextView textViewB = aVar.b();
        kotlin.jvm.internal.k.c(textViewB);
        textViewB.setText(m2.d.d(this.c.get(i8).getYearInfo()));
        if (this.d == i8) {
            TextView textViewA3 = aVar.a();
            if (textViewA3 != null) {
                textViewA3.setTextColor(this.a.getResources().getColor(R.color.color_main));
            }
            TextView textViewB2 = aVar.b();
            if (textViewB2 != null) {
                textViewB2.setTextColor(this.a.getResources().getColor(R.color.color_main));
            }
        } else {
            TextView textViewA4 = aVar.a();
            if (textViewA4 != null) {
                textViewA4.setTextColor(this.a.getResources().getColor(R.color.color_c4c4c4));
            }
            TextView textViewB3 = aVar.b();
            if (textViewB3 != null) {
                textViewB3.setTextColor(this.a.getResources().getColor(R.color.color_c4c4c4));
            }
            viewInflate.setBackgroundResource(R.color.transparent);
        }
        return viewInflate;
    }
}
