package mc;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.SeriesSeasonBean;
import com.vod.R;
import com.vod.ui.activity.ActorDetailsActivity;
import com.vod.ui.activity.VodDetailsActivity;
import core.request.result.PersonWorksInfo;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends c9.c<PersonWorksInfo> {
    private final SimpleDateFormat e;
    private boolean f;
    private int g;
    private int h;
    private String i;
    private final ca.b j;
    private com.open.leanback.widget.a k;
    private ee.p<? super View, ? super Boolean, td.t> l;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ PersonWorksInfo e;
        final /* synthetic */ e f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(PersonWorksInfo personWorksInfo, e eVar) {
            super(1);
            this.e = personWorksInfo;
            this.f = eVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_play_type", "1");
            intent.putExtra("extra_restrict", this.f.y());
            intent.putExtra("extra_umeng_event_key", ca.p1.c.a.f());
            intent.putExtra("extra_column_id", this.f.w());
            intent.putExtra("extra_play_entrance", "detail/recommend");
            Intent intentPutExtra = intent.putExtra("extra_ts", kotlin.jvm.internal.k.a(this.e.getContentType(), "1"));
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai… bean.contentType == \"1\")");
            return intentPutExtra;
        }
    }

    public e() {
        super(R.layout.layout_item_actor_works, null, 2, null);
        this.e = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        this.h = 5;
        this.i = "";
        this.j = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(e eVar, PersonWorksInfo personWorksInfo, View view) {
        kotlin.jvm.internal.k.f(eVar, "this$0");
        kotlin.jvm.internal.k.f(personWorksInfo, "$bean");
        ca.y.d(ca.y.a, eVar.h(), VodDetailsActivity.class, null, new a(personWorksInfo, eVar), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(e eVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(eVar, "this$0");
        view.setSelected(z);
        if (z) {
            ca.b bVar = eVar.j;
            kotlin.jvm.internal.k.e(view, "view");
            ca.b.e(bVar, view, 0.0f, 2, null);
        } else {
            ca.b bVar2 = eVar.j;
            kotlin.jvm.internal.k.e(view, "view");
            ca.b.h(bVar2, view, 0.0f, 2, null);
        }
        ee.p<? super View, ? super Boolean, td.t> pVar = eVar.l;
        if (pVar != null) {
            pVar.invoke(view, Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(c9.g gVar, e eVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(eVar, "this$0");
        if (keyEvent.getAction() != 0 || i != 22) {
            return false;
        }
        int adapterPosition = gVar.getAdapterPosition();
        int i2 = eVar.h;
        if (adapterPosition % i2 != i2 - 1 || gVar.getAdapterPosition() + 1 >= eVar.getItemCount()) {
            return false;
        }
        com.open.leanback.widget.a aVar = eVar.k;
        if (aVar != null) {
            aVar.setSelectedPositionSmooth(gVar.getAdapterPosition() + 1);
        }
        return true;
    }

    public final void A(ee.p<? super View, ? super Boolean, td.t> pVar) {
        kotlin.jvm.internal.k.f(pVar, "listener");
        this.l = pVar;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.k = (com.open.leanback.widget.a) recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final PersonWorksInfo personWorksInfo) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(personWorksInfo, "bean");
        TextView textView = (TextView) gVar.a(R.id.mTextName);
        ImageView imageView = (ImageView) gVar.a(R.id.mImgPoster);
        TextView textView2 = (TextView) gVar.a(R.id.mTextUpdate);
        TextView textView3 = (TextView) gVar.a(R.id.mTextScore);
        ImageView imageView2 = (ImageView) gVar.a(R.id.mImgTsTag);
        ImageView imageView3 = (ImageView) gVar.a(R.id.mImg4kTag);
        ImageView imageView4 = (ImageView) gVar.a(R.id.mImgSubtitleTag);
        String strC = m2.i.c(personWorksInfo.getName(), personWorksInfo.getAlias());
        if (wa.b.f(strC)) {
            i2.b.b("ActorWorksAdapter", "name:" + strC, new Object[0]);
            ca.v1 v1Var = new ca.v1();
            kotlin.jvm.internal.k.e(strC, "textName");
            SeriesSeasonBean seriesSeasonBeanA = v1Var.a(strC);
            i2.b.b("ActorWorksAdapter", "seriesSeason:" + seriesSeasonBeanA, new Object[0]);
            String name = seriesSeasonBeanA.getName();
            this.i = seriesSeasonBeanA.getSeason();
            textView.setText(name);
        }
        Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
        ca.q0 q0Var = ca.q0.a;
        List posterList = personWorksInfo.getPosterList();
        ca.q0.a aVar = ca.q0.a.d;
        Context contextH = h();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        ca.q0.q(q0Var, posterList, aVar, imageView, contextH, drawableA, 0, 32, null);
        int i = 8;
        imageView2.setVisibility(kotlin.jvm.internal.k.a(personWorksInfo.getContentType(), "1") ? 0 : 8);
        imageView3.setVisibility((kotlin.jvm.internal.k.a(personWorksInfo.getContentType(), "3") && k2.a.a.a().I()) ? 0 : 8);
        if (personWorksInfo.getMoreSubtitle() == 1 && kotlin.jvm.internal.k.a(personWorksInfo.getType(), "1")) {
            i = 0;
        }
        imageView4.setVisibility(i);
        C(textView2, personWorksInfo);
        B(textView3, personWorksInfo);
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.t(this.a, personWorksInfo, view);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                e.u(this.a, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: mc.d
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return e.v(gVar, this, view, i2, keyEvent);
            }
        });
        if (gVar.getAdapterPosition() < this.h) {
            Context contextH2 = h();
            kotlin.jvm.internal.k.d(contextH2, "null cannot be cast to non-null type com.vod.ui.activity.ActorDetailsActivity");
            String strJ1 = ((ActorDetailsActivity) contextH2).J1();
            if (kotlin.jvm.internal.k.a(strJ1, "1")) {
                ((RecyclerView.f0) gVar).itemView.setNextFocusUpId(R.id.mButtonMovie);
            } else if (kotlin.jvm.internal.k.a(strJ1, "0")) {
                ((RecyclerView.f0) gVar).itemView.setNextFocusUpId(R.id.mButtonSeries);
            }
        }
    }

    public final int w() {
        return this.g;
    }

    public final int x() {
        return this.h;
    }

    public final boolean y() {
        return this.f;
    }

    public final void z(int i) {
        this.h = i;
    }

    private final void B(TextView textView, PersonWorksInfo personWorksInfo) {
        boolean z = true;
        if (personWorksInfo.getScore() > 0.0f && personWorksInfo.getScore() < 10.0f) {
            textView.setVisibility(0);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String string = h().getString(R.string.program_score);
            kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.program_score)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((int) personWorksInfo.getScore()) % 10), Integer.valueOf(((int) (personWorksInfo.getScore() * 10)) % 10)}, 2));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(Html.fromHtml(str));
            return;
        }
        if (personWorksInfo.getScore() != 10.0f) {
            z = false;
        }
        if (z) {
            textView.setText(String.valueOf(personWorksInfo.getScore()));
        } else {
            textView.setVisibility(8);
        }
    }

    private final void C(TextView textView, PersonWorksInfo personWorksInfo) {
        if (kotlin.jvm.internal.k.a(personWorksInfo.getType(), "0")) {
            textView.setVisibility(0);
            textView.setGravity(81);
            if (personWorksInfo.getUpdateCount() != personWorksInfo.getVolumnCount()) {
                if (wa.b.f(this.i)) {
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String string = h().getString(R.string.program_update_to);
                    kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.program_update_to)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{this.i, Integer.valueOf(personWorksInfo.getUpdateCount())}, 2));
                    kotlin.jvm.internal.k.e(str, "format(format, *args)");
                    textView.setText(str);
                    return;
                }
                kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
                String string2 = h().getString(R.string.detail_temp_set);
                kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.detail_temp_set)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(personWorksInfo.getUpdateCount())}, 1));
                kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                textView.setText(str2);
                return;
            }
            if (wa.b.f(this.i)) {
                kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
                String string3 = h().getString(R.string.detail_season_over);
                kotlin.jvm.internal.k.e(string3, "mContext.getString(R.string.detail_season_over)");
                String str3 = String.format(string3, Arrays.copyOf(new Object[]{this.i}, 1));
                kotlin.jvm.internal.k.e(str3, "format(format, *args)");
                textView.setText(str3);
                return;
            }
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(8);
    }
}
