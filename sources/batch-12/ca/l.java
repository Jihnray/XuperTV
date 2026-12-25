package ca;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.module.R$string;
import com.module.bean.ColumnPosterBean;
import com.module.event.RefreshTableTitleEvent;
import core.request.result.ChildColumn;
import core.request.result.PosterList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l {
    public static final l a;
    private static final String b;
    private static HashMap<String, String> c;
    private static HashMap<String, String> d;
    private static boolean e;
    private static HashMap<String, ColumnPosterBean> f;
    private static HashMap<String, ia.f> g;

    private l() {
    }

    static {
        l lVar = new l();
        a = lVar;
        b = lVar.getClass().getSimpleName();
        c = new HashMap<>();
        d = new HashMap<>();
        f = new HashMap<>();
        g = new HashMap<>();
    }

    public final String a(String str) {
        kotlin.jvm.internal.k.f(str, "code");
        String str2 = c.get(str);
        return str2 == null ? "" : str2;
    }

    public final String b(String str, Context context) {
        kotlin.jvm.internal.k.f(str, "title");
        kotlin.jvm.internal.k.f(context, "context");
        return a(h(context, str));
    }

    public final Drawable c(String str) {
        kotlin.jvm.internal.k.f(str, "url");
        try {
            com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(ua.c.b.a());
            kotlin.jvm.internal.k.e(lVarU, "with(BaseApp.context)");
            return (Drawable) ((com.bumptech.glide.k) c0.l(lVarU, str, false, 2, null).f(m1.j.c)).L0().get();
        } catch (Exception unused) {
            return null;
        }
    }

    public final ia.f d(Context context, String str) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "title");
        if (e) {
            return g.get(h(context, str));
        }
        return null;
    }

    public final String e(List<PosterList> list, String str) {
        kotlin.jvm.internal.k.f(str, "type");
        if (list == null) {
            return null;
        }
        for (PosterList posterList : list) {
            if (kotlin.jvm.internal.k.a(str, posterList.getFileType())) {
                return posterList.getFileUrl();
            }
        }
        return null;
    }

    public final void f() {
        if (f.size() > 0) {
            for (Map.Entry<String, ColumnPosterBean> entry : f.entrySet()) {
                try {
                    l lVar = a;
                    Drawable drawableC = lVar.c(entry.getValue().getIconUrl());
                    Drawable drawableC2 = lVar.c(entry.getValue().getStageUrl());
                    Drawable drawableC3 = lVar.c(entry.getValue().getLogoUrl());
                    if (drawableC != null && drawableC2 != null && drawableC3 != null) {
                        g.put(entry.getKey(), new ia.f(drawableC3, drawableC2, drawableC));
                    }
                } catch (Exception unused) {
                }
            }
            e = true;
            if (g.size() > 0) {
                re.c.d().p(new RefreshTableTitleEvent());
            }
        }
    }

    public final void g(ChildColumn childColumn) {
        kotlin.jvm.internal.k.f(childColumn, "column");
        List posterList = childColumn.getPosterList();
        if ((posterList != null ? posterList.size() : 0) > 0) {
            List<PosterList> posterList2 = childColumn.getPosterList();
            kotlin.jvm.internal.k.c(posterList2);
            String fileUrl = "";
            String fileUrl2 = "";
            String fileUrl3 = fileUrl2;
            for (PosterList posterList3 : posterList2) {
                if (kotlin.jvm.internal.k.a(posterList3.getFileType(), q0.a.Poster.e()) && wa.b.f(posterList3.getFileUrl())) {
                    c.put(childColumn.getCode(), posterList3.getFileUrl());
                } else if (kotlin.jvm.internal.k.a(posterList3.getFileType(), q0.a.Icon.e()) && wa.b.f(posterList3.getFileUrl())) {
                    d.put(childColumn.getCode(), posterList3.getFileUrl());
                    fileUrl = posterList3.getFileUrl();
                } else if (kotlin.jvm.internal.k.a(posterList3.getFileType(), q0.a.Logo.e()) && wa.b.f(posterList3.getFileUrl())) {
                    fileUrl2 = posterList3.getFileUrl();
                } else if (kotlin.jvm.internal.k.a(posterList3.getFileType(), q0.a.Stage.e()) && wa.b.f(posterList3.getFileUrl())) {
                    fileUrl3 = posterList3.getFileUrl();
                }
            }
            if (fileUrl.length() > 0) {
                if (fileUrl2.length() > 0) {
                    if (fileUrl3.length() > 0) {
                        f.put(childColumn.getCode(), new ColumnPosterBean(childColumn.getId(), fileUrl2, fileUrl3, fileUrl));
                    }
                }
            }
        }
    }

    private final String h(Context context, String str) {
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_live))) {
            return k9.d.a.h();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_match))) {
            return k9.d.a.i();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_featured))) {
            return k9.d.a.d();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_movies))) {
            return k9.d.a.j();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_series))) {
            return k9.d.a.k();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_kids))) {
            return k9.d.a.g();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_anime))) {
            return k9.d.a.b();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_showtime))) {
            return k9.d.a.c();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_free))) {
            return k9.d.a.e();
        }
        if (kotlin.jvm.internal.k.a(str, context.getResources().getString(R$string.home_category_uhd))) {
            return k9.d.a.m();
        }
        return "";
    }
}
