package mc;

import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.SeriesSeasonBean;
import com.vod.R;
import core.request.result.AssetList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q2 extends c9.c<AssetList> {
    private ca.b e;
    private c9.g f;
    private c1 g;
    private String h;

    public q2(int i) {
        super(i, null, 2, null);
        this.e = new ca.b();
        this.h = "";
    }

    private final void x(TextView textView, AssetList assetList) {
        textView.setTextColor(-1);
        if (kotlin.jvm.internal.k.a("1", assetList.getType()) || kotlin.jvm.internal.k.a("3", assetList.getType()) || assetList.getVolumnCount() == 1) {
            textView.setVisibility(8);
            return;
        }
        if (assetList.getUpdateCount() == assetList.getVolumnCount()) {
            if (wa.b.f(this.h)) {
                textView.setVisibility(0);
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String string = h().getString(R.string.detail_season_over);
                kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.detail_season_over)");
                String str = String.format(string, Arrays.copyOf(new Object[]{this.h}, 1));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                textView.setText(str);
                textView.setTextColor(h().getResources().getColor(R.color.color_ffffff));
                textView.setGravity(81);
                return;
            }
            return;
        }
        textView.setVisibility(0);
        textView.setGravity(81);
        if (wa.b.f(this.h)) {
            kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
            String string2 = h().getString(R.string.program_update_to);
            kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.program_update_to)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.h, Integer.valueOf(assetList.getUpdateCount())}, 2));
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
    public static final void t(q2 q2Var, c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(q2Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (!z) {
            ((TextView) gVar.a(R.id.tvVideoState)).setSelected(false);
            ((TextView) gVar.a(R.id.tvVideoName)).setSelected(false);
            ca.b bVar = q2Var.e;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.1f);
            ((RecyclerView.f0) gVar).itemView.setTag(Boolean.FALSE);
            return;
        }
        q2Var.f = gVar;
        ((TextView) gVar.a(R.id.tvVideoState)).setSelected(true);
        ((TextView) gVar.a(R.id.tvVideoName)).setSelected(true);
        ((RecyclerView.f0) gVar).itemView.setTag(Boolean.TRUE);
        ca.b bVar2 = q2Var.e;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(q2 q2Var, c9.g gVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(q2Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        c1 c1Var = q2Var.g;
        if (c1Var == null) {
            return false;
        }
        kotlin.jvm.internal.k.e(view, "v");
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return c1Var.a(view, i, keyEvent, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(q2 q2Var, AssetList assetList, c9.g gVar, View view) {
        kotlin.jvm.internal.k.f(q2Var, "this$0");
        kotlin.jvm.internal.k.f(assetList, "$bean");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        c1 c1Var = q2Var.g;
        if (c1Var != null) {
            c1Var.b(assetList, gVar.getAdapterPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final AssetList assetList) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(assetList, "bean");
        String strC = m2.i.c(assetList.getName(), assetList.getAlias());
        boolean z = false;
        if (wa.b.f(strC)) {
            i2.b.b("VodSearchNewAdapter", "name:" + strC, new Object[0]);
            ca.v1 v1Var = new ca.v1();
            kotlin.jvm.internal.k.e(strC, "textName");
            SeriesSeasonBean seriesSeasonBeanA = v1Var.a(strC);
            String name = seriesSeasonBeanA.getName();
            this.h = seriesSeasonBeanA.getSeason();
            gVar.c(R.id.tvVideoName, name);
        }
        ca.q0.p(ca.q0.a, assetList.getPosterList(), ca.q0.a.d, (ImageView) gVar.a(R.id.ivVideoPoster), h(), R.drawable.bg_placehoder, 0, 32, null);
        x((TextView) gVar.a(R.id.tvVideoState), assetList);
        y((TextView) gVar.a(R.id.tvVideoScore), assetList);
        c9.g gVarE = gVar.e(R.id.ivVideoTsTag, "1".equals(assetList.getContentType())).e(R.id.ivVideo4kTag, kotlin.jvm.internal.k.a(assetList.getContentType(), "3") && k2.a.a.a().I());
        int i = R.id.ivVideoSubtitleTag;
        if (1 == assetList.getMoreSubtitle() && kotlin.jvm.internal.k.a(assetList.getType(), "1")) {
            z = true;
        }
        gVarE.e(i, z);
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.n2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                q2.t(this.a, gVar, view, z2);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: mc.o2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return q2.u(this.a, gVar, view, i2, keyEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.p2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q2.v(this.a, assetList, gVar, view);
            }
        });
    }

    public final void w(c1 c1Var) {
        this.g = c1Var;
    }

    private final void y(TextView textView, AssetList assetList) {
        if (assetList.getScore() <= 0.0f) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        SpannableString spannableString = new SpannableString(String.valueOf(assetList.getScore()));
        spannableString.setSpan(new TextAppearanceSpan(h(), R.style.style_movie_rate_large), 0, 1, 33);
        spannableString.setSpan(new TextAppearanceSpan(h(), R.style.style_movie_rate_small), 2, 3, 33);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }
}
