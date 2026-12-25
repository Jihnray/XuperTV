package mc;

import android.content.Intent;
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
public final class i2 extends c9.c<AssetList> {
    private com.open.leanback.widget.a e;
    private final td.f f;
    private String g;
    private String h;
    private int i;
    private String j;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;
        final /* synthetic */ i2 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AssetList assetList, i2 i2Var) {
            super(1);
            this.e = assetList;
            this.f = i2Var;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_column_id", this.f.i);
            intent.putExtra("extra_play_type", "0");
            intent.putExtra("extra_free", false);
            intent.putExtra("extra_umeng_event_key", ca.p1.c.a.b());
            intent.putExtra("extra_umeng_event_category", this.f.z());
            intent.putExtra("extra_ts", kotlin.jvm.internal.k.a(this.e.getContentType(), "1"));
            intent.putExtra("extra_play_entrance", this.f.h);
            Intent intentPutExtra = intent.putExtra("extra_restrict", false);
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai…ity.EXTRA_RESTRICT,false)");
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

    public i2() {
        super(R.layout.layout_item_vod_kids_programs, null, 2, null);
        this.f = td.h.a(b.e);
        this.g = "";
        this.h = "";
        this.j = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(i2 i2Var, AssetList assetList, View view) {
        kotlin.jvm.internal.k.f(i2Var, "this$0");
        kotlin.jvm.internal.k.f(assetList, "$bean");
        ca.y.d(ca.y.a, i2Var.h(), VodDetailsActivity.class, null, new a(assetList, i2Var), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(i2 i2Var, TextView textView, TextView textView2, AssetList assetList, View view, boolean z) {
        kotlin.jvm.internal.k.f(i2Var, "this$0");
        kotlin.jvm.internal.k.f(textView, "$mTextName");
        kotlin.jvm.internal.k.f(textView2, "$mTextUpdate");
        kotlin.jvm.internal.k.f(assetList, "$bean");
        view.setSelected(z);
        if (z) {
            ca.b bVarY = i2Var.y();
            kotlin.jvm.internal.k.e(view, "view");
            ca.b.e(bVarY, view, 0.0f, 2, null);
            textView.setVisibility(0);
            textView2.setVisibility(8);
            return;
        }
        ca.b bVarY2 = i2Var.y();
        kotlin.jvm.internal.k.e(view, "view");
        ca.b.h(bVarY2, view, 0.0f, 2, null);
        textView.setVisibility(8);
        if (kotlin.jvm.internal.k.a(assetList.getType(), "0")) {
            textView2.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(c9.g gVar, i2 i2Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(i2Var, "this$0");
        if (keyEvent.getAction() != 0 || i != 22 || gVar.getAdapterPosition() % 4 != 3 || gVar.getAdapterPosition() + 1 >= i2Var.getItemCount()) {
            return false;
        }
        com.open.leanback.widget.a aVar = i2Var.e;
        if (aVar != null) {
            aVar.setSelectedPositionSmooth(gVar.getAdapterPosition() + 1);
        }
        return true;
    }

    private final ca.b y() {
        return (ca.b) this.f.getValue();
    }

    public final void A(String str, int i) {
        kotlin.jvm.internal.k.f(str, "playEntrance");
        this.h = str;
        this.i = i;
    }

    public final void C(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.g = str;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = (com.open.leanback.widget.a) recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final AssetList assetList) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(assetList, "bean");
        ImageView imageView = (ImageView) gVar.a(R.id.mImgPoster);
        ImageView imageView2 = (ImageView) gVar.a(R.id.mImg4kTag);
        final TextView textView = (TextView) gVar.a(R.id.mTextName);
        final TextView textView2 = (TextView) gVar.a(R.id.mTextUpdate);
        String strC = m2.i.c(assetList.getName(), assetList.getAlias());
        if (wa.b.f(strC)) {
            i2.b.b("VodKidsProgramsAdapter", "name:" + strC, new Object[0]);
            ca.v1 v1Var = new ca.v1();
            kotlin.jvm.internal.k.e(strC, "textName");
            SeriesSeasonBean seriesSeasonBeanA = v1Var.a(strC);
            i2.b.b("VodKidsProgramsAdapter", "seriesSeason:" + seriesSeasonBeanA, new Object[0]);
            String name = seriesSeasonBeanA.getName();
            this.j = seriesSeasonBeanA.getSeason();
            textView.setText(name);
        }
        imageView2.setVisibility((kotlin.jvm.internal.k.a(assetList.getContentType(), "3") && k2.a.a.a().I()) ? 0 : 8);
        B(textView2, assetList);
        ca.q0.D(ca.q0.a, h(), assetList.getPosterList(), ca.q0.a.d, imageView, Integer.valueOf(R.mipmap.bg_kids_placehoder), Integer.valueOf(m2.c.b(h(), 15.0f)), null, 0, 192, null);
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i2.v(this.a, assetList, view);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.g2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                i2.w(this.a, textView, textView2, assetList, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: mc.h2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return i2.x(gVar, this, view, i, keyEvent);
            }
        });
    }

    public final String z() {
        return this.g;
    }

    private final void B(TextView textView, AssetList assetList) {
        if (kotlin.jvm.internal.k.a(assetList.getType(), "0")) {
            textView.setVisibility(0);
            textView.setGravity(81);
            if (assetList.getUpdateCount() != assetList.getVolumnCount()) {
                if (wa.b.f(this.j)) {
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String string = h().getString(R.string.program_update_to);
                    kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.program_update_to)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{this.j, Integer.valueOf(assetList.getUpdateCount())}, 2));
                    kotlin.jvm.internal.k.e(str, "format(format, *args)");
                    textView.setText(str);
                    return;
                }
                kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
                String string2 = h().getString(R.string.detail_temp_set);
                kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.detail_temp_set)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(assetList.getUpdateCount())}, 1));
                kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                textView.setText(str2);
                return;
            }
            if (wa.b.f(this.j)) {
                kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
                String string3 = h().getString(R.string.detail_season_over);
                kotlin.jvm.internal.k.e(string3, "mContext.getString(R.string.detail_season_over)");
                String str3 = String.format(string3, Arrays.copyOf(new Object[]{this.j}, 1));
                kotlin.jvm.internal.k.e(str3, "format(format, *args)");
                textView.setText(str3);
                return;
            }
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(8);
    }
}
