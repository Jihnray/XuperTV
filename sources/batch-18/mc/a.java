package mc;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.vod.R;
import com.widget.custom.adapter.BaseAdapterImpl;
import core.request.result.PersonDetailInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends BaseAdapter implements BaseAdapterImpl {
    private Context a;
    private ListView b;
    private ArrayList<PersonDetailInfo> c;
    private View d;
    private int e;

    /* JADX INFO: renamed from: mc.a$a, reason: collision with other inner class name */
    private final class C0010a {
        private ImageView a;
        private TextView b;

        public C0010a() {
        }

        public final ImageView a() {
            return this.a;
        }

        public final TextView b() {
            return this.b;
        }

        public final void c(ImageView imageView) {
            this.a = imageView;
        }

        public final void d(TextView textView) {
            this.b = textView;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public void setSecondPosition(int i) {
    }

    public void setSelectPosition(int i) {
    }

    public a(Context context, ListView listView) {
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(listView, "mListView");
        this.a = context;
        this.b = listView;
        this.c = new ArrayList<>();
        this.e = -1;
    }

    public final void a(List<PersonDetailInfo> list) {
        kotlin.jvm.internal.k.f(list, "data");
        this.c.addAll(list);
        notifyDataSetChanged();
    }

    public final int b() {
        int i = 0;
        for (Object obj : this.c) {
            int i2 = i + 1;
            if (i < 0) {
                ud.l.l();
            }
            if (((PersonDetailInfo) obj).getPersonType() == 1) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    public final int c() {
        int i = 0;
        for (Object obj : this.c) {
            int i2 = i + 1;
            if (i < 0) {
                ud.l.l();
            }
            if (((PersonDetailInfo) obj).getPersonType() == 0) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public PersonDetailInfo getItem(int i) {
        PersonDetailInfo personDetailInfo = this.c.get(i);
        kotlin.jvm.internal.k.e(personDetailInfo, "mActorList[position]");
        return personDetailInfo;
    }

    public final int e() {
        return this.e;
    }

    public final View f() {
        return this.d;
    }

    public final void g(int i, View view) {
        this.d = view;
        this.e = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0010a c0010a;
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        if (view == null) {
            C0010a c0010a2 = new C0010a();
            View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_item_actor_list, viewGroup, false);
            bd.b.e(viewInflate);
            View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.mImgActorHeader) : null;
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            c0010a2.c((ImageView) viewFindViewById);
            View viewFindViewById2 = viewInflate != null ? viewInflate.findViewById(R.id.mTextActorName) : null;
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            c0010a2.d((TextView) viewFindViewById2);
            viewInflate.setTag(c0010a2);
            c0010a = c0010a2;
            view = viewInflate;
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.vod.adapter.ActorAdapter.ViewHolder");
            c0010a = (C0010a) tag;
        }
        view.setActivated(this.e == i);
        if (this.e == i) {
            this.d = view;
        }
        String strA = ca.m1.a.a(this.c.get(i).getIcon());
        ca.q0 q0Var = ca.q0.a;
        ImageView imageViewA = c0010a.a();
        kotlin.jvm.internal.k.c(imageViewA);
        ca.q0.l(q0Var, strA, imageViewA, this.a, R.drawable.bg_head_placehoder, 0, 16, null);
        TextView textViewB = c0010a.b();
        if (textViewB != null) {
            textViewB.setText(this.c.get(i).getName());
        }
        return view;
    }
}
