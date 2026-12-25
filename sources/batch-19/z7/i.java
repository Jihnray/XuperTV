package z7;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.p1;
import ca.q0;
import ca.v1;
import ca.y;
import com.main.R;
import com.module.bean.SeriesSeasonBean;
import com.vod.ui.activity.VodCategoryActivity;
import com.vod.ui.activity.VodDetailsActivity;
import core.request.result.AssetList;
import ee.l;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.z;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends c9.c<AssetList> {
    private String e;
    private int f;
    private ee.a<Boolean> g;
    private int h;
    private String i;
    private String j;
    private String k;
    private final ca.b l;
    private l<? super View, t> m;

    static final class a extends kotlin.jvm.internal.l implements l<Intent, Intent> {
        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_column_id", i.this.A());
            intent.putExtra("extra_column_code", i.this.y());
            intent.putExtra("extra_category_type", k9.d.a.r());
            intent.putExtra("extra_play_entrance", "");
            Intent intentPutExtra = intent.putExtra("extra_category_selected_alias", i.this.w());
            kotlin.jvm.internal.k.e(intentPutExtra, "intent .putExtra(VodCate…RY_SELECTED_ALIAS, alias)");
            return intentPutExtra;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements l<Intent, Intent> {
        final /* synthetic */ AssetList f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AssetList assetList) {
            super(1);
            this.f = assetList;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            String string;
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_column_id", i.this.z());
            intent.putExtra("extra_content_id", this.f.getContentId());
            intent.putExtra("extra_play_type", "0");
            intent.putExtra("extra_type", this.f.getType());
            intent.putExtra("extra_free", true);
            intent.putExtra("extra_umeng_event_key", p1.c.a.c());
            String programType = this.f.getProgramType();
            if (programType == null || (string = me.l.f0(programType).toString()) == null) {
                string = "";
            }
            intent.putExtra("extra_umeng_event_category", string);
            intent.putExtra("extra_ts", kotlin.jvm.internal.k.a(this.f.getContentType(), "1"));
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", i.this.x());
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai…AY_ENTRANCE, columnAlias)");
            return intentPutExtra;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, int i, ee.a<Boolean> aVar) {
        super(R.layout.item_free_area_vod_list, null, 2, null);
        kotlin.jvm.internal.k.f(str, "columnAlias");
        kotlin.jvm.internal.k.f(aVar, "mPressUpListener");
        this.e = str;
        this.f = i;
        this.g = aVar;
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(c9.g gVar, i iVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(iVar, "this$0");
        if (keyEvent.getAction() != 0 || i != 21 || gVar.getAdapterPosition() != 0) {
            return false;
        }
        iVar.g.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(c9.g gVar, i iVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(iVar, "this$0");
        ((RecyclerView.f0) gVar).itemView.setSelected(z);
        if (!z) {
            ca.b bVar = iVar.l;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.1f);
            return;
        }
        l<? super View, t> lVar = iVar.m;
        if (lVar != null) {
            kotlin.jvm.internal.k.e(view, "v");
            lVar.invoke(view);
        }
        ca.b bVar2 = iVar.l;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(c9.g gVar, i iVar, AssetList assetList, View view) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(iVar, "this$0");
        kotlin.jvm.internal.k.f(assetList, "$bean");
        if (gVar.getAdapterPosition() == g8.c.N0.b() - 1) {
            y.d(y.a, iVar.h(), VodCategoryActivity.class, null, iVar.new a(), 2, null);
        } else {
            y.d(y.a, iVar.h(), VodDetailsActivity.class, null, iVar.new b(assetList), 2, null);
        }
    }

    public final int A() {
        return this.f;
    }

    public final void B(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.j = str;
    }

    public final void C(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.i = str;
    }

    public final void D(int i) {
        this.h = i;
    }

    public final void E(l<? super View, t> lVar) {
        this.m = lVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final AssetList assetList) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(assetList, "bean");
        if (gVar.getAdapterPosition() == g8.c.N0.b() - 1) {
            int i = R.id.mLayoutMore;
            gVar.e(i, true).d(R.id.mVideoNameText, 4).d(R.id.mPosterImg, 4);
            ((View) gVar.a(i)).setBackgroundDrawable(v2.c.b(h(), R.mipmap.bg_vod_more, true));
        } else {
            c9.g gVarE = gVar.e(R.id.mLayoutMore, false);
            int i2 = R.id.mVideoNameText;
            c9.g gVarE2 = gVarE.e(i2, true);
            int i3 = R.id.mPosterImg;
            gVarE2.e(i3, true);
            String name = assetList.getName();
            if (wa.b.f(name)) {
                i2.b.b("FreeVodItemAdapter", "name:" + name, new Object[0]);
                SeriesSeasonBean seriesSeasonBeanA = new v1().a(name);
                String name2 = seriesSeasonBeanA.getName();
                this.k = seriesSeasonBeanA.getSeason();
                gVar.c(i2, name2);
            }
            F((TextView) gVar.a(R.id.mVideoStateText), assetList);
            Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
            q0 q0Var = q0.a;
            List posterList = assetList.getPosterList();
            q0.a aVar = q0.a.d;
            ImageView imageView = (ImageView) gVar.a(i3);
            Context contextH = h();
            kotlin.jvm.internal.k.e(drawableA, "placeholder");
            q0Var.o(posterList, aVar, imageView, contextH, drawableA, 0);
        }
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: z7.f
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                return i.t(gVar, this, view, i4, keyEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: z7.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                i.u(gVar, this, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: z7.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.v(gVar, this, assetList, view);
            }
        });
    }

    public final String w() {
        return this.j;
    }

    public final String x() {
        return this.e;
    }

    public final String y() {
        return this.i;
    }

    public final int z() {
        return this.h;
    }

    private final void F(TextView textView, AssetList assetList) {
        if (kotlin.jvm.internal.k.a(assetList.getType(), "0")) {
            textView.setVisibility(0);
            textView.setGravity(81);
            if (assetList.getUpdateCount() != assetList.getVolumnCount()) {
                if (wa.b.f(this.k)) {
                    z zVar = z.a;
                    String string = h().getString(R.string.program_update_to);
                    kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.program_update_to)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{this.k, Integer.valueOf(assetList.getUpdateCount())}, 2));
                    kotlin.jvm.internal.k.e(str, "format(format, *args)");
                    textView.setText(str);
                    return;
                }
                z zVar2 = z.a;
                String string2 = h().getString(R.string.detail_temp_set);
                kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.detail_temp_set)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(assetList.getUpdateCount())}, 1));
                kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                textView.setText(str2);
                return;
            }
            z zVar3 = z.a;
            String string3 = h().getString(R.string.detail_season_over);
            kotlin.jvm.internal.k.e(string3, "mContext.getString(R.string.detail_season_over)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{this.k}, 1));
            kotlin.jvm.internal.k.e(str3, "format(format, *args)");
            textView.setText(str3);
            return;
        }
        textView.setVisibility(8);
    }

    public int getItemCount() {
        int itemCount = super.getItemCount();
        g8.c.a aVar = g8.c.N0;
        if (itemCount > aVar.b()) {
            return aVar.b();
        }
        return super.getItemCount();
    }
}
