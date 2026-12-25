package com.interactive.brasiliptv.ui.activity;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import ca.l1;
import com.fczx.xuper.R;
import com.interactive.brasiliptv.R$id;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import l9.e;
import ob.i;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class GuidePageActivity extends com.module.basemvp.a<r6.d> implements q6.a {
    public static final a H = new a(null);
    private ArrayList<Drawable> F;
    public Map<Integer, View> G = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public static final class b extends androidx.viewpager.widget.a {
        private final Context a;
        private final ArrayList<Drawable> b;
        private a c;

        public interface a {
            void a(int i);
        }

        public b(Context context, ArrayList<Drawable> arrayList) {
            k.f(context, "context");
            k.f(arrayList, "list");
            this.a = context;
            this.b = arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(b bVar, int i, View view) {
            k.f(bVar, "this$0");
            a aVar = bVar.c;
            if (aVar != null) {
                aVar.a(i);
            }
        }

        public final void c(a aVar) {
            k.f(aVar, "listener");
            this.c = aVar;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            k.f(viewGroup, "container");
            k.f(obj, "object");
            viewGroup.removeView((View) obj);
        }

        public int getCount() {
            return this.b.size();
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            k.f(viewGroup, "container");
            View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_item_guide_page, viewGroup, false);
            View viewFindViewById = viewInflate.findViewById(R.id.mIvGuide);
            k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            ImageView imageView = (ImageView) viewFindViewById;
            imageView.setImageDrawable(this.b.get(i));
            viewGroup.addView(viewInflate);
            imageView.setOnClickListener(new t6.a(this, i));
            k.e(viewInflate, "view");
            return viewInflate;
        }

        public boolean isViewFromObject(View view, Object obj) {
            k.f(view, "view");
            k.f(obj, "object");
            return k.a(view, obj);
        }
    }

    public static final class c implements b.a {
        c() {
        }

        @Override // com.interactive.brasiliptv.ui.activity.GuidePageActivity.b.a
        public void a(int i) {
            GuidePageActivity guidePageActivity = GuidePageActivity.this;
            int i2 = R$id.mGuideViewPager;
            ArrayList arrayList = null;
            if (((ViewPager) guidePageActivity.P5(i2)).getCurrentItem() >= 0) {
                int currentItem = ((ViewPager) GuidePageActivity.this.P5(i2)).getCurrentItem();
                ArrayList arrayList2 = GuidePageActivity.this.F;
                if (arrayList2 == null) {
                    k.u("mPagerList");
                    arrayList2 = null;
                }
                if (currentItem < arrayList2.size() - 1) {
                    ((ViewPager) GuidePageActivity.this.P5(i2)).setCurrentItem(((ViewPager) GuidePageActivity.this.P5(i2)).getCurrentItem() + 1);
                    return;
                }
            }
            int currentItem2 = ((ViewPager) GuidePageActivity.this.P5(i2)).getCurrentItem();
            ArrayList arrayList3 = GuidePageActivity.this.F;
            if (arrayList3 == null) {
                k.u("mPagerList");
            } else {
                arrayList = arrayList3;
            }
            if (currentItem2 == arrayList.size() - 1) {
                GuidePageActivity.this.h5().j();
            }
        }
    }

    public static final class d implements ViewPager.j {
        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f4, int i2) {
        }

        d() {
        }

        public void onPageSelected(int i) {
            ArrayList arrayList = GuidePageActivity.this.F;
            if (arrayList == null) {
                k.u("mPagerList");
                arrayList = null;
            }
            if (i == arrayList.size() - 1) {
                l1.b.c().h("guide_version", "1.0.1");
            }
        }
    }

    public View P5(int i) {
        Map<Integer, View> map = this.G;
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

    @Override // com.module.basemvp.a
    protected void U4() {
        Drawable drawableA = v2.c.a(this, R.mipmap.guide_page_01);
        k.e(drawableA, "acquire(this, R.mipmap.guide_page_01)");
        Drawable drawableA2 = v2.c.a(this, R.mipmap.guide_page_02);
        k.e(drawableA2, "acquire(this, R.mipmap.guide_page_02)");
        ArrayList<Drawable> arrayListC = j.c(new Drawable[]{drawableA, drawableA2});
        this.F = arrayListC;
        if (arrayListC == null) {
            k.u("mPagerList");
            arrayListC = null;
        }
        b bVar = new b(this, arrayListC);
        int i = R$id.mGuideViewPager;
        ((ViewPager) P5(i)).setAdapter(bVar);
        bVar.c(new c());
        ((ViewPager) P5(i)).setOnPageChangeListener(new d());
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R.layout.activity_guidepage;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:43:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd */
    /* JADX WARN: Code duplicated, block: B:49:0x0100 */
    /* JADX WARN: Code duplicated, block: B:50:0x0104 */
    /* JADX WARN: Code duplicated, block: B:53:0x010c */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        int currentItem;
        ArrayList<Drawable> arrayList;
        int currentItem2;
        ArrayList<Drawable> arrayList2;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            if (i == 4) {
                finish();
                e.f(e.a, H4(), k2.a.a.a().j(this), false, false, 12, null);
                return true;
            }
            ArrayList<Drawable> arrayList3 = null;
            if (i != 66) {
                switch (i) {
                    case 21:
                        if (((ViewPager) P5(R$id.mGuideViewPager)).getCurrentItem() == 0) {
                            return true;
                        }
                        break;
                    case 22:
                        int currentItem3 = ((ViewPager) P5(R$id.mGuideViewPager)).getCurrentItem();
                        ArrayList<Drawable> arrayList4 = this.F;
                        if (arrayList4 == null) {
                            k.u("mPagerList");
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (currentItem3 == arrayList3.size() - 1) {
                            h5().j();
                            return true;
                        }
                        break;
                    case 23:
                        i2 = R$id.mGuideViewPager;
                        if (((ViewPager) P5(i2)).getCurrentItem() >= 0) {
                            currentItem2 = ((ViewPager) P5(i2)).getCurrentItem();
                            arrayList2 = this.F;
                            if (arrayList2 == null) {
                                k.u("mPagerList");
                                arrayList2 = null;
                            }
                            if (currentItem2 < arrayList2.size() - 1) {
                                ((ViewPager) P5(i2)).setCurrentItem(((ViewPager) P5(i2)).getCurrentItem() + 1);
                                return true;
                            }
                        }
                        currentItem = ((ViewPager) P5(i2)).getCurrentItem();
                        arrayList = this.F;
                        if (arrayList == null) {
                            k.u("mPagerList");
                        } else {
                            arrayList3 = arrayList;
                        }
                        if (currentItem == arrayList3.size() - 1) {
                            h5().j();
                            return true;
                        }
                        break;
                    default:
                        int i3 = R$id.mGuideViewPager;
                        if (((ViewPager) P5(i3)).getCurrentItem() >= 0) {
                            int currentItem4 = ((ViewPager) P5(i3)).getCurrentItem();
                            ArrayList<Drawable> arrayList5 = this.F;
                            if (arrayList5 == null) {
                                k.u("mPagerList");
                                arrayList5 = null;
                            }
                            if (currentItem4 < arrayList5.size() - 1) {
                                ((ViewPager) P5(i3)).setCurrentItem(((ViewPager) P5(i3)).getCurrentItem() + 1);
                                return true;
                            }
                        }
                        int currentItem5 = ((ViewPager) P5(i3)).getCurrentItem();
                        ArrayList<Drawable> arrayList6 = this.F;
                        if (arrayList6 == null) {
                            k.u("mPagerList");
                        } else {
                            arrayList3 = arrayList6;
                        }
                        if (currentItem5 == arrayList3.size() - 1) {
                            h5().j();
                            return true;
                        }
                        break;
                }
            } else {
                i2 = R$id.mGuideViewPager;
                if (((ViewPager) P5(i2)).getCurrentItem() >= 0) {
                    currentItem2 = ((ViewPager) P5(i2)).getCurrentItem();
                    arrayList2 = this.F;
                    if (arrayList2 == null) {
                        k.u("mPagerList");
                        arrayList2 = null;
                    }
                    if (currentItem2 < arrayList2.size() - 1) {
                        ((ViewPager) P5(i2)).setCurrentItem(((ViewPager) P5(i2)).getCurrentItem() + 1);
                        return true;
                    }
                }
                currentItem = ((ViewPager) P5(i2)).getCurrentItem();
                arrayList = this.F;
                if (arrayList == null) {
                    k.u("mPagerList");
                } else {
                    arrayList3 = arrayList;
                }
                if (currentItem == arrayList3.size() - 1) {
                    h5().j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: W5, reason: from bridge method before code generation */
    public r6.d i5() {
        return new r6.d(this, this);
    }

    @Override // q6.a
    public void s2() {
        l1.b.c().h("guide_version", "1.0.1");
        sb.c.q(i.d("http://module_main/HomeActivity").u("formPageKey", 1).t(67108864), H4(), null, 2, null);
        finish();
    }
}
