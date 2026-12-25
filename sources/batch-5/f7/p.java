package f7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.p1;
import com.live.R;
import com.live.ui.activity.MatchDetailActivity;
import core.request.result.Match;
import ia.l1;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p extends c9.c<Match> {
    private final td.f e;
    private final ca.b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnKeyListener f46g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f47h;

    public static final class a extends f9.a {
        final /* synthetic */ Match b;
        final /* synthetic */ p c;

        a(Match match, p pVar) {
            this.b = match;
            this.c = pVar;
        }

        public void c(View view) {
            String strD = eb.d0.a.d(this.b.getGameTime(), "yyyy-MM-dd HH:mm");
            MatchDetailActivity.a aVar = MatchDetailActivity.d0;
            Context contextH = this.c.h();
            String gameId = this.b.getGameId();
            String strSubstring = strD.substring(0, 10);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            aVar.a(contextH, gameId, me.l.m(strSubstring, "-", "", false, 4, null));
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Match, Boolean> {
        final /* synthetic */ Match e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Match match) {
            super(1);
            this.e = match;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Match it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (this.e.isSubscribed()) {
                g7.c0.a.x(this.e);
                this.e.setSubscribed(false);
            } else {
                g7.c0.a.u(this.e);
                Match match = this.e;
                match.setInFifteenMinutes(match.calcInFifteenMinutes());
                this.e.setSubscribed(true);
            }
            return Boolean.valueOf(this.e.isSubscribed());
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ ImageView e;
        final /* synthetic */ p f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Match f48g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ImageView imageView, p pVar, Match match) {
            super(1);
            this.e = imageView;
            this.f = pVar;
            this.f48g = match;
        }

        public final void b(Boolean it) {
            kotlin.jvm.internal.k.e(it, "it");
            if (it.booleanValue()) {
                ImageView imageView = this.e;
                if (imageView != null) {
                    imageView.setBackgroundColor(androidx.core.content.a.d(this.f.h(), R.color.color_font_height_light));
                }
                if (!this.f48g.isInFifteenMinutes()) {
                    l1.a aVar = l1.H0;
                    Context contextH = this.f.h();
                    String string = this.f.h().getString(R.string.match_subscribed);
                    kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.match_subscribed)");
                    aVar.a(contextH, string, 5000L);
                }
            } else {
                ImageView imageView2 = this.e;
                if (imageView2 != null) {
                    imageView2.setBackgroundColor(androidx.core.content.a.d(this.f.h(), R.color.color_4d5c5f66));
                }
                l1.a aVar2 = l1.H0;
                Context contextH2 = this.f.h();
                String string2 = this.f.h().getString(R.string.match_unsubscribed);
                kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.match_unsubscribed)");
                aVar2.a(contextH2, string2, 5000L);
            }
            p1.a.G(it.booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<String[]> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String[] invoke() {
            return new String[]{p.this.h().getResources().getString(R.string.sun), p.this.h().getResources().getString(R.string.mon), p.this.h().getResources().getString(R.string.tue), p.this.h().getResources().getString(R.string.wed), p.this.h().getResources().getString(R.string.thu), p.this.h().getResources().getString(R.string.fri), p.this.h().getResources().getString(R.string.sat)};
        }
    }

    public p() {
        super(R.layout.layout_match_category_schedule_item, null, 2, null);
        this.e = td.g.a(new e());
        this.f = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean E(View view, int i8, KeyEvent keyEvent, c9.g gVar, Match match) {
        if (i8 != 22) {
            if (i8 != 82) {
                View.OnKeyListener onKeyListener = this.f46g;
                if (onKeyListener != null) {
                    return onKeyListener.onKey(view, i8, keyEvent);
                }
                return false;
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                A(match, (ImageView) gVar.a(R.id.mIvSubscribe));
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(p this$0, View v, boolean z) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        if (!z) {
            ca.b bVar = this$0.f;
            kotlin.jvm.internal.k.e(v, "v");
            bVar.g(v, 1.05f, 1.025f);
        } else {
            this$0.f47h = v;
            ca.b bVar2 = this$0.f;
            kotlin.jvm.internal.k.e(v, "v");
            bVar2.d(v, 1.05f, 1.025f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(p this$0, c9.g holder, Match bean, View v, int i8, KeyEvent event) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(holder, "$holder");
        kotlin.jvm.internal.k.f(bean, "$bean");
        kotlin.jvm.internal.k.e(v, "v");
        kotlin.jvm.internal.k.e(event, "event");
        return this$0.E(v, i8, event, holder, bean);
    }

    private final String[] z() {
        return (String[]) this.e.getValue();
    }

    public final void F(c9.g holder, Match bean) {
        kotlin.jvm.internal.k.f(holder, "holder");
        kotlin.jvm.internal.k.f(bean, "bean");
        if (!bean.findFirstChannel() || !bean.compareToGameTime()) {
            holder.e(R.id.mIvSubscribe, false);
            return;
        }
        int i8 = R.id.mIvSubscribe;
        holder.e(i8, true);
        if (bean.isSubscribed()) {
            ((ImageView) holder.a(i8)).setBackgroundColor(androidx.core.content.a.d(h(), R.color.color_font_height_light));
        } else {
            ((ImageView) holder.a(i8)).setBackgroundColor(androidx.core.content.a.d(h(), R.color.color_4d5c5f66));
        }
    }

    public final void G(RecyclerView parent) {
        kotlin.jvm.internal.k.f(parent, "parent");
        View view = this.f47h;
        if (view == null) {
            parent.requestFocus();
        } else if (view != null) {
            view.requestFocus();
        }
    }

    public final void H(View view) {
        this.f47h = view;
    }

    public final void I(View.OnKeyListener listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        this.f46g = listener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public void e(final c9.g holder, final Match bean) {
        kotlin.jvm.internal.k.f(holder, "holder");
        kotlin.jvm.internal.k.f(bean, "bean");
        q7.b bVar = q7.b.a;
        Context contextH = h();
        ImageView imageView = (ImageView) holder.a(R.id.mIvTeam1);
        String teamLogo = bean.getTeam_a().getTeamLogo();
        if (teamLogo == null) {
            teamLogo = "";
        }
        bVar.c(contextH, imageView, teamLogo);
        Context contextH2 = h();
        ImageView imageView2 = (ImageView) holder.a(R.id.mIvTeam2);
        String teamLogo2 = bean.getTeam_b().getTeamLogo();
        bVar.c(contextH2, imageView2, teamLogo2 != null ? teamLogo2 : "");
        holder.c(R.id.mTvMatchTime, y(bean)).c(R.id.mTvTeam1, bean.getTeam_a().getTeamName()).c(R.id.mTvTeam2, bean.getTeam_b().getTeamName());
        TextView textView = (TextView) holder.a(R.id.mTvFinished);
        if (bean.isGameEnd()) {
            int i8 = R.id.mTvTimeOrScore;
            holder.e(i8, true);
            holder.e(R.id.ivVs, false);
            holder.c(i8, bean.getScore());
            textView.setTextColor(h().getResources().getColor(R.color.color_font_main));
            textView.setText(h().getText(R.string.match_finished));
        } else if (bean.isGameOnGoing()) {
            holder.e(R.id.mTvTimeOrScore, false);
            holder.e(R.id.ivVs, true);
            textView.setTextColor(h().getResources().getColor(R.color.color_font_match_processing));
            textView.setText(h().getText(R.string.match_processing));
        } else {
            holder.e(R.id.mTvTimeOrScore, false);
            holder.e(R.id.ivVs, true);
            textView.setTextColor(h().getResources().getColor(R.color.color_font_main));
            textView.setText(h().getText(R.string.match_not_start));
        }
        F(holder, bean);
        ((RecyclerView.f0) holder).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: f7.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                p.v(this.a, view, z);
            }
        });
        ((RecyclerView.f0) holder).itemView.setOnClickListener(new a(bean, this));
        ((RecyclerView.f0) holder).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: f7.l
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                return p.w(this.a, holder, bean, view, i9, keyEvent);
            }
        });
    }

    public final c9.g x(RecyclerView parent) {
        kotlin.jvm.internal.k.f(parent, "parent");
        View view = this.f47h;
        if (view == null) {
            return null;
        }
        kotlin.jvm.internal.k.c(view);
        RecyclerView.f0 childViewHolder = parent.getChildViewHolder(view);
        if (childViewHolder instanceof c9.g) {
            return (c9.g) childViewHolder;
        }
        return null;
    }

    @SuppressLint({"CheckResult"})
    private final void A(Match match, ImageView imageView) {
        if (match.findFirstChannel() && match.compareToGameTime()) {
            Observable observableJust = Observable.just(match);
            final b bVar = new b(match);
            Observable observableCompose = observableJust.map(new Function() { // from class: f7.m
                public final Object apply(Object obj) {
                    return p.B(bVar, obj);
                }
            }).compose(v2.f.b());
            final c cVar = new c(imageView, this, match);
            Consumer consumer = new Consumer() { // from class: f7.n
                public final void accept(Object obj) {
                    p.C(cVar, obj);
                }
            };
            final d dVar = d.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: f7.o
                public final void accept(Object obj) {
                    p.D(dVar, obj);
                }
            });
        }
    }

    private final String y(Match match) {
        boolean z;
        String strE;
        String gameTime = match.getGameTime();
        if (gameTime != null && gameTime.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        List listT = me.l.T(match.getGameTime(), new String[]{" "}, false, 0, 6, null);
        if (listT.size() == 2) {
            List listT2 = me.l.T((CharSequence) listT.get(0), new String[]{"-"}, false, 0, 6, null);
            if (listT2.size() == 3) {
                StringBuilder sb = new StringBuilder();
                if (m2.d.l((String) listT.get(0), "yyyy-MM-dd")) {
                    strE = h().getResources().getString(R.string.today);
                } else {
                    strE = m2.d.e((String) listT.get(0), z());
                }
                sb.append((String) listT2.get(2));
                sb.append("/");
                sb.append((String) listT2.get(1));
                sb.append(" ");
                sb.append(strE);
                sb.append("\n");
                sb.append((String) listT.get(1));
                String string = sb.toString();
                kotlin.jvm.internal.k.e(string, "timeSb.toString()");
                return string;
            }
        }
        return "";
    }
}
