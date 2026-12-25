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
import core.request.result.FavoriteList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m extends c9.c<FavoriteList> {
    private ca.b e;
    private boolean f;
    private ee.l<? super Boolean, td.t> g;
    private ee.a<td.t> h;
    private ee.p<? super Boolean, ? super FavoriteList, td.t> i;
    private RecyclerView j;
    private String k;

    private final void C(TextView textView, FavoriteList favoriteList) {
        textView.setTextColor(-1);
        if (kotlin.jvm.internal.k.a("1", favoriteList.getType()) || kotlin.jvm.internal.k.a("3", favoriteList.getType()) || favoriteList.getVolumnCount() == 1) {
            textView.setVisibility(8);
            return;
        }
        if (favoriteList.getUpdateCount() == favoriteList.getVolumnCount()) {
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
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.k, Integer.valueOf(favoriteList.getUpdateCount())}, 2));
            kotlin.jvm.internal.k.e(str2, "format(format, *args)");
            textView.setText(str2);
            return;
        }
        kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
        String string3 = h().getString(R.string.detail_temp_set);
        kotlin.jvm.internal.k.e(string3, "mContext.getString(R.string.detail_temp_set)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(favoriteList.getUpdateCount())}, 1));
        kotlin.jvm.internal.k.e(str3, "format(format, *args)");
        textView.setText(str3);
    }

    public m() {
        super(R.layout.item_vod_record_list, null, 2, null);
        this.e = new ca.b();
        this.k = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(c9.g gVar, m mVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(mVar, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i == 19) {
            int adapterPosition = gVar.getAdapterPosition();
            if (adapterPosition != 0 && adapterPosition != 1 && adapterPosition != 2 && adapterPosition != 3 && adapterPosition != 4) {
                return false;
            }
            ee.a<td.t> aVar = mVar.h;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            if (i == 21) {
                if (gVar.getAdapterPosition() % 5 == 0) {
                    ee.l<? super Boolean, td.t> lVar = mVar.g;
                    if (lVar == null) {
                        return false;
                    }
                    lVar.invoke(Boolean.TRUE);
                    return false;
                }
                ee.l<? super Boolean, td.t> lVar2 = mVar.g;
                if (lVar2 == null) {
                    return false;
                }
                lVar2.invoke(Boolean.FALSE);
                return false;
            }
            if (i != 22) {
                return false;
            }
            if (gVar.getAdapterPosition() != mVar.getItemCount() - 1) {
                if (gVar.getAdapterPosition() % 5 != 4) {
                    return false;
                }
                RecyclerView recyclerView = mVar.j;
                if (recyclerView != null) {
                    View view2 = ((RecyclerView.f0) gVar).itemView;
                    kotlin.jvm.internal.k.e(view2, "holder.itemView");
                    View childAt = recyclerView.getChildAt(mVar.y(view2) + 1);
                    if (childAt != null) {
                        childAt.requestFocus();
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(c9.g gVar, m mVar, View view, View view2, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(mVar, "this$0");
        kotlin.jvm.internal.k.f(view, "$broader");
        ((TextView) gVar.a(R.id.tvUpdateNum)).setSelected(z);
        if (gVar.getAdapterPosition() % 5 == 0) {
            if (z) {
                ee.l<? super Boolean, td.t> lVar = mVar.g;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            } else {
                ee.l<? super Boolean, td.t> lVar2 = mVar.g;
                if (lVar2 != null) {
                    lVar2.invoke(Boolean.FALSE);
                }
            }
        }
        if (z) {
            ((TextView) gVar.a(R.id.tvVideoName)).setSelected(true);
            view.setBackgroundResource(R.drawable.poster_focus_nohalo);
            ca.b bVar = mVar.e;
            kotlin.jvm.internal.k.e(view2, "v");
            bVar.c(view2, 1.1f);
            if (mVar.f) {
                gVar.e(R.id.rlCancel, true);
                return;
            }
            return;
        }
        ((TextView) gVar.a(R.id.tvVideoName)).setSelected(false);
        view.setBackgroundColor(0);
        ca.b bVar2 = mVar.e;
        kotlin.jvm.internal.k.e(view2, "v");
        bVar2.f(view2, 1.1f);
        if (mVar.f) {
            gVar.e(R.id.rlCancel, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(m mVar, c9.g gVar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(mVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (mVar.f) {
            if (motionEvent.getAction() == 0) {
                gVar.e(R.id.rlCancel, true);
            } else if (motionEvent.getAction() == 1) {
                gVar.e(R.id.rlCancel, false);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(m mVar, FavoriteList favoriteList, View view) {
        kotlin.jvm.internal.k.f(mVar, "this$0");
        kotlin.jvm.internal.k.f(favoriteList, "$bean");
        ee.p<? super Boolean, ? super FavoriteList, td.t> pVar = mVar.i;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(mVar.f), favoriteList);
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

    public final void D(ee.p<? super Boolean, ? super FavoriteList, td.t> pVar) {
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
    public void e(final c9.g gVar, final FavoriteList favoriteList) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(favoriteList, "bean");
        ca.q0 q0Var = ca.q0.a;
        String strI = q0Var.i(favoriteList.getPosterList(), kotlin.jvm.internal.k.a("3", favoriteList.getType()) ? ca.q0.a.f : ca.q0.a.d);
        Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
        ImageView imageView = (ImageView) gVar.a(R.id.ivProPoster);
        Context contextH = h();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        ca.q0.m(q0Var, strI, imageView, contextH, drawableA, 0, null, 48, null);
        B(favoriteList, (TextView) gVar.a(R.id.tvdDtailsSroce));
        c9.g gVarE = gVar.e(R.id.tvTagSubtitle, favoriteList.getMoreSubtitle() == 1 && kotlin.jvm.internal.k.a(favoriteList.getType(), "1"));
        int i = R.id.tvTsTag;
        String contentType = favoriteList.getContentType();
        c9.g gVarE2 = gVarE.e(i, contentType != null ? contentType.equals("1") : false).e(R.id.mImg4kTag, kotlin.jvm.internal.k.a(favoriteList.getContentType(), "3") && k2.a.a.a().I());
        int i2 = R.id.tvTopicTag;
        String type = favoriteList.getType();
        gVarE2.e(i2, type != null ? type.equals("3") : false);
        String strC = m2.i.c(favoriteList.getName(), favoriteList.getAlias());
        if (wa.b.f(strC)) {
            i2.b.b("FavoriteAdapter", "name:" + strC, new Object[0]);
            v1 v1Var = new v1();
            kotlin.jvm.internal.k.e(strC, "textName");
            SeriesSeasonBean seriesSeasonBeanA = v1Var.a(strC);
            String name = seriesSeasonBeanA.getName();
            this.k = seriesSeasonBeanA.getSeason();
            gVar.c(R.id.tvVideoName, name);
        } else {
            this.k = "";
            gVar.c(R.id.tvVideoName, "");
        }
        C((TextView) gVar.a(R.id.tvUpdateNum), favoriteList);
        if (m2.i.f()) {
            ((View) gVar.a(i2)).setBackgroundResource(R.mipmap.vod_icon_tag_special_pt);
        } else {
            ((View) gVar.a(i2)).setBackgroundResource(R.mipmap.vod_icon_tag_special);
        }
        final View view = (View) gVar.a(R.id.broader);
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.i
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                return m.u(gVar, this, view2, i3, keyEvent);
            }
        });
        if (this.f && ((RecyclerView.f0) gVar).itemView.hasFocus()) {
            gVar.e(R.id.rlCancel, true);
        } else {
            gVar.e(R.id.rlCancel, false);
        }
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                m.v(gVar, this, view, view2, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnTouchListener(new View.OnTouchListener() { // from class: i8.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return m.w(this.a, gVar, view2, motionEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: i8.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m.x(this.a, favoriteList, view2);
            }
        });
    }

    public final void z(ee.l<? super Boolean, td.t> lVar) {
        this.g = lVar;
    }

    private final void B(FavoriteList favoriteList, TextView textView) {
        if (favoriteList.getScore() <= 0.0f) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        SpannableString spannableString = new SpannableString(String.valueOf(favoriteList.getScore()));
        spannableString.setSpan(new TextAppearanceSpan(h(), R.style.style_movie_rate_large), 0, 1, 33);
        spannableString.setSpan(new TextAppearanceSpan(h(), R.style.style_movie_rate_small), 2, 3, 33);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }
}
