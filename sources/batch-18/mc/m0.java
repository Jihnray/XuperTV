package mc;

import android.content.Intent;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.SeriesSeasonBean;
import com.vod.R;
import com.vod.ui.activity.VodDetailsActivity;
import core.request.result.AssetList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m0 extends c9.d<AssetList> {
    private String e;
    private int f;
    private String g;
    private boolean h;
    private boolean i;
    private int j;
    private String k;
    private com.open.leanback.widget.a l;
    private final td.f m;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;
        final /* synthetic */ m0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AssetList assetList, m0 m0Var) {
            super(1);
            this.e = assetList;
            this.f = m0Var;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_column_id", this.f.f);
            intent.putExtra("extra_play_type", "0");
            intent.putExtra("extra_free", this.f.A());
            intent.putExtra("extra_umeng_event_key", ca.p1.c.a.b());
            intent.putExtra("extra_umeng_event_category", this.f.z());
            intent.putExtra("extra_ts", kotlin.jvm.internal.k.a(this.e.getContentType(), "1"));
            intent.putExtra("extra_play_entrance", this.f.e);
            Intent intentPutExtra = intent.putExtra("extra_restrict", this.f.B());
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai…XTRA_RESTRICT,isRestrict)");
            return intentPutExtra;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<ca.b> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ca.b invoke() {
            return new ca.b();
        }
    }

    public m0() {
        super(R.layout.layout_item_filter, null, 2, null);
        this.e = "";
        this.g = "";
        this.k = "";
        this.m = td.h.a(b.e);
    }

    private final void F(TextView textView, AssetList assetList) {
        i2.b.b("FilterAdapter", "bean:" + assetList, new Object[0]);
        if (!kotlin.jvm.internal.k.a(assetList.getType(), "0")) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setGravity(81);
        if (assetList.getUpdateCount() == assetList.getVolumnCount()) {
            if (!wa.b.f(this.k)) {
                textView.setVisibility(8);
                return;
            }
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String string = h().getString(R.string.detail_season_over);
            kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.detail_season_over)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.k}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(str);
            return;
        }
        if (wa.b.f(this.k)) {
            kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
            String string2 = h().getString(R.string.program_update_to);
            kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.program_update_to)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.k, Integer.valueOf(assetList.getUpdateCount())}, 2));
            kotlin.jvm.internal.k.e(str2, "format(format, *args)");
            textView.setText(str2);
            return;
        }
        kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
        String string3 = h().getString(R.string.detail_temp_set);
        kotlin.jvm.internal.k.e(string3, "mContext.getString(R.string.detail_temp_set)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(assetList.getUpdateCount())}, 1));
        kotlin.jvm.internal.k.e(str3, "format(format, *args)");
        textView.setText(str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(m0 m0Var, AssetList assetList, View view) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(assetList, "$bean");
        ca.y.d(ca.y.a, m0Var.h(), VodDetailsActivity.class, null, new a(assetList, m0Var), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(m0 m0Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        view.setSelected(z);
        if (z) {
            ca.b bVarY = m0Var.y();
            kotlin.jvm.internal.k.e(view, "view");
            bVarY.c(view, 1.1f);
        } else {
            ca.b bVarY2 = m0Var.y();
            kotlin.jvm.internal.k.e(view, "view");
            bVarY2.f(view, 1.1f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(c9.g gVar, m0 m0Var, View view, int i, KeyEvent keyEvent) {
        int i2;
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        if (keyEvent.getAction() == 0 && i == 21) {
            if (gVar.getAdapterPosition() == 0 || gVar.getAdapterPosition() % 6 != 0) {
                return false;
            }
            com.open.leanback.widget.a aVar = m0Var.l;
            if (aVar != null) {
                aVar.setSelectedPositionSmooth(gVar.getAdapterPosition() - 1);
            }
            return true;
        }
        if (keyEvent.getAction() != 0 || i != 22) {
            if (keyEvent.getAction() != 0 || i != 20 || (i2 = m0Var.j) <= 0) {
                return false;
            }
            int i3 = i2 % 6;
            if (gVar.getAdapterPosition() < i2 - (i3 != 0 ? i3 : 6)) {
                return false;
            }
            ca.b bVar = new ca.b();
            kotlin.jvm.internal.k.e(view, "v");
            bVar.b(view).start();
            return true;
        }
        if (gVar.getAdapterPosition() + 1 == m0Var.getItemCount()) {
            ca.b bVarY = m0Var.y();
            kotlin.jvm.internal.k.e(view, "v");
            bVarY.a(view).start();
            return true;
        }
        if (gVar.getAdapterPosition() % 6 != 5 || gVar.getAdapterPosition() + 1 >= m0Var.getItemCount()) {
            return false;
        }
        com.open.leanback.widget.a aVar2 = m0Var.l;
        if (aVar2 != null) {
            aVar2.setSelectedPositionSmooth(gVar.getAdapterPosition() + 1);
        }
        return true;
    }

    private final ca.b y() {
        return (ca.b) this.m.getValue();
    }

    public final boolean A() {
        return this.h;
    }

    public final boolean B() {
        return this.i;
    }

    public final void C(String str, int i) {
        kotlin.jvm.internal.k.f(str, "playEntrance");
        this.e = str;
        this.f = i;
    }

    public final void D(int i) {
        this.j = i;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.l = (com.open.leanback.widget.a) recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final AssetList assetList) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(assetList, "bean");
        TextView textView = (TextView) gVar.a(R.id.mTextName);
        ImageView imageView = (ImageView) gVar.a(R.id.mImgPoster);
        TextView textView2 = (TextView) gVar.a(R.id.mTextUpdate);
        TextView textView3 = (TextView) gVar.a(R.id.mTextScore);
        ImageView imageView2 = (ImageView) gVar.a(R.id.mImgTsTag);
        ImageView imageView3 = (ImageView) gVar.a(R.id.mImg4kTag);
        ImageView imageView4 = (ImageView) gVar.a(R.id.mImgSubtitleTag);
        String strC = m2.i.c(assetList.getName(), assetList.getAlias());
        if (wa.b.f(strC)) {
            i2.b.b("FilterAdapter", "name:" + strC, new Object[0]);
            ca.v1 v1Var = new ca.v1();
            kotlin.jvm.internal.k.e(strC, "textName");
            SeriesSeasonBean seriesSeasonBeanA = v1Var.a(strC);
            i2.b.b("VodProgramsAdapter", "seriesSeason:" + seriesSeasonBeanA, new Object[0]);
            String name = seriesSeasonBeanA.getName();
            this.k = seriesSeasonBeanA.getSeason();
            textView.setText(name);
        }
        ca.q0.p(ca.q0.a, assetList.getPosterList(), ca.q0.a.d, imageView, h(), R.drawable.bg_placehoder, 0, 32, null);
        int i = 8;
        imageView2.setVisibility(kotlin.jvm.internal.k.a(assetList.getContentType(), "1") ? 0 : 8);
        imageView3.setVisibility((kotlin.jvm.internal.k.a(assetList.getContentType(), "3") && k2.a.a.a().I()) ? 0 : 8);
        if (assetList.getMoreSubtitle() == 1 && kotlin.jvm.internal.k.a(assetList.getType(), "1")) {
            i = 0;
        }
        imageView4.setVisibility(i);
        F(textView2, assetList);
        E(textView3, assetList);
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m0.v(this.a, assetList, view);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.k0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                m0.w(this.a, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: mc.l0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return m0.x(gVar, this, view, i2, keyEvent);
            }
        });
    }

    public final String z() {
        return this.g;
    }

    private final void E(TextView textView, AssetList assetList) {
        boolean z = true;
        if (assetList.getScore() > 0.0f && assetList.getScore() < 10.0f) {
            textView.setVisibility(0);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String string = h().getString(R.string.program_score);
            kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.program_score)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((int) assetList.getScore()) % 10), Integer.valueOf(((int) (assetList.getScore() * 10)) % 10)}, 2));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(Html.fromHtml(str));
            return;
        }
        if (assetList.getScore() != 10.0f) {
            z = false;
        }
        if (z) {
            textView.setText(String.valueOf(assetList.getScore()));
        } else {
            textView.setVisibility(8);
        }
    }
}
