package mc;

import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import com.vod.ui.activity.VodCategoryActivity;
import com.vod.view.RadiusImageView;
import core.request.result.AssetList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r extends h {
    private final RadiusImageView a;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ i e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i iVar) {
            super(1);
            this.e = iVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_column_id", this.e.f());
            intent.putExtra("extra_column_code", this.e.c());
            intent.putExtra("extra_category_type", this.e.e());
            intent.putExtra("extra_play_entrance", "home_vod" + this.e.e());
            Intent intentPutExtra = intent.putExtra("extra_category_selected_alias", this.e.a());
            kotlin.jvm.internal.k.e(intentPutExtra, "intent .putExtra(VodCate…ED_ALIAS, adapter.mAlias)");
            return intentPutExtra;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mHorizonMore);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mHorizonMore)");
        this.a = (RadiusImageView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(i iVar, r rVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(iVar, "$adapter");
        kotlin.jvm.internal.k.f(rVar, "this$0");
        if (z) {
            ca.b bVarB = iVar.b();
            View view2 = ((RecyclerView.f0) rVar).itemView;
            kotlin.jvm.internal.k.e(view2, "itemView");
            ca.b.e(bVarB, view2, 0.0f, 2, null);
            return;
        }
        ca.b bVarB2 = iVar.b();
        View view3 = ((RecyclerView.f0) rVar).itemView;
        kotlin.jvm.internal.k.e(view3, "itemView");
        ca.b.h(bVarB2, view3, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Context context, i iVar, View view) {
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(iVar, "$adapter");
        ca.y.d(ca.y.a, context, VodCategoryActivity.class, null, new a(iVar), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(r rVar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        if (motionEvent.getAction() == 1) {
            rVar.a.performClick();
        }
        return true;
    }

    @Override // mc.h
    public void a(final i iVar, final Context context, List<AssetList> list, int i) {
        kotlin.jvm.internal.k.f(iVar, "adapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(list, "assetList");
        this.a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.o
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                r.e(iVar, this, view, z);
            }
        });
        this.a.setOnClickListener(new View.OnClickListener() { // from class: mc.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.f(context, iVar, view);
            }
        });
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: mc.q
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return r.g(this.a, view, motionEvent);
            }
        });
    }
}
