package sc;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import ca.p1;
import cb.y0;
import com.module.event.RecommendGetSucEvent;
import com.vod.R;
import com.vod.ui.activity.KidsCategoryActivity;
import com.vod.ui.activity.TopicActivity;
import com.vod.ui.activity.TopicMoreActivity;
import com.vod.ui.activity.VodCategoryActivity;
import com.vod.ui.activity.VodDetailsActivity;
import com.vod.view.PosterView;
import core.request.result.ActiveResult;
import core.request.result.ChildColumn;
import core.request.result.ContentList;
import core.request.result.GetRecommendsResult;
import core.request.result.LoginResult;
import core.request.result.RecommendList;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import va.q0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y implements qc.c, q0 {
    public static final a g = new a(null);
    private static int h = 2;
    private e9.a a;
    private qc.d b;
    private final Handler c;
    private ArrayList<RecommendList> d;
    private final td.f e;
    private final d f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public final void b(Boolean bool) {
            kotlin.jvm.internal.k.e(bool, "it");
            if (bool.booleanValue()) {
                y.h = 1;
                re.c.d().m(new RecommendGetSucEvent());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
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

    public static final class d implements ea.h.a {

        static final class a extends kotlin.jvm.internal.l implements ee.l<ArrayList<RecommendList>, ArrayList<RecommendList>> {
            final /* synthetic */ y e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(y yVar) {
                super(1);
                this.e = yVar;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final ArrayList<RecommendList> invoke(ArrayList<RecommendList> arrayList) {
                kotlin.jvm.internal.k.f(arrayList, "it");
                arrayList.addAll(this.e.d);
                return arrayList;
            }
        }

        static final class b extends kotlin.jvm.internal.l implements ee.l<ArrayList<RecommendList>, nc.b> {
            public static final b e = new b();

            b() {
                super(1);
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final nc.b invoke(ArrayList<RecommendList> arrayList) {
                kotlin.jvm.internal.k.f(arrayList, "it");
                return new nc.b(false, arrayList);
            }
        }

        static final class c extends kotlin.jvm.internal.l implements ee.l<nc.b, td.t> {
            final /* synthetic */ y e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(y yVar) {
                super(1);
                this.e = yVar;
            }

            public final void b(nc.b bVar) {
                this.e.Q3().j5(bVar.a(), bVar.b());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((nc.b) obj);
                return td.t.a;
            }
        }

        /* JADX INFO: renamed from: sc.y$d$d, reason: collision with other inner class name */
        static final class C0023d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
            public static final C0023d e = new C0023d();

            C0023d() {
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

        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ArrayList f(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            return (ArrayList) lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final nc.b g(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            return (nc.b) lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        @SuppressLint({"CheckResult"})
        public void a(boolean z, String str, ActiveResult activeResult, LoginResult loginResult, String str2, String str3) {
            kotlin.jvm.internal.k.f(str, "errorCode");
            kotlin.jvm.internal.k.f(str2, "uri");
            kotlin.jvm.internal.k.f(str3, "accountType");
            y.this.G3();
            Observable observableJust = Observable.just(new ArrayList());
            final a aVar = new a(y.this);
            Observable map = observableJust.map(new Function() { // from class: sc.z
                public final Object apply(Object obj) {
                    return y.d.f(aVar, obj);
                }
            });
            final b bVar = b.e;
            Observable observableCompose = map.map(new Function() { // from class: sc.a0
                public final Object apply(Object obj) {
                    return y.d.g(bVar, obj);
                }
            }).compose(v2.f.b());
            final c cVar = new c(y.this);
            Consumer consumer = new Consumer() { // from class: sc.b0
                public final void accept(Object obj) {
                    y.d.h(cVar, obj);
                }
            };
            final C0023d c0023d = C0023d.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: sc.c0
                public final void accept(Object obj) {
                    y.d.i(c0023d, obj);
                }
            });
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<y0> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final y0 invoke() {
            return new y0(y.this, null, 2, null);
        }
    }

    public static final class f implements i9.e.a {
        final /* synthetic */ ContentList b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        public void a3() {
        }

        public void f2() {
        }

        f(ContentList contentList, String str, String str2) {
            this.b = contentList;
            this.c = str;
            this.d = str2;
        }

        public void s2() {
            j9.d.b bVar = j9.d.d;
            e9.a aVarO3 = y.this.O3();
            String string = y.this.O3().getString(R.string.pwd_set_suc);
            kotlin.jvm.internal.k.e(string, "activity.getString(R.string.pwd_set_suc)");
            j9.d.b.f(bVar, aVarO3, string, false, 4, null);
            y yVar = y.this;
            String contentId = this.b.getContentId();
            String str = this.c;
            String name = this.b.getName();
            String str2 = name == null ? "" : name;
            String str3 = this.d;
            String columnAlias = this.b.getColumnAlias();
            yVar.R0(contentId, true, str, str2, str3, columnAlias == null ? "" : columnAlias, true);
            p1.a.v("VOD");
        }

        public void m0() {
            i9.e.a.a.a(this);
        }
    }

    public static final class g implements i9.d.a {
        final /* synthetic */ ContentList b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        public void cancel() {
        }

        public void x() {
        }

        g(ContentList contentList, String str, String str2) {
            this.b = contentList;
            this.c = str;
            this.d = str2;
        }

        public void n0() {
            y yVar = y.this;
            String contentId = this.b.getContentId();
            String str = this.c;
            String name = this.b.getName();
            if (name == null) {
                name = "";
            }
            String str2 = this.d;
            String columnAlias = this.b.getColumnAlias();
            if (columnAlias == null) {
                columnAlias = "";
            }
            yVar.R0(contentId, true, str, name, str2, columnAlias, true);
            p1.a.v("VOD");
        }

        public void m0() {
            i9.d.a.a.a(this);
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ ChildColumn e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ChildColumn childColumn, String str) {
            super(1);
            this.e = childColumn;
            this.f = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            ca.q0 q0Var = ca.q0.a;
            intent.putExtra("extra_topic_poster", q0Var.i(this.e.getPosterList(), ca.q0.a.f));
            intent.putExtra("extra_topic_background", q0Var.i(this.e.getPosterList(), ca.q0.a.h));
            intent.putExtra("extra_topic_column_id", String.valueOf(this.e.getId()));
            intent.putExtra("extra_topic_name", this.e.getName());
            intent.putExtra("extra_topic_alias", this.e.getAlias());
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", this.f);
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(TopicAct…Y_ENTRANCE, playEntrance)");
            return intentPutExtra;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, String str2, boolean z, String str3, String str4, String str5) {
            super(1);
            this.e = str;
            this.f = str2;
            this.g = z;
            this.h = str3;
            this.i = str4;
            this.j = str5;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_column_id", Integer.parseInt(this.e));
            intent.putExtra("extra_column_code", "");
            intent.putExtra("extra_column_name", this.f);
            intent.putExtra("extra_restrict", this.g);
            intent.putExtra("extra_category_type", this.h);
            intent.putExtra("extra_play_entrance", this.i);
            Intent intentPutExtra = intent.putExtra("extra_category_selected_alias", this.j);
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodCateg…ECTED_ALIAS, columnAlias)");
            return intentPutExtra;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ ContentList e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ContentList contentList, String str, String str2) {
            super(1);
            this.e = contentList;
            this.f = str;
            this.g = str2;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_play_type", "1");
            intent.putExtra("extra_umeng_event_key", p1.c.a.d());
            intent.putExtra("extra_umeng_event_category", this.f);
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", this.g);
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai…Y_ENTRANCE, playEntrance)");
            return intentPutExtra;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "it");
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", this.e);
            kotlin.jvm.internal.k.e(intentPutExtra, "it.putExtra(TopicMoreAct…Y_ENTRANCE, playEntrance)");
            return intentPutExtra;
        }
    }

    public <T> ic.b<T> N3() {
        return null;
    }

    @Override // qc.c
    public void Z0(ContentList contentList, String str, String str2, boolean z) {
        kotlin.jvm.internal.k.f(str, "programType");
        kotlin.jvm.internal.k.f(str2, "rcmCode");
        if (contentList != null) {
            String type = contentList.getType();
            boolean z2 = false;
            switch (type.hashCode()) {
                case 48:
                    if (type.equals("0")) {
                        W3(contentList, str, str2);
                        break;
                    }
                    break;
                case 49:
                    if (type.equals("1")) {
                        W3(contentList, str, str2);
                        break;
                    }
                    break;
                case 50:
                    type.equals("2");
                    break;
                case 51:
                    if (type.equals("3")) {
                        if (kotlin.jvm.internal.k.a(contentList.getRestricted(), "1")) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str2);
                            sb2.append('/');
                            String columnAlias = contentList.getColumnAlias();
                            sb2.append(columnAlias != null ? columnAlias : "");
                            S3(contentList, str, sb2.toString());
                        } else if (kotlin.jvm.internal.k.a(contentList.getSpecialFlag(), "1") && TextUtils.isDigitsOnly(contentList.getContentId())) {
                            Object objA = o9.a.a.a("Special_root");
                            ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
                            if (childColumn != null && Integer.parseInt(contentList.getContentId()) == childColumn.getId()) {
                                z2 = true;
                            }
                            if (!z2) {
                                ChildColumn childColumn2 = new ChildColumn();
                                String name = contentList.getName();
                                kotlin.jvm.internal.k.c(name);
                                childColumn2.setName(name);
                                childColumn2.setId(Integer.parseInt(contentList.getContentId()));
                                childColumn2.setAlias(contentList.getName());
                                childColumn2.setPosterList(contentList.getPosterList());
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(str2);
                                sb3.append("_special/");
                                String columnAlias2 = contentList.getColumnAlias();
                                sb3.append(columnAlias2 != null ? columnAlias2 : "");
                                U3(childColumn2, sb3.toString());
                            } else {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(str2);
                                sb4.append('/');
                                String columnAlias3 = contentList.getColumnAlias();
                                sb4.append(columnAlias3 != null ? columnAlias3 : "");
                                Y3(sb4.toString());
                            }
                        } else if (!z) {
                            String contentId = contentList.getContentId();
                            String name2 = contentList.getName();
                            if (name2 == null) {
                                name2 = "";
                            }
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(str2);
                            sb5.append('/');
                            String columnAlias4 = contentList.getColumnAlias();
                            if (columnAlias4 == null) {
                                columnAlias4 = "";
                            }
                            sb5.append(columnAlias4);
                            String string = sb5.toString();
                            String columnAlias5 = contentList.getColumnAlias();
                            qc.c.a.b(this, contentId, true, str, name2, string, columnAlias5 != null ? columnAlias5 : "", false, 64, null);
                        } else {
                            KidsCategoryActivity.a aVar = KidsCategoryActivity.t0;
                            e9.a aVar2 = this.a;
                            int i2 = Integer.parseInt(contentList.getContentId());
                            String name3 = contentList.getName();
                            if (name3 == null) {
                                name3 = "";
                            }
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(str2);
                            sb6.append('/');
                            String columnAlias6 = contentList.getColumnAlias();
                            if (columnAlias6 == null) {
                                columnAlias6 = "";
                            }
                            sb6.append(columnAlias6);
                            String string2 = sb6.toString();
                            List columnPosterList = contentList.getColumnPosterList();
                            String columnAlias7 = contentList.getColumnAlias();
                            aVar.a(aVar2, i2, name3, str, string2, columnPosterList, columnAlias7 != null ? columnAlias7 : "");
                        }
                        break;
                    }
                    break;
                case 52:
                    if (type.equals("4")) {
                        if (!TextUtils.isEmpty(contentList.getUrl())) {
                            String url = contentList.getUrl();
                            kotlin.jvm.internal.k.c(url);
                            if (me.l.t(url, "toInviteFriends", false, 2, null)) {
                                sb.c.q(ob.i.d("http://module_mine/InviteFriendsActivity").t(262144), this.a, null, 2, null);
                            }
                        }
                        ca.c0.h(contentList.getUrl(), this.a);
                        break;
                    }
                    break;
                case 53:
                    if (type.equals("5") && !TextUtils.isEmpty(contentList.getUrl()) && kotlin.jvm.internal.k.a(contentList.getRemark(), "1")) {
                        String url2 = contentList.getUrl();
                        kotlin.jvm.internal.k.c(url2);
                        if (me.l.t(url2, "toInviteFriends", false, 2, null)) {
                            p1.a.p("2");
                            sb.c.q(ob.i.d("http://module_mine/InviteFriendsActivity").t(262144), this.a, null, 2, null);
                        } else {
                            ca.c0.h(contentList.getUrl(), this.a);
                        }
                        o0.s sVar = o0.s.a;
                        e9.a aVar3 = this.a;
                        String strY = eb.e0.a.y();
                        String description = contentList.getDescription();
                        sVar.h(aVar3, strY, description != null ? description : "", PosterView.l.b(contentList));
                    }
                    break;
            }
        }
    }

    public void h2() {
    }

    public y(e9.a aVar, qc.d dVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(dVar, "view");
        this.a = aVar;
        this.b = dVar;
        this.c = new Handler();
        this.d = new ArrayList<>();
        this.e = td.h.a(new e());
        this.f = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void G3() {
        synchronized (y.class) {
            if (h != 2) {
                return;
            }
            h = 0;
            td.t tVar = td.t.a;
            Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: sc.v
                public final void subscribe(ObservableEmitter observableEmitter) {
                    y.H3(observableEmitter);
                }
            }).compose(v2.f.f());
            final b bVar = b.e;
            Consumer consumer = new Consumer() { // from class: sc.w
                public final void accept(Object obj) {
                    y.I3(bVar, obj);
                }
            };
            final c cVar = c.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: sc.x
                public final void accept(Object obj) {
                    y.J3(cVar, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        observableEmitter.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void S3(ContentList contentList, String str, String str2) {
        if (TextUtils.isEmpty(j9.e.a.b())) {
            j9.d dVarA = j9.d.d.a();
            androidx.fragment.app.o oVarA4 = this.a.a4();
            kotlin.jvm.internal.k.e(oVarA4, "activity.supportFragmentManager");
            j9.d.p(dVarA, oVarA4, new f(contentList, str, str2), false, false, 12, null);
            return;
        }
        j9.d dVarA2 = j9.d.d.a();
        androidx.fragment.app.o oVarA5 = this.a.a4();
        kotlin.jvm.internal.k.e(oVarA5, "activity.supportFragmentManager");
        j9.d.m(dVarA2, oVarA5, new g(contentList, str, str2), false, 4, null);
    }

    public boolean L3() {
        return wa.b.g(this.d);
    }

    @Override // va.q0
    public void M4(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        h = 2;
    }

    public final e9.a O3() {
        return this.a;
    }

    public void P3() {
        ea.h hVar = ea.h.a;
        hVar.E0(this.f);
        hVar.I(this.f);
    }

    public final qc.d Q3() {
        return this.b;
    }

    @Override // qc.c
    public void R0(String str, boolean z, String str2, String str3, String str4, String str5, boolean z2) {
        kotlin.jvm.internal.k.f(str, "idOrCode");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "columnName");
        kotlin.jvm.internal.k.f(str4, "playEntrance");
        kotlin.jvm.internal.k.f(str5, "columnAlias");
        ca.y.d(ca.y.a, this.a, VodCategoryActivity.class, null, new i(str, str3, z2, str2, str4, str5), 2, null);
    }

    public void U3(ChildColumn childColumn, String str) {
        kotlin.jvm.internal.k.f(str, "playEntrance");
        if (childColumn != null) {
            ca.y.d(ca.y.a, this.a, TopicActivity.class, null, new h(childColumn, str), 2, null);
        }
    }

    public void W3(ContentList contentList, String str, String str2) {
        kotlin.jvm.internal.k.f(contentList, "contentList");
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "playEntrance");
        ca.y.d(ca.y.a, this.a, VodDetailsActivity.class, null, new j(contentList, str, str2), 2, null);
    }

    public void Y3(String str) {
        kotlin.jvm.internal.k.f(str, "playEntrance");
        if (o9.a.a.a("Special_root") == null) {
            return;
        }
        ca.y.d(ca.y.a, this.a, TopicMoreActivity.class, null, new k(str), 2, null);
    }

    @Override // va.q0
    public void o5(GetRecommendsResult getRecommendsResult) {
        kotlin.jvm.internal.k.f(getRecommendsResult, "getRecommendsResult");
        h = 1;
    }

    public void q0() {
        this.b.g();
    }
}
