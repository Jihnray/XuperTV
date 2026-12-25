package f7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import ca.p1;
import com.live.R;
import com.live.ui.activity.MatchDetailActivity;
import com.widget.custom.adapter.BaseAdapterImpl;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.Match;
import ia.l1;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b0 extends BaseAdapter implements BaseAdapterImpl {
    private Context a;
    private final ca.b b;
    private ArrayList<Match> c;
    private View.OnKeyListener d;

    /* JADX INFO: Access modifiers changed from: private */
    final class a {
        private AutoLinearLayout a;
        private ImageView b;
        private TextView c;
        private TextView d;
        private ImageView e;
        private TextView f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ImageView f33g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private TextView f34h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private TextView f35i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private TextView f36j;
        private ImageView k;

        public a() {
        }

        public final ImageView a() {
            return this.b;
        }

        public final ImageView b() {
            return this.k;
        }

        public final ImageView c() {
            return this.e;
        }

        public final ImageView d() {
            return this.f33g;
        }

        public final AutoLinearLayout e() {
            return this.a;
        }

        public final TextView f() {
            return this.f35i;
        }

        public final TextView g() {
            return this.c;
        }

        public final TextView h() {
            return this.f36j;
        }

        public final TextView i() {
            return this.d;
        }

        public final TextView j() {
            return this.f34h;
        }

        public final TextView k() {
            return this.f;
        }

        public final void l(ImageView imageView) {
            this.b = imageView;
        }

        public final void m(ImageView imageView) {
            this.k = imageView;
        }

        public final void n(ImageView imageView) {
            this.e = imageView;
        }

        public final void o(ImageView imageView) {
            this.f33g = imageView;
        }

        public final void p(AutoLinearLayout autoLinearLayout) {
            this.a = autoLinearLayout;
        }

        public final void q(TextView textView) {
            this.f35i = textView;
        }

        public final void r(TextView textView) {
            this.c = textView;
        }

        public final void s(TextView textView) {
            this.f36j = textView;
        }

        public final void t(TextView textView) {
            this.d = textView;
        }

        public final void u(TextView textView) {
            this.f34h = textView;
        }

        public final void v(TextView textView) {
            this.f = textView;
        }
    }

    public static final class b extends f9.a {
        final /* synthetic */ Match b;
        final /* synthetic */ b0 c;

        b(Match match, b0 b0Var) {
            this.b = match;
            this.c = b0Var;
        }

        public void c(View view) {
            String strD = eb.d0.a.d(this.b.getGameTime(), "yyyy-MM-dd HH:mm");
            MatchDetailActivity.a aVar = MatchDetailActivity.d0;
            Context context = this.c.a;
            String gameId = this.b.getGameId();
            String strSubstring = strD.substring(0, 10);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            aVar.a(context, gameId, me.l.m(strSubstring, "-", "", false, 4, null));
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Match, Boolean> {
        final /* synthetic */ Match e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Match match) {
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

    static final class d extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ ImageView e;
        final /* synthetic */ b0 f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Match f38g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ImageView imageView, b0 b0Var, Match match) {
            super(1);
            this.e = imageView;
            this.f = b0Var;
            this.f38g = match;
        }

        public final void b(Boolean it) {
            kotlin.jvm.internal.k.e(it, "it");
            if (it.booleanValue()) {
                ImageView imageView = this.e;
                if (imageView != null) {
                    imageView.setBackgroundColor(androidx.core.content.a.d(this.f.a, R.color.color_font_height_light));
                }
                if (!this.f38g.isInFifteenMinutes()) {
                    l1.a aVar = l1.H0;
                    Context context = this.f.a;
                    String string = this.f.a.getString(R.string.match_subscribed);
                    kotlin.jvm.internal.k.e(string, "mContext.getString(R.string.match_subscribed)");
                    aVar.a(context, string, 5000L);
                }
            } else {
                ImageView imageView2 = this.e;
                if (imageView2 != null) {
                    imageView2.setBackgroundColor(androidx.core.content.a.d(this.f.a, R.color.color_4d5c5f66));
                }
                l1.a aVar2 = l1.H0;
                Context context2 = this.f.a;
                String string2 = this.f.a.getString(R.string.match_unsubscribed);
                kotlin.jvm.internal.k.e(string2, "mContext.getString(R.string.match_unsubscribed)");
                aVar2.a(context2, string2, 5000L);
            }
            p1.a.G(it.booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final e e = new e();

        e() {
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

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        View viewInflate;
        final a aVar;
        if (view == null) {
            aVar = new a();
            viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_match_schedule_item, viewGroup, false);
            bd.b.e(viewInflate);
            aVar.p(viewInflate != null ? (AutoLinearLayout) viewInflate.findViewById(R.id.mLayoutMatchHome) : null);
            aVar.l((ImageView) viewInflate.findViewById(R.id.mIvMatchLogo));
            aVar.r((TextView) viewInflate.findViewById(R.id.mTvMatchName));
            aVar.t((TextView) viewInflate.findViewById(R.id.mTvTeam1));
            aVar.n((ImageView) viewInflate.findViewById(R.id.mIvTeam1));
            aVar.v((TextView) viewInflate.findViewById(R.id.mTvTimeOrScore));
            aVar.u((TextView) viewInflate.findViewById(R.id.mTvTeam2));
            aVar.o((ImageView) viewInflate.findViewById(R.id.mIvTeam2));
            aVar.q((TextView) viewInflate.findViewById(R.id.mTvFinished));
            aVar.m((ImageView) viewInflate.findViewById(R.id.mIvSubscribe));
            aVar.s((TextView) viewInflate.findViewById(R.id.mTvProcessing));
            viewInflate.setTag(aVar);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.live.adapter.MatchScheduleAdapter.ViewHolder");
            a aVar2 = (a) tag;
            viewInflate = view;
            aVar = aVar2;
        }
        Match match = this.c.get(i8);
        kotlin.jvm.internal.k.e(match, "mMatchList[position]");
        final Match match2 = match;
        q7.b bVar = q7.b.a;
        Context context = this.a;
        ImageView imageViewA = aVar.a();
        kotlin.jvm.internal.k.c(imageViewA);
        String matchLogo = match2.getMatchLogo();
        if (matchLogo == null) {
            matchLogo = "";
        }
        bVar.a(context, imageViewA, matchLogo);
        Context context2 = this.a;
        ImageView imageViewC = aVar.c();
        kotlin.jvm.internal.k.c(imageViewC);
        String teamLogo = match2.getTeam_a().getTeamLogo();
        if (teamLogo == null) {
            teamLogo = "";
        }
        bVar.c(context2, imageViewC, teamLogo);
        Context context3 = this.a;
        ImageView imageViewD = aVar.d();
        kotlin.jvm.internal.k.c(imageViewD);
        String teamLogo2 = match2.getTeam_b().getTeamLogo();
        bVar.c(context3, imageViewD, teamLogo2 != null ? teamLogo2 : "");
        TextView textViewG = aVar.g();
        kotlin.jvm.internal.k.c(textViewG);
        textViewG.setText(match2.getMatchName());
        TextView textViewI = aVar.i();
        kotlin.jvm.internal.k.c(textViewI);
        textViewI.setText(match2.getTeam_a().getTeamName());
        TextView textViewJ = aVar.j();
        kotlin.jvm.internal.k.c(textViewJ);
        textViewJ.setText(match2.getTeam_b().getTeamName());
        if (match2.isGameEnd()) {
            TextView textViewK = aVar.k();
            kotlin.jvm.internal.k.c(textViewK);
            textViewK.setText(match2.getScore());
            TextView textViewF = aVar.f();
            kotlin.jvm.internal.k.c(textViewF);
            textViewF.setVisibility(0);
            TextView textViewH = aVar.h();
            kotlin.jvm.internal.k.c(textViewH);
            textViewH.setVisibility(8);
        } else if (match2.isGameOnGoing()) {
            TextView textViewK2 = aVar.k();
            kotlin.jvm.internal.k.c(textViewK2);
            String strSubstring = match2.getGameTime().substring(11);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            textViewK2.setText(strSubstring);
            TextView textViewF2 = aVar.f();
            kotlin.jvm.internal.k.c(textViewF2);
            textViewF2.setVisibility(8);
            TextView textViewH2 = aVar.h();
            kotlin.jvm.internal.k.c(textViewH2);
            textViewH2.setVisibility(0);
        } else {
            TextView textViewK3 = aVar.k();
            kotlin.jvm.internal.k.c(textViewK3);
            String strSubstring2 = match2.getGameTime().substring(11);
            kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            textViewK3.setText(strSubstring2);
            TextView textViewF3 = aVar.f();
            kotlin.jvm.internal.k.c(textViewF3);
            textViewF3.setVisibility(8);
            TextView textViewH3 = aVar.h();
            kotlin.jvm.internal.k.c(textViewH3);
            textViewH3.setVisibility(8);
        }
        if (match2.findFirstChannel() && match2.compareToGameTime()) {
            ImageView imageViewB = aVar.b();
            kotlin.jvm.internal.k.c(imageViewB);
            imageViewB.setVisibility(0);
            if (match2.isSubscribed()) {
                ImageView imageViewB2 = aVar.b();
                kotlin.jvm.internal.k.c(imageViewB2);
                imageViewB2.setBackgroundColor(androidx.core.content.a.d(this.a, R.color.color_font_height_light));
            } else {
                ImageView imageViewB3 = aVar.b();
                kotlin.jvm.internal.k.c(imageViewB3);
                imageViewB3.setBackgroundColor(androidx.core.content.a.d(this.a, R.color.color_4d5c5f66));
            }
        } else {
            ImageView imageViewB4 = aVar.b();
            kotlin.jvm.internal.k.c(imageViewB4);
            imageViewB4.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayoutE = aVar.e();
        if (autoLinearLayoutE != null) {
            autoLinearLayoutE.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: f7.w
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    b0.h(this.a, view2, z);
                }
            });
        }
        AutoLinearLayout autoLinearLayoutE2 = aVar.e();
        if (autoLinearLayoutE2 != null) {
            autoLinearLayoutE2.setOnKeyListener(new View.OnKeyListener() { // from class: f7.x
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i9, KeyEvent keyEvent) {
                    return b0.i(this.a, aVar, match2, view2, i9, keyEvent);
                }
            });
        }
        AutoLinearLayout autoLinearLayoutE3 = aVar.e();
        if (autoLinearLayoutE3 != null) {
            autoLinearLayoutE3.setOnClickListener(new b(match2, this));
        }
        kotlin.jvm.internal.k.c(viewInflate);
        return viewInflate;
    }

    public void setSecondPosition(int i8) {
    }

    public void setSelectPosition(int i8) {
    }

    public b0(Context mContext) {
        kotlin.jvm.internal.k.f(mContext, "mContext");
        this.a = mContext;
        this.b = new ca.b();
        this.c = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(b0 this$0, View v, boolean z) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        if (z) {
            ca.b bVar = this$0.b;
            kotlin.jvm.internal.k.e(v, "v");
            bVar.d(v, 1.05f, 1.025f);
        } else {
            ca.b bVar2 = this$0.b;
            kotlin.jvm.internal.k.e(v, "v");
            bVar2.g(v, 1.05f, 1.025f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(b0 this$0, a viewHolder, Match match, View v, int i8, KeyEvent event) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(viewHolder, "$viewHolder");
        kotlin.jvm.internal.k.f(match, "$match");
        kotlin.jvm.internal.k.e(v, "v");
        kotlin.jvm.internal.k.e(event, "event");
        return this$0.n(v, i8, event, viewHolder, match);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean k(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean n(View view, int i8, KeyEvent keyEvent, a aVar, Match match) {
        if (i8 != 22) {
            if (i8 != 82) {
                View.OnKeyListener onKeyListener = this.d;
                if (onKeyListener != null) {
                    return onKeyListener.onKey(view, i8, keyEvent);
                }
                return false;
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                j(match, aVar.b());
            }
        }
        return true;
    }

    public final ArrayList<Match> g() {
        return this.c;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i8) {
        Match match = this.c.get(i8);
        kotlin.jvm.internal.k.e(match, "mMatchList[position]");
        return match;
    }

    public final void o(ArrayList<Match> matchList) {
        kotlin.jvm.internal.k.f(matchList, "matchList");
        this.c.clear();
        this.c.addAll(matchList);
        notifyDataSetChanged();
    }

    public final void p(View.OnKeyListener listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        this.d = listener;
    }

    @SuppressLint({"CheckResult"})
    private final void j(Match match, ImageView imageView) {
        if (match.findFirstChannel() && match.compareToGameTime()) {
            Observable observableJust = Observable.just(match);
            final c cVar = new c(match);
            Observable observableCompose = observableJust.map(new Function() { // from class: f7.y
                public final Object apply(Object obj) {
                    return b0.k(cVar, obj);
                }
            }).compose(v2.f.b());
            final d dVar = new d(imageView, this, match);
            Consumer consumer = new Consumer() { // from class: f7.z
                public final void accept(Object obj) {
                    b0.l(dVar, obj);
                }
            };
            final e eVar = e.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: f7.a0
                public final void accept(Object obj) {
                    b0.m(eVar, obj);
                }
            });
        }
    }
}
