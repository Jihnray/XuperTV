package org.xutils.image;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.widget.ImageView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.xutils.cache.LruCache;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.task.Priority;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.ex.FileLockedException;
import org.xutils.http.RequestParams;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a implements Callback.PrepareCallback<File, Drawable>, Callback.CacheCallback<Drawable>, Callback.ProgressCallback<Drawable>, Callback.TypedCallback<Drawable>, Callback.Cancelable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final AtomicLong f56p = new AtomicLong(0L);
    private static final Executor q = new PriorityExecutor(10, false);
    private static final LruCache<org.xutils.image.b, Drawable> r;
    private static final HashMap<String, d> s;
    private static final Type t;
    private org.xutils.image.b a;
    private ImageOptions b;
    private WeakReference<ImageView> c;
    private Callback.Cancelable j;
    private Callback.CommonCallback<Drawable> k;
    private Callback.PrepareCallback<File, Drawable> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Callback.CacheCallback<Drawable> f57m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Callback.ProgressCallback<Drawable> f58n;
    private int d = 0;
    private final long e = f56p.incrementAndGet();
    private volatile boolean f = false;
    private volatile boolean g = false;
    private volatile boolean h = false;
    private volatile boolean i = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f59o = false;

    /* JADX INFO: renamed from: org.xutils.image.a$a, reason: collision with other inner class name */
    static class C0015a extends LruCache<org.xutils.image.b, Drawable> {
        private boolean a;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.xutils.cache.LruCache
        public void entryRemoved(boolean z, org.xutils.image.b bVar, Drawable drawable, Drawable drawable2) {
            super.entryRemoved(z, bVar, drawable, drawable2);
            if (z && this.a && (drawable instanceof org.xutils.image.d)) {
                ((org.xutils.image.d) drawable).setMemCacheKey(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.xutils.cache.LruCache
        public int sizeOf(org.xutils.image.b bVar, Drawable drawable) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable instanceof GifDrawable ? ((GifDrawable) drawable).getByteCount() : super.sizeOf(bVar, drawable);
            }
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getByteCount();
        }

        @Override // org.xutils.cache.LruCache
        public void trimToSize(int i) {
            if (i < 0) {
                this.a = true;
            }
            super.trimToSize(i);
            this.a = false;
        }

        C0015a(int i) {
            super(i);
            this.a = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = (ImageView) a.this.c.get();
            if (imageView != null) {
                a.i(imageView, a.this.a.a, a.this.b, a.this.d, a.this.k);
            } else {
                a.this.onFinished();
            }
        }
    }

    static class c implements Runnable {
        final /* synthetic */ Callback.CommonCallback a;
        final /* synthetic */ ImageView b;
        final /* synthetic */ ImageOptions c;
        final /* synthetic */ String d;

        c(Callback.CommonCallback commonCallback, ImageView imageView, ImageOptions imageOptions, String str) {
            this.a = commonCallback;
            this.b = imageView;
            this.c = imageOptions;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageOptions imageOptions;
            try {
                try {
                    Callback.CommonCallback commonCallback = this.a;
                    if (commonCallback instanceof Callback.ProgressCallback) {
                        ((Callback.ProgressCallback) commonCallback).onWaiting();
                    }
                    ImageView imageView = this.b;
                    if (imageView != null && (imageOptions = this.c) != null) {
                        imageView.setScaleType(imageOptions.getPlaceholderScaleType());
                        ImageView imageView2 = this.b;
                        imageView2.setImageDrawable(this.c.getFailureDrawable(imageView2));
                    }
                    Callback.CommonCallback commonCallback2 = this.a;
                    if (commonCallback2 != null) {
                        commonCallback2.onError(new IllegalArgumentException(this.d), false);
                    }
                    Callback.CommonCallback commonCallback3 = this.a;
                    if (commonCallback3 != null) {
                        commonCallback3.onFinished();
                    }
                } catch (Throwable th) {
                    LogUtil.e(th.getMessage(), th);
                }
            } catch (Throwable th2) {
                try {
                    Callback.CommonCallback commonCallback4 = this.a;
                    if (commonCallback4 != null) {
                        try {
                            commonCallback4.onError(th2, true);
                        } catch (Throwable th3) {
                            LogUtil.e(th3.getMessage(), th3);
                        }
                    }
                    Callback.CommonCallback commonCallback5 = this.a;
                    if (commonCallback5 != null) {
                        commonCallback5.onFinished();
                    }
                } catch (Throwable th4) {
                    Callback.CommonCallback commonCallback6 = this.a;
                    if (commonCallback6 != null) {
                        try {
                            commonCallback6.onFinished();
                        } catch (Throwable th5) {
                            LogUtil.e(th5.getMessage(), th5);
                        }
                    }
                    throw th4;
                }
            }
        }
    }

    @SuppressLint({"ViewConstructor", "AppCompatCustomView"})
    private static final class d extends ImageView {
        private static final AtomicInteger c = new AtomicInteger(0);
        private final int a;
        private Drawable b;

        @Override // android.view.View
        public void setLayerType(int i, Paint paint) {
        }

        @Override // android.widget.ImageView
        public void setScaleType(ImageView.ScaleType scaleType) {
        }

        @Override // android.view.View
        public void startAnimation(Animation animation) {
        }

        @Override // android.widget.ImageView
        public Drawable getDrawable() {
            return this.b;
        }

        public int hashCode() {
            return this.a;
        }

        @Override // android.widget.ImageView
        public void setImageDrawable(Drawable drawable) {
            this.b = drawable;
        }

        public d() {
            super(x.app());
            this.a = c.incrementAndGet();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$agw53h
    	at tmw3g7.w888ba.v3uzmn(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:17)
    	at k46qp3.vk34n7.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:3)
    	at jp2pm4.mye8t4.ur5k65(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
    	at bnppd2.aq9rv5.apply(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:32)
     */
    static Callback.Cancelable i(ImageView imageView, String str, ImageOptions imageOptions, int i, Callback.CommonCallback<Drawable> commonCallback) {
        org.xutils.image.b memCacheKey;
        Drawable drawable;
        Throwable th;
        boolean zOnCache;
        Throwable th2;
        Bitmap bitmap;
        if (imageView == null) {
            m(null, imageOptions, "view is null", commonCallback);
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            m(imageView, imageOptions, "url is null", commonCallback);
            return null;
        }
        if (imageOptions == null) {
            imageOptions = ImageOptions.DEFAULT;
        }
        imageOptions.optimizeMaxSize(imageView);
        org.xutils.image.b bVar = new org.xutils.image.b(str, imageOptions);
        Object drawable2 = imageView.getDrawable();
        if (drawable2 instanceof AsyncDrawable) {
            a imageLoader = ((AsyncDrawable) drawable2).getImageLoader();
            if (imageLoader != null && !imageLoader.f) {
                if (bVar.equals(imageLoader.a)) {
                    return null;
                }
                imageLoader.cancel();
            }
        } else if ((drawable2 instanceof org.xutils.image.d) && (memCacheKey = ((org.xutils.image.d) drawable2).getMemCacheKey()) != null && memCacheKey.equals(bVar)) {
            r.put(bVar, drawable2);
        }
        if (imageOptions.isUseMemCache()) {
            drawable = r.get(bVar);
            if ((drawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled())) {
                drawable = null;
            }
        } else {
            drawable = null;
        }
        if (drawable == null) {
            a aVar = new a();
            aVar.d = i;
            return aVar.l(imageView, str, imageOptions, commonCallback);
        }
        boolean z = false;
        try {
            if (commonCallback instanceof Callback.ProgressCallback) {
                try {
                    ((Callback.ProgressCallback) commonCallback).onWaiting();
                } catch (Throwable th3) {
                    LogUtil.e(th3.getMessage(), th3);
                }
            }
            if (commonCallback instanceof Callback.CacheCallback) {
                try {
                    zOnCache = ((Callback.CacheCallback) commonCallback).onCache(drawable);
                } catch (Throwable th4) {
                    LogUtil.e(th4.getMessage(), th4);
                    zOnCache = false;
                }
            } else {
                zOnCache = true;
            }
            try {
                if (!zOnCache) {
                    a aVar2 = new a();
                    aVar2.d = i;
                    aVar2.h = true;
                    Callback.Cancelable cancelableL = aVar2.l(imageView, str, imageOptions, commonCallback);
                    if (zOnCache && commonCallback != null) {
                        try {
                            commonCallback.onFinished();
                        } catch (Throwable th5) {
                            LogUtil.e(th5.getMessage(), th5);
                        }
                    }
                    return cancelableL;
                }
                imageView.setScaleType(imageOptions.getImageScaleType());
                imageView.setImageDrawable(drawable);
                if (commonCallback != null) {
                    try {
                        commonCallback.onSuccess(drawable);
                    } catch (Throwable th6) {
                        commonCallback.onError(th6, true);
                    }
                }
                if (zOnCache && commonCallback != null) {
                    try {
                        commonCallback.onFinished();
                    } catch (Throwable th7) {
                        LogUtil.e(th7.getMessage(), th7);
                    }
                }
                return null;
            } catch (Throwable th8) {
                th = th8;
                try {
                    LogUtil.e(th.getMessage(), th);
                    try {
                        a aVar3 = new a();
                        aVar3.d = i;
                        aVar3.h = true;
                        return aVar3.l(imageView, str, imageOptions, commonCallback);
                    } catch (Throwable th9) {
                        th2 = th9;
                        if (z && commonCallback != null) {
                            try {
                                commonCallback.onFinished();
                            } catch (Throwable th10) {
                                LogUtil.e(th10.getMessage(), th10);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th11) {
                    th2 = th11;
                    z = zOnCache;
                }
            }
        } catch (Throwable th12) {
            th = th12;
            zOnCache = false;
            try {
                LogUtil.e(th.getMessage(), th);
                try {
                    a aVar4 = new a();
                    aVar4.d = i;
                    aVar4.h = true;
                    return aVar4.l(imageView, str, imageOptions, commonCallback);
                } catch (Throwable th13) {
                    th2 = th13;
                    if (z && commonCallback != null) {
                        try {
                            commonCallback.onFinished();
                        } catch (Throwable th14) {
                            LogUtil.e(th14.getMessage(), th14);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th15) {
                th2 = th15;
                z = zOnCache;
            }
        }
    }

    @Override // org.xutils.common.Callback.Cancelable
    public void cancel() {
        this.f = true;
        this.g = true;
        Callback.Cancelable cancelable = this.j;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
        Callback.CommonCallback<Drawable> commonCallback;
        this.f = true;
        if (p(false) && (commonCallback = this.k) != null) {
            commonCallback.onCancelled(cancelledException);
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        this.f = true;
        if (p(false)) {
            int i = this.d + 1;
            this.d = i;
            if (!(th instanceof FileLockedException) || i >= 1000) {
                LogUtil.e(this.a.a, th);
                n();
                Callback.CommonCallback<Drawable> commonCallback = this.k;
                if (commonCallback != null) {
                    commonCallback.onError(th, z);
                    return;
                }
                return;
            }
            LogUtil.d("ImageFileLocked: " + this.a.a);
            x.task().postDelayed(new b(), 10L);
            this.i = true;
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
        this.f = true;
        if (this.i) {
            return;
        }
        ImageView imageView = this.c.get();
        if (imageView instanceof d) {
            HashMap<String, d> map = s;
            synchronized (map) {
                map.remove(imageView.hashCode() + this.a.a);
            }
        }
        Callback.CommonCallback<Drawable> commonCallback = this.k;
        if (commonCallback != null) {
            commonCallback.onFinished();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onLoading(long j, long j2, boolean z) {
        Callback.ProgressCallback<Drawable> progressCallback;
        if (!p(true) || (progressCallback = this.f58n) == null) {
            return;
        }
        progressCallback.onLoading(j, j2, z);
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onStarted() {
        Callback.ProgressCallback<Drawable> progressCallback;
        if (!p(true) || (progressCallback = this.f58n) == null) {
            return;
        }
        progressCallback.onStarted();
    }

    static {
        C0015a c0015a = new C0015a(4194304);
        r = c0015a;
        int memoryClass = (((ActivityManager) x.app().getSystemService("activity")).getMemoryClass() * 1048576) / 8;
        c0015a.resize(memoryClass >= 4194304 ? memoryClass : 4194304);
        s = new HashMap<>();
        t = File.class;
    }

    static void f() {
        LruDiskCache.getDiskCache("xUtils_img").clearCacheFiles();
    }

    static void g() {
        r.evictAll();
    }

    private static RequestParams h(Context context, String str, ImageOptions imageOptions) {
        ImageOptions.ParamsBuilder paramsBuilder;
        RequestParams requestParams = new RequestParams(str);
        if (context != null) {
            requestParams.setContext(context);
        }
        requestParams.setCacheDirName("xUtils_img");
        requestParams.setConnectTimeout(8000);
        requestParams.setPriority(Priority.BG_LOW);
        requestParams.setExecutor(q);
        requestParams.setCancelFast(true);
        requestParams.setUseCookie(false);
        return (imageOptions == null || (paramsBuilder = imageOptions.getParamsBuilder()) == null) ? requestParams : paramsBuilder.buildParams(requestParams, imageOptions);
    }

    private Callback.Cancelable l(ImageView imageView, String str, ImageOptions imageOptions, Callback.CommonCallback<Drawable> commonCallback) {
        this.c = new WeakReference<>(imageView);
        this.b = imageOptions;
        this.a = new org.xutils.image.b(str, imageOptions);
        this.k = commonCallback;
        if (commonCallback instanceof Callback.ProgressCallback) {
            this.f58n = (Callback.ProgressCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.PrepareCallback) {
            this.l = (Callback.PrepareCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.CacheCallback) {
            this.f57m = (Callback.CacheCallback) commonCallback;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || imageOptions.isForceLoadingDrawable()) {
            drawable = imageOptions.getLoadingDrawable(imageView);
            imageView.setScaleType(imageOptions.getPlaceholderScaleType());
        }
        imageView.setImageDrawable(new AsyncDrawable(this, drawable));
        RequestParams requestParamsH = h(imageView.getContext(), str, imageOptions);
        if (imageView instanceof d) {
            HashMap<String, d> map = s;
            synchronized (map) {
                map.put(imageView.hashCode() + str, (d) imageView);
            }
        }
        Callback.Cancelable cancelable = x.http().get(requestParamsH, this);
        this.j = cancelable;
        return cancelable;
    }

    private void n() {
        ImageView imageView = this.c.get();
        if (imageView != null) {
            Drawable failureDrawable = this.b.getFailureDrawable(imageView);
            imageView.setScaleType(this.b.getPlaceholderScaleType());
            imageView.setImageDrawable(failureDrawable);
        }
    }

    private void o(Drawable drawable) {
        ImageView imageView = this.c.get();
        if (imageView != null) {
            imageView.setScaleType(this.b.getImageScaleType());
            if (drawable instanceof GifDrawable) {
                if (imageView.getScaleType() == ImageView.ScaleType.CENTER) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                }
                imageView.setLayerType(1, null);
            }
            if (this.b.getAnimation() != null) {
                ImageAnimationHelper.animationDisplay(imageView, drawable, this.b.getAnimation());
            } else if (this.b.isFadeIn()) {
                ImageAnimationHelper.fadeInDisplay(imageView, drawable);
            } else {
                imageView.setImageDrawable(drawable);
            }
        }
    }

    private boolean p(boolean z) {
        ImageView imageView = this.c.get();
        if (imageView == null) {
            return false;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AsyncDrawable) {
            a imageLoader = ((AsyncDrawable) drawable).getImageLoader();
            if (imageLoader == null || imageLoader == this) {
                return true;
            }
            if (this.e > imageLoader.e) {
                imageLoader.cancel();
                return true;
            }
            cancel();
            return false;
        }
        if (z) {
            cancel();
            return false;
        }
        return true;
    }

    @Override // org.xutils.common.Callback.TypedCallback
    public Type getLoadType() {
        return t;
    }

    @Override // org.xutils.common.Callback.Cancelable
    public boolean isCancelled() {
        return this.g || !p(false);
    }

    @Override // org.xutils.common.Callback.CacheCallback
    public boolean onCache(Drawable drawable) {
        if (!p(true) || drawable == null) {
            return false;
        }
        this.f59o = true;
        o(drawable);
        Callback.CacheCallback<Drawable> cacheCallback = this.f57m;
        if (cacheCallback != null) {
            return cacheCallback.onCache(drawable);
        }
        Callback.CommonCallback<Drawable> commonCallback = this.k;
        if (commonCallback != null) {
            commonCallback.onSuccess(drawable);
        }
        return true;
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onSuccess(Drawable drawable) {
        if (p(!this.f59o) && drawable != null) {
            o(drawable);
            Callback.CommonCallback<Drawable> commonCallback = this.k;
            if (commonCallback != null) {
                commonCallback.onSuccess(drawable);
            }
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onWaiting() {
        Callback.ProgressCallback<Drawable> progressCallback;
        if (this.h || (progressCallback = this.f58n) == null) {
            return;
        }
        progressCallback.onWaiting();
    }

    @Override // org.xutils.common.Callback.PrepareCallback
    public Drawable prepare(File file) throws IOException {
        if (!p(true)) {
            return null;
        }
        if (!file.exists()) {
            throw new FileNotFoundException(file.getAbsolutePath());
        }
        try {
            Callback.PrepareCallback<File, Drawable> prepareCallback = this.l;
            Drawable drawablePrepare = prepareCallback != null ? prepareCallback.prepare(file) : null;
            if (drawablePrepare == null) {
                drawablePrepare = ImageDecoder.decodeFileWithLock(file, this.b, this);
            }
            if (drawablePrepare != null && (drawablePrepare instanceof org.xutils.image.d)) {
                ((org.xutils.image.d) drawablePrepare).setMemCacheKey(this.a);
                r.put(this.a, drawablePrepare);
            }
            return drawablePrepare;
        } catch (IOException e) {
            IOUtil.deleteFileOrDir(file);
            throw e;
        }
    }

    private a() {
    }

    static Callback.Cancelable j(String str, ImageOptions imageOptions, Callback.CommonCallback<Drawable> commonCallback) {
        if (TextUtils.isEmpty(str)) {
            m(null, imageOptions, "url is null", commonCallback);
            return null;
        }
        return i(new d(), str, imageOptions, 0, commonCallback);
    }

    static Callback.Cancelable k(String str, ImageOptions imageOptions, Callback.CacheCallback<File> cacheCallback) {
        if (TextUtils.isEmpty(str)) {
            m(null, imageOptions, "url is null", cacheCallback);
            return null;
        }
        return x.http().get(h(null, str, imageOptions), cacheCallback);
    }

    private static void m(ImageView imageView, ImageOptions imageOptions, String str, Callback.CommonCallback<?> commonCallback) {
        x.task().autoPost(new c(commonCallback, imageView, imageOptions, str));
    }
}
