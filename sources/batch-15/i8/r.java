package i8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import com.module.bean.Link;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r extends c9.c<j8.a> {
    private ca.b e;
    private boolean f;
    private ee.l<? super Boolean, td.t> g;
    private ee.a<td.t> h;
    private ee.p<? super Boolean, ? super j8.a, td.t> i;
    private RecyclerView j;

    private final void z(TextView textView, j8.a aVar) {
        textView.setTextColor(-1);
        textView.setVisibility(0);
        if (!aVar.a().getShelveType().equals("1")) {
            textView.setText(Html.fromHtml(h().getString(R.string.history_watched_series, aVar.a().getPlayIndexTitle())));
            return;
        }
        Link linkB = aVar.b();
        if (linkB == null || linkB.getRecordTime() <= 0) {
            return;
        }
        textView.setText(Html.fromHtml(h().getString(R.string.history_watched_movies, m2.d.m(((long) linkB.getRecordTime()) / 1000))));
    }

    public r() {
        super(R.layout.item_vod_record_list, null, 2, null);
        this.e = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(c9.g gVar, r rVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(rVar, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i == 19) {
            int adapterPosition = gVar.getAdapterPosition();
            if (adapterPosition != 0 && adapterPosition != 1 && adapterPosition != 2 && adapterPosition != 3 && adapterPosition != 4) {
                return false;
            }
            ee.a<td.t> aVar = rVar.h;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            if (i == 21) {
                if (gVar.getAdapterPosition() % 5 == 0) {
                    ee.l<? super Boolean, td.t> lVar = rVar.g;
                    if (lVar == null) {
                        return false;
                    }
                    lVar.invoke(Boolean.TRUE);
                    return false;
                }
                ee.l<? super Boolean, td.t> lVar2 = rVar.g;
                if (lVar2 == null) {
                    return false;
                }
                lVar2.invoke(Boolean.FALSE);
                return false;
            }
            if (i != 22) {
                return false;
            }
            if (gVar.getAdapterPosition() != rVar.getItemCount() - 1) {
                if (gVar.getAdapterPosition() % 5 != 4) {
                    return false;
                }
                RecyclerView recyclerView = rVar.j;
                if (recyclerView != null) {
                    View view2 = ((RecyclerView.f0) gVar).itemView;
                    kotlin.jvm.internal.k.e(view2, "holder.itemView");
                    View childAt = recyclerView.getChildAt(rVar.y(view2) + 1);
                    if (childAt != null) {
                        childAt.requestFocus();
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(c9.g gVar, View view, r rVar, View view2, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(view, "$broader");
        kotlin.jvm.internal.k.f(rVar, "this$0");
        if (z) {
            ((TextView) gVar.a(R.id.tvVideoName)).setSelected(true);
            ((TextView) gVar.a(R.id.tvUpdateNum)).setSelected(true);
            view.setBackgroundResource(R.drawable.poster_focus_nohalo);
            ca.b bVar = rVar.e;
            kotlin.jvm.internal.k.e(view2, "v");
            bVar.c(view2, 1.1f);
            if (rVar.f) {
                gVar.e(R.id.rlCancel, true);
                return;
            }
            return;
        }
        ((TextView) gVar.a(R.id.tvVideoName)).setSelected(false);
        ((TextView) gVar.a(R.id.tvUpdateNum)).setSelected(false);
        view.setBackgroundColor(0);
        ca.b bVar2 = rVar.e;
        kotlin.jvm.internal.k.e(view2, "v");
        bVar2.f(view2, 1.1f);
        if (rVar.f) {
            gVar.e(R.id.rlCancel, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(r rVar, c9.g gVar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (rVar.f) {
            if (motionEvent.getAction() == 0) {
                gVar.e(R.id.rlCancel, true);
            } else if (motionEvent.getAction() == 1) {
                gVar.e(R.id.rlCancel, false);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(r rVar, j8.a aVar, View view) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(aVar, "$bean");
        ee.p<? super Boolean, ? super j8.a, td.t> pVar = rVar.i;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(rVar.f), aVar);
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

    public final void A(ee.l<? super Boolean, td.t> lVar) {
        this.g = lVar;
    }

    public final void B(boolean z) {
        this.f = z;
    }

    public final void C(ee.p<? super Boolean, ? super j8.a, td.t> pVar) {
        this.i = pVar;
    }

    public final void D(ee.a<td.t> aVar) {
        this.h = aVar;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.j = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final j8.a aVar) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(aVar, "bean");
        Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
        ca.q0 q0Var = ca.q0.a;
        String albumPic = aVar.a().getAlbumPic();
        ImageView imageView = (ImageView) gVar.a(R.id.ivProPoster);
        Context contextH = h();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        ca.q0.m(q0Var, albumPic, imageView, contextH, drawableA, 0, null, 48, null);
        z((TextView) gVar.a(R.id.tvUpdateNum), aVar);
        gVar.c(R.id.tvVideoName, m2.i.c(aVar.a().getAlbumTitle(), aVar.a().getAlias())).e(R.id.mImg4kTag, kotlin.jvm.internal.k.a(aVar.a().getContentType(), "3") && k2.a.a.a().I());
        final View view = (View) gVar.a(R.id.broader);
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.n
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return r.u(gVar, this, view2, i, keyEvent);
            }
        });
        if (this.f && ((RecyclerView.f0) gVar).itemView.hasFocus()) {
            gVar.e(R.id.rlCancel, true);
        } else {
            gVar.e(R.id.rlCancel, false);
        }
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.o
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                r.v(gVar, view, this, view2, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnTouchListener(new View.OnTouchListener() { // from class: i8.p
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return r.w(this.a, gVar, view2, motionEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: i8.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                r.x(this.a, aVar, view2);
            }
        });
    }
}
