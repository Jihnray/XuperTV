package com.vod.view;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.text.Html;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.o;
import ca.c0;
import ca.v1;
import ca.y;
import com.module.bean.SeriesSeasonBean;
import com.module.childlock.view.MarqueTextView;
import com.module.ui.activity.WebActivity;
import com.open.leanback.widget.HorizontalGridView;
import com.titans.entity.CdnType;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.AssetData;
import core.request.result.SameSeasonSeriesBean;
import ee.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import m2.i;
import mc.b2;
import td.f;
import td.t;
import ud.j;
import yc.a0;
import yc.b0;
import yc.d0;
import yc.e0;
import yc.f0;
import yc.g0;
import yc.h0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodDetailLeftPanel extends AutoLinearLayout {
    public static final a m = new a(null);
    private boolean a;
    private b2 b;
    private p<? super View, ? super Integer, t> c;
    private b2.a d;
    private AssetData e;
    private final f f;
    private ArrayList<String> g;
    private o h;
    private String i;
    private Boolean j;
    private String k;
    public Map<Integer, View> l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    static final class b extends l implements ee.a<vc.b> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final vc.b invoke() {
            return new vc.b();
        }
    }

    static final class c extends l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetData e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AssetData assetData) {
            super(1);
            this.e = assetData;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            intent.putExtra("extra_pg", true);
            Intent intentPutExtra = intent.putExtra("extra_url", this.e.getAwardsUrl());
            k.e(intentPutExtra, "intent.putExtra(WebActiv…URL, assetData.awardsUrl)");
            return intentPutExtra;
        }
    }

    public static final class d implements b2.a {
        d() {
        }

        @Override // mc.b2.a
        public void a(String str, int i) {
            k.f(str, "genre");
            b2.a aVar = VodDetailLeftPanel.this.d;
            if (aVar != null) {
                aVar.a(str, i);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodDetailLeftPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    private final void z(TextView textView, String str, int i, String str2) {
        while (true) {
            String strSubstring = str.substring(0, i);
            k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            textView.setText(strSubstring + "..." + str2);
            Layout layout = textView.getLayout();
            k.e(layout, "tv.layout");
            if (layout.getEllipsisCount(layout.getLineCount() - 1) <= 0) {
                textView.setText(strSubstring + "...");
                return;
            }
            i -= 2;
        }
    }

    public View k(int i) {
        Map<Integer, View> map = this.l;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VodDetailLeftPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        this.l = new LinkedHashMap();
        this.f = td.g.a(b.e);
        this.g = new ArrayList<>();
        this.i = "";
        this.k = "";
        if (!isInEditMode()) {
            this.h = ((androidx.appcompat.app.c) context).a4();
            new k.a(context).a(R$layout.layout_vod_detail_left_panel, this, new a0(this));
        } else {
            LayoutInflater.from(context).inflate(R$layout.layout_vod_detail_left_panel, this);
            t();
            this.a = true;
        }
    }

    private final vc.b getMIntroductionDialog() {
        return (vc.b) this.f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(VodDetailLeftPanel vodDetailLeftPanel, View view, int i, ViewGroup viewGroup) {
        k.f(vodDetailLeftPanel, "this$0");
        k.f(view, "view");
        ViewGroup viewGroup2 = (ViewGroup) view;
        int childCount = viewGroup2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup2.getChildAt(0);
            viewGroup2.removeViewAt(0);
            vodDetailLeftPanel.addView(childAt);
        }
        vodDetailLeftPanel.t();
        vodDetailLeftPanel.a = true;
        AssetData assetData = vodDetailLeftPanel.e;
        if (assetData != null) {
            vodDetailLeftPanel.r(assetData, vodDetailLeftPanel.i);
            vodDetailLeftPanel.setNewSelect(assetData);
        }
        Boolean bool = vodDetailLeftPanel.j;
        if (bool != null) {
            vodDetailLeftPanel.setChildFocusable(bool.booleanValue());
        }
    }

    private final String n(String str) {
        return str == null ? o(R$string.unknown) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(VodDetailLeftPanel vodDetailLeftPanel, AssetData assetData, View view) {
        k.f(vodDetailLeftPanel, "this$0");
        k.f(assetData, "$assetData");
        Context context = vodDetailLeftPanel.getContext();
        k.e(context, "context");
        if (c0.g(context)) {
            return;
        }
        y yVar = y.a;
        Context context2 = vodDetailLeftPanel.getContext();
        k.e(context2, "context");
        y.d(yVar, context2, WebActivity.class, null, new c(assetData), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(VodDetailLeftPanel vodDetailLeftPanel, AssetData assetData) {
        k.f(vodDetailLeftPanel, "this$0");
        k.f(assetData, "$assetData");
        vodDetailLeftPanel.setIntroductionInfo(assetData);
    }

    private final void setIntroductionInfo(AssetData assetData) {
        String str;
        if (wa.b.c(assetData.getDescriptionCompt())) {
            str = "\t\t\t\t\t\t\t" + o(R$string.detail_no_data);
        } else {
            str = "\t\t\t\t\t\t\t" + n(assetData.getDescriptionCompt());
        }
        int i = R$id.mTextIntroduction;
        ((TextView) k(i)).setText(str);
        if (wa.b.c(assetData.getDescriptionCompt())) {
            ((TextView) k(i)).setFocusable(false);
            ((TextView) k(i)).setTextColor(getResources().getColor(R$color.color_detail_font_des));
        }
        Layout layout = ((TextView) k(i)).getLayout();
        if ((layout != null ? layout.getLineCount() : 0) <= 0 || layout.getEllipsisCount(layout.getLineCount() - 1) <= 0) {
            ((TextView) k(i)).setFocusable(true);
            ((TextView) k(R$id.tvMore)).setVisibility(4);
            return;
        }
        int i2 = R$id.tvMore;
        ((TextView) k(i2)).setVisibility(0);
        int lineEnd = new StaticLayout(str, 0, str.length(), ((TextView) k(i)).getPaint(), ((TextView) k(i)).getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, false).getLineEnd(1);
        if (lineEnd > 145) {
            lineEnd = 145;
        }
        TextView textView = (TextView) k(i);
        k.e(textView, "mTextIntroduction");
        z(textView, str, lineEnd - 6, ((TextView) k(i2)).getText().toString());
        ((TextView) k(i)).setFocusable(false);
    }

    private final void t() {
        Context context = getContext();
        k.e(context, "context");
        this.b = new b2(context);
        ((HorizontalGridView) k(R$id.mGridGenre)).setAdapter(this.b);
        ((TextView) k(R$id.mTextDirector)).setOnClickListener(new yc.c0(this));
        ((TextView) k(R$id.mTextActor)).setOnClickListener(new d0(this));
        int i = R$id.mTextIntroduction;
        ((TextView) k(i)).setOnClickListener(new e0(this));
        ((TextView) k(R$id.tvMore)).setOnClickListener(new f0(this));
        ((TextView) k(i)).setOnFocusChangeListener(new g0(this));
        b2 b2Var = this.b;
        if (b2Var != null) {
            b2Var.h(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(VodDetailLeftPanel vodDetailLeftPanel, View view) {
        k.f(vodDetailLeftPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailLeftPanel.c;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(VodDetailLeftPanel vodDetailLeftPanel, View view) {
        k.f(vodDetailLeftPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailLeftPanel.c;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(VodDetailLeftPanel vodDetailLeftPanel, View view) {
        k.f(vodDetailLeftPanel, "this$0");
        Dialog dialogP9 = vodDetailLeftPanel.getMIntroductionDialog().p9();
        if ((dialogP9 != null && dialogP9.isShowing()) || vodDetailLeftPanel.h == null || vodDetailLeftPanel.getMIntroductionDialog().q7()) {
            return;
        }
        vodDetailLeftPanel.getMIntroductionDialog().F9(vodDetailLeftPanel.e);
        o oVar = vodDetailLeftPanel.h;
        if (oVar != null && oVar.E0()) {
            return;
        }
        vc.b mIntroductionDialog = vodDetailLeftPanel.getMIntroductionDialog();
        o oVar2 = vodDetailLeftPanel.h;
        k.c(oVar2);
        mIntroductionDialog.B9(oVar2, "IntroductionDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(VodDetailLeftPanel vodDetailLeftPanel, View view) {
        k.f(vodDetailLeftPanel, "this$0");
        Dialog dialogP9 = vodDetailLeftPanel.getMIntroductionDialog().p9();
        if ((dialogP9 != null && dialogP9.isShowing()) || vodDetailLeftPanel.h == null || vodDetailLeftPanel.getMIntroductionDialog().q7()) {
            return;
        }
        vodDetailLeftPanel.getMIntroductionDialog().F9(vodDetailLeftPanel.e);
        o oVar = vodDetailLeftPanel.h;
        if (oVar != null && oVar.E0()) {
            return;
        }
        vc.b mIntroductionDialog = vodDetailLeftPanel.getMIntroductionDialog();
        o oVar2 = vodDetailLeftPanel.h;
        k.c(oVar2);
        mIntroductionDialog.B9(oVar2, "IntroductionDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(VodDetailLeftPanel vodDetailLeftPanel, View view, boolean z) {
        k.f(vodDetailLeftPanel, "this$0");
        ((TextView) vodDetailLeftPanel.k(R$id.tvIntroductionDes)).setSelected(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    public final boolean p() {
        if (!this.a) {
            return false;
        }
        AssetData assetData = this.e;
        if (wa.b.f(assetData != null ? assetData.getDescriptionCompt() : null)) {
            int i = R$id.tvMore;
            if (((TextView) k(i)).getVisibility() == 0) {
                ((TextView) k(i)).requestFocus();
            } else {
                ((TextView) k(R$id.mTextIntroduction)).requestFocus();
            }
            return true;
        }
        AssetData assetData2 = this.e;
        if (wa.b.f(assetData2 != null ? assetData2.getActorDisplay() : null)) {
            ((TextView) k(R$id.mTextActor)).requestFocus();
            return true;
        }
        AssetData assetData3 = this.e;
        if (wa.b.f(assetData3 != null ? assetData3.getDirector() : null)) {
            ((TextView) k(R$id.mTextDirector)).requestFocus();
            return true;
        }
        if (this.g.size() <= 1 && (this.g.size() != 1 || !wa.b.f(this.g.get(0)))) {
            return false;
        }
        ((HorizontalGridView) k(R$id.mGridGenre)).requestFocus();
        return true;
    }

    @SuppressLint({"SetTextI18n"})
    public final void r(AssetData assetData, String str) {
        k.f(assetData, "assetData");
        k.f(str, "type");
        this.e = assetData;
        this.i = str;
        if (this.a) {
            String strN = n(i.c(assetData.getName(), assetData.getAlias()));
            SeriesSeasonBean seriesSeasonBeanA = new v1().a(strN);
            ((MarqueTextView) k(R$id.mTextTitle)).setText(seriesSeasonBeanA.getName());
            i2.b.b("VodDetailLeftPanel", "name:" + strN + " -- showName:" + seriesSeasonBeanA.getName(), new Object[0]);
            String originalCountry = assetData.getOriginalCountry();
            if (wa.b.f(originalCountry)) {
                if (originalCountry != null && me.l.t(originalCountry, ",", false, 2, null)) {
                    originalCountry = originalCountry.substring(0, me.l.C(originalCountry, ",", 0, false, 6, null));
                    k.e(originalCountry, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
            String string = "";
            if (TextUtils.isEmpty(assetData.getOriginalCountry())) {
                String releaseTime = assetData.getReleaseTime();
                if (releaseTime != null) {
                    string = releaseTime;
                }
            } else {
                StringBuilder sb = new StringBuilder();
                if (originalCountry == null) {
                    originalCountry = "";
                }
                sb.append(originalCountry);
                sb.append(" | ");
                String releaseTime2 = assetData.getReleaseTime();
                sb.append(releaseTime2 != null ? releaseTime2 : "");
                string = sb.toString();
            }
            ((TextView) k(R$id.tvTime)).setText(string);
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(assetData.getAlias())) {
                ((MarqueTextView) k(R$id.mTextTimeType)).setText(n(assetData.getAlias()));
            } else {
                v1 v1Var = new v1();
                String alias = assetData.getAlias();
                k.c(alias);
                String name = v1Var.a(alias).getName();
                ((MarqueTextView) k(R$id.mTextTimeType)).setText(" | " + n(name));
            }
            this.g.clear();
            Iterator it = me.l.T(n(assetData.getTags()), new String[]{","}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                this.g.add(me.l.f0((String) it.next()).toString());
            }
            b2 b2Var = this.b;
            if (b2Var != null) {
                b2Var.g(this.g);
            }
            if (this.g.size() < 1 || (this.g.size() == 1 && wa.b.c(this.g.get(0)))) {
                ((TextView) k(R$id.mGenreNoData)).setVisibility(0);
                int i = R$id.mGridGenre;
                ((HorizontalGridView) k(i)).setVisibility(8);
                ((HorizontalGridView) k(i)).setFocusable(false);
            } else {
                ((TextView) k(R$id.mGenreNoData)).setVisibility(8);
                int i2 = R$id.mGridGenre;
                ((HorizontalGridView) k(i2)).setVisibility(0);
                ((HorizontalGridView) k(i2)).setFocusable(true);
            }
            if (wa.b.c(assetData.getDirector())) {
                int i3 = R$id.mTextDirector;
                ((TextView) k(i3)).setText(o(R$string.detail_no_data));
                ((TextView) k(i3)).setTextColor(getResources().getColor(R$color.color_detail_font_des));
                ((TextView) k(i3)).setFocusable(false);
            } else {
                int i4 = R$id.mTextDirector;
                ((TextView) k(i4)).setText(n(assetData.getDirector()));
                ((TextView) k(i4)).setFocusable(true);
            }
            if (wa.b.c(assetData.getActorDisplay())) {
                int i5 = R$id.mTextActor;
                ((TextView) k(i5)).setText(o(R$string.detail_no_data));
                ((TextView) k(i5)).setTextColor(getResources().getColor(R$color.color_detail_font_des));
                ((TextView) k(i5)).setFocusable(false);
            } else {
                ((TextView) k(R$id.mTextActor)).setText(n(assetData.getActorDisplay()));
                ((TextView) k(R$id.mTextDirector)).setFocusable(true);
            }
            TextView textView = (TextView) k(R$id.mTextIntroduction);
            if (textView != null) {
                textView.post(new h0(this, assetData));
            }
            setScoreInfo(assetData);
            setContentLevel(assetData);
            set4K(assetData);
        }
    }

    public final void setChildClickListener(p<? super View, ? super Integer, t> pVar) {
        k.f(pVar, "childClickListener");
        this.c = pVar;
    }

    public final void setContentId(String str) {
        k.f(str, "contentId");
        this.k = str;
    }

    public final void setGenreOnItemClickListener(b2.a aVar) {
        k.f(aVar, "genreItemClickListener");
        this.d = aVar;
    }

    public final void setNewSelect(AssetData assetData) {
        List<SameSeasonSeriesBean> sameSeasonSeriesList;
        StringBuilder sb = new StringBuilder();
        sb.append("mContentId:");
        sb.append(this.k);
        sb.append(" --sameSeasonSeriesList:");
        sb.append(assetData != null ? assetData.getSameSeasonSeriesList() : null);
        sb.append(" --assetData:");
        sb.append(assetData);
        i2.b.b("VodDetailLeftPanel", sb.toString(), new Object[0]);
        if (this.a && k.a(this.i, "0") && wa.b.f(this.k)) {
            if (wa.b.d(assetData != null ? assetData.getSameSeasonSeriesList() : null)) {
                int i = R$id.mTextUpdate;
                ((TextView) k(i)).setVisibility(0);
                TextView textView = (TextView) k(i);
                z zVar = z.a;
                String strO = o(R$string.detail_no_season);
                Object[] objArr = new Object[1];
                objArr[0] = assetData != null ? Integer.valueOf(assetData.getUpdateCount()) : null;
                String str = String.format(strO, Arrays.copyOf(objArr, 1));
                k.e(str, "format(format, *args)");
                textView.setText(str);
                return;
            }
            if (assetData == null || (sameSeasonSeriesList = assetData.getSameSeasonSeriesList()) == null) {
                return;
            }
            int i2 = 0;
            for (Object obj : sameSeasonSeriesList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    j.l();
                }
                SameSeasonSeriesBean sameSeasonSeriesBean = (SameSeasonSeriesBean) obj;
                if (k.a(this.k, sameSeasonSeriesBean.getContentId())) {
                    int i4 = R$id.mTextUpdate;
                    ((TextView) k(i4)).setVisibility(0);
                    TextView textView2 = (TextView) k(i4);
                    z zVar2 = z.a;
                    String str2 = String.format(o(R$string.detail_season_set), Arrays.copyOf(new Object[]{Integer.valueOf(sameSeasonSeriesBean.getSeasonNumber()), Integer.valueOf(assetData.getUpdateCount())}, 2));
                    k.e(str2, "format(format, *args)");
                    textView2.setText(str2);
                }
                i2 = i3;
            }
        }
    }

    private final String o(int i) {
        String string = getContext().getString(i);
        k.e(string, "context.getString(resId)");
        return string;
    }

    private final void set4K(AssetData assetData) {
        if (k.a(assetData.getContentType(), CdnType.DIGITAL_TYPE_QINIU) && k2.a.a.a().I()) {
            ((ImageView) k(R$id.mIv4k)).setVisibility(0);
        } else {
            ((ImageView) k(R$id.mIv4k)).setVisibility(8);
        }
    }

    private final void setContentLevel(AssetData assetData) {
        if (!TextUtils.isEmpty(assetData.getContentTag())) {
            int i = R$id.mTvContentTag;
            ((TextView) k(i)).setVisibility(0);
            ((TextView) k(i)).setText(assetData.getContentTag());
        } else {
            ((TextView) k(R$id.mTvContentTag)).setVisibility(8);
        }
        if (!TextUtils.isEmpty(assetData.getAwardsUrl())) {
            SpannableString spannableString = new SpannableString(o(R$string.detail_awards_));
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            int i2 = R$id.tvAwards;
            ((TextView) k(i2)).setVisibility(0);
            ((TextView) k(i2)).setFocusable(true);
            ((TextView) k(i2)).setText(spannableString);
            ((TextView) k(i2)).setOnClickListener(new b0(this, assetData));
            return;
        }
        ((TextView) k(R$id.tvAwards)).setVisibility(8);
    }

    private final void setScoreInfo(AssetData assetData) {
        boolean z = true;
        if (assetData.getScore() > 0.0f && assetData.getScore() < 10.0f) {
            int i = R$id.mTextScore;
            ((TextView) k(i)).setVisibility(0);
            try {
                z zVar = z.a;
                String str = String.format(o(R$string.vod_detail_score), Arrays.copyOf(new Object[]{Integer.valueOf(((int) assetData.getScore()) % 10), Integer.valueOf(((int) (assetData.getScore() * 10)) % 10)}, 2));
                k.e(str, "format(format, *args)");
                ((TextView) k(i)).setText(Html.fromHtml(str));
                return;
            } catch (Exception e) {
                o2.b.a(e, "格式化字符串报错" + assetData.getScore());
                return;
            }
        }
        if (assetData.getScore() != 10.0f) {
            z = false;
        }
        if (z) {
            ((TextView) k(R$id.mTextScore)).setText(String.valueOf((int) assetData.getScore()));
        } else {
            ((TextView) k(R$id.mTextScore)).setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public final void setChildFocusable(boolean z) {
        String contentTag;
        this.j = Boolean.valueOf(z);
        if (!this.a) {
            return;
        }
        boolean z2 = false;
        if (z) {
            if (((TextView) k(R$id.tvMore)).getVisibility() == 4) {
                ((TextView) k(R$id.mTextIntroduction)).setFocusable(true);
            }
            TextView textView = (TextView) k(R$id.mTvContentTag);
            AssetData assetData = this.e;
            String contentTagUrl = null;
            if (assetData != null) {
                contentTag = assetData.getContentTag();
            } else {
                contentTag = null;
            }
            if (!TextUtils.isEmpty(contentTag)) {
                AssetData assetData2 = this.e;
                if (assetData2 != null) {
                    contentTagUrl = assetData2.getContentTagUrl();
                }
                if (!TextUtils.isEmpty(contentTagUrl)) {
                    z2 = true;
                }
            }
            textView.setFocusable(z2);
            int i = R$id.mGridGenre;
            ((HorizontalGridView) k(i)).setDescendantFocusability(262144);
            ((HorizontalGridView) k(i)).setFocusable(true);
            ((TextView) k(R$id.mTextDirector)).setFocusable(true);
            ((TextView) k(R$id.mTextActor)).setFocusable(true);
            ((TextView) k(R$id.tvAwards)).setFocusable(true);
            return;
        }
        ((TextView) k(R$id.mTextIntroduction)).setFocusable(false);
        ((TextView) k(R$id.mTvContentTag)).setFocusable(false);
        int i2 = R$id.mGridGenre;
        ((HorizontalGridView) k(i2)).setDescendantFocusability(393216);
        ((HorizontalGridView) k(i2)).setFocusable(false);
        ((TextView) k(R$id.mTextDirector)).setFocusable(false);
        ((TextView) k(R$id.mTextActor)).setFocusable(false);
        ((TextView) k(R$id.tvAwards)).setFocusable(false);
    }

    public /* synthetic */ VodDetailLeftPanel(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
