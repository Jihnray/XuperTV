package ca;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import core.request.result.Channel;
import core.request.result.PosterList;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q0 {
    public static final q0 a = new q0();

    public enum a {
        Logo("logo"),
        Banner("banner"),
        Icon("icon"),
        Topic("topic"),
        SpecialTopic("special_topic"),
        Poster("poster"),
        Background("background"),
        SpecialTopicBanner("special_topic_banner"),
        Stage("stage");

        private final String a;

        public final String e() {
            return this.a;
        }

        a(String str) {
            this.a = str;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        final /* synthetic */ ImageView e;
        final /* synthetic */ Context f;
        final /* synthetic */ int g;
        final /* synthetic */ int h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ImageView imageView, Context context, int i, int i2) {
            super(1);
            this.e = imageView;
            this.f = context;
            this.g = i;
            this.h = i2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            ImageView imageView = this.e;
            if (imageView == null || str == null) {
                return;
            }
            q0.a.j(str, imageView, this.f, this.g, this.h);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        final /* synthetic */ ImageView e;
        final /* synthetic */ Context f;
        final /* synthetic */ Drawable g;
        final /* synthetic */ int h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ImageView imageView, Context context, Drawable drawable, int i) {
            super(1);
            this.e = imageView;
            this.f = context;
            this.g = drawable;
            this.h = i;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            ImageView imageView = this.e;
            if (imageView == null || str == null) {
                return;
            }
            q0.m(q0.a, str, imageView, this.f, this.g, this.h, null, 32, null);
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    private q0() {
    }

    private final void E(Context context, String str, View view, Drawable drawable, Integer num, m1.j jVar, int i, boolean z) {
        if (me.l.g(str, ".gif", false, 2, null)) {
            y(context, str, view, drawable, jVar, i, z);
        } else {
            G(context, str, view, drawable, num, jVar, z);
        }
    }

    private final void F(Context context, String str, View view, Integer num, Integer num2, m1.j jVar, int i, boolean z) {
        if (me.l.g(str, ".gif", false, 2, null)) {
            z(context, str, view, num, jVar, i, z);
        } else {
            H(context, str, view, num, num2, jVar, z);
        }
    }

    public final void B(Context context, List<PosterList> list, a aVar, ImageView imageView, Integer num, Integer num2, m1.j jVar, int i) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(aVar, "type");
        kotlin.jvm.internal.k.f(imageView, "imageView");
        kotlin.jvm.internal.k.f(jVar, "strategy");
        A(context, i(list, aVar), imageView, num, num2, jVar, i);
    }

    public static /* synthetic */ void C(q0 q0Var, Context context, String str, ImageView imageView, Integer num, Integer num2, m1.j jVar, int i, int i2, Object obj) {
        m1.j jVar2;
        Integer num3 = (i2 & 8) != 0 ? null : num;
        Integer num4 = (i2 & 16) != 0 ? null : num2;
        if ((i2 & 32) != 0) {
            m1.j jVar3 = m1.j.d;
            kotlin.jvm.internal.k.e(jVar3, "RESOURCE");
            jVar2 = jVar3;
        } else {
            jVar2 = jVar;
        }
        q0Var.A(context, str, imageView, num3, num4, jVar2, (i2 & 64) != 0 ? -1 : i);
    }

    public static /* synthetic */ void D(q0 q0Var, Context context, List list, a aVar, ImageView imageView, Integer num, Integer num2, m1.j jVar, int i, int i2, Object obj) {
        m1.j jVar2;
        Integer num3 = (i2 & 16) != 0 ? null : num;
        Integer num4 = (i2 & 32) != 0 ? null : num2;
        if ((i2 & 64) != 0) {
            m1.j jVar3 = m1.j.d;
            kotlin.jvm.internal.k.e(jVar3, "RESOURCE");
            jVar2 = jVar3;
        } else {
            jVar2 = jVar;
        }
        q0Var.B(context, list, aVar, imageView, num3, num4, jVar2, (i2 & 128) != 0 ? -1 : i);
    }

    public static /* synthetic */ void K(q0 q0Var, Context context, String str, View view, Drawable drawable, Integer num, m1.j jVar, int i, int i2, Object obj) {
        m1.j jVar2;
        Drawable drawable2 = (i2 & 8) != 0 ? null : drawable;
        Integer num2 = (i2 & 16) != 0 ? null : num;
        if ((i2 & 32) != 0) {
            m1.j jVar3 = m1.j.d;
            kotlin.jvm.internal.k.e(jVar3, "RESOURCE");
            jVar2 = jVar3;
        } else {
            jVar2 = jVar;
        }
        q0Var.I(context, str, view, drawable2, num2, jVar2, (i2 & 64) != 0 ? -1 : i);
    }

    public static /* synthetic */ void L(q0 q0Var, Context context, String str, View view, Integer num, Integer num2, m1.j jVar, int i, int i2, Object obj) {
        m1.j jVar2;
        Integer num3 = (i2 & 8) != 0 ? null : num;
        Integer num4 = (i2 & 16) != 0 ? null : num2;
        if ((i2 & 32) != 0) {
            m1.j jVar3 = m1.j.d;
            kotlin.jvm.internal.k.e(jVar3, "RESOURCE");
            jVar2 = jVar3;
        } else {
            jVar2 = jVar;
        }
        q0Var.J(context, str, view, num3, num4, jVar2, (i2 & 64) != 0 ? -1 : i);
    }

    private final boolean g(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).isDestroyed();
        }
        if (context instanceof ContextWrapper) {
            return g(((ContextWrapper) context).getBaseContext());
        }
        return false;
    }

    public static /* synthetic */ void m(q0 q0Var, String str, ImageView imageView, Context context, Drawable drawable, int i, String str2, int i2, Object obj) {
        int i3 = (i2 & 16) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            str2 = "0";
        }
        q0Var.k(str, imageView, context, drawable, i3, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(List list, a aVar) {
        kotlin.jvm.internal.k.f(aVar, "$type");
        return a.i(list, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(List list, a aVar) {
        kotlin.jvm.internal.k.f(aVar, "$type");
        return a.i(list, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void A(Context context, String str, ImageView imageView, Integer num, Integer num2, m1.j jVar, int i) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "path");
        kotlin.jvm.internal.k.f(imageView, "imageView");
        kotlin.jvm.internal.k.f(jVar, "strategy");
        F(context, str, imageView, num, num2, jVar, i, false);
    }

    public final void I(Context context, String str, View view, Drawable drawable, Integer num, m1.j jVar, int i) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "path");
        kotlin.jvm.internal.k.f(view, "view");
        kotlin.jvm.internal.k.f(jVar, "strategy");
        E(context, str, view, drawable, num, jVar, i, true);
    }

    public final void J(Context context, String str, View view, Integer num, Integer num2, m1.j jVar, int i) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "path");
        kotlin.jvm.internal.k.f(view, "view");
        kotlin.jvm.internal.k.f(jVar, "strategy");
        F(context, str, view, num, num2, jVar, i, true);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 6 */
    public final void h(Channel channel) {
        if (channel == null) {
            return;
        }
        channel.setShowIconUrl("");
        channel.setShowPosterUrl("");
        List<PosterList> posterList = channel.getPosterList();
        if (wa.b.d(posterList)) {
            return;
        }
        kotlin.jvm.internal.k.c(posterList);
        for (PosterList posterList2 : posterList) {
            if (me.l.h(a.Icon.e(), posterList2.getFileType(), true)) {
                channel.setShowIconUrl(posterList2.getFileUrl());
                return;
            }
        }
    }

    public final String i(List<PosterList> list, a aVar) {
        kotlin.jvm.internal.k.f(aVar, "type");
        if (list != null && !list.isEmpty()) {
            for (PosterList posterList : list) {
                if (me.l.h(aVar.e(), posterList.getFileType(), true)) {
                    return posterList.getFileUrl();
                }
            }
        }
        return "";
    }

    public final void j(String str, ImageView imageView, Context context, int i, int i2) {
        kotlin.jvm.internal.k.f(imageView, "imageView");
        kotlin.jvm.internal.k.f(context, "context");
        if (g(context)) {
            return;
        }
        com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(context.getApplicationContext());
        kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
        b2.a aVarF = ((com.bumptech.glide.k) ((com.bumptech.glide.k) c0.l(lVarU, str, false, 2, null).c0(i)).i(i)).f(m1.j.d);
        kotlin.jvm.internal.k.e(aVarF, "with(context.application…skCacheStrategy.RESOURCE)");
        com.bumptech.glide.k kVar = (com.bumptech.glide.k) aVarF;
        if (i2 != 0) {
            b2.a aVarP0 = kVar.p0(new t1.g0(i2));
            kotlin.jvm.internal.k.e(aVarP0, "requestBuilder\n         …m(RoundedCorners(radius))");
            kVar = (com.bumptech.glide.k) aVarP0;
        }
        kVar.E0(imageView);
    }

    public final void k(String str, ImageView imageView, Context context, Drawable drawable, int i, String str2) {
        com.bumptech.glide.k kVar;
        kotlin.jvm.internal.k.f(imageView, "imageView");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(drawable, "placeholderDrawable");
        kotlin.jvm.internal.k.f(str2, "type");
        if (g(context)) {
            return;
        }
        if (kotlin.jvm.internal.k.a(str2, "5")) {
            b2.a aVarF = ((com.bumptech.glide.k) ((com.bumptech.glide.k) com.bumptech.glide.c.u(context.getApplicationContext()).m(str != null ? c0.r(str) : null).d0(drawable)).j(drawable)).f(m1.j.d);
            kotlin.jvm.internal.k.e(aVarF, "with(context.application…skCacheStrategy.RESOURCE)");
            kVar = (com.bumptech.glide.k) aVarF;
        } else {
            com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(context.getApplicationContext());
            kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
            b2.a aVarF2 = ((com.bumptech.glide.k) ((com.bumptech.glide.k) c0.l(lVarU, str, false, 2, null).d0(drawable)).j(drawable)).f(m1.j.d);
            kotlin.jvm.internal.k.e(aVarF2, "with(context.application…skCacheStrategy.RESOURCE)");
            kVar = (com.bumptech.glide.k) aVarF2;
        }
        if (i != 0) {
            b2.a aVarP0 = kVar.p0(new t1.g0(i));
            kotlin.jvm.internal.k.e(aVarP0, "requestBuilder\n         …m(RoundedCorners(radius))");
            kVar = (com.bumptech.glide.k) aVarP0;
        }
        kVar.E0(imageView);
    }

    public final void n(final List<PosterList> list, final a aVar, ImageView imageView, Context context, int i, int i2) {
        kotlin.jvm.internal.k.f(aVar, "type");
        kotlin.jvm.internal.k.f(context, "context");
        Observable observableCompose = Observable.fromCallable(new Callable() { // from class: ca.k0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q0.r(list, aVar);
            }
        }).compose(v2.f.b());
        final b bVar = new b(imageView, context, i, i2);
        Consumer consumer = new Consumer() { // from class: ca.l0
            public final void accept(Object obj) {
                q0.s(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: ca.m0
            public final void accept(Object obj) {
                q0.t(cVar, obj);
            }
        });
    }

    public final void o(final List<PosterList> list, final a aVar, ImageView imageView, Context context, Drawable drawable, int i) {
        kotlin.jvm.internal.k.f(aVar, "type");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(drawable, "mDrawable");
        Observable observableCompose = Observable.fromCallable(new Callable() { // from class: ca.n0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q0.u(list, aVar);
            }
        }).compose(v2.f.b());
        final d dVar = new d(imageView, context, drawable, i);
        Consumer consumer = new Consumer() { // from class: ca.o0
            public final void accept(Object obj) {
                q0.v(dVar, obj);
            }
        };
        final e eVar = e.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: ca.p0
            public final void accept(Object obj) {
                q0.w(eVar, obj);
            }
        });
    }

    public final void x(Context context, String str, ImageView imageView, Integer num, Integer num2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "url");
        kotlin.jvm.internal.k.f(imageView, "view");
        if (g(context)) {
            return;
        }
        com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(context.getApplicationContext());
        kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
        com.bumptech.glide.k kVarL = c0.l(lVarU, str, false, 2, null);
        if (num != null) {
            b2.a aVarI = ((com.bumptech.glide.k) kVarL.c0(num.intValue())).i(num.intValue());
            kotlin.jvm.internal.k.e(aVarI, "requestBuilder.placehold…rror(placeholderAndError)");
            kVarL = (com.bumptech.glide.k) aVarI;
        }
        if (num2 != null && num2.intValue() > 0) {
            b2.a aVarP0 = kVarL.p0(new t1.g0(num2.intValue()));
            kotlin.jvm.internal.k.e(aVarP0, "requestBuilder.transform(RoundedCorners(radius))");
            kVarL = (com.bumptech.glide.k) aVarP0;
        }
        kVarL.E0(imageView);
    }

    private final void G(Context context, String str, View view, Drawable drawable, Integer num, m1.j jVar, boolean z) {
        if (g(context)) {
            return;
        }
        com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(context.getApplicationContext());
        kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
        com.bumptech.glide.k kVarL = c0.l(lVarU, str, false, 2, null);
        if (drawable != null) {
            b2.a aVarJ = ((com.bumptech.glide.k) kVarL.d0(drawable)).j(drawable);
            kotlin.jvm.internal.k.e(aVarJ, "requestBuilder.placehold…rror(placeholderDrawable)");
            kVarL = (com.bumptech.glide.k) aVarJ;
        }
        if (num != null && num.intValue() > 0) {
            b2.a aVarP0 = kVarL.p0(new t1.g0(num.intValue()));
            kotlin.jvm.internal.k.e(aVarP0, "requestBuilder.transform(RoundedCorners(radius))");
            kVarL = (com.bumptech.glide.k) aVarP0;
        }
        b2.a aVarF = kVarL.f(jVar);
        kotlin.jvm.internal.k.e(aVarF, "requestBuilder.diskCacheStrategy(strategy)");
        com.bumptech.glide.k kVar = (com.bumptech.glide.k) aVarF;
        if (z) {
            kVar.B0(new n9.a(view));
        } else {
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type android.widget.ImageView");
            kVar.E0((ImageView) view);
        }
    }

    private final void H(Context context, String str, View view, Integer num, Integer num2, m1.j jVar, boolean z) {
        if (g(context)) {
            return;
        }
        com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(context.getApplicationContext());
        kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
        com.bumptech.glide.k kVarL = c0.l(lVarU, str, false, 2, null);
        if (num != null) {
            b2.a aVarI = ((com.bumptech.glide.k) kVarL.c0(num.intValue())).i(num.intValue());
            kotlin.jvm.internal.k.e(aVarI, "requestBuilder.placehold…rror(placeholderAndError)");
            kVarL = (com.bumptech.glide.k) aVarI;
        }
        if (num2 != null && num2.intValue() > 0) {
            b2.a aVarP0 = kVarL.p0(new t1.g0(num2.intValue()));
            kotlin.jvm.internal.k.e(aVarP0, "requestBuilder.transform(RoundedCorners(radius))");
            kVarL = (com.bumptech.glide.k) aVarP0;
        }
        b2.a aVarF = kVarL.f(jVar);
        kotlin.jvm.internal.k.e(aVarF, "requestBuilder.diskCacheStrategy(strategy)");
        com.bumptech.glide.k kVar = (com.bumptech.glide.k) aVarF;
        if (z) {
            kVar.B0(new n9.a(view));
        } else {
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type android.widget.ImageView");
            kVar.E0((ImageView) view);
        }
    }

    private final void y(Context context, String str, View view, Drawable drawable, m1.j jVar, int i, boolean z) {
        if (g(context)) {
            return;
        }
        com.bumptech.glide.k kVarD = com.bumptech.glide.c.u(context.getApplicationContext()).d();
        kotlin.jvm.internal.k.e(kVarD, "with(context.applicationContext).asGif()");
        com.bumptech.glide.k kVarJ = c0.j(kVarD, str);
        if (drawable != null) {
            b2.a aVarJ = ((com.bumptech.glide.k) kVarJ.d0(drawable)).j(drawable);
            kotlin.jvm.internal.k.e(aVarJ, "requestBuilder.placehold…rror(placeholderDrawable)");
            kVarJ = (com.bumptech.glide.k) aVarJ;
        }
        b2.a aVarF = kVarJ.f(jVar);
        kotlin.jvm.internal.k.e(aVarF, "requestBuilder.diskCacheStrategy(strategy)");
        com.bumptech.glide.k kVar = (com.bumptech.glide.k) aVarF;
        if (z) {
            kVar.B0(new n9.d(view, i));
        } else {
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type android.widget.ImageView");
            kVar.B0(new n9.c((ImageView) view, i));
        }
    }

    private final void z(Context context, String str, View view, Integer num, m1.j jVar, int i, boolean z) {
        if (g(context)) {
            return;
        }
        com.bumptech.glide.k kVarD = com.bumptech.glide.c.u(context.getApplicationContext()).d();
        kotlin.jvm.internal.k.e(kVarD, "with(context.applicationContext).asGif()");
        com.bumptech.glide.k kVarJ = c0.j(kVarD, str);
        if (num != null) {
            b2.a aVarI = ((com.bumptech.glide.k) kVarJ.c0(num.intValue())).i(num.intValue());
            kotlin.jvm.internal.k.e(aVarI, "requestBuilder.placehold…rror(placeholderAndError)");
            kVarJ = (com.bumptech.glide.k) aVarI;
        }
        b2.a aVarF = kVarJ.f(jVar);
        kotlin.jvm.internal.k.e(aVarF, "requestBuilder.diskCacheStrategy(strategy)");
        com.bumptech.glide.k kVar = (com.bumptech.glide.k) aVarF;
        if (z) {
            kVar.B0(new n9.d(view, i));
        } else {
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type android.widget.ImageView");
            kVar.B0(new n9.c((ImageView) view, i));
        }
    }
}
