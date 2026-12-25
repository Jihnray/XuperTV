package mc;

import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import com.vod.ui.activity.VodCategoryActivity;
import core.request.result.AssetList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i0 extends y {
    private final ImageView a;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ z e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z zVar) {
            super(1);
            this.e = zVar;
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
    public i0(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mVerticalMore);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mVerticalMore)");
        this.a = (ImageView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(z zVar, i0 i0Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(zVar, "$adapter");
        kotlin.jvm.internal.k.f(i0Var, "this$0");
        if (z) {
            ca.b bVarB = zVar.b();
            View view2 = ((RecyclerView.f0) i0Var).itemView;
            kotlin.jvm.internal.k.e(view2, "itemView");
            ca.b.e(bVarB, view2, 0.0f, 2, null);
            return;
        }
        ca.b bVarB2 = zVar.b();
        View view3 = ((RecyclerView.f0) i0Var).itemView;
        kotlin.jvm.internal.k.e(view3, "itemView");
        ca.b.h(bVarB2, view3, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Context context, z zVar, View view) {
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(zVar, "$adapter");
        ca.y.d(ca.y.a, context, VodCategoryActivity.class, null, new a(zVar), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(i0 i0Var, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(i0Var, "this$0");
        if (motionEvent.getAction() == 1) {
            i0Var.a.performClick();
        }
        return true;
    }

    @Override // mc.y
    public void a(final z zVar, final Context context, List<AssetList> list, int i) {
        kotlin.jvm.internal.k.f(zVar, "adapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(list, "assetList");
        this.a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.f0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                i0.e(zVar, this, view, z);
            }
        });
        this.a.setOnClickListener(new View.OnClickListener() { // from class: mc.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.f(context, zVar, view);
            }
        });
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: mc.h0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return i0.g(this.a, view, motionEvent);
            }
        });
    }
}
