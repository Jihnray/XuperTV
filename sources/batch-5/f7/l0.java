package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.R;
import com.live.db.ReservationList;
import com.widget.custom.adapter.BaseAdapterImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l0 extends BaseAdapter implements BaseAdapterImpl {
    private final Context a;
    private final ArrayList<ReservationList> b;

    private final class a {
        private TextView a;
        private TextView b;
        private ImageView c;

        public a() {
        }

        public final ImageView a() {
            return this.c;
        }

        public final TextView b() {
            return this.a;
        }

        public final TextView c() {
            return this.b;
        }

        public final void d(ImageView imageView) {
            this.c = imageView;
        }

        public final void e(TextView textView) {
            this.a = textView;
        }

        public final void f(TextView textView) {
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

    public l0(Context mContext) {
        kotlin.jvm.internal.k.f(mContext, "mContext");
        this.a = mContext;
        this.b = new ArrayList<>();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public ReservationList getItem(int i8) {
        ReservationList reservationList = this.b.get(i8);
        kotlin.jvm.internal.k.e(reservationList, "mListEpgData[position]");
        return reservationList;
    }

    public final void b(List<ReservationList> list) {
        this.b.clear();
        if (list != null) {
            this.b.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup parent) {
        View viewInflate;
        a aVar;
        kotlin.jvm.internal.k.f(parent, "parent");
        if (view == null) {
            aVar = new a();
            viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_reserve_list, parent, false);
            kotlin.jvm.internal.k.c(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R.id.tv_content);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            aVar.e((TextView) viewFindViewById);
            View viewFindViewById2 = viewInflate.findViewById(R.id.tv_time_channel);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            aVar.f((TextView) viewFindViewById2);
            View viewFindViewById3 = viewInflate.findViewById(R.id.iv_status);
            kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
            aVar.d((ImageView) viewFindViewById3);
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.ReserveListAdapter.ViewHolder");
            a aVar2 = (a) tag;
            viewInflate = view;
            aVar = aVar2;
        }
        ReservationList reservationList = this.b.get(i8);
        kotlin.jvm.internal.k.e(reservationList, "mListEpgData[position]");
        ReservationList reservationList2 = reservationList;
        TextView textViewB = aVar.b();
        kotlin.jvm.internal.k.c(textViewB);
        textViewB.setText(reservationList2.getContent());
        TextView textViewC = aVar.c();
        kotlin.jvm.internal.k.c(textViewC);
        textViewC.setText(reservationList2.getTime() + ' ' + reservationList2.getName());
        if (g7.f.F(g7.f.a, reservationList2.getChannelCode(), false, 2, null) && reservationList2.isPlaying()) {
            ImageView imageViewA = aVar.a();
            kotlin.jvm.internal.k.c(imageViewA);
            imageViewA.setImageResource(R.drawable.play_icon);
        } else if (reservationList2.isReserve()) {
            ImageView imageViewA2 = aVar.a();
            kotlin.jvm.internal.k.c(imageViewA2);
            imageViewA2.setImageResource(R.drawable.reservation_icon);
        } else {
            ImageView imageViewA3 = aVar.a();
            kotlin.jvm.internal.k.c(imageViewA3);
            imageViewA3.setImageResource(R.drawable.reservation_nomal);
        }
        return viewInflate;
    }
}
