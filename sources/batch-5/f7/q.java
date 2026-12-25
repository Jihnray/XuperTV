package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.live.R;
import com.live.bean.MatchDate;
import com.widget.custom.adapter.BaseAdapterImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q extends BaseAdapter implements BaseAdapterImpl {
    private Context a;
    private ListView b;
    private ArrayList<MatchDate> c;
    private int d;
    private String[] e;

    private final class a {
        private TextView a;
        private TextView b;

        public a() {
        }

        public final TextView a() {
            return this.b;
        }

        public final TextView b() {
            return this.a;
        }

        public final void c(TextView textView) {
            this.b = textView;
        }

        public final void d(TextView textView) {
            this.a = textView;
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

    public q(Context mContext, ListView mListView) {
        kotlin.jvm.internal.k.f(mContext, "mContext");
        kotlin.jvm.internal.k.f(mListView, "mListView");
        this.a = mContext;
        this.b = mListView;
        this.c = new ArrayList<>();
        this.d = -1;
        this.e = new String[]{this.a.getResources().getString(R.string.sun), this.a.getResources().getString(R.string.mon), this.a.getResources().getString(R.string.tue), this.a.getResources().getString(R.string.wed), this.a.getResources().getString(R.string.thu), this.a.getResources().getString(R.string.fri), this.a.getResources().getString(R.string.sat)};
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public MatchDate getItem(int i8) {
        MatchDate matchDate = this.c.get(i8);
        kotlin.jvm.internal.k.e(matchDate, "mMatchDate[position]");
        return matchDate;
    }

    public final ArrayList<MatchDate> b() {
        return this.c;
    }

    public final void c(List<MatchDate> data) {
        kotlin.jvm.internal.k.f(data, "data");
        this.c.clear();
        this.c.addAll(data);
        notifyDataSetChanged();
    }

    public final void d(int i8) {
        this.d = i8;
        int firstVisiblePosition = this.b.getFirstVisiblePosition();
        View childAt = this.b.getChildAt(this.b.getSelectedItemPosition() - firstVisiblePosition);
        if (childAt != null) {
            Object tag = childAt.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.MatchDateAdapter.ViewHolder");
            a aVar = (a) tag;
            if (this.d == -1) {
                TextView textViewA = aVar.a();
                if (textViewA != null) {
                    textViewA.setTextColor(this.a.getResources().getColor(R.color.color_font_main));
                }
                TextView textViewB = aVar.b();
                if (textViewB != null) {
                    textViewB.setTextColor(this.a.getResources().getColor(R.color.color_font_main));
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
            viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_match_date, parent, false);
            bd.b.e(viewInflate);
            View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.mTvDate) : null;
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            aVar.c((TextView) viewFindViewById);
            View viewFindViewById2 = viewInflate != null ? viewInflate.findViewById(R.id.mTvWeekday) : null;
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            aVar.d((TextView) viewFindViewById2);
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.MatchDateAdapter.ViewHolder");
            a aVar2 = (a) tag;
            viewInflate = view;
            aVar = aVar2;
        }
        if (m2.d.l(this.c.get(i8).getYearInfo(), "yyyy-MM-dd")) {
            TextView textViewB = aVar.b();
            kotlin.jvm.internal.k.c(textViewB);
            textViewB.setText(this.a.getResources().getString(R.string.today));
        } else {
            TextView textViewB2 = aVar.b();
            kotlin.jvm.internal.k.c(textViewB2);
            textViewB2.setText(m2.d.e(this.c.get(i8).getYearInfo(), this.e));
        }
        TextView textViewA = aVar.a();
        kotlin.jvm.internal.k.c(textViewA);
        StringBuilder sb = new StringBuilder();
        String strSubstring = this.c.get(i8).getMonthInfo().substring(3);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        sb.append('/');
        String strSubstring2 = this.c.get(i8).getMonthInfo().substring(0, 2);
        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring2);
        textViewA.setText(sb.toString());
        if (this.d == i8) {
            TextView textViewA2 = aVar.a();
            if (textViewA2 != null) {
                textViewA2.setTextColor(this.a.getResources().getColor(R.color.color_main));
            }
            TextView textViewB3 = aVar.b();
            if (textViewB3 != null) {
                textViewB3.setTextColor(this.a.getResources().getColor(R.color.color_main));
            }
        } else {
            TextView textViewA3 = aVar.a();
            if (textViewA3 != null) {
                textViewA3.setTextColor(this.a.getResources().getColor(R.color.color_c4c4c4));
            }
            TextView textViewB4 = aVar.b();
            if (textViewB4 != null) {
                textViewB4.setTextColor(this.a.getResources().getColor(R.color.color_c4c4c4));
            }
            viewInflate.setBackgroundResource(R.color.transparent);
        }
        return viewInflate;
    }
}
