package f7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.R;
import com.widget.custom.MemoryListView;
import com.widget.custom.adapter.BaseAdapterImpl;
import core.request.result.Channel;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g extends BaseAdapter implements BaseAdapterImpl {
    private Context a;
    private MemoryListView b;
    private ArrayList<Channel> c;
    private final int d;
    private final int e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f41g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f42h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f43i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f44j;

    public final class a {
        private final ImageView a;
        private final ImageView b;
        private final TextView c;
        final /* synthetic */ g d;

        public a(g gVar, View itemView) {
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.d = gVar;
            View viewFindViewById = itemView.findViewById(R.id.mIvChannelIcon);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.a = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.mIvPlay);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.b = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.mTvChannelName);
            kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.c = (TextView) viewFindViewById3;
        }

        public final ImageView a() {
            return this.a;
        }

        public final ImageView b() {
            return this.b;
        }

        public final TextView c() {
            return this.c;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.f44j = av.e.b();
        super.notifyDataSetChanged();
    }

    public void setSelectPosition(int i8) {
    }

    public g(Context context, MemoryListView listView) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(listView, "listView");
        this.a = context;
        this.b = listView;
        this.c = new ArrayList<>();
        this.d = this.a.getResources().getColor(R.color.selector_live_home_channel_color);
        this.e = this.a.getResources().getColor(R.color.color_font_common);
        this.f = -1;
        this.f41g = true;
        this.f42h = -1;
    }

    public final void a() {
        View selectedView = this.b.getSelectedView();
        if (selectedView != null) {
            Object tag = selectedView.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
            a aVar = (a) tag;
            aVar.c().setTextColor(this.d);
            if (aVar.b().getVisibility() == 0) {
                aVar.b().setImageResource(R.drawable.home_live_channel_play_normal);
            }
        }
    }

    public final ArrayList<Channel> b() {
        return this.c;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public Channel getItem(int i8) {
        Channel channel = this.c.get(i8);
        kotlin.jvm.internal.k.e(channel, "mChannelList[position]");
        return channel;
    }

    public final int d() {
        return this.f42h;
    }

    public final void e(ArrayList<Channel> channelList) {
        kotlin.jvm.internal.k.f(channelList, "channelList");
        this.c.clear();
        this.c.addAll(channelList);
        notifyDataSetChanged();
    }

    public final void f(boolean z) {
        this.f41g = z;
    }

    public final void g(int i8) {
        this.f = i8;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        a aVar;
        View viewInflate;
        int i9;
        int i10;
        if (view == null) {
            viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_home_channel_item, viewGroup, false);
            aVar = new a(this, viewInflate);
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
            aVar = (a) tag;
            viewInflate = view;
        }
        Channel channel = this.c.get(i8);
        kotlin.jvm.internal.k.e(channel, "mChannelList[position]");
        Channel channel2 = channel;
        av.e.a(channel2);
        av.e.e(i8, this.c.size());
        aVar.c().setText(channel2.getShowChannelName());
        Drawable defaultChannelIcon = this.f43i;
        if (defaultChannelIcon == null) {
            defaultChannelIcon = v2.c.a(this.a, R.drawable.live_channel_default_icon);
            this.f43i = defaultChannelIcon;
        }
        ca.q0 q0Var = ca.q0.a;
        String showIconUrl = channel2.getShowIconUrl();
        ImageView imageViewA = aVar.a();
        Context context = this.a;
        kotlin.jvm.internal.k.e(defaultChannelIcon, "defaultChannelIcon");
        ca.q0.m(q0Var, showIconUrl, imageViewA, context, defaultChannelIcon, 0, null, 48, null);
        if (av.e.d(this.f44j, channel2.getChannelCode())) {
            aVar.b().setVisibility(0);
            if (this.b.hasFocus() || (i10 = this.f) == -1 || i10 != i8) {
                aVar.c().setTextColor(this.d);
                aVar.b().setImageResource(R.drawable.home_live_channel_play_normal);
            } else {
                aVar.c().setTextColor(this.e);
                aVar.b().setImageResource(R.drawable.home_live_channel_play_normal);
            }
            this.f42h = i8;
        } else {
            aVar.b().setVisibility(8);
            if (this.b.hasFocus() || (i9 = this.f) == -1 || i9 != i8) {
                aVar.c().setTextColor(this.d);
            } else {
                aVar.c().setTextColor(this.e);
            }
        }
        kotlin.jvm.internal.k.c(viewInflate);
        return viewInflate;
    }

    public final void h(a holder) {
        kotlin.jvm.internal.k.f(holder, "holder");
        if (this.b.hasFocus()) {
            holder.c().setTextColor(this.d);
            if (holder.b().getVisibility() == 0) {
                holder.b().setImageResource(R.drawable.home_live_channel_play_normal);
                return;
            }
            return;
        }
        holder.c().setTextColor(this.e);
        if (holder.b().getVisibility() == 0) {
            holder.b().setImageResource(R.drawable.home_live_channel_play_focus);
        }
    }

    public void setSecondPosition(int i8) {
        View selectedView;
        if (!this.f41g) {
            this.f41g = true;
            return;
        }
        this.f = i8;
        int firstVisiblePosition = this.b.getFirstVisiblePosition();
        if (firstVisiblePosition <= i8 && i8 <= this.b.getLastVisiblePosition()) {
            View childAt = this.b.getChildAt(i8 - firstVisiblePosition);
            if (childAt != null) {
                Object tag = childAt.getTag();
                kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
                h((a) tag);
                return;
            }
            return;
        }
        if (i8 != -1 || (selectedView = this.b.getSelectedView()) == null) {
            return;
        }
        Object tag2 = selectedView.getTag();
        kotlin.jvm.internal.k.d(tag2, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
        h((a) tag2);
    }
}
