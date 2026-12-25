package s8;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import ca.p1;
import ca.s1;
import com.mine.R;
import com.module.event.UpdateVodFavEvent;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.FavoriteList;
import core.request.result.GetFavoritesResultData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l extends c<m8.i> implements m8.j, View.OnClickListener {
    public static final a J0 = new a(null);
    private boolean E0;
    private ia.b F0;
    private boolean G0;
    private boolean H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final String B0 = "FavoriteFragment";
    private final td.f C0 = td.g.a(b.e);
    private boolean D0 = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void la(DialogInterface dialogInterface, int i) {
    }

    protected boolean F9() {
        return false;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View U9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.I0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public void g0(GetFavoritesResultData getFavoritesResultData) {
        if (getFavoritesResultData != null) {
            List favoriteList = getFavoritesResultData.getFavoriteList();
            if ((favoriteList != null ? favoriteList.size() : 0) > 0) {
                aa().l(getFavoritesResultData.getFavoriteList());
                int size = aa().f().size();
                TextView textView = (TextView) U9(R.id.mTotalText);
                if (textView != null) {
                    textView.setText(String.valueOf(size));
                }
                TextView textView2 = (TextView) U9(R.id.mTextNoRecords);
                if (textView2 == null) {
                    return;
                }
                textView2.setVisibility(8);
                return;
            }
        }
        ee.a aVarE9 = E9();
        if (aVarE9 != null) {
            aVarE9.invoke();
        }
        TextView textView3 = (TextView) U9(R.id.mTotalText);
        if (textView3 != null) {
            textView3.setText("0");
        }
        aa().d();
        TextView textView4 = (TextView) U9(R.id.mTextNoRecords);
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(0);
    }

    public void k9() {
        this.I0.clear();
    }

    protected void o9() {
        b4(true);
    }

    public void v(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    private final i8.m aa() {
        return (i8.m) this.C0.getValue();
    }

    private final void ca(int i) {
        if (i == 0) {
            ((ImageView) U9(R.id.mDeleteImg)).setImageResource(R.mipmap.vod_icon_del_white);
        } else if (i == 1) {
            ((ImageView) U9(R.id.mDeleteImg)).setImageResource(R.mipmap.vod_icon_del_white);
        } else {
            if (i != 2) {
                return;
            }
            ((ImageView) U9(R.id.mDeleteImg)).setImageResource(R.mipmap.vod_icon_del_blue);
        }
    }

    private final void da(int i) {
        if (i == 0) {
            ((ImageView) U9(R.id.mEditImg)).setImageResource(R.mipmap.vod_icon_edit_white);
        } else if (i == 1) {
            ((ImageView) U9(R.id.mEditImg)).setImageResource(R.mipmap.vod_icon_edit_white);
        } else {
            if (i != 2) {
                return;
            }
            ((ImageView) U9(R.id.mEditImg)).setImageResource(R.mipmap.vod_icon_edit_blue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(l lVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        if (lVar.E0) {
            lVar.da(z ? 1 : 2);
        } else {
            lVar.da(z ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ga(l lVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        lVar.ca(z ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ha(boolean z) {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.mTitleLayout);
        if (autoRelativeLayout != null) {
            autoRelativeLayout.setVisibility(0);
        }
        VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
        if (verticalGridView != null) {
            verticalGridView.setVisibility(0);
        }
        if (z) {
            ((m8.i) u9()).getData();
        } else {
            ((m8.i) u9()).t3();
        }
    }

    private final void ia(boolean z) {
        if (TextUtils.isEmpty(j9.e.a.b())) {
            j9.d dVarA = j9.d.d.a();
            androidx.fragment.app.o oVarF6 = F6();
            kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
            j9.d.p(dVarA, oVarF6, new f(this, z), false, false, 12, null);
            return;
        }
        j9.d dVarA2 = j9.d.d.a();
        androidx.fragment.app.o oVarF7 = F6();
        kotlin.jvm.internal.k.e(oVarF7, "childFragmentManager");
        j9.d.m(dVarA2, oVarF7, new g(this, z), false, 4, null);
    }

    private final void ja(String str) {
        Button buttonA;
        if (this.E0) {
            s1.h(G6(), a7().getString(R.string.toast_enter_cancel_mode), new int[0]);
            return;
        }
        if (aa().f().size() == 0) {
            s1.h(G6(), a7().getString(R.string.empty_fav), new int[0]);
        }
        ia.b bVar = new ia.b(G6(), R.layout.layout_delete_dialog);
        this.F0 = bVar;
        bVar.b(str);
        ia.b bVar2 = this.F0;
        if (bVar2 != null) {
            bVar2.d(a7().getString(R.string.dlg_ok), new j(this));
        }
        ia.b bVar3 = this.F0;
        if (bVar3 != null) {
            bVar3.c(a7().getString(R.string.dlg_cancel), new k());
        }
        ia.b bVar4 = this.F0;
        if (bVar4 != null) {
            bVar4.setCanceledOnTouchOutside(false);
        }
        ia.b bVar5 = this.F0;
        if (bVar5 != null) {
            bVar5.show();
        }
        ia.b bVar6 = this.F0;
        if (bVar6 == null || (buttonA = bVar6.a()) == null) {
            return;
        }
        buttonA.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ka(l lVar, DialogInterface dialogInterface, int i) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        lVar.X9();
    }

    public void C(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a.F5((com.module.basemvp.a) eVarZ6, str, true, null, null, null, null, null, 124, null);
    }

    public boolean G2() {
        return this.G0;
    }

    public boolean G9() {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.mEditLayout);
        if (autoRelativeLayout != null && autoRelativeLayout.hasFocus()) {
            return true;
        }
        AutoRelativeLayout autoRelativeLayout2 = (AutoRelativeLayout) U9(R.id.mDeleteLayout);
        return autoRelativeLayout2 != null && autoRelativeLayout2.hasFocus();
    }

    public boolean J9() {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.mEditLayout);
        if (autoRelativeLayout != null && autoRelativeLayout.hasFocus()) {
            return true;
        }
        AutoRelativeLayout autoRelativeLayout2 = (AutoRelativeLayout) U9(R.id.mDeleteLayout);
        if (autoRelativeLayout2 != null && autoRelativeLayout2.hasFocus()) {
            return true;
        }
        VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
        return verticalGridView != null && verticalGridView.hasFocus();
    }

    public boolean K9() {
        return this.H0;
    }

    protected final void X9() {
        ArrayList arrayList = new ArrayList();
        Iterator it = aa().f().iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((FavoriteList) it.next()).getContentId()));
        }
        ((m8.i) u9()).B(arrayList, null);
    }

    protected final void Y9(FavoriteList favoriteList) {
        kotlin.jvm.internal.k.f(favoriteList, "bean");
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.valueOf(favoriteList.getContentId()));
        ((m8.i) u9()).B(arrayList, favoriteList);
    }

    protected final void Z9(FavoriteList favoriteList) {
        kotlin.jvm.internal.k.f(favoriteList, "programModel");
        if (kotlin.jvm.internal.k.a(k9.d.a.x0(), favoriteList.getType())) {
            sb.c.q(ob.i.d("http://module_vod/TopicActivity").w("extra_topic_column_id", favoriteList.getContentId()).w("extra_topic_name", favoriteList.getName()).w("extra_topic_alias", favoriteList.getAlias()).w("extra_play_entrance", "favorite_special").s("extra_from_router", true).t(262144), G6(), null, 2, null);
        } else {
            sb.c.q(ob.i.d("http://module_vod/VodDetailsActivity").w("extra_content_id", favoriteList.getContentId()).w("extra_play_type", "1").w("extra_type", favoriteList.getType()).w("extra_umeng_event_key", p1.c.a.f()).w("extra_play_entrance", "favorite").s("extra_ts", kotlin.jvm.internal.k.a(favoriteList.getContentType(), "1")).s("extra_restrict", this.G0).s("extra_from_router", true).t(262144), G6(), null, 2, null);
        }
    }

    public void b4(boolean z) {
        if (this.G0) {
            ma(z);
        } else {
            ((m8.i) u9()).getData();
        }
    }

    /* JADX INFO: renamed from: ba, reason: from bridge method before code generation */
    public m8.i w9() {
        return new o8.n(this, this);
    }

    public void c() {
        LoadingView loadingView = (LoadingView) U9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(0);
        }
        TextView textView = (TextView) U9(R.id.mTextNoRecords);
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public void d() {
        LoadingView loadingView = (LoadingView) U9(R.id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(8);
    }

    @re.m
    public final void handSubscribeUpdate(UpdateVodFavEvent updateVodFavEvent) {
        kotlin.jvm.internal.k.f(updateVodFavEvent, "event");
        ((m8.i) u9()).t3();
    }

    public void o(FavoriteList favoriteList) {
        if (favoriteList == null) {
            aa().d();
        } else {
            aa().k(favoriteList);
        }
        if (aa().f().size() == 0) {
            da(0);
            this.E0 = false;
            aa().A(this.E0);
            TextView textView = (TextView) U9(R.id.mTextNoRecords);
            if (textView != null) {
                textView.setVisibility(0);
            }
            ee.a aVarE9 = E9();
            if (aVarE9 != null) {
                aVarE9.invoke();
            }
        } else {
            VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
            if (verticalGridView != null) {
                verticalGridView.requestFocus();
            }
        }
        TextView textView2 = (TextView) U9(R.id.mTotalText);
        if (textView2 == null) {
            return;
        }
        textView2.setText(String.valueOf(aa().f().size()));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id != R.id.mEditLayout) {
            if (id == R.id.mDeleteLayout) {
                String string = a7().getString(R.string.vod_delete_all_records);
                kotlin.jvm.internal.k.e(string, "resources.getString(R.st…g.vod_delete_all_records)");
                ja(string);
                return;
            }
            return;
        }
        this.E0 = !this.E0;
        aa().A(this.E0);
        if (this.E0) {
            da(view.hasFocus() ? 1 : 2);
        } else {
            da(view.hasFocus() ? 1 : 0);
        }
        VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
        if (verticalGridView != null) {
            verticalGridView.requestFocus();
        }
        aa().notifyDataSetChanged();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        td.t tVar = null;
        if (i == 4) {
            if (this.E0) {
                this.E0 = false;
                da(0);
                aa().A(this.E0);
                aa().notifyDataSetChanged();
                return true;
            }
            ee.a aVarE9 = E9();
            if (aVarE9 != null) {
                aVarE9.invoke();
                tVar = td.t.a;
            }
            return tVar != null;
        }
        if (i != 20) {
            if (i == 21 && ((AutoRelativeLayout) U9(R.id.mEditLayout)).hasFocus()) {
                ee.a aVarE10 = E9();
                if (aVarE10 != null) {
                    aVarE10.invoke();
                    tVar = td.t.a;
                }
                return tVar != null;
            }
        } else if (((AutoRelativeLayout) U9(R.id.mEditLayout)).hasFocus() || ((AutoRelativeLayout) U9(R.id.mDeleteLayout)).hasFocus()) {
            TextView textView = (TextView) U9(R.id.mTextNoRecords);
            if (textView != null && textView.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean v9() {
        return this.D0;
    }

    public int y9() {
        return R.layout.fragment_record;
    }

    private final void ea() {
        aa().z(new c(this));
        aa().E(new d(this));
        aa().D(new e(this));
        int i = R.id.mEditLayout;
        ((AutoRelativeLayout) U9(i)).setOnFocusChangeListener(new h(this));
        int i2 = R.id.mDeleteLayout;
        ((AutoRelativeLayout) U9(i2)).setOnFocusChangeListener(new i(this));
        ((AutoRelativeLayout) U9(i)).setOnClickListener(this);
        ((AutoRelativeLayout) U9(i2)).setOnClickListener(this);
    }

    private final void ma(boolean z) {
        if (z6() == null) {
            return;
        }
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.mTitleLayout);
        if (autoRelativeLayout != null) {
            autoRelativeLayout.setVisibility(4);
        }
        VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
        if (verticalGridView != null) {
            verticalGridView.setVisibility(4);
        }
        ia(z);
    }

    public boolean I9() {
        return !aa().f().isEmpty();
    }

    public void L9() {
        if (aa().f().size() > 0) {
            VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
            if (verticalGridView != null) {
                verticalGridView.requestFocus();
                return;
            }
            return;
        }
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.mEditLayout);
        if (autoRelativeLayout != null) {
            autoRelativeLayout.requestFocus();
        }
    }

    public void l9() {
        Bundle bundleE6 = E6();
        boolean z = false;
        if (bundleE6 != null) {
            z = bundleE6.getBoolean("is_restricted", false);
        }
        this.G0 = z;
        aa().setHasStableIds(true);
        int i = R.id.mGridView;
        VerticalGridView verticalGridView = (VerticalGridView) U9(i);
        kotlin.jvm.internal.k.e(verticalGridView, "mGridView");
        ca.c0.p(verticalGridView, true, false, null, 6, null);
        ((VerticalGridView) U9(i)).setAdapter(aa());
        int i2 = R.id.mTextNoRecords;
        ((TextView) U9(i2)).setVisibility(8);
        ((TextView) U9(i2)).setText(g7(R.string.no_favorite_yet));
        ea();
    }
}
