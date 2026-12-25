package mc;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import com.vod.ui.activity.VodDetailsActivity;
import com.vod.view.RadiusImageView;
import core.request.result.AssetList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends h {
    private final LinearLayout a;
    private final RadiusImageView b;
    private final TextView c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;
        final /* synthetic */ i f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AssetList assetList, i iVar) {
            super(1);
            this.e = assetList;
            this.f = iVar;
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
    public n(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mColumnHorizonItem);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mColumnHorizonItem)");
        this.a = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mIvPoster);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mIvPoster)");
        this.b = (RadiusImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.mTvName);
        kotlin.jvm.internal.k.e(viewFindViewById3, "itemView.findViewById(R.id.mTvName)");
        this.c = (TextView) viewFindViewById3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(i iVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(iVar, "$adapter");
        if (keyEvent.getAction() != 0 || i != 19) {
            return false;
        }
        ee.l<KeyEvent, Boolean> lVarG = iVar.g();
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return ((Boolean) lVarG.invoke(keyEvent)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(n nVar, i iVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(nVar, "this$0");
        kotlin.jvm.internal.k.f(iVar, "$adapter");
        if (z) {
            nVar.b.setForceFocus(true);
            ca.b bVarB = iVar.b();
            View view2 = ((RecyclerView.f0) nVar).itemView;
            kotlin.jvm.internal.k.e(view2, "itemView");
            ca.b.e(bVarB, view2, 0.0f, 2, null);
            return;
        }
        nVar.b.setForceFocus(false);
        ca.b bVarB2 = iVar.b();
        View view3 = ((RecyclerView.f0) nVar).itemView;
        kotlin.jvm.internal.k.e(view3, "itemView");
        ca.b.h(bVarB2, view3, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(i iVar, Context context, AssetList assetList, View view) {
        kotlin.jvm.internal.k.f(iVar, "$adapter");
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(assetList, "$data");
        if (iVar.h()) {
            return;
        }
        ca.y.d(ca.y.a, context, VodDetailsActivity.class, null, new a(assetList, iVar), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(n nVar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(nVar, "this$0");
        if (motionEvent.getAction() == 1) {
            nVar.c.callOnClick();
        }
        return true;
    }

    @Override // mc.h
    public void a(final i iVar, final Context context, List<AssetList> list, int i) {
        kotlin.jvm.internal.k.f(iVar, "adapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(list, "assetList");
        this.c.setOnKeyListener(new View.OnKeyListener() { // from class: mc.j
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return n.f(iVar, view, i2, keyEvent);
            }
        });
        this.c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                n.g(this.a, iVar, view, z);
            }
        });
        if (iVar.h()) {
            this.c.setText("");
            this.b.setBackgroundResource(R.drawable.bg_placehoder_vertical);
            return;
        }
        final AssetList assetList = list.get(i);
        this.c.setText(assetList.getMShowName());
        this.b.setBackgroundResource(0);
        ca.q0.l(ca.q0.a, assetList.getMIconPosterUrl(), this.b, context, R.drawable.bg_placehoder_vertical, 0, 16, null);
        this.c.setOnClickListener(new View.OnClickListener() { // from class: mc.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.h(iVar, context, assetList, view);
            }
        });
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: mc.m
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return n.i(this.a, view, motionEvent);
            }
        });
    }
}
