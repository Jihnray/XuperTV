package i8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.v1;
import com.mine.R;
import com.module.bean.SeriesSeasonBean;
import core.request.result.SubscribeData;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u0 extends c9.c<SubscribeData> {
    private ca.b e;
    private boolean f;
    private ee.l<? super Boolean, td.t> g;
    private ee.a<td.t> h;
    private ee.p<? super Boolean, ? super SubscribeData, td.t> i;
    private RecyclerView j;
    private String k;

    private final void C(TextView textView, SubscribeData subscribeData) {
        textView.setTextColor(-1);
        if (kotlin.jvm.internal.k.a("1", subscribeData.getType()) || kotlin.jvm.internal.k.a("3", subscribeData.getType()) || subscribeData.getVolumnCount() == 1) {
            textView.setVisibility(8);
            return;
        }
        if (subscribeData.getUpdateCount() == subscribeData.getVolumnCount()) {
            if (wa.b.f(this.k)) {
                textView.setVisibility(0);
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String string = h().getString(R.string.detail_season_over);
                kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.detail_season_over)");
                String str = String.format(string, Arrays.copyOf(new Object[]{this.k}, 1));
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
        if (wa.b.f(this.k)) {
            kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
            String string2 = h().getString(R.string.program_update_to);
            kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.program_update_to)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.k, Integer.valueOf(subscribeData.getUpdateCount())}, 2));
            kotlin.jvm.internal.k.e(str2, "format(format, *args)");
            textView.setText(str2);
            return;
        }
        kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
        String string3 = h().getString(R.string.detail_temp_set);
        kotlin.jvm.internal.k.e(string3, "mContext.getString(R.string.detail_temp_set)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(subscribeData.getUpdateCount())}, 1));
        kotlin.jvm.internal.k.e(str3, "format(format, *args)");
        textView.setText(str3);
    }

    public u0() {
        super(R.layout.item_vod_record_list, null, 2, null);
        this.e = new ca.b();
        this.k = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(c9.g gVar, u0 u0Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i == 19) {
            int adapterPosition = gVar.getAdapterPosition();
            if (adapterPosition != 0 && adapterPosition != 1 && adapterPosition != 2 && adapterPosition != 3 && adapterPosition != 4) {
                return false;
            }
            ee.a<td.t> aVar = u0Var.h;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            if (i == 21) {
                if (gVar.getAdapterPosition() % 5 == 0) {
                    ee.l<? super Boolean, td.t> lVar = u0Var.g;
                    if (lVar == null) {
                        return false;
                    }
                    lVar.invoke(Boolean.TRUE);
                    return false;
                }
                ee.l<? super Boolean, td.t> lVar2 = u0Var.g;
                if (lVar2 == null) {
                    return false;
                }
                lVar2.invoke(Boolean.FALSE);
                return false;
            }
            if (i != 22) {
                return false;
            }
            if (gVar.getAdapterPosition() != u0Var.getItemCount() - 1) {
                if (gVar.getAdapterPosition() % 5 != 4) {
                    return false;
                }
                RecyclerView recyclerView = u0Var.j;
                if (recyclerView != null) {
                    View view2 = ((RecyclerView.f0) gVar).itemView;
                    kotlin.jvm.internal.k.e(view2, "holder.itemView");
                    View childAt = recyclerView.getChildAt(u0Var.y(view2) + 1);
                    if (childAt != null) {
                        childAt.requestFocus();
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(c9.g gVar, u0 u0Var, View view, View view2, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        kotlin.jvm.internal.k.f(view, "$broader");
        ((TextView) gVar.a(R.id.tvUpdateNum)).setSelected(z);
        if (gVar.getAdapterPosition() % 5 == 0) {
            if (z) {
                ee.l<? super Boolean, td.t> lVar = u0Var.g;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            } else {
                ee.l<? super Boolean, td.t> lVar2 = u0Var.g;
                if (lVar2 != null) {
                    lVar2.invoke(Boolean.FALSE);
                }
            }
        }
        if (z) {
            ((TextView) gVar.a(R.id.tvVideoName)).setSelected(true);
            view.setBackgroundResource(R.drawable.poster_focus_nohalo);
            ca.b bVar = u0Var.e;
            kotlin.jvm.internal.k.e(view2, "v");
            bVar.c(view2, 1.1f);
            if (u0Var.f) {
                gVar.e(R.id.rlCancel, true);
                return;
            }
            return;
        }
        ((TextView) gVar.a(R.id.tvVideoName)).setSelected(false);
        view.setBackgroundColor(0);
        ca.b bVar2 = u0Var.e;
        kotlin.jvm.internal.k.e(view2, "v");
        bVar2.f(view2, 1.1f);
        if (u0Var.f) {
            gVar.e(R.id.rlCancel, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(u0 u0Var, c9.g gVar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (u0Var.f) {
            if (motionEvent.getAction() == 0) {
                gVar.e(R.id.rlCancel, true);
            } else if (motionEvent.getAction() == 1) {
                gVar.e(R.id.rlCancel, false);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(u0 u0Var, SubscribeData subscribeData, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        kotlin.jvm.internal.k.f(subscribeData, "$bean");
        ee.p<? super Boolean, ? super SubscribeData, td.t> pVar = u0Var.i;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(u0Var.f), subscribeData);
        }
    }

    private final int y(View view) {
        RecyclerView recyclerView = this.j;
        int childCount = recyclerView != null ? recyclerView.getChildCount() : 0;
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerView2 = this.j;
            if (kotlin.jvm.internal.k.a(view, recyclerView2 != null ? recyclerView2.getChildAt(i) : null)) {
                return i;
            }
        }
        return 0;
    }

    public final void A(boolean z) {
        this.f = z;
    }

    public final void D(ee.p<? super Boolean, ? super SubscribeData, td.t> pVar) {
        this.i = pVar;
    }

    public final void E(ee.a<td.t> aVar) {
        this.h = aVar;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.j = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final SubscribeData subscribeData) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(subscribeData, "bean");
        ca.q0 q0Var = ca.q0.a;
        String strI = q0Var.i(subscribeData.getPosterList(), kotlin.jvm.internal.k.a("3", subscribeData.getType()) ? ca.q0.a.f : ca.q0.a.d);
        Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
        ImageView imageView = (ImageView) gVar.a(R.id.ivProPoster);
        Context contextH = h();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        ca.q0.m(q0Var, strI, imageView, contextH, drawableA, 0, null, 48, null);
        C((TextView) gVar.a(R.id.tvUpdateNum), subscribeData);
        B(subscribeData, (TextView) gVar.a(R.id.tvdDtailsSroce));
        c9.g gVarE = gVar.e(R.id.tvTagSubtitle, subscribeData.getMoreSubtitle() == 1 && kotlin.jvm.internal.k.a(subscribeData.getType(), "1"));
        int i = R.id.tvTsTag;
        String contentType = subscribeData.getContentType();
        c9.g gVarE2 = gVarE.e(i, contentType != null ? contentType.equals("1") : false).e(R.id.mImg4kTag, kotlin.jvm.internal.k.a(subscribeData.getContentType(), "3") && k2.a.a.a().I());
        int i2 = R.id.tvTopicTag;
        String type = subscribeData.getType();
        gVarE2.e(i2, type != null ? type.equals("3") : false);
        String strC = m2.i.c(subscribeData.getName(), subscribeData.getAlias());
        if (wa.b.f(strC)) {
            i2.b.b("SubscribeAdapter", "name:" + strC, new Object[0]);
            v1 v1Var = new v1();
            kotlin.jvm.internal.k.e(strC, "textName");
            SeriesSeasonBean seriesSeasonBeanA = v1Var.a(strC);
            String name = seriesSeasonBeanA.getName();
            this.k = seriesSeasonBeanA.getSeason();
            gVar.c(R.id.tvVideoName, name);
        }
        final View view = (View) gVar.a(R.id.broader);
        if (this.f && ((RecyclerView.f0) gVar).itemView.hasFocus()) {
            gVar.e(R.id.rlCancel, true);
        } else {
            gVar.e(R.id.rlCancel, false);
        }
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.q0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                return u0.u(gVar, this, view2, i3, keyEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.r0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                u0.v(gVar, this, view, view2, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnTouchListener(new View.OnTouchListener() { // from class: i8.s0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return u0.w(this.a, gVar, view2, motionEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: i8.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                u0.x(this.a, subscribeData, view2);
            }
        });
    }

    public final void z(ee.l<? super Boolean, td.t> lVar) {
        this.g = lVar;
    }

    private final void B(SubscribeData subscribeData, TextView textView) {
        if (subscribeData.getScore() <= 0.0f) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        SpannableString spannableString = new SpannableString(String.valueOf(subscribeData.getScore()));
        spannableString.setSpan(new TextAppearanceSpan(h(), R.style.style_movie_rate_large), 0, 1, 33);
        spannableString.setSpan(new TextAppearanceSpan(h(), R.style.style_movie_rate_small), 2, 3, 33);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }
}
