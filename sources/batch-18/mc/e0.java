package mc;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.SeriesSeasonBean;
import com.vod.R;
import com.vod.ui.activity.VodDetailsActivity;
import com.vod.view.RadiusImageView;
import core.request.result.AssetList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e0 extends y {
    private final LinearLayout a;
    private final RadiusImageView b;
    private final TextView c;
    private final TextView d;
    private String e;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;
        final /* synthetic */ z f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AssetList assetList, z zVar) {
            super(1);
            this.e = assetList;
            this.f = zVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_column_id", this.f.d());
            intent.putExtra("extra_play_type", "0");
            intent.putExtra("extra_free", false);
            intent.putExtra("extra_umeng_event_key", ca.p1.c.a.b());
            intent.putExtra("extra_umeng_event_category", this.f.e());
            intent.putExtra("extra_ts", kotlin.jvm.internal.k.a(this.e.getContentType(), "1"));
            intent.putExtra("extra_play_entrance", "home_vod");
            Intent intentPutExtra = intent.putExtra("extra_restrict", false);
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai…ty.EXTRA_RESTRICT, false)");
            return intentPutExtra;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mVerticalItem);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mVerticalItem)");
        this.a = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mIvPoster);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mIvPoster)");
        this.b = (RadiusImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.mTvName);
        kotlin.jvm.internal.k.e(viewFindViewById3, "itemView.findViewById(R.id.mTvName)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.mTextSeries);
        kotlin.jvm.internal.k.e(viewFindViewById4, "itemView.findViewById(R.id.mTextSeries)");
        this.d = (TextView) viewFindViewById4;
        this.e = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(z zVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(zVar, "$adapter");
        if (keyEvent.getAction() != 0 || i != 19) {
            return false;
        }
        ee.l<KeyEvent, Boolean> lVarG = zVar.g();
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return ((Boolean) lVarG.invoke(keyEvent)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(z zVar, e0 e0Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(zVar, "$adapter");
        kotlin.jvm.internal.k.f(e0Var, "this$0");
        if (z) {
            ca.b bVarB = zVar.b();
            View view2 = ((RecyclerView.f0) e0Var).itemView;
            kotlin.jvm.internal.k.e(view2, "itemView");
            ca.b.e(bVarB, view2, 0.0f, 2, null);
            return;
        }
        ca.b bVarB2 = zVar.b();
        View view3 = ((RecyclerView.f0) e0Var).itemView;
        kotlin.jvm.internal.k.e(view3, "itemView");
        ca.b.h(bVarB2, view3, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(z zVar, Context context, AssetList assetList, View view) {
        kotlin.jvm.internal.k.f(zVar, "$adapter");
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(assetList, "$data");
        if (zVar.h()) {
            return;
        }
        ca.y.d(ca.y.a, context, VodDetailsActivity.class, null, new a(assetList, zVar), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(e0 e0Var, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(e0Var, "this$0");
        if (motionEvent.getAction() == 1) {
            e0Var.a.callOnClick();
        }
        return true;
    }

    @Override // mc.y
    public void a(final z zVar, final Context context, List<AssetList> list, int i) {
        kotlin.jvm.internal.k.f(zVar, "adapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(list, "assetList");
        this.a.setOnKeyListener(new View.OnKeyListener() { // from class: mc.a0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return e0.f(zVar, view, i2, keyEvent);
            }
        });
        this.a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.b0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                e0.g(zVar, this, view, z);
            }
        });
        if (zVar.h()) {
            this.c.setText(" ");
            this.b.setBackgroundResource(R.drawable.bg_placehoder);
            return;
        }
        final AssetList assetList = list.get(i);
        this.c.setText(assetList.getMShowName());
        String name = assetList.getName();
        if (wa.b.f(name)) {
            i2.b.b("ColumnVerticalAdapter", "name:" + name + ";mShowName:" + assetList.getMShowName(), new Object[0]);
            SeriesSeasonBean seriesSeasonBeanA = new ca.v1().a(name);
            seriesSeasonBeanA.getName();
            this.e = seriesSeasonBeanA.getSeason();
        }
        j(context, this.d, assetList);
        this.b.setBackgroundResource(0);
        ca.q0.l(ca.q0.a, assetList.getMIconPosterUrl(), this.b, context, R.drawable.bg_placehoder, 0, 16, null);
        this.a.setOnClickListener(new View.OnClickListener() { // from class: mc.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e0.h(zVar, context, assetList, view);
            }
        });
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: mc.d0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return e0.i(this.a, view, motionEvent);
            }
        });
    }

    private final void j(Context context, TextView textView, AssetList assetList) {
        if (kotlin.jvm.internal.k.a(assetList.getType(), "0")) {
            textView.setVisibility(0);
            textView.setGravity(81);
            if (assetList.getUpdateCount() != assetList.getVolumnCount()) {
                if (wa.b.f(this.e)) {
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String string = context.getString(R.string.program_update_to);
                    kotlin.jvm.internal.k.e(string, "context.getString(R.string.program_update_to)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{this.e, Integer.valueOf(assetList.getUpdateCount())}, 2));
                    kotlin.jvm.internal.k.e(str, "format(format, *args)");
                    textView.setText(str);
                    return;
                }
                kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
                String string2 = context.getString(R.string.detail_temp_set);
                kotlin.jvm.internal.k.e(string2, "context.getString(R.string.detail_temp_set)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(assetList.getUpdateCount())}, 1));
                kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                textView.setText(str2);
                return;
            }
            kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
            String string3 = context.getString(R.string.detail_season_over);
            kotlin.jvm.internal.k.e(string3, "context.getString(R.string.detail_season_over)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{this.e}, 1));
            kotlin.jvm.internal.k.e(str3, "format(format, *args)");
            textView.setText(str3);
            return;
        }
        textView.setVisibility(8);
    }
}
