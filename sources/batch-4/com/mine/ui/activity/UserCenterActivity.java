package com.mine.ui.activity;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ca.u1;
import com.mine.R;
import com.module.basemvp.a;
import com.module.event.ClosePersonalEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.open.leanback.widget.VerticalGridView;
import i8.l0;
import i8.p0;
import i8.w;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import l8.g;
import l8.h;
import org.greenrobot.eventbus.ThreadMode;
import q8.e;
import q8.f;
import re.m;
import s8.c;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class UserCenterActivity extends a<g> implements h {
    public static final a Y = new a(null);
    private List<w> F;
    private p0 G;
    private l0 H;
    public boolean I;
    public int J;
    public int K;
    private int L;
    public Map<Integer, View> X = new LinkedHashMap();
    private final c V = new c(this);
    private final b W = new b(this);

    public View X5(int i) {
        Map<Integer, View> map = this.X;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: Unreachable blocks removed: 31, instructions: 76 */
    private final void e6() {
        String string = getResources().getString(R.string.personal_my_account);
        k.e(string, "resources.getString(R.string.personal_my_account)");
        String string2 = getResources().getString(R.string.personal_my_subscribe);
        k.e(string2, "resources.getString(R.st…ng.personal_my_subscribe)");
        String string3 = getResources().getString(R.string.personal_share_app);
        k.e(string3, "resources.getString(R.string.personal_share_app)");
        String string4 = getResources().getString(R.string.personal_lock);
        k.e(string4, "resources.getString(R.string.personal_lock)");
        String string5 = getResources().getString(R.string.personal_playback_settings);
        k.e(string5, "resources.getString(R.st…rsonal_playback_settings)");
        String string6 = getResources().getString(R.string.personal_feedback);
        k.e(string6, "resources.getString(R.string.personal_feedback)");
        String string7 = getResources().getString(R.string.about_me);
        k.e(string7, "resources.getString(R.string.about_me)");
        String string8 = getResources().getString(R.string.personal_set_up);
        k.e(string8, "resources.getString(R.string.personal_set_up)");
        this.F = j.i(new w[]{new w(1, string, Integer.valueOf(R.mipmap.icon_person_my_account_normal), Integer.valueOf(R.mipmap.icon_person_my_account_second), Integer.valueOf(R.mipmap.icon_person_my_account_focus)), new w(4, string2, Integer.valueOf(R.mipmap.icon_person_my_list_normal), Integer.valueOf(R.mipmap.icon_person_my_list_second), Integer.valueOf(R.mipmap.icon_person_my_list_focus)), new w(5, string3, Integer.valueOf(R.mipmap.icon_person_share_app_normal), Integer.valueOf(R.mipmap.icon_person_share_app_second), Integer.valueOf(R.mipmap.icon_person_share_app_focus)), new w(6, string4, Integer.valueOf(R.mipmap.icon_person_lock_normal), Integer.valueOf(R.mipmap.icon_person_lock_second), Integer.valueOf(R.mipmap.icon_person_lock_focus)), new w(7, string5, Integer.valueOf(R.mipmap.icon_person_playback_settings_normal), Integer.valueOf(R.mipmap.icon_person_playback_settings_second), Integer.valueOf(R.mipmap.icon_person_playback_settings_focus)), new w(8, string6, Integer.valueOf(R.mipmap.icon_person_feedback_normal), Integer.valueOf(R.mipmap.icon_person_feedback_second), Integer.valueOf(R.mipmap.icon_person_feedback_focus)), new w(9, string7, Integer.valueOf(R.mipmap.icon_person_about_us_normal), Integer.valueOf(R.mipmap.icon_person_about_us_second), Integer.valueOf(R.mipmap.icon_person_about_us_focus)), new w(10, string8, Integer.valueOf(R.mipmap.icon_person_set_up_normal), Integer.valueOf(R.mipmap.icon_person_set_up_second), Integer.valueOf(R.mipmap.icon_person_set_up_focus))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h6(UserCenterActivity userCenterActivity, KeyEvent keyEvent) {
        k.f(userCenterActivity, "this$0");
        boolean z = false;
        if (keyEvent.getKeyCode() != 22 || ((VerticalGridView) userCenterActivity.X5(R.id.mTabRecyclerview)).getFocusedChild() == null) {
            return false;
        }
        l0 l0Var = userCenterActivity.H;
        if (l0Var != null && l0Var.a(((ViewPager2) userCenterActivity.X5(R.id.mViewPager)).getCurrentItem())) {
            z = true;
        }
        if (z) {
            p0 p0Var = userCenterActivity.G;
            if (p0Var != null) {
                p0Var.x(true);
            }
            l0 l0Var2 = userCenterActivity.H;
            if (l0Var2 != null) {
                l0Var2.c(((ViewPager2) userCenterActivity.X5(R.id.mViewPager)).getCurrentItem());
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l6(UserCenterActivity userCenterActivity) {
        k.f(userCenterActivity, "this$0");
        ((VerticalGridView) userCenterActivity.X5(R.id.mTabRecyclerview)).requestFocus();
    }

    private final void m6() {
        if (this.H == null) {
            this.H = new l0(this);
            int i = R.id.mViewPager;
            View childAt = ((ViewPager2) X5(i)).getChildAt(0);
            k.d(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) childAt;
            recyclerView.setClipToPadding(false);
            recyclerView.setClipChildren(false);
            ((ViewPager2) X5(i)).setUserInputEnabled(false);
            ((ViewPager2) X5(i)).setAdapter(this.H);
            ((ViewPager2) X5(i)).setOrientation(1);
            ViewPager2 viewPager2 = (ViewPager2) X5(i);
            k.e(viewPager2, "mViewPager");
            u1.a(viewPager2);
            ((ViewPager2) X5(i)).registerOnPageChangeCallback(this.W);
            ((ViewPager2) X5(i)).post(new e(this));
        }
        l0 l0Var = this.H;
        if (l0Var != null) {
            l0Var.d(this.F);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n6(UserCenterActivity userCenterActivity) {
        w wVar;
        k.f(userCenterActivity, "this$0");
        int i = R.id.mViewPager;
        ((ViewPager2) userCenterActivity.X5(i)).setCurrentItem(userCenterActivity.J, false);
        List<w> list = userCenterActivity.F;
        if (k.a((list == null || (wVar = list.get(userCenterActivity.J)) == null) ? null : wVar.e(), userCenterActivity.getResources().getString(R.string.personal_member_center))) {
            l0 l0Var = userCenterActivity.H;
            c cVarB = l0Var != null ? l0Var.b(((ViewPager2) userCenterActivity.X5(i)).getCurrentItem()) : null;
            p0 p0Var = userCenterActivity.G;
            if (p0Var != null) {
                p0Var.x(true);
            }
            if (cVarB != null) {
                cVarB.P9(userCenterActivity.K, true);
            }
        }
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void closePersonalMessage(ClosePersonalEvent closePersonalEvent) {
        k.f(closePersonalEvent, "event");
        finish();
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: d6, reason: from bridge method before code generation */
    public g i5() {
        return new n8.j(this, this);
    }

    public final void g6() {
        p0 p0Var = new p0();
        this.G = p0Var;
        p0Var.n(this.F);
        p0 p0Var2 = this.G;
        if (p0Var2 != null) {
            p0Var2.w(this.V);
        }
        int i = R.id.mTabRecyclerview;
        ((VerticalGridView) X5(i)).setAdapter(this.G);
        ((VerticalGridView) X5(i)).setHasFixedSize(true);
        ((VerticalGridView) X5(i)).smoothScrollToPosition(this.J);
        RecyclerView.p layoutManager = ((VerticalGridView) X5(i)).getLayoutManager();
        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(this.L) : null;
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.setSelected(false);
        }
        RecyclerView.p layoutManager2 = ((VerticalGridView) X5(i)).getLayoutManager();
        View viewFindViewByPosition2 = layoutManager2 != null ? layoutManager2.findViewByPosition(this.J) : null;
        if (viewFindViewByPosition2 != null) {
            viewFindViewByPosition2.setSelected(true);
        }
        ((VerticalGridView) X5(i)).setOnUnhandledKeyListener(new f(this));
        ((VerticalGridView) X5(i)).post(new q8.g(this));
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R.layout.activity_usercenter;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        boolean z = false;
        if (keyEvent.getAction() == 0) {
            l0 l0Var = this.H;
            if (l0Var != null && l0Var.a(((ViewPager2) X5(R.id.mViewPager)).getCurrentItem())) {
                l0 l0Var2 = this.H;
                c cVarB = l0Var2 != null ? l0Var2.b(((ViewPager2) X5(R.id.mViewPager)).getCurrentItem()) : null;
                boolean zOnKeyDown = cVarB != null ? cVarB.onKeyDown(i, keyEvent) : false;
                if (cVarB != null) {
                    cVarB.N9(new d(this));
                }
                if (zOnKeyDown) {
                    return true;
                }
            }
            if (i == 4) {
                finish();
                z = true;
            }
        }
        if (z) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @m
    public final void refreshUerInfoDisplayMessage(RefreshUerInfoDisplayEvent refreshUerInfoDisplayEvent) {
        k.f(refreshUerInfoDisplayEvent, "event");
        e6();
        g6();
        m6();
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        this.J = getIntent().getIntExtra("SELECTED_POSITION", 0);
        this.K = getIntent().getIntExtra("SELECTED_FRAGMENT_POSITION", 0);
        e6();
        g6();
        m6();
    }
}
