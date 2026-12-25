package mc;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.module.bean.TabBean;
import com.vod.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n0 extends c9.a {
    private Context h;
    private final String i;
    private List<f9.b> j;
    private List<TabBean> k;

    public int getItemPosition(Object obj) {
        kotlin.jvm.internal.k.f(obj, "object");
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(androidx.fragment.app.o oVar, Context context) {
        super(oVar);
        kotlin.jvm.internal.k.f(oVar, "fm");
        kotlin.jvm.internal.k.f(context, "context");
        this.h = context;
        this.i = "HomePagerAdapter";
        this.j = new ArrayList();
        this.k = new ArrayList();
    }

    public Fragment a(int i) {
        return this.j.get(i).t2();
    }

    public long b(int i) {
        String titleStr = this.k.get(i).getTitleStr();
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_live))) {
            return 101L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_free))) {
            return 102L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_movies))) {
            return 103L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_series))) {
            return 104L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_kids))) {
            return 105L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_showtime))) {
            return 106L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_ranking))) {
            return 107L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_special))) {
            return 108L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_personal))) {
            return 109L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_featured))) {
            return 110L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_match))) {
            return 111L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_anime))) {
            return 112L;
        }
        if (kotlin.jvm.internal.k.a(titleStr, this.h.getResources().getString(R.string.home_category_uhd))) {
            return 113L;
        }
        return i;
    }

    public final void d(ArrayList<f9.b> arrayList, List<TabBean> list) {
        kotlin.jvm.internal.k.f(arrayList, "list");
        kotlin.jvm.internal.k.f(list, "titles");
        this.j = arrayList;
        this.k = list;
        notifyDataSetChanged();
    }

    public int getCount() {
        return this.j.size();
    }
}
