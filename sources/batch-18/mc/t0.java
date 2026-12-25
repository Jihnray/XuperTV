package mc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import com.vod.ui.activity.TopicActivity;
import com.vod.ui.activity.TopicMoreActivity;
import com.vod.ui.activity.VodCategoryActivity;
import com.vod.ui.activity.VodDetailsActivity;
import com.vod.view.PosterView;
import core.request.result.ChildColumn;
import core.request.result.ContentList;
import core.request.result.RecommendList;
import core.request.result.UserInfo;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class t0 extends y0 {
    private final PosterView a;
    private final PosterView b;
    private final PosterView c;
    private final PosterView d;

    public static final class a implements i9.e.a {
        final /* synthetic */ androidx.appcompat.app.c a;
        final /* synthetic */ t0 b;
        final /* synthetic */ ContentList c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        public void a3() {
        }

        public void f2() {
        }

        a(androidx.appcompat.app.c cVar, t0 t0Var, ContentList contentList, String str, String str2) {
            this.a = cVar;
            this.b = t0Var;
            this.c = contentList;
            this.d = str;
            this.e = str2;
        }

        public void s2() {
            j9.d.b bVar = j9.d.d;
            androidx.appcompat.app.c cVar = this.a;
            String string = cVar.getString(R.string.pwd_set_suc);
            kotlin.jvm.internal.k.e(string, "activity.getString(R.string.pwd_set_suc)");
            j9.d.b.f(bVar, cVar, string, false, 4, null);
            t0 t0Var = this.b;
            androidx.appcompat.app.c cVar2 = this.a;
            String contentId = this.c.getContentId();
            String str = this.d;
            String name = this.c.getName();
            String str2 = name == null ? "" : name;
            String str3 = this.e;
            String columnAlias = this.c.getColumnAlias();
            t0Var.o(cVar2, contentId, str, str2, str3, columnAlias == null ? "" : columnAlias, true);
        }

        public void m0() {
            i9.e.a.a.a(this);
        }
    }

    public static final class b implements i9.d.a {
        final /* synthetic */ androidx.appcompat.app.c b;
        final /* synthetic */ ContentList c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        public void cancel() {
        }

        public void x() {
        }

        b(androidx.appcompat.app.c cVar, ContentList contentList, String str, String str2) {
            this.b = cVar;
            this.c = contentList;
            this.d = str;
            this.e = str2;
        }

        public void n0() {
            t0 t0Var = t0.this;
            androidx.appcompat.app.c cVar = this.b;
            String contentId = this.c.getContentId();
            String str = this.d;
            String name = this.c.getName();
            if (name == null) {
                name = "";
            }
            String str2 = this.e;
            String columnAlias = this.c.getColumnAlias();
            if (columnAlias == null) {
                columnAlias = "";
            }
            t0Var.o(cVar, contentId, str, name, str2, columnAlias, true);
        }

        public void m0() {
            i9.d.a.a.a(this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ ChildColumn e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ChildColumn childColumn, String str) {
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

    static final class d extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, String str2, boolean z, String str3, String str4, String str5) {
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

    static final class e extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ ContentList e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ContentList contentList, String str, String str2) {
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
            intent.putExtra("extra_umeng_event_key", ca.p1.c.a.d());
            intent.putExtra("extra_umeng_event_category", this.f);
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", this.g);
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodDetai…Y_ENTRANCE, playEntrance)");
            return intentPutExtra;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", this.e);
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(TopicMor…Y_ENTRANCE, playEntrance)");
            return intentPutExtra;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mRecommend01);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mRecommend01)");
        this.a = (PosterView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mRecommend02);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mRecommend02)");
        this.b = (PosterView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.mRecommend03);
        kotlin.jvm.internal.k.e(viewFindViewById3, "itemView.findViewById(R.id.mRecommend03)");
        this.c = (PosterView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.mRecommend04);
        kotlin.jvm.internal.k.e(viewFindViewById4, "itemView.findViewById(R.id.mRecommend04)");
        this.d = (PosterView) viewFindViewById4;
    }

    private final String g(o0 o0Var, int i) {
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String str = String.format("%s_%s%02d", Arrays.copyOf(new Object[]{eb.e0.a.s(), o0Var.b(), Integer.valueOf(i)}, 3));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(o0 o0Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(o0Var, "$homeVodAdapter");
        if (keyEvent.getAction() != 0 || i != 19) {
            return false;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        o0Var.d().invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(o0 o0Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(o0Var, "$homeVodAdapter");
        if (keyEvent.getAction() != 0 || i != 19) {
            return false;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        o0Var.d().invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(nc.d dVar, PosterView posterView, o0 o0Var, t0 t0Var, int i, View view) {
        ContentList contentList;
        kotlin.jvm.internal.k.f(dVar, "$data");
        kotlin.jvm.internal.k.f(posterView, "$posterView");
        kotlin.jvm.internal.k.f(o0Var, "$adappter");
        kotlin.jvm.internal.k.f(t0Var, "this$0");
        if (dVar.f() || (contentList = posterView.getContentList()) == null) {
            return;
        }
        Context contextC = o0Var.c();
        kotlin.jvm.internal.k.d(contextC, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        androidx.appcompat.app.c cVar = (androidx.appcompat.app.c) contextC;
        String strB = o0Var.b();
        String strG = t0Var.g(o0Var, i);
        String type = contentList.getType();
        switch (type.hashCode()) {
            case 48:
                if (type.equals("0")) {
                    t0Var.p(cVar, contentList, strB, strG);
                    break;
                }
                break;
            case 49:
                if (type.equals("1")) {
                    t0Var.p(cVar, contentList, strB, strG);
                    break;
                }
                break;
            case 51:
                if (type.equals("3")) {
                    boolean z = false;
                    if (kotlin.jvm.internal.k.a(contentList.getRestricted(), "1")) {
                        UserInfo userInfoX = eb.e0.a.x();
                        if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1")) {
                            ca.s1.h(cVar, cVar.getResources().getString(R.string.adult_zones_tip), new int[0]);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(strG);
                            sb2.append('/');
                            String columnAlias = contentList.getColumnAlias();
                            sb2.append(columnAlias != null ? columnAlias : "");
                            t0Var.m(cVar, contentList, strB, sb2.toString());
                        }
                    } else if (kotlin.jvm.internal.k.a(contentList.getSpecialFlag(), "1") && TextUtils.isDigitsOnly(contentList.getContentId())) {
                        Object objA = o9.a.a.a("Special_root");
                        ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
                        if (childColumn != null && Integer.parseInt(contentList.getContentId()) == childColumn.getId()) {
                            z = true;
                        }
                        if (!z) {
                            ChildColumn childColumn2 = new ChildColumn();
                            String name = contentList.getName();
                            kotlin.jvm.internal.k.c(name);
                            childColumn2.setName(name);
                            childColumn2.setId(Integer.parseInt(contentList.getContentId()));
                            childColumn2.setAlias(contentList.getName());
                            childColumn2.setPosterList(contentList.getPosterList());
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(strG);
                            sb3.append("_special/");
                            String columnAlias2 = contentList.getColumnAlias();
                            sb3.append(columnAlias2 != null ? columnAlias2 : "");
                            t0Var.n(cVar, childColumn2, sb3.toString());
                        } else {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(strG);
                            sb4.append('/');
                            String columnAlias3 = contentList.getColumnAlias();
                            sb4.append(columnAlias3 != null ? columnAlias3 : "");
                            t0Var.q(cVar, sb4.toString());
                        }
                    } else {
                        String contentId = contentList.getContentId();
                        String name2 = contentList.getName();
                        if (name2 == null) {
                            name2 = "";
                        }
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(strG);
                        sb5.append('/');
                        String columnAlias4 = contentList.getColumnAlias();
                        if (columnAlias4 == null) {
                            columnAlias4 = "";
                        }
                        sb5.append(columnAlias4);
                        String string = sb5.toString();
                        String columnAlias5 = contentList.getColumnAlias();
                        t0Var.o(cVar, contentId, strB, name2, string, columnAlias5 == null ? "" : columnAlias5, false);
                    }
                    break;
                }
                break;
            case 52:
                if (type.equals("4")) {
                    ca.c0.h(contentList.getUrl(), cVar);
                    break;
                }
                break;
        }
    }

    private final void m(androidx.appcompat.app.c cVar, ContentList contentList, String str, String str2) {
        if (TextUtils.isEmpty(j9.e.a.b())) {
            j9.d dVarA = j9.d.d.a();
            androidx.fragment.app.o oVarA4 = cVar.a4();
            kotlin.jvm.internal.k.e(oVarA4, "activity.supportFragmentManager");
            dVarA.j(oVarA4, new a(cVar, this, contentList, str, str2));
            return;
        }
        j9.d dVarA2 = j9.d.d.a();
        androidx.fragment.app.o oVarA5 = cVar.a4();
        kotlin.jvm.internal.k.e(oVarA5, "activity.supportFragmentManager");
        j9.d.m(dVarA2, oVarA5, new b(cVar, contentList, str, str2), false, 4, null);
    }

    private final void n(Activity activity, ChildColumn childColumn, String str) {
        if (childColumn != null) {
            ca.y.d(ca.y.a, activity, TopicActivity.class, null, new c(childColumn, str), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(Activity activity, String str, String str2, String str3, String str4, String str5, boolean z) {
        ca.y.d(ca.y.a, activity, VodCategoryActivity.class, null, new d(str, str3, z, str2, str4, str5), 2, null);
    }

    private final void p(Activity activity, ContentList contentList, String str, String str2) {
        ca.y.d(ca.y.a, activity, VodDetailsActivity.class, null, new e(contentList, str, str2), 2, null);
    }

    private final void q(Activity activity, String str) {
        if (o9.a.a.a("Special_root") == null) {
            return;
        }
        ca.y.d(ca.y.a, activity, TopicMoreActivity.class, null, new f(str), 2, null);
    }

    @Override // mc.y0
    public void a(final o0 o0Var, Context context, nc.d dVar, int i, RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(o0Var, "homeVodAdapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(dVar, "data");
        this.a.setOnKeyListener(new View.OnKeyListener() { // from class: mc.q0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return t0.i(o0Var, view, i2, keyEvent);
            }
        });
        this.b.setOnKeyListener(new View.OnKeyListener() { // from class: mc.r0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return t0.j(o0Var, view, i2, keyEvent);
            }
        });
        if (!dVar.f()) {
            f(o0Var, dVar, dVar.e());
            return;
        }
        this.a.h();
        this.b.h();
        this.c.h();
        this.d.h();
    }

    public void f(o0 o0Var, nc.d dVar, List<RecommendList> list) {
        kotlin.jvm.internal.k.f(o0Var, "adappter");
        kotlin.jvm.internal.k.f(dVar, "extra");
        int size = list != null ? list.size() : 0;
        if (size >= 1) {
            PosterView posterView = this.a;
            kotlin.jvm.internal.k.c(list);
            posterView.setRcmbData(list.get(0));
            k(o0Var, 1, this.a, dVar, list.get(0));
        } else {
            this.a.h();
        }
        if (size >= 2) {
            PosterView posterView2 = this.b;
            kotlin.jvm.internal.k.c(list);
            posterView2.setRcmbData(list.get(1));
            k(o0Var, 2, this.b, dVar, list.get(1));
        } else {
            this.b.h();
        }
        if (size >= 3) {
            PosterView posterView3 = this.c;
            kotlin.jvm.internal.k.c(list);
            posterView3.setRcmbData(list.get(2));
            k(o0Var, 3, this.c, dVar, list.get(2));
        } else {
            this.c.h();
        }
        if (size < 4) {
            this.d.h();
            return;
        }
        PosterView posterView4 = this.d;
        kotlin.jvm.internal.k.c(list);
        posterView4.setRcmbData(list.get(3));
        k(o0Var, 4, this.d, dVar, list.get(3));
    }

    protected final PosterView h() {
        return this.c;
    }

    public final void k(final o0 o0Var, final int i, final PosterView posterView, final nc.d dVar, RecommendList recommendList) {
        kotlin.jvm.internal.k.f(o0Var, "adappter");
        kotlin.jvm.internal.k.f(posterView, "posterView");
        kotlin.jvm.internal.k.f(dVar, "data");
        kotlin.jvm.internal.k.f(recommendList, "recommendList");
        posterView.setOnClickListener(new View.OnClickListener() { // from class: mc.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t0.l(dVar, posterView, o0Var, this, i, view);
            }
        });
    }
}
