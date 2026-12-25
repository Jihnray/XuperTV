package s8;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import ca.p1;
import ca.s1;
import com.mine.R;
import com.module.event.UpdateSubscribeEvent;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.SubscribeData;
import core.request.result.SubscribeListData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e1 extends c<m8.a0> implements m8.b0, View.OnClickListener {
    private boolean C0;
    private ia.b D0;
    private boolean F0;
    public Map<Integer, View> G0 = new LinkedHashMap();
    private boolean B0 = true;
    private final td.f E0 = td.g.a(a.e);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(DialogInterface dialogInterface, int i) {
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
        Map<Integer, View> map = this.G0;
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

    public void a0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public void e0(SubscribeListData subscribeListData) {
        if (subscribeListData != null) {
            ArrayList subscribeList = subscribeListData.getSubscribeList();
            if ((subscribeList != null ? subscribeList.size() : 0) > 0) {
                Z9().l(subscribeListData.getSubscribeList());
                int size = Z9().f().size();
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
        Z9().d();
        TextView textView4 = (TextView) U9(R.id.mTextNoRecords);
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(0);
    }

    public void k9() {
        this.G0.clear();
    }

    private final i8.u0 Z9() {
        return (i8.u0) this.E0.getValue();
    }

    private final void ba(int i) {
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

    private final void ca(int i) {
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
    public static final void ea(e1 e1Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        if (e1Var.C0) {
            e1Var.ca(z ? 1 : 2);
        } else {
            e1Var.ca(z ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(e1 e1Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        e1Var.ba(z ? 1 : 0);
    }

    private final void ga(String str) {
        Button buttonA;
        if (this.C0) {
            s1.h(G6(), a7().getString(R.string.toast_enter_cancel_mode), new int[0]);
            return;
        }
        if (Z9().f().size() == 0) {
            s1.h(G6(), a7().getString(R.string.no_subscribe_yet), new int[0]);
        }
        ia.b bVar = new ia.b(G6(), R.layout.layout_delete_dialog);
        this.D0 = bVar;
        bVar.b(str);
        ia.b bVar2 = this.D0;
        if (bVar2 != null) {
            bVar2.d(a7().getString(R.string.dlg_ok), new a1(this));
        }
        ia.b bVar3 = this.D0;
        if (bVar3 != null) {
            bVar3.c(a7().getString(R.string.dlg_cancel), new b1());
        }
        ia.b bVar4 = this.D0;
        if (bVar4 != null) {
            bVar4.setCanceledOnTouchOutside(false);
        }
        ia.b bVar5 = this.D0;
        if (bVar5 != null) {
            bVar5.show();
        }
        ia.b bVar6 = this.D0;
        if (bVar6 == null || (buttonA = bVar6.a()) == null) {
            return;
        }
        buttonA.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ha(e1 e1Var, DialogInterface dialogInterface, int i) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        e1Var.W9();
    }

    public void A(SubscribeData subscribeData) {
        if (subscribeData == null) {
            Z9().d();
        } else {
            Z9().k(subscribeData);
        }
        if (Z9().f().size() == 0) {
            ca(0);
            this.C0 = false;
            Z9().A(this.C0);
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
        textView2.setText(String.valueOf(Z9().f().size()));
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
        return verticalGridView != null && verticalGridView.requestFocus();
    }

    public boolean K9() {
        return this.F0;
    }

    protected final void W9() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Z9().f().iterator();
        while (it.hasNext()) {
            String contentId = ((SubscribeData) it.next()).getContentId();
            if (contentId != null) {
                arrayList.add(contentId);
            }
        }
        ((m8.a0) u9()).Z2(arrayList, null);
    }

    protected final void X9(SubscribeData subscribeData) {
        kotlin.jvm.internal.k.f(subscribeData, "bean");
        ArrayList arrayList = new ArrayList();
        String contentId = subscribeData.getContentId();
        if (contentId != null) {
            arrayList.add(contentId);
        }
        ((m8.a0) u9()).Z2(arrayList, subscribeData);
    }

    protected final void Y9(SubscribeData subscribeData) {
        kotlin.jvm.internal.k.f(subscribeData, "programModel");
        sb.c.q(ob.i.d("http://module_vod/VodDetailsActivity").w("extra_content_id", subscribeData.getContentId()).w("extra_play_type", "1").w("extra_type", subscribeData.getType()).w("extra_umeng_event_key", p1.c.a.f()).w("extra_play_entrance", "subscribe").s("extra_ts", kotlin.jvm.internal.k.a(subscribeData.getContentType(), "1")).s("extra_from_router", true).t(262144), G6(), null, 2, null);
    }

    /* JADX INFO: renamed from: aa, reason: from bridge method before code generation */
    public m8.a0 w9() {
        return new o8.c0(this, this);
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

    public void f0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a.F5((com.module.basemvp.a) eVarZ6, str, true, null, null, null, null, null, 124, null);
    }

    @re.m
    public final void handSubscribeUpdate(UpdateSubscribeEvent updateSubscribeEvent) {
        kotlin.jvm.internal.k.f(updateSubscribeEvent, "event");
        ((m8.a0) u9()).F0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id != R.id.mEditLayout) {
            if (id == R.id.mDeleteLayout) {
                String string = a7().getString(R.string.vod_delete_all_records);
                kotlin.jvm.internal.k.e(string, "resources.getString(R.st…g.vod_delete_all_records)");
                ga(string);
                return;
            }
            return;
        }
        this.C0 = !this.C0;
        Z9().A(this.C0);
        if (this.C0) {
            ca(view.hasFocus() ? 1 : 2);
        } else {
            ca(view.hasFocus() ? 1 : 0);
        }
        VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
        if (verticalGridView != null) {
            verticalGridView.requestFocus();
        }
        Z9().notifyDataSetChanged();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        td.t tVar = null;
        if (i == 4) {
            if (this.C0) {
                this.C0 = false;
                ca(0);
                Z9().A(this.C0);
                Z9().notifyDataSetChanged();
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
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_record;
    }

    private final void da() {
        Z9().z(new b(this));
        Z9().E(new c(this));
        Z9().D(new d(this));
        int i = R.id.mEditLayout;
        ((AutoRelativeLayout) U9(i)).setOnFocusChangeListener(new c1(this));
        int i2 = R.id.mDeleteLayout;
        ((AutoRelativeLayout) U9(i2)).setOnFocusChangeListener(new d1(this));
        ((AutoRelativeLayout) U9(i)).setOnClickListener(this);
        ((AutoRelativeLayout) U9(i2)).setOnClickListener(this);
    }

    public boolean I9() {
        return !Z9().f().isEmpty();
    }

    public void L9() {
        VerticalGridView verticalGridView;
        if (Z9().f().size() > 0 && (verticalGridView = (VerticalGridView) U9(R.id.mGridView)) != null) {
            verticalGridView.requestFocus();
        }
    }

    public void l9() {
        Z9().setHasStableIds(true);
        int i = R.id.mGridView;
        ((VerticalGridView) U9(i)).setAdapter(Z9());
        VerticalGridView verticalGridView = (VerticalGridView) U9(i);
        kotlin.jvm.internal.k.e(verticalGridView, "mGridView");
        ca.c0.p(verticalGridView, true, false, null, 6, null);
        int i2 = R.id.mTextNoRecords;
        ((TextView) U9(i2)).setVisibility(8);
        ((TextView) U9(i2)).setText(g7(R.string.no_subscribe_yet));
        da();
    }

    protected void o9() {
        ((m8.a0) u9()).F0();
    }
}
