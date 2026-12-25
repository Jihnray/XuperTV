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
import com.widget.custom.adapter.BaseAdapterImpl;
import core.request.result.EpgProgram;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e extends BaseAdapter implements BaseAdapterImpl {
    private final Context a;
    private boolean b;
    private String c;
    private final ArrayList<EpgProgram> d;
    private boolean e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ee.a<Boolean> f40h;

    private final class a {
        private RelativeLayout a;
        private TextView b;
        private TextView c;
        private ImageView d;

        public a() {
        }

        public final ImageView a() {
            return this.d;
        }

        public final TextView b() {
            return this.b;
        }

        public final TextView c() {
            return this.c;
        }

        public final void d(RelativeLayout relativeLayout) {
            this.a = relativeLayout;
        }

        public final void e(ImageView imageView) {
            this.d = imageView;
        }

        public final void f(TextView textView) {
            this.b = textView;
        }

        public final void g(TextView textView) {
            this.c = textView;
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

    public e(Context mContext) {
        kotlin.jvm.internal.k.f(mContext, "mContext");
        this.a = mContext;
        this.c = "";
        this.d = new ArrayList<>();
        this.f = -1;
    }

    public final int a() {
        int i8 = -1;
        int i9 = 0;
        for (Object obj : this.d) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                ud.j.l();
            }
            if (g7.v.a.V((EpgProgram) obj) == 1) {
                i8 = i9;
            }
            i9 = i10;
        }
        return i8;
    }

    public final int b() {
        int i8 = -1;
        int i9 = 0;
        for (Object obj : this.d) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                ud.j.l();
            }
            EpgProgram epgProgram = (EpgProgram) obj;
            if (this.b && kotlin.jvm.internal.k.a(this.c, epgProgram.getContentId()) && g7.v.a.V(epgProgram) == 0) {
                i8 = i9;
            }
            i9 = i10;
        }
        return i8;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public EpgProgram getItem(int i8) {
        if (i8 < 0 || i8 >= this.d.size()) {
            return null;
        }
        return this.d.get(i8);
    }

    public final ArrayList<EpgProgram> d() {
        return this.d;
    }

    public final boolean e(EpgProgram epgResultData, int i8) {
        kotlin.jvm.internal.k.f(epgResultData, "epgResultData");
        if (this.b && kotlin.jvm.internal.k.a(this.c, epgResultData.getContentId())) {
            return true;
        }
        return !this.b && this.e && i8 == 1;
    }

    public final void f(ee.a<Boolean> callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        this.f40h = callback;
    }

    public final void g(boolean z, String playbackId, ArrayList<EpgProgram> arrayList, boolean z2) {
        kotlin.jvm.internal.k.f(playbackId, "playbackId");
        this.b = z;
        this.c = playbackId;
        this.d.clear();
        if (arrayList != null) {
            this.d.addAll(arrayList);
        }
        this.e = z2;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.d.size();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0112 */
    /* JADX WARN: Code duplicated, block: B:33:0x0118 */
    /* JADX WARN: Code duplicated, block: B:36:0x012d */
    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup parent) {
        View viewInflate;
        a aVar;
        TextView textViewB;
        TextView textViewC;
        kotlin.jvm.internal.k.f(parent, "parent");
        boolean z = false;
        if (view == null) {
            aVar = new a();
            viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_epg_list, parent, false);
            View viewFindViewById = viewInflate.findViewById(R.id.epgContent);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
            aVar.d((RelativeLayout) viewFindViewById);
            View viewFindViewById2 = viewInflate.findViewById(R.id.tv_content);
            kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            aVar.f((TextView) viewFindViewById2);
            View viewFindViewById3 = viewInflate.findViewById(R.id.tv_time);
            kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            aVar.g((TextView) viewFindViewById3);
            View viewFindViewById4 = viewInflate.findViewById(R.id.iv_status);
            kotlin.jvm.internal.k.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            aVar.e((ImageView) viewFindViewById4);
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.EpgListAdapter.ViewHolder");
            a aVar2 = (a) tag;
            viewInflate = view;
            aVar = aVar2;
        }
        ArrayList<EpgProgram> arrayList = this.d;
        if (arrayList != null && arrayList.size() > 0) {
            EpgProgram epgProgram = this.d.get(i8);
            kotlin.jvm.internal.k.e(epgProgram, "mListEpgData[position]");
            EpgProgram epgProgram2 = epgProgram;
            TextView textViewB2 = aVar.b();
            kotlin.jvm.internal.k.c(textViewB2);
            textViewB2.setText(epgProgram2.getProgramName());
            TextView textViewC2 = aVar.c();
            kotlin.jvm.internal.k.c(textViewC2);
            textViewC2.setText(epgProgram2.getStart() + '-' + epgProgram2.getStop());
            int iV = g7.v.a.V(epgProgram2);
            if (e(epgProgram2, iV)) {
                if (this.b && iV == 0) {
                    this.f39g = i8;
                }
                if (i8 != this.f) {
                    textViewB = aVar.b();
                    if (textViewB != null) {
                        textViewB.setTextColor(this.a.getResources().getColor(R.color.color_main));
                    }
                    textViewC = aVar.c();
                    if (textViewC != null) {
                        textViewC.setTextColor(this.a.getResources().getColor(R.color.color_main));
                    }
                } else {
                    ee.a<Boolean> aVar3 = this.f40h;
                    if (aVar3 != null && !((Boolean) aVar3.invoke()).booleanValue()) {
                        z = true;
                    }
                    if (z) {
                        textViewB = aVar.b();
                        if (textViewB != null) {
                            textViewB.setTextColor(this.a.getResources().getColor(R.color.color_main));
                        }
                        textViewC = aVar.c();
                        if (textViewC != null) {
                            textViewC.setTextColor(this.a.getResources().getColor(R.color.color_main));
                        }
                    } else {
                        TextView textViewB3 = aVar.b();
                        if (textViewB3 != null) {
                            textViewB3.setTextColor(this.a.getResources().getColorStateList(R.color.selector_live_epg_title));
                        }
                        TextView textViewC3 = aVar.c();
                        if (textViewC3 != null) {
                            textViewC3.setTextColor(this.a.getResources().getColorStateList(R.color.selector_live_epg_date));
                        }
                    }
                }
            } else {
                TextView textViewB4 = aVar.b();
                if (textViewB4 != null) {
                    textViewB4.setTextColor(this.a.getResources().getColorStateList(R.color.selector_live_epg_title));
                }
                TextView textViewC4 = aVar.c();
                if (textViewC4 != null) {
                    textViewC4.setTextColor(this.a.getResources().getColorStateList(R.color.selector_live_epg_date));
                }
            }
            if (iV == 0) {
                ImageView imageViewA = aVar.a();
                kotlin.jvm.internal.k.c(imageViewA);
                imageViewA.setImageResource(R.drawable.live_channel_back);
            } else if (iV == 1) {
                ImageView imageViewA2 = aVar.a();
                kotlin.jvm.internal.k.c(imageViewA2);
                imageViewA2.setImageResource(R.drawable.live_channel_play_normal);
            } else if (epgProgram2.getFlag() == 1) {
                ImageView imageViewA3 = aVar.a();
                kotlin.jvm.internal.k.c(imageViewA3);
                imageViewA3.setImageResource(R.drawable.reservation_icon);
            } else {
                ImageView imageViewA4 = aVar.a();
                kotlin.jvm.internal.k.c(imageViewA4);
                imageViewA4.setImageResource(R.drawable.reservation_nomal);
            }
        }
        kotlin.jvm.internal.k.c(viewInflate);
        return viewInflate;
    }

    public final void h(int i8) {
        this.f = i8;
        if (this.e) {
            notifyDataSetChanged();
        }
    }
}
