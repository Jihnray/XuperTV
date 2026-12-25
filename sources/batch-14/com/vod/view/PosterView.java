package com.vod.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import av.x0;
import c3.e;
import ca.q0;
import com.advertlib.bean.AdInfo;
import com.module.R;
import com.titans.entity.CdnType;
import com.vod.R$drawable;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$mipmap;
import com.vod.R$styleable;
import com.youth.banner.Banner;
import com.youth.banner.Transformer;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.view.BannerViewPager;
import core.request.result.ChildColumn;
import core.request.result.ContentList;
import core.request.result.PosterList;
import core.request.result.RecommendList;
import eb.e0;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;
import m2.i;
import me.jessyan.autosize.utils.AutoSizeUtils;
import o0.o;
import o0.s;
import td.t;
import v2.c;
import v2.f;
import yc.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PosterView extends FrameLayout implements OnBannerListener {
    public static final a l = new a(null);
    private boolean a;
    private int b;
    private Context c;
    private RecommendList d;
    private ContentList e;
    private int f;
    private ca.b g;
    private boolean h;
    private boolean i;
    private final yc.a j;
    public Map<Integer, View> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final ContentList a(AdInfo adInfo, String str) {
            k.f(adInfo, "adInfo");
            k.f(str, "adType");
            ArrayList arrayList = new ArrayList();
            String strE = q0.a.c.e();
            String url = adInfo.getUrl();
            if (url == null) {
                url = "";
            }
            arrayList.add(new PosterList("", strE, url));
            return new ContentList(adInfo.getAd_id(), "", adInfo.getAd_name(), CdnType.DIGITAL_TYPE_PCDN, adInfo.getAction(), str, adInfo.getAction_type(), arrayList, null, null, null, null, null, null, null, null, null, 130816, null);
        }

        public final AdInfo b(ContentList contentList) {
            k.f(contentList, "contentList");
            String contentId = contentList.getContentId();
            List<PosterList> posterList = contentList.getPosterList();
            k.c(posterList);
            return new AdInfo(contentId, "picture", posterList.get(0).getFileUrl(), contentList.getViewPoint(), contentList.getRemark(), contentList.getUrl(), 1, 0, null, null);
        }
    }

    static final class b extends l implements ee.l<Integer, t> {
        final /* synthetic */ ArrayList<String> f;
        final /* synthetic */ ArrayList<String> g;
        final /* synthetic */ u h;

        public static final class a implements ViewPager.j {
            final /* synthetic */ PosterView a;

            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            a(PosterView posterView) {
                this.a = posterView;
            }

            public void onPageSelected(int i) {
                this.a.o(i - 1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ArrayList<String> arrayList, ArrayList<String> arrayList2, u uVar) {
            super(1);
            this.f = arrayList;
            this.g = arrayList2;
            this.h = uVar;
        }

        public final void b(Integer num) {
            PosterView.this.setBackgroundDrawable(null);
            if (PosterView.this.hasFocus() && !PosterView.this.a && PosterView.this.f != 4) {
                ((TextView) PosterView.this.c(R$id.mTextTitle)).setVisibility(0);
                PosterView posterView = PosterView.this;
                int i = R$id.mShadowImg;
                ((ImageView) posterView.c(i)).setVisibility(0);
                ((ImageView) PosterView.this.c(i)).setImageResource(R$drawable.shape_bg_poster_title);
            }
            PosterView.this.o(0);
            PosterView posterView2 = PosterView.this;
            int i2 = R$id.mBanner;
            Banner banner = (Banner) posterView2.c(i2);
            k.c(banner);
            banner.setImages(this.f).setBannerTitles(this.g).setBannerAnimation(Transformer.Accordion).setBannerStyle(1).setIndicatorGravity(7).setImageLoader(new xc.a()).setDelayTime(this.h.a).setOnBannerListener(PosterView.this).start();
            Banner banner2 = (Banner) PosterView.this.c(i2);
            k.c(banner2);
            ((BannerViewPager) banner2.findViewById(R$id.bannerViewPager)).addOnPageChangeListener(new a(PosterView.this));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return t.a;
        }
    }

    public View c(int i) {
        Map<Integer, View> map = this.k;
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

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = false;
        if ((keyEvent != null && keyEvent.getAction() == 0) && (i == 21 ? !(!this.h || keyEvent.getRepeatCount() <= 0) : !(i != 22 || !this.i || keyEvent.getRepeatCount() <= 0))) {
            z = true;
        }
        if (z) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PosterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        this.k = new LinkedHashMap();
        this.g = new ca.b();
        this.j = new yc.a();
        i(context, attributeSet, 0);
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void i(Context context, AttributeSet attributeSet, int i) {
        this.c = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.a0, i, 0);
        k.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…oItemPoster, defStyle, 0)");
        this.h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MetroItemPoster_isLeft, false);
        this.i = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MetroItemPoster_isRight, false);
        this.b = typedArrayObtainStyledAttributes.getInt(R$styleable.MetroItemPoster_posterType, 0);
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundResource(R$drawable.bg_placehoder_vertical);
        setDescendantFocusability(393216);
        setFocusable(true);
    }

    private final void j() {
        int i = R$id.mTextTitle;
        ViewGroup.LayoutParams layoutParams = ((TextView) c(i)).getLayoutParams();
        k.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = -2;
        layoutParams2.height = AutoSizeUtils.dp2px(getContext(), 30.0f);
        ((TextView) c(i)).setTextSize(0, AutoSizeUtils.sp2px(getContext(), 19.0f));
        ((TextView) c(i)).setGravity(17);
        ((TextView) c(i)).setLayoutParams(layoutParams2);
        ((TextView) c(i)).setIncludeFontPadding(false);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(0, 0, 0, 0);
        layoutParams3.gravity = 51;
        int i2 = R$id.mRlTitle;
        ((LinearLayout) c(i2)).setLayoutParams(layoutParams3);
        ((LinearLayout) c(i2)).setBackgroundResource(R$drawable.bg_recommend_column);
        this.a = true;
        ((ImageView) c(R$id.mShadowImg)).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(RecommendList recommendList, ArrayList arrayList, ArrayList arrayList2, ObservableEmitter observableEmitter) {
        String strA;
        k.f(recommendList, "$info");
        k.f(arrayList, "$title");
        k.f(arrayList2, "$list");
        k.f(observableEmitter, "it");
        List<ContentList> contentList = recommendList.getContentList();
        if (contentList != null) {
            for (ContentList contentList2 : contentList) {
                arrayList.add(i.c(contentList2.getName(), contentList2.getColumnAlias()));
                List<PosterList> posterList = contentList2.getPosterList();
                String fileUrl = "";
                if (posterList != null) {
                    for (PosterList posterList2 : posterList) {
                        if (k.a(posterList2.getFileType(), "banner")) {
                            fileUrl = posterList2.getFileUrl();
                        }
                    }
                }
                if (k.a(contentList2.getType(), CdnType.DIGITAL_TYPE_PCDN)) {
                    arrayList2.add(fileUrl);
                } else {
                    if (fileUrl != null && (strA = e.a(fileUrl, "key_poster")) != null) {
                        fileUrl = strA;
                    }
                    arrayList2.add(fileUrl);
                }
            }
        }
        observableEmitter.onNext(0);
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(int i) {
        List<ContentList> contentList;
        List<ContentList> contentList2;
        RecommendList recommendList = this.d;
        int i2 = 0;
        if (((recommendList == null || (contentList2 = recommendList.getContentList()) == null) ? 0 : contentList2.size()) <= i || i < 0) {
            return;
        }
        RecommendList recommendList2 = this.d;
        ContentList contentList3 = (recommendList2 == null || (contentList = recommendList2.getContentList()) == null) ? null : contentList.get(i);
        if (contentList3 != null) {
            int i3 = R$id.mTextTitle;
            ((TextView) c(i3)).setText(i.c(contentList3.getName(), contentList3.getColumnAlias()));
            int i4 = Integer.parseInt(contentList3.getType());
            this.f = i4;
            if (i4 == 3) {
                ((TextView) c(i3)).setVisibility(0);
                int i5 = R$id.mShadowImg;
                ((ImageView) c(i5)).setVisibility(0);
                ((ImageView) c(i5)).setImageResource(R$drawable.shape_bg_poster_title);
                this.a = false;
            } else if (i4 == 5) {
                o oVar = o.a;
                Context context = getContext();
                k.e(context, "context");
                String description = contentList3.getDescription();
                if (description == null) {
                    description = "";
                }
                oVar.l0(context, description, contentList3.getContentId());
                s sVar = s.a;
                Context context2 = getContext();
                k.e(context2, "context");
                String strY = e0.a.y();
                String description2 = contentList3.getDescription();
                sVar.i(context2, strY, description2 != null ? description2 : "", l.b(contentList3));
            }
            int i6 = R$id.mImgSpecialTag;
            ImageView imageView = (ImageView) c(i6);
            if (!k.a(contentList3.getSpecialFlag(), CdnType.DIGITAL_TYPE_ICDN)) {
                i2 = 8;
            } else if (i.f()) {
                ((ImageView) c(i6)).setImageResource(R$mipmap.vod_icon_tag_special_pt);
            } else {
                ((ImageView) c(i6)).setImageResource(R$mipmap.vod_icon_tag_special);
            }
            imageView.setVisibility(i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (isFocused()) {
            this.j.draw(canvas);
        }
    }

    public final void g(boolean z) {
        if (z) {
            Banner banner = (Banner) c(R$id.mBanner);
            if (banner != null) {
                banner.startAutoPlay();
                return;
            }
            return;
        }
        Banner banner2 = (Banner) c(R$id.mBanner);
        if (banner2 != null) {
            banner2.stopAutoPlay();
        }
    }

    public final ContentList getContentList() {
        RecommendList recommendList;
        List<ContentList> contentList;
        List<ContentList> contentList2;
        BannerViewPager bannerViewPager;
        int i = R$id.mBanner;
        if (((Banner) c(i)) == null) {
            return this.e;
        }
        Banner banner = (Banner) c(i);
        int currentItem = ((banner == null || (bannerViewPager = (BannerViewPager) banner.findViewById(R$id.bannerViewPager)) == null) ? 1 : bannerViewPager.getCurrentItem()) - 1;
        int size = 0;
        if (currentItem < 0) {
            currentItem = 0;
        }
        RecommendList recommendList2 = this.d;
        if (recommendList2 != null && (contentList2 = recommendList2.getContentList()) != null) {
            size = contentList2.size();
        }
        if (size <= currentItem || (recommendList = this.d) == null || (contentList = recommendList.getContentList()) == null) {
            return null;
        }
        return contentList.get(currentItem);
    }

    public final void h() {
        setBackgroundResource(R$drawable.bg_placehoder_vertical);
        if (getChildCount() > 0) {
            removeAllViews();
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        int i2 = R$id.mTextTitle;
        TextView textView = (TextView) c(i2);
        if (textView != null) {
            textView.setSelected(z);
        }
        if (z) {
            if (!this.a && this.f != 4) {
                TextView textView2 = (TextView) c(i2);
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                int i3 = R$id.mShadowImg;
                ImageView imageView = (ImageView) c(i3);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ImageView imageView2 = (ImageView) c(i3);
                if (imageView2 != null) {
                    imageView2.setImageResource(R$drawable.shape_bg_poster_title);
                }
            }
            bringToFront();
            this.g.c(this, 1.05f);
            Banner banner = (Banner) c(R$id.mBanner);
            if (banner != null) {
                banner.stopAutoPlay();
            }
        } else {
            if (this.f != 3) {
                TextView textView3 = (TextView) c(i2);
                if (textView3 != null) {
                    textView3.setVisibility(4);
                }
                ImageView imageView3 = (ImageView) c(R$id.mShadowImg);
                if (imageView3 != null) {
                    imageView3.setVisibility(4);
                }
            }
            this.g.f(this, 1.05f);
            Banner banner2 = (Banner) c(R$id.mBanner);
            if (banner2 != null) {
                banner2.startAutoPlay();
            }
        }
        super.onFocusChanged(z, i, rect);
    }

    @Override // android.view.View
    public void onHoverChanged(boolean z) {
        int i = R$id.mBanner;
        if (((Banner) c(i)) != null) {
            return;
        }
        int i2 = R$id.mTextTitle;
        TextView textView = (TextView) c(i2);
        if (textView != null) {
            textView.setSelected(z);
        }
        if (z) {
            if (!this.a && this.f != 4) {
                TextView textView2 = (TextView) c(i2);
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                int i3 = R$id.mShadowImg;
                ImageView imageView = (ImageView) c(i3);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ImageView imageView2 = (ImageView) c(i3);
                if (imageView2 != null) {
                    imageView2.setImageResource(R$drawable.shape_bg_poster_title);
                }
            }
            bringToFront();
            ca.b.e(this.g, this, 0.0f, 2, null);
            Banner banner = (Banner) c(i);
            if (banner != null) {
                banner.stopAutoPlay();
            }
        } else {
            if (this.f != 3 && this.b == 0) {
                TextView textView3 = (TextView) c(i2);
                if (textView3 != null) {
                    textView3.setVisibility(4);
                }
                ImageView imageView3 = (ImageView) c(R$id.mShadowImg);
                if (imageView3 != null) {
                    imageView3.setVisibility(4);
                }
            }
            ca.b.h(this.g, this, 0.0f, 2, null);
            Banner banner2 = (Banner) c(i);
            if (banner2 != null) {
                banner2.startAutoPlay();
            }
        }
        super.onHoverChanged(z);
    }

    public final void setRcmbData(RecommendList recommendList) {
        k.f(recommendList, "info");
        if (wa.b.d(recommendList.getContentList())) {
            return;
        }
        x0.l(getContext(), recommendList);
        this.d = recommendList;
        List<ContentList> contentList = recommendList.getContentList();
        k.c(contentList);
        if (contentList.size() != 1) {
            k(recommendList);
            return;
        }
        List<ContentList> contentList2 = recommendList.getContentList();
        k.c(contentList2);
        n(contentList2);
    }

    @SuppressLint({"CheckResult"})
    private final void k(RecommendList recommendList) {
        if (getChildCount() <= 0) {
            LayoutInflater.from(getContext()).inflate(R$layout.layout_poster_banner, this);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        u uVar = new u();
        int changeSeconds = recommendList.getChangeSeconds() * 1000;
        uVar.a = changeSeconds;
        if (changeSeconds <= 0) {
            uVar.a = 5000;
        }
        Observable.create(new yc.u(recommendList, arrayList2, arrayList)).compose(f.a()).subscribe(new v(new b(arrayList, arrayList2, uVar)));
    }

    private final void n(List<ContentList> list) {
        String type;
        boolean z;
        ChildColumn childColumn = null;
        if (getChildCount() <= 0) {
            LayoutInflater.from(getContext()).inflate(R$layout.view_poster, this);
            setBackgroundDrawable(null);
        }
        ContentList contentList = list.get(0);
        this.e = contentList;
        if (contentList != null) {
            this.f = Integer.parseInt(contentList.getType());
            Drawable drawableA = c.a(this.c, R.drawable.bg_placehoder_vertical);
            q0 q0Var = q0.a;
            String strI = q0Var.i(contentList.getPosterList(), q0.a.c);
            ImageView imageView = (ImageView) c(R$id.mImgPoster);
            k.e(imageView, "mImgPoster");
            Context context = this.c;
            k.c(context);
            k.e(drawableA, "placeholder");
            ContentList contentList2 = this.e;
            if (contentList2 == null || (type = contentList2.getType()) == null) {
                type = "0";
            }
            q0.m(q0Var, strI, imageView, context, drawableA, 0, type, 16, null);
            int i = R$id.mTextTitle;
            ((TextView) c(i)).setText(i.c(contentList.getName(), contentList.getColumnAlias()));
            int i2 = this.f;
            if (i2 == 3) {
                this.a = false;
                ((TextView) c(i)).setVisibility(0);
                if (k.a(contentList.getSpecialFlag(), CdnType.DIGITAL_TYPE_ICDN)) {
                    Object objA = o9.a.a.a("Special_root");
                    if (objA instanceof ChildColumn) {
                        childColumn = (ChildColumn) objA;
                    }
                    if (childColumn != null && Integer.parseInt(contentList.getContentId()) == childColumn.getId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ((ImageView) c(R$id.mImgSpecialTag)).setVisibility(8);
                        j();
                        return;
                    }
                    if (i.f()) {
                        ((ImageView) c(R$id.mImgSpecialTag)).setImageResource(R$mipmap.vod_icon_tag_special_pt);
                    } else {
                        ((ImageView) c(R$id.mImgSpecialTag)).setImageResource(R$mipmap.vod_icon_tag_special);
                    }
                    ((ImageView) c(R$id.mImgSpecialTag)).setVisibility(0);
                    int i3 = R$id.mShadowImg;
                    ((ImageView) c(i3)).setVisibility(0);
                    ((ImageView) c(i3)).setImageResource(R$drawable.shape_bg_poster_title);
                    return;
                }
                ((ImageView) c(R$id.mImgSpecialTag)).setVisibility(8);
                j();
                return;
            }
            if (i2 == 5) {
                o oVar = o.a;
                Context context2 = getContext();
                k.e(context2, "context");
                String description = contentList.getDescription();
                String str = "";
                if (description == null) {
                    description = "";
                }
                oVar.l0(context2, description, contentList.getContentId());
                s sVar = s.a;
                Context context3 = getContext();
                k.e(context3, "context");
                String name = contentList.getName();
                String description2 = contentList.getDescription();
                if (description2 != null) {
                    str = description2;
                }
                sVar.i(context3, name, str, l.b(contentList));
            }
        }
    }

    @Override // com.youth.banner.listener.OnBannerListener
    public void OnBannerClick(int i) {
        performClick();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.j.setBounds(0, 0, i, i2);
    }
}
