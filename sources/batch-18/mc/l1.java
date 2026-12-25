package mc;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l1 extends c9.c<nc.f> {
    private String e;
    private String f;
    private ee.l<? super Integer, td.t> g;
    private int h;
    private final String i;

    public static final class a extends c9.c<nc.f> {
        private String e;
        private String f;
        private ee.l<? super Integer, td.t> g;
        private final String h;
        private int i;

        public a() {
            super(R.layout.item_select_subtitle_audio_sub_big_color, null, 2, null);
            this.e = "";
            this.f = "";
            this.h = "SubtitleColorSizeItemAdapter";
            this.i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(c9.g gVar, a aVar, nc.f fVar, View view) {
            kotlin.jvm.internal.k.f(gVar, "$holder");
            kotlin.jvm.internal.k.f(aVar, "this$0");
            kotlin.jvm.internal.k.f(fVar, "$bean");
            if (((RecyclerView.f0) gVar).itemView.isSelected()) {
                return;
            }
            ee.l<? super Integer, td.t> lVar = aVar.g;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(fVar.a()));
            }
            aVar.i = fVar.a();
            aVar.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @SuppressLint({"NotifyDataSetChanged"})
        /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
        public void e(final c9.g gVar, final nc.f fVar) {
            kotlin.jvm.internal.k.f(gVar, "holder");
            kotlin.jvm.internal.k.f(fVar, "bean");
            ((RecyclerView.f0) gVar).itemView.setSelected(this.i == fVar.a());
            ((TextView) gVar.a(R.id.tvName)).setText(fVar.b());
            if (((RecyclerView.f0) gVar).itemView.isSelected()) {
                ((ImageView) gVar.a(R.id.ivIcon)).setVisibility(0);
            } else {
                ((ImageView) gVar.a(R.id.ivIcon)).setVisibility(8);
            }
            ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.k1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l1.a.r(gVar, this, fVar, view);
                }
            });
        }

        public final void s(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.e = str;
        }

        public final void t(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.f = str;
        }

        public final void u(ee.l<? super Integer, td.t> lVar) {
            this.g = lVar;
        }

        public final void v(int i) {
            this.i = i;
        }
    }

    public l1() {
        super(R.layout.item_select_subtitle_audio_sub_big_color, null, 2, null);
        this.e = "";
        this.f = "";
        this.h = 2;
        this.i = "SubtitleColorSizeItemAdapter";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(c9.g gVar, nc.f fVar, l1 l1Var, View view) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(fVar, "$bean");
        kotlin.jvm.internal.k.f(l1Var, "this$0");
        if (((RecyclerView.f0) gVar).itemView.isSelected()) {
            return;
        }
        l1Var.h = fVar.a();
        ee.l<? super Integer, td.t> lVar = l1Var.g;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(fVar.a()));
        }
        l1Var.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"NotifyDataSetChanged"})
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final nc.f fVar) {
        int color;
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(fVar, "bean");
        ((RecyclerView.f0) gVar).itemView.setSelected(this.h == fVar.a());
        int i = R.id.tvName;
        TextView textView = (TextView) gVar.a(i);
        ((TextView) gVar.a(i)).setText(fVar.b());
        LinearLayout linearLayout = (LinearLayout) gVar.a(R.id.mLlName);
        if (((RecyclerView.f0) gVar).itemView.isSelected()) {
            ((ImageView) gVar.a(R.id.ivIcon)).setVisibility(0);
        } else {
            ((ImageView) gVar.a(R.id.ivIcon)).setVisibility(8);
        }
        if (fVar.a() == 3) {
            color = h().getResources().getColor(R.color.color_ffffff);
            linearLayout.setBackgroundColor(h().getResources().getColor(R.color.black));
        } else if (fVar.a() == 1) {
            color = h().getResources().getColor(R.color.color_f6e33f);
            linearLayout.setBackgroundColor(h().getResources().getColor(R.color.color_00ffffff));
        } else {
            color = h().getResources().getColor(R.color.color_ffffff);
            linearLayout.setBackgroundColor(h().getResources().getColor(R.color.color_00ffffff));
        }
        textView.setTextColor(color);
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l1.r(gVar, fVar, this, view);
            }
        });
    }

    public final void s(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.e = str;
    }

    public final void t(int i) {
        this.h = i;
    }

    public final void u(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.f = str;
    }

    public final void v(ee.l<? super Integer, td.t> lVar) {
        this.g = lVar;
    }
}
