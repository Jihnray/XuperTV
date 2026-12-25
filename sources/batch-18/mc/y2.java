package mc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.SeriesSeasonBean;
import com.vod.R;
import com.vod.ui.activity.VodDetailsActivity;
import core.request.result.AssetList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y2 extends c9.c<AssetList> {
    private ee.a<td.t> e;
    private boolean f;
    private int g;
    private String h;
    private final ca.b i;
    private ee.p<? super View, ? super Boolean, td.t> j;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;
        final /* synthetic */ y2 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AssetList assetList, y2 y2Var) {
            super(1);
            this.e = assetList;
            this.f = y2Var;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_play_type", "1");
            intent.putExtra("extra_restrict", this.f.v());
            intent.putExtra("extra_umeng_event_key", ca.p1.c.a.f());
            intent.putExtra("extra_column_id", this.f.u());
            intent.putExtra("extra_play_entrance", "detail/recommend");
            Intent intentPutExtra = intent.putExtra("extra_ts", kotlin.jvm.internal.k.a(this.e.getContentType(), "1"));
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai… bean.contentType == \"1\")");
            return intentPutExtra;
        }
    }

    public y2(ee.a<td.t> aVar) {
        super(R.layout.layout_item_vod_similar, null, 2, null);
        this.e = aVar;
        this.h = "";
        this.i = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(y2 y2Var, AssetList assetList, View view) {
        kotlin.jvm.internal.k.f(y2Var, "this$0");
        kotlin.jvm.internal.k.f(assetList, "$bean");
        ee.a<td.t> aVar = y2Var.e;
        if (aVar != null) {
            aVar.invoke();
        }
        ca.y.d(ca.y.a, y2Var.h(), VodDetailsActivity.class, null, new a(assetList, y2Var), 2, null);
        Context contextH = y2Var.h();
        kotlin.jvm.internal.k.d(contextH, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) contextH).finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(y2 y2Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(y2Var, "this$0");
        view.setSelected(z);
        if (z) {
            ca.b bVar = y2Var.i;
            kotlin.jvm.internal.k.e(view, "view");
            ca.b.e(bVar, view, 0.0f, 2, null);
        } else {
            ca.b bVar2 = y2Var.i;
            kotlin.jvm.internal.k.e(view, "view");
            ca.b.h(bVar2, view, 0.0f, 2, null);
        }
        ee.p<? super View, ? super Boolean, td.t> pVar = y2Var.j;
        if (pVar != null) {
            pVar.invoke(view, Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(c9.g gVar, final AssetList assetList) {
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
            i2.b.b("VodSimilarAdapter", "name:" + strC, new Object[0]);
            ca.v1 v1Var = new ca.v1();
            kotlin.jvm.internal.k.e(strC, "textName");
            SeriesSeasonBean seriesSeasonBeanA = v1Var.a(strC);
            String name = seriesSeasonBeanA.getName();
            this.h = seriesSeasonBeanA.getSeason();
            textView.setText(name);
        }
        Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
        ca.q0 q0Var = ca.q0.a;
        List posterList = assetList.getPosterList();
        ca.q0.a aVar = ca.q0.a.d;
        Context contextH = h();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        ca.q0.q(q0Var, posterList, aVar, imageView, contextH, drawableA, 0, 32, null);
        int i = 8;
        imageView2.setVisibility(kotlin.jvm.internal.k.a(assetList.getContentType(), "1") ? 0 : 8);
        imageView3.setVisibility((kotlin.jvm.internal.k.a(assetList.getContentType(), "3") && k2.a.a.a().I()) ? 0 : 8);
        if (assetList.getMoreSubtitle() == 1 && kotlin.jvm.internal.k.a(assetList.getType(), "1")) {
            i = 0;
        }
        imageView4.setVisibility(i);
        z(textView2, assetList);
        y(textView3, assetList);
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.w2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y2.s(this.a, assetList, view);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.x2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                y2.t(this.a, view, z);
            }
        });
    }

    public final int u() {
        return this.g;
    }

    public final boolean v() {
        return this.f;
    }

    public final void w(int i) {
        this.g = i;
    }

    public final void x(boolean z) {
        this.f = z;
    }

    private final void y(TextView textView, AssetList assetList) {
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

    private final void z(TextView textView, AssetList assetList) {
        if (kotlin.jvm.internal.k.a(assetList.getType(), "0")) {
            textView.setVisibility(0);
            textView.setGravity(81);
            if (assetList.getUpdateCount() != assetList.getVolumnCount()) {
                if (wa.b.f(this.h)) {
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String string = h().getString(R.string.program_update_to);
                    kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.program_update_to)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{this.h, Integer.valueOf(assetList.getUpdateCount())}, 2));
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
            if (wa.b.f(this.h)) {
                kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
                String string3 = h().getString(R.string.detail_season_over);
                kotlin.jvm.internal.k.e(string3, "mContext.getString(R.string.detail_season_over)");
                String str3 = String.format(string3, Arrays.copyOf(new Object[]{this.h}, 1));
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
