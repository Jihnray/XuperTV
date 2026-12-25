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
import com.module.bean.Album;
import com.open.leanback.widget.VerticalGridView;
import com.zhy.autolayout.AutoRelativeLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v extends s8.c<m8.m> implements m8.n, View.OnClickListener {
    private boolean B0;
    private boolean D0;
    private ia.b E0;
    private boolean F0;
    public Map<Integer, View> H0 = new LinkedHashMap();
    private final td.f C0 = td.h.a(a.e);
    private boolean G0 = true;

    static final class a extends kotlin.jvm.internal.l implements ee.a<i8.r> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final i8.r invoke() {
            return new i8.r();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        b() {
            super(1);
        }

        public final void b(boolean z) {
            v.this.F0 = z;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<td.t> {
        c() {
            super(0);
        }

        public final void b() {
            ((AutoRelativeLayout) v.this.U9(R.id.mEditLayout)).requestFocus();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.p<Boolean, j8.a, td.t> {
        d() {
            super(2);
        }

        public final void b(boolean z, j8.a aVar) {
            kotlin.jvm.internal.k.f(aVar, "bean");
            if (z) {
                v.this.X9(aVar);
            } else {
                v.this.Y9(aVar.a());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Boolean) obj).booleanValue(), (j8.a) obj2);
            return td.t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(DialogInterface dialogInterface, int i) {
    }

    @Override // s8.c
    protected boolean F9() {
        return false;
    }

    @Override // s8.c
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View U9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.H0;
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

    @Override // m8.n
    public void h5(List<j8.a> list) {
        if ((list != null ? list.size() : 0) > 0) {
            Z9().l(list);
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
        ee.a<td.t> aVarE9 = E9();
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

    @Override // s8.c
    public void k9() {
        this.H0.clear();
    }

    protected void o9() {
    }

    private final i8.r Z9() {
        return (i8.r) this.C0.getValue();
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
    public static final void ea(v vVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(vVar, "this$0");
        if (vVar.D0) {
            vVar.ca(z ? 1 : 2);
        } else {
            vVar.ca(z ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(v vVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(vVar, "this$0");
        vVar.ba(z ? 1 : 0);
    }

    private final void ga(String str) {
        Button buttonA;
        if (this.D0) {
            s1.h(G6(), a7().getString(R.string.toast_enter_cancel_mode), new int[0]);
            return;
        }
        if (Z9().f().size() == 0) {
            s1.h(G6(), a7().getString(R.string.empty_fav_play_recode), new int[0]);
        }
        ia.b bVar = new ia.b(G6(), R.layout.layout_delete_dialog);
        this.E0 = bVar;
        bVar.b(str);
        ia.b bVar2 = this.E0;
        if (bVar2 != null) {
            bVar2.d(a7().getString(R.string.dlg_ok), new DialogInterface.OnClickListener() { // from class: s8.r
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    v.ha(this.a, dialogInterface, i);
                }
            });
        }
        ia.b bVar3 = this.E0;
        if (bVar3 != null) {
            bVar3.c(a7().getString(R.string.dlg_cancel), new DialogInterface.OnClickListener() { // from class: s8.s
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    v.ia(dialogInterface, i);
                }
            });
        }
        ia.b bVar4 = this.E0;
        if (bVar4 != null) {
            bVar4.setCanceledOnTouchOutside(false);
        }
        ia.b bVar5 = this.E0;
        if (bVar5 != null) {
            bVar5.show();
        }
        ia.b bVar6 = this.E0;
        if (bVar6 == null || (buttonA = bVar6.a()) == null) {
            return;
        }
        buttonA.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ha(v vVar, DialogInterface dialogInterface, int i) {
        kotlin.jvm.internal.k.f(vVar, "this$0");
        vVar.W9();
    }

    @Override // s8.c
    public boolean G9() {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.mEditLayout);
        if (autoRelativeLayout != null && autoRelativeLayout.hasFocus()) {
            return true;
        }
        AutoRelativeLayout autoRelativeLayout2 = (AutoRelativeLayout) U9(R.id.mDeleteLayout);
        return autoRelativeLayout2 != null && autoRelativeLayout2.hasFocus();
    }

    @Override // s8.c
    public boolean K9() {
        return this.F0;
    }

    protected final void X9(j8.a aVar) {
        kotlin.jvm.internal.k.f(aVar, "bean");
        ((m8.m) u9()).b3(aVar.a());
        Z9().k(aVar);
        if (Z9().f().size() == 0) {
            ca(0);
            this.D0 = false;
            Z9().B(this.D0);
            ((TextView) U9(R.id.mTextNoRecords)).setVisibility(0);
            ee.a<td.t> aVarE9 = E9();
            if (aVarE9 != null) {
                aVarE9.invoke();
            }
        } else {
            VerticalGridView verticalGridView = (VerticalGridView) U9(R.id.mGridView);
            if (verticalGridView != null) {
                verticalGridView.requestFocus();
            }
        }
        ((TextView) U9(R.id.mTotalText)).setText(String.valueOf(Z9().f().size()));
    }

    protected final void Y9(Album album) {
        kotlin.jvm.internal.k.f(album, "programModel");
        if (kotlin.jvm.internal.k.a(k9.d.a.y(), album.getAlbumType())) {
            sb.c.q(ob.i.d("http://module_vod/TopicActivity").w("extra_topic_column_id", album.getContentId()).w("extra_topic_name", album.getAlbumTitle()).w("extra_topic_alias", album.getAlias()).w("extra_topic_poster", album.getAlbumPic()).w("extra_topic_background", album.getAlbumBackgroud()).w("extra_play_entrance", "history_special").s("extra_from_router", true).t(262144), G6(), null, 2, null);
        } else {
            sb.c.q(ob.i.d("http://module_vod/VodDetailsActivity").w("extra_content_id", album.getContentId()).w("extra_play_type", "1").w("extra_type", album.getShelveType()).w("extra_umeng_event_key", p1.c.a.f()).w("extra_play_entrance", "history").s("extra_from_router", true).t(262144), G6(), null, 2, null);
        }
    }

    /* JADX INFO: renamed from: aa, reason: from bridge method before code generation */
    public m8.m w9() {
        return new o8.s(this, this);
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
        this.D0 = !this.D0;
        Z9().B(this.D0);
        if (this.D0) {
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

    @Override // s8.c
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        td.t tVar = null;
        if (i == 4) {
            if (this.D0) {
                this.D0 = false;
                ca(0);
                Z9().B(this.D0);
                Z9().notifyDataSetChanged();
                return true;
            }
            ee.a<td.t> aVarE9 = E9();
            if (aVarE9 != null) {
                aVarE9.invoke();
                tVar = td.t.a;
            }
            return tVar != null;
        }
        if (i != 20) {
            if (i == 21 && ((AutoRelativeLayout) U9(R.id.mEditLayout)).hasFocus()) {
                ee.a<td.t> aVarE10 = E9();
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
        Z9().A(new b());
        Z9().D(new c());
        Z9().C(new d());
        int i = R.id.mEditLayout;
        ((AutoRelativeLayout) U9(i)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: s8.t
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                v.ea(this.a, view, z);
            }
        });
        int i2 = R.id.mDeleteLayout;
        ((AutoRelativeLayout) U9(i2)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: s8.u
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                v.fa(this.a, view, z);
            }
        });
        ((AutoRelativeLayout) U9(i)).setOnClickListener(this);
        ((AutoRelativeLayout) U9(i2)).setOnClickListener(this);
    }

    @Override // s8.c
    public boolean I9() {
        ve.b.a("History", "adapter.getDataList().isNotEmpty():" + (!Z9().f().isEmpty()));
        return !Z9().f().isEmpty();
    }

    @Override // s8.c
    public void L9() {
        VerticalGridView verticalGridView;
        if (Z9().f().size() > 0 && (verticalGridView = (VerticalGridView) U9(R.id.mGridView)) != null) {
            verticalGridView.requestFocus();
        }
    }

    protected final void W9() {
        ((m8.m) u9()).b3(null);
        Z9().d();
        ca(0);
        ((TextView) U9(R.id.mTextNoRecords)).setVisibility(0);
        ee.a<td.t> aVarE9 = E9();
        if (aVarE9 != null) {
            aVarE9.invoke();
        }
        ((TextView) U9(R.id.mTotalText)).setText(String.valueOf(Z9().f().size()));
    }

    public void e8() {
        super.e8();
        if (this.G0) {
            this.G0 = false;
        } else {
            ((m8.m) u9()).Y1();
        }
    }

    public void l9() {
        Z9().setHasStableIds(true);
        int i = R.id.mGridView;
        VerticalGridView verticalGridView = (VerticalGridView) U9(i);
        kotlin.jvm.internal.k.e(verticalGridView, "mGridView");
        ca.c0.p(verticalGridView, true, false, null, 6, null);
        ((VerticalGridView) U9(i)).setAdapter(Z9());
        int i2 = R.id.mTextNoRecords;
        ((TextView) U9(i2)).setVisibility(8);
        ((TextView) U9(i2)).setText(g7(R.string.empty_fav_play_recode));
        da();
    }
}
