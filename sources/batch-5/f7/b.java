package f7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.live.R;
import com.module.event.LiveGuideShow;
import com.module.event.ShowGuideEvent;
import com.request.bean.ChannelEpg;
import com.widget.custom.adapter.BaseAdapterImpl;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends BaseAdapter implements BaseAdapterImpl {
    private ListView a;
    private ee.a<Boolean> b;
    private Context c;
    private ArrayList<Channel> d;
    private HashMap<String, ChannelEpg> e;
    private boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f25g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f27i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SimpleDateFormat f28j;
    private final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f29l;
    private boolean m;
    private final ViewTreeObserverOnGlobalLayoutListenerC0002b n;

    public final class a {
        private ImageView a;
        private ImageView b;
        private ImageView c;
        private ImageView d;
        private ImageView e;
        private TextView f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TextView f30g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private TextView f31h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ b f32i;

        public a(b bVar, View itemView) {
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.f32i = bVar;
            View viewFindViewById = itemView.findViewById(R.id.mIvChannelIcon);
            kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mIvChannelIcon)");
            this.a = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.mIvPlay);
            kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mIvPlay)");
            this.b = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.mIvBack);
            kotlin.jvm.internal.k.e(viewFindViewById3, "itemView.findViewById(R.id.mIvBack)");
            this.c = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.mIvLock);
            kotlin.jvm.internal.k.e(viewFindViewById4, "itemView.findViewById(R.id.mIvLock)");
            this.d = (ImageView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.mIvFav);
            kotlin.jvm.internal.k.e(viewFindViewById5, "itemView.findViewById(R.id.mIvFav)");
            this.e = (ImageView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.mTvNumber);
            kotlin.jvm.internal.k.e(viewFindViewById6, "itemView.findViewById(R.id.mTvNumber)");
            this.f = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R.id.mTvChannelName);
            kotlin.jvm.internal.k.e(viewFindViewById7, "itemView.findViewById(R.id.mTvChannelName)");
            this.f30g = (TextView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R.id.mTvCurrentEpg);
            kotlin.jvm.internal.k.e(viewFindViewById8, "itemView.findViewById(R.id.mTvCurrentEpg)");
            this.f31h = (TextView) viewFindViewById8;
        }

        public final ImageView a() {
            return this.c;
        }

        public final ImageView b() {
            return this.a;
        }

        public final ImageView c() {
            return this.e;
        }

        public final ImageView d() {
            return this.d;
        }

        public final ImageView e() {
            return this.b;
        }

        public final TextView f() {
            return this.f30g;
        }

        public final TextView g() {
            return this.f31h;
        }

        public final TextView h() {
            return this.f;
        }
    }

    /* JADX INFO: renamed from: f7.b$b, reason: collision with other inner class name */
    public static final class ViewTreeObserverOnGlobalLayoutListenerC0002b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC0002b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View view = b.this.f25g;
            kotlin.jvm.internal.k.c(view);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            if (b.this.m) {
                return;
            }
            if (b.this.f26h - b.this.a.getFirstVisiblePosition() < 5) {
                b bVar = b.this;
                View view2 = bVar.f25g;
                kotlin.jvm.internal.k.c(view2);
                bVar.k(false, view2);
            } else {
                b bVar2 = b.this;
                View view3 = bVar2.f25g;
                kotlin.jvm.internal.k.c(view3);
                bVar2.k(true, view3);
            }
            b.this.m = true;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    public final void h() {
        this.f27i = -1;
    }

    public void setSecondPosition(int i8) {
    }

    public void setSelectPosition(int i8) {
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<td.t> {
        public static final c e = new c();

        c() {
            super(0);
        }

        public final void b() {
            re.c.d().m(new ShowGuideEvent(ia.l.c.c));
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    public b(Context context, ListView mListView, ee.a<Boolean> aVar) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(mListView, "mListView");
        this.a = mListView;
        this.b = aVar;
        this.c = context;
        this.d = new ArrayList<>();
        this.e = new HashMap<>();
        this.f27i = -1;
        this.f28j = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
        this.k = this.c.getResources().getColor(R.color.color_f5f5f5);
        this.f29l = this.c.getResources().getColor(R.color.color_font_common);
        this.n = new ViewTreeObserverOnGlobalLayoutListenerC0002b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(boolean z, View view) {
        ia.l lVar = new ia.l();
        lVar.ba(view);
        lVar.Z9(z ? ia.l.b.d : ia.l.b.f);
        lVar.X9(z ? R.layout.layout_guide_back_up : R.layout.layout_guide_back_down);
        lVar.Y9(bd.b.j(-50), 0);
        lVar.aa(c.e);
        Context context = this.c;
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "mContext as FragmentActi…y).supportFragmentManager");
        lVar.B9(oVarA4, "GuideDialog");
        ia.l.P0.d(ia.l.c.b, true);
        re.c.d().m(new LiveGuideShow(true));
    }

    public final ArrayList<Channel> g() {
        return this.d;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i8) {
        Channel channel = this.d.get(i8);
        kotlin.jvm.internal.k.e(channel, "mChannelList[position]");
        return channel;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        a aVar;
        View viewInflate;
        ArrayList<EpgProgram> programList;
        if (view == null) {
            viewInflate = LayoutInflater.from(this.c).inflate(R.layout.layout_channel_item, viewGroup, false);
            aVar = new a(this, viewInflate);
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.ChannelAdapter.ChannelViewHolder");
            aVar = (a) tag;
            viewInflate = view;
        }
        if (this.f27i == i8) {
            aVar.h().setTextColor(this.f29l);
            aVar.f().setTextColor(this.f29l);
            aVar.g().setTextColor(this.f29l);
        } else {
            aVar.h().setTextColor(this.k);
            aVar.f().setTextColor(this.k);
            aVar.g().setTextColor(this.k);
        }
        Channel channel = this.d.get(i8);
        kotlin.jvm.internal.k.e(channel, "mChannelList[position]");
        Channel channel2 = channel;
        av.e.a(channel2);
        aVar.f().setText(channel2.getShowChannelName());
        g7.f fVar = g7.f.a;
        if (fVar.l0(channel2)) {
            aVar.a().setImageResource(R.drawable.live_channel_back);
            aVar.a().setVisibility(0);
        } else {
            aVar.a().setVisibility(4);
        }
        Drawable placeholder = v2.c.a(this.c, R.drawable.live_channel_default_icon);
        ca.q0 q0Var = ca.q0.a;
        String showIconUrl = channel2.getShowIconUrl();
        ImageView imageViewB = aVar.b();
        Context context = this.c;
        kotlin.jvm.internal.k.e(placeholder, "placeholder");
        ca.q0.m(q0Var, showIconUrl, imageViewB, context, placeholder, 0, null, 48, null);
        if (channel2.isLock()) {
            aVar.d().setImageResource(R.drawable.live_channel_lock);
            aVar.d().setVisibility(0);
        } else {
            aVar.d().setVisibility(4);
        }
        if (channel2.isFav()) {
            aVar.c().setImageResource(R.drawable.live_channel_fav);
            aVar.c().setVisibility(0);
        } else {
            aVar.c().setVisibility(4);
        }
        ee.a<Boolean> aVar2 = this.b;
        if (aVar2 != null && ((Boolean) aVar2.invoke()).booleanValue()) {
            if (g7.v.a.W(channel2.getChannelCode())) {
                aVar.e().setVisibility(0);
                aVar.h().setVisibility(8);
                aVar.e().setImageResource(R.drawable.live_channel_play_normal);
            } else {
                aVar.e().setVisibility(8);
                aVar.h().setVisibility(0);
                aVar.h().setText(String.valueOf(i8 + 1));
            }
        } else if (g7.f.F(fVar, channel2.getChannelCode(), false, 2, null)) {
            aVar.e().setVisibility(0);
            aVar.h().setVisibility(8);
            aVar.e().setImageResource(R.drawable.live_channel_play_normal);
        } else {
            aVar.e().setVisibility(8);
            aVar.h().setVisibility(0);
            aVar.h().setText(String.valueOf(i8 + 1));
        }
        if (g7.v.a.U()) {
            String string = "";
            if (wa.b.e(this.e)) {
                aVar.g().setText("");
            } else {
                String str = this.f28j.format(new Date());
                ChannelEpg channelEpg = this.e.get(channel2.getChannelCode());
                if (channelEpg != null && (programList = channelEpg.getProgramList()) != null) {
                    for (EpgProgram epgProgram : programList) {
                        if (!wa.b.c(epgProgram.getProgramName())) {
                            String startTime = epgProgram.getStartTime();
                            if (startTime == null) {
                                startTime = "";
                            }
                            if (str.compareTo(startTime) >= 0) {
                                String endTime = epgProgram.getEndTime();
                                if (endTime == null) {
                                    endTime = "";
                                }
                                if (str.compareTo(endTime) <= 0) {
                                    String programName = epgProgram.getProgramName();
                                    if (programName == null) {
                                        break;
                                    }
                                    string = programName;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                TextView textViewG = aVar.g();
                if (wa.b.c(string)) {
                    string = this.c.getResources().getString(R.string.no_epg_data);
                }
                textViewG.setText(string);
            }
        } else {
            aVar.g().setText(this.c.getResources().getString(R.string.getting_epg));
        }
        if (g7.f.a.l0(channel2) && !this.f && !ia.l.P0.b(ia.l.c.b)) {
            this.f = true;
            ImageView imageViewA = aVar.a();
            this.f25g = imageViewA;
            this.f26h = i8;
            kotlin.jvm.internal.k.c(imageViewA);
            imageViewA.getViewTreeObserver().addOnGlobalLayoutListener(this.n);
        }
        kotlin.jvm.internal.k.c(viewInflate);
        return viewInflate;
    }

    public final void i(ArrayList<Channel> channelList) {
        kotlin.jvm.internal.k.f(channelList, "channelList");
        this.d.clear();
        this.d.addAll(channelList);
        notifyDataSetChanged();
    }

    public final void j(HashMap<String, ChannelEpg> epgMap) {
        kotlin.jvm.internal.k.f(epgMap, "epgMap");
        this.e.clear();
        this.e.putAll(epgMap);
        notifyDataSetChanged();
    }

    public final void l(int i8) {
        this.f27i = i8;
        int firstVisiblePosition = this.a.getFirstVisiblePosition();
        View childAt = this.a.getChildAt(this.a.getSelectedItemPosition() - firstVisiblePosition);
        if (childAt != null) {
            Object tag = childAt.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.ChannelAdapter.ChannelViewHolder");
            a aVar = (a) tag;
            if (this.f27i == -1) {
                aVar.h().setTextColor(this.k);
                aVar.f().setTextColor(this.k);
                aVar.g().setTextColor(this.k);
                aVar.e().setImageResource(R.drawable.live_channel_play_normal);
                return;
            }
            aVar.h().setTextColor(this.f29l);
            aVar.f().setTextColor(this.f29l);
            aVar.g().setTextColor(this.f29l);
            aVar.e().setImageResource(R.drawable.live_channel_play_selected);
        }
    }
}
