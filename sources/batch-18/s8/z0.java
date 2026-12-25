package s8;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.TextPaint;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import core.request.result.ConfigInfoBean;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z0 extends s8.c<m8.y> implements m8.z {
    private boolean B0;
    private int D0;
    private i8.v E0;
    private List<String> F0;
    private View G0;
    private View H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final String C0 = z0.class.getSimpleName();

    static final class a extends kotlin.jvm.internal.l implements ee.p<Integer, Boolean, td.t> {
        a() {
            super(2);
        }

        public final void b(int i, boolean z) {
            z0.this.D0 = i;
            if (i == 0) {
                z0.this.ia();
            } else {
                z0.this.ha();
            }
            z0.this.fa();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<td.t> {
        b() {
            super(0);
        }

        public final void b() {
            View childAt;
            Log.d("OrderHistory", "mCurIndex:" + z0.this.D0);
            RecyclerView recyclerView = (RecyclerView) z0.this.U9(R.id.recyclerView);
            if (recyclerView == null || (childAt = recyclerView.getChildAt(z0.this.D0)) == null) {
                return;
            }
            childAt.requestFocus();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, Bitmap> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Bitmap invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            return m2.m.c(str, bd.b.j(310), bd.b.j(310));
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Bitmap, td.t> {
        final /* synthetic */ ImageView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ImageView imageView) {
            super(1);
            this.e = imageView;
        }

        public final void b(Bitmap bitmap) {
            if (bitmap != null) {
                this.e.setImageBitmap(bitmap);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return td.t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        final /* synthetic */ ImageView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ImageView imageView) {
            super(1);
            this.e = imageView;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
            this.e.setImageResource(R.mipmap.icon_share_tv_default);
        }
    }

    @Override // s8.c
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

    @Override // s8.c
    public void k9() {
        this.I0.clear();
    }

    protected void o9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(z0 z0Var) {
        kotlin.jvm.internal.k.f(z0Var, "this$0");
        RecyclerView recyclerView = (RecyclerView) z0Var.U9(R.id.recyclerView);
        View childAt = recyclerView != null ? recyclerView.getChildAt(0) : null;
        if (childAt != null) {
            childAt.setSelected(true);
        }
        z0Var.ia();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap ca(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void da(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ea(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"StringFormatInvalid"})
    public final void fa() {
        ca.w wVar = ca.w.a;
        if (!wVar.M()) {
            ((m8.y) u9()).getConfig();
            return;
        }
        View view = this.G0;
        if (!(view != null && view.getVisibility() == 0)) {
            View view2 = this.H0;
            if (view2 != null && view2.getVisibility() == 0) {
                if (!wa.b.f(wVar.s())) {
                    TextView textView = (TextView) U9(R.id.mTvPhoneDownloadApkUrl);
                    if (textView != null) {
                        textView.setText("");
                    }
                    ((ImageView) U9(R.id.mImgPhoneQrCode)).setImageResource(R.mipmap.icon_share_tv_default);
                    return;
                }
                ImageView imageView = (ImageView) U9(R.id.mImgPhoneQrCode);
                kotlin.jvm.internal.k.e(imageView, "mImgPhoneQrCode");
                ba(imageView, String.valueOf(wVar.s()));
                TextView textView2 = (TextView) U9(R.id.mTvPhoneDownloadApkUrl);
                if (textView2 == null) {
                    return;
                }
                textView2.setText(wVar.s());
                return;
            }
            return;
        }
        if (wa.b.f(wVar.t())) {
            ImageView imageView2 = (ImageView) U9(R.id.mImgQrCode);
            kotlin.jvm.internal.k.e(imageView2, "mImgQrCode");
            ba(imageView2, String.valueOf(wVar.t()));
            TextView textView3 = (TextView) U9(R.id.mTvDownloadApkUrl);
            if (textView3 != null) {
                textView3.setText(wVar.t());
            }
        } else {
            TextView textView4 = (TextView) U9(R.id.mTvDownloadApkUrl);
            if (textView4 != null) {
                textView4.setText("");
            }
            ((ImageView) U9(R.id.mImgQrCode)).setImageResource(R.mipmap.icon_share_tv_default);
        }
        if (wa.b.f(wVar.G())) {
            TextView textView5 = (TextView) U9(R.id.mTvTipsTwo);
            if (textView5 == null) {
                return;
            }
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            Context contextG6 = G6();
            kotlin.jvm.internal.k.c(contextG6);
            String string = contextG6.getString(R.string.share_app_tv_tips_two);
            kotlin.jvm.internal.k.e(string, "context!!.getString(R.st…ng.share_app_tv_tips_two)");
            String str = String.format(string, Arrays.copyOf(new Object[]{wVar.G()}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView5.setText(Html.fromHtml(str));
            return;
        }
        TextView textView6 = (TextView) U9(R.id.mTvTipsTwo);
        if (textView6 == null) {
            return;
        }
        kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        String string2 = contextG7.getString(R.string.share_app_tv_tips_two);
        kotlin.jvm.internal.k.e(string2, "context!!.getString(R.st…ng.share_app_tv_tips_two)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{""}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView6.setText(Html.fromHtml(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ha() {
        if (this.H0 == null) {
            ViewStub viewStub = (ViewStub) U9(R.id.mLayoutSharePhone);
            this.H0 = viewStub != null ? viewStub.inflate() : null;
        }
        int i = R.id.mTvPhoneDownloadApkUrl;
        TextView textView = (TextView) U9(i);
        if (textView != null) {
            textView.setPaintFlags(8);
        }
        TextView textView2 = (TextView) U9(i);
        TextPaint paint = textView2 != null ? textView2.getPaint() : null;
        if (paint != null) {
            paint.setAntiAlias(true);
        }
        View view = this.G0;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.H0;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ia() {
        if (this.G0 == null) {
            ViewStub viewStub = (ViewStub) U9(R.id.mLayoutShareTV);
            this.G0 = viewStub != null ? viewStub.inflate() : null;
        }
        int i = R.id.mTvDownloadApkUrl;
        TextView textView = (TextView) U9(i);
        if (textView != null) {
            textView.setPaintFlags(8);
        }
        TextView textView2 = (TextView) U9(i);
        TextPaint paint = textView2 != null ? textView2.getPaint() : null;
        if (paint != null) {
            paint.setAntiAlias(true);
        }
        View view = this.G0;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.H0;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // m8.z
    public void B(int i) {
        View view = this.G0;
        if (!(view != null && view.getVisibility() == 0)) {
            ImageView imageView = (ImageView) U9(R.id.mImgPhoneQrCode);
            if (imageView != null) {
                imageView.setImageResource(R.mipmap.icon_share_tv_default);
                return;
            }
            return;
        }
        ImageView imageView2 = (ImageView) U9(R.id.mImgQrCode);
        if (imageView2 != null) {
            imageView2.setImageResource(R.mipmap.icon_share_tv_default);
        }
        TextView textView = (TextView) U9(R.id.mTvTipsTwo);
        if (textView == null) {
            return;
        }
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string = a7().getString(R.string.share_app_tv_tips_two);
        kotlin.jvm.internal.k.e(string, "resources.getString(R.st…ng.share_app_tv_tips_two)");
        String str = String.format(string, Arrays.copyOf(new Object[]{""}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(Html.fromHtml(str));
    }

    @Override // s8.c
    protected boolean F9() {
        View childAt;
        RecyclerView recyclerView = (RecyclerView) U9(R.id.recyclerView);
        return (recyclerView == null || (childAt = recyclerView.getChildAt(0)) == null || !childAt.hasFocus()) ? false : true;
    }

    @Override // s8.c
    public boolean J9() {
        RecyclerView recyclerView = (RecyclerView) U9(R.id.recyclerView);
        return recyclerView != null && recyclerView.getVisibility() == 0;
    }

    @Override // s8.c
    public boolean K9() {
        RecyclerView recyclerView = (RecyclerView) U9(R.id.recyclerView);
        return recyclerView != null && recyclerView.hasFocus();
    }

    @Override // s8.c
    public void M9() {
        View childAt;
        View childAt2;
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) U9(i);
        if (recyclerView != null && (childAt2 = recyclerView.getChildAt(0)) != null) {
            childAt2.requestFocus();
        }
        RecyclerView recyclerView2 = (RecyclerView) U9(i);
        View childAt3 = recyclerView2 != null ? recyclerView2.getChildAt(0) : null;
        if (childAt3 != null) {
            childAt3.setSelected(false);
        }
        List<String> list = this.F0;
        if (list == null || list.size() < 1) {
            return;
        }
        RecyclerView recyclerView3 = (RecyclerView) U9(i);
        if ((recyclerView3 == null || (childAt = recyclerView3.getChildAt(1)) == null || !childAt.isSelected()) ? false : true) {
            RecyclerView recyclerView4 = (RecyclerView) U9(i);
            View childAt4 = recyclerView4 != null ? recyclerView4.getChildAt(1) : null;
            if (childAt4 == null) {
                return;
            }
            childAt4.setSelected(false);
        }
    }

    @Override // m8.z
    @SuppressLint({"StringFormatInvalid"})
    public void b0(String str) {
        kotlin.jvm.internal.k.f(str, "bean");
        ca.k.a.g("Properties", str);
        Object objFromJson = v2.d.a().fromJson(str, ConfigInfoBean.class);
        kotlin.jvm.internal.k.e(objFromJson, "jsoner.fromJson(bean, ConfigInfoBean::class.java)");
        ConfigInfoBean configInfoBean = (ConfigInfoBean) objFromJson;
        ca.w wVar = ca.w.a;
        wVar.R(true);
        wVar.N(true);
        View view = this.G0;
        if (!(view != null && view.getVisibility() == 0)) {
            View view2 = this.H0;
            if (view2 != null && view2.getVisibility() == 0) {
                if (wa.b.f(configInfoBean.getDownloadApkUrl())) {
                    ImageView imageView = (ImageView) U9(R.id.mImgPhoneQrCode);
                    kotlin.jvm.internal.k.e(imageView, "mImgPhoneQrCode");
                    ba(imageView, String.valueOf(configInfoBean.getDownloadApkUrl()));
                    TextView textView = (TextView) U9(R.id.mTvPhoneDownloadApkUrl);
                    if (textView == null) {
                        return;
                    }
                    textView.setText(configInfoBean.getDownloadApkUrl());
                    return;
                }
                TextView textView2 = (TextView) U9(R.id.mTvPhoneDownloadApkUrl);
                if (textView2 != null) {
                    textView2.setText("");
                }
                ImageView imageView2 = (ImageView) U9(R.id.mImgPhoneQrCode);
                if (imageView2 != null) {
                    imageView2.setImageResource(R.mipmap.icon_share_tv_default);
                    return;
                }
                return;
            }
            return;
        }
        if (wa.b.f(configInfoBean.getDownloadTVUrl())) {
            ImageView imageView3 = (ImageView) U9(R.id.mImgQrCode);
            kotlin.jvm.internal.k.e(imageView3, "mImgQrCode");
            ba(imageView3, String.valueOf(configInfoBean.getDownloadTVUrl()));
            TextView textView3 = (TextView) U9(R.id.mTvDownloadApkUrl);
            if (textView3 != null) {
                textView3.setText(configInfoBean.getDownloadTVUrl());
            }
        } else {
            TextView textView4 = (TextView) U9(R.id.mTvDownloadApkUrl);
            if (textView4 != null) {
                textView4.setText("");
            }
            ((ImageView) U9(R.id.mImgQrCode)).setImageResource(R.mipmap.icon_share_tv_default);
        }
        if (wa.b.f(configInfoBean.getTVtutorialUrl())) {
            TextView textView5 = (TextView) U9(R.id.mTvTipsTwo);
            if (textView5 == null) {
                return;
            }
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String string = a7().getString(R.string.share_app_tv_tips_two);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.st…ng.share_app_tv_tips_two)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{configInfoBean.getTVtutorialUrl()}, 1));
            kotlin.jvm.internal.k.e(str2, "format(format, *args)");
            textView5.setText(Html.fromHtml(str2));
            return;
        }
        TextView textView6 = (TextView) U9(R.id.mTvTipsTwo);
        if (textView6 == null) {
            return;
        }
        kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
        String string2 = a7().getString(R.string.share_app_tv_tips_two);
        kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…ng.share_app_tv_tips_two)");
        String str3 = String.format(string2, Arrays.copyOf(new Object[]{""}, 1));
        kotlin.jvm.internal.k.e(str3, "format(format, *args)");
        textView6.setText(Html.fromHtml(str3));
    }

    /* JADX INFO: renamed from: ga, reason: from bridge method before code generation */
    public m8.y w9() {
        return new o8.b0(this, this);
    }

    @Override // s8.c
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 20) {
            int i2 = R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) U9(i2);
            if (recyclerView != null && recyclerView.hasFocus()) {
                RecyclerView recyclerView2 = (RecyclerView) U9(i2);
                View childAt = recyclerView2 != null ? recyclerView2.getChildAt(this.D0) : null;
                if (childAt != null) {
                    childAt.setSelected(false);
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_share_app;
    }

    private final void ba(ImageView imageView, String str) {
        Observable observableJust = Observable.just(str);
        final c cVar = c.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: s8.v0
            public final Object apply(Object obj) {
                return z0.ca(cVar, obj);
            }
        }).compose(N3()).compose(v2.f.a());
        final d dVar = new d(imageView);
        Consumer consumer = new Consumer() { // from class: s8.w0
            public final void accept(Object obj) {
                z0.da(dVar, obj);
            }
        };
        final e eVar = new e(imageView);
        observableCompose.subscribe(consumer, new Consumer() { // from class: s8.x0
            public final void accept(Object obj) {
                z0.ea(eVar, obj);
            }
        });
    }

    public void e8() {
        super.e8();
        fa();
    }

    public void l9() {
        String string = a7().getString(R.string.personal_share_app_tv);
        kotlin.jvm.internal.k.e(string, "resources.getString(R.st…ng.personal_share_app_tv)");
        String string2 = a7().getString(R.string.personal_share_app_phone);
        kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…personal_share_app_phone)");
        this.F0 = ud.l.i(string, string2);
        int i = R.id.recyclerView;
        ((RecyclerView) U9(i)).setLayoutManager(new LinearLayoutManager(K8(), 0, false));
        i8.v vVar = new i8.v();
        this.E0 = vVar;
        vVar.n(this.F0);
        ((RecyclerView) U9(i)).setAdapter(this.E0);
        i8.v vVar2 = this.E0;
        if (vVar2 != null) {
            vVar2.w(new a());
        }
        RecyclerView recyclerView = (RecyclerView) U9(i);
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: s8.y0
                @Override // java.lang.Runnable
                public final void run() {
                    z0.aa(this.a);
                }
            });
        }
        O9(new b());
    }
}
