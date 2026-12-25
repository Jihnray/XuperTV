package org.xutils.http;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import me.jessyan.autosize.BuildConfig;
import org.xutils.common.Callback;
import org.xutils.common.task.AbsTask;
import org.xutils.common.task.Priority;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.ParameterizedTypeUtil;
import org.xutils.ex.HttpException;
import org.xutils.ex.HttpRedirectException;
import org.xutils.http.app.HttpRetryHandler;
import org.xutils.http.app.RedirectHandler;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.app.RequestTracker;
import org.xutils.http.request.UriRequest;
import org.xutils.http.request.UriRequestFactory;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class HttpTask<ResultType> extends AbsTask<ResultType> implements ProgressHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int FLAG_CACHE = 2;
    private static final int FLAG_PROGRESS = 3;
    private static final int FLAG_REQUEST_CREATED = 1;
    private Callback.CacheCallback<ResultType> cacheCallback;
    private final Object cacheLock;
    private final Callback.CommonCallback<ResultType> callback;
    private final Executor executor;
    private volatile boolean hasException;
    private long lastUpdateTime;
    private Type loadType;
    private long loadingUpdateMaxTimeSpan;
    private RequestParams params;
    private Callback.PrepareCallback prepareCallback;
    private Callback.ProgressCallback progressCallback;
    private Object rawResult;
    private UriRequest request;
    private RequestInterceptListener requestInterceptListener;
    private RequestTracker tracker;
    private volatile Boolean trustCache;
    private static final AtomicInteger sCurrFileLoadCount = new AtomicInteger(0);
    private static final HashMap<String, WeakReference<HttpTask<?>>> DOWNLOAD_TASK = new HashMap<>(1);
    private static final PriorityExecutor HTTP_EXECUTOR = new PriorityExecutor(5, true);
    private static final PriorityExecutor CACHE_EXECUTOR = new PriorityExecutor(5, true);

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpTask.this.closeRequestSync();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpTask.this.closeRequestSync();
        }
    }

    private final class c {
        Object a;
        Throwable b;

        /* synthetic */ c(HttpTask httpTask, a aVar) {
            this();
        }

        private c() {
        }

        public void a() {
            HttpException httpException;
            int code;
            RedirectHandler redirectHandler;
            try {
                boolean z = false;
                if (File.class == HttpTask.this.loadType) {
                    synchronized (HttpTask.sCurrFileLoadCount) {
                        while (HttpTask.sCurrFileLoadCount.get() >= 10 && !HttpTask.this.isCancelled()) {
                            try {
                                HttpTask.sCurrFileLoadCount.wait(10L);
                            } catch (InterruptedException unused) {
                                z = true;
                            }
                        }
                    }
                    HttpTask.sCurrFileLoadCount.incrementAndGet();
                }
                if (z || HttpTask.this.isCancelled()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("cancelled before request");
                    sb.append(z ? "(interrupted)" : BuildConfig.FLAVOR);
                    throw new Callback.CancelledException(sb.toString());
                }
                try {
                    HttpTask.this.request.setRequestInterceptListener(HttpTask.this.requestInterceptListener);
                    this.a = HttpTask.this.request.loadResult();
                } catch (Throwable th) {
                    this.b = th;
                }
                Throwable th2 = this.b;
                if (th2 != null) {
                    throw th2;
                }
                if (File.class == HttpTask.this.loadType) {
                    synchronized (HttpTask.sCurrFileLoadCount) {
                        HttpTask.sCurrFileLoadCount.decrementAndGet();
                        HttpTask.sCurrFileLoadCount.notifyAll();
                    }
                }
            } catch (Throwable th3) {
                try {
                    this.b = th3;
                    if ((th3 instanceof HttpException) && (((code = (httpException = th3).getCode()) == 301 || code == 302) && (redirectHandler = HttpTask.this.params.getRedirectHandler()) != null)) {
                        try {
                            RequestParams redirectParams = redirectHandler.getRedirectParams(HttpTask.this.request);
                            if (redirectParams != null) {
                                if (redirectParams.getMethod() == null) {
                                    redirectParams.setMethod(HttpTask.this.params.getMethod());
                                }
                                HttpTask.this.params = redirectParams;
                                HttpTask httpTask = HttpTask.this;
                                httpTask.request = httpTask.createNewRequest();
                                this.b = new HttpRedirectException(code, httpException.getMessage(), httpException.getResult());
                            }
                        } catch (Throwable unused2) {
                            this.b = th3;
                        }
                    }
                    if (File.class == HttpTask.this.loadType) {
                        synchronized (HttpTask.sCurrFileLoadCount) {
                            HttpTask.sCurrFileLoadCount.decrementAndGet();
                            HttpTask.sCurrFileLoadCount.notifyAll();
                        }
                    }
                } catch (Throwable th4) {
                    if (File.class == HttpTask.this.loadType) {
                        synchronized (HttpTask.sCurrFileLoadCount) {
                            HttpTask.sCurrFileLoadCount.decrementAndGet();
                            HttpTask.sCurrFileLoadCount.notifyAll();
                        }
                    }
                    throw th4;
                }
            }
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onUpdate(int i, Object... objArr) {
        Object obj;
        Callback.ProgressCallback progressCallback;
        if (i == 1) {
            RequestTracker requestTracker = this.tracker;
            if (requestTracker != null) {
                requestTracker.onRequestCreated((UriRequest) objArr[0]);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && (progressCallback = this.progressCallback) != null && objArr.length == 3) {
                try {
                    progressCallback.onLoading(((Number) objArr[0]).longValue(), ((Number) objArr[1]).longValue(), ((Boolean) objArr[2]).booleanValue());
                    return;
                } catch (Throwable th) {
                    this.callback.onError(th, true);
                    return;
                }
            }
            return;
        }
        synchronized (this.cacheLock) {
            try {
                Object obj2 = objArr[0];
                RequestTracker requestTracker2 = this.tracker;
                if (requestTracker2 != null) {
                    requestTracker2.onCache(this.request, obj2);
                }
                this.trustCache = Boolean.valueOf(this.cacheCallback.onCache((ResultType) obj2));
                obj = this.cacheLock;
            } catch (Throwable th2) {
                try {
                    this.trustCache = Boolean.FALSE;
                    this.callback.onError(th2, true);
                    obj = this.cacheLock;
                } catch (Throwable th3) {
                    this.cacheLock.notifyAll();
                    throw th3;
                }
            }
            obj.notifyAll();
        }
    }

    private void checkDownloadTask() {
        if (File.class == this.loadType) {
            HashMap<String, WeakReference<HttpTask<?>>> map = DOWNLOAD_TASK;
            synchronized (map) {
                String saveFilePath = this.params.getSaveFilePath();
                if (!TextUtils.isEmpty(saveFilePath)) {
                    WeakReference<HttpTask<?>> weakReference = map.get(saveFilePath);
                    if (weakReference != null) {
                        HttpTask<?> httpTask = weakReference.get();
                        if (httpTask != null) {
                            httpTask.cancel();
                            httpTask.closeRequestSync();
                        }
                        map.remove(saveFilePath);
                    }
                    map.put(saveFilePath, new WeakReference<>(this));
                }
                if (map.size() > 10) {
                    Iterator<Map.Entry<String, WeakReference<HttpTask<?>>>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        WeakReference<HttpTask<?>> value = it.next().getValue();
                        if (value == null || value.get() == null) {
                            it.remove();
                        }
                    }
                }
            }
        }
    }

    private void clearRawResult() {
        Object obj = this.rawResult;
        if (obj instanceof Closeable) {
            IOUtil.closeQuietly((Closeable) obj);
        }
        this.rawResult = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeRequestSync() {
        if (File.class == this.loadType) {
            AtomicInteger atomicInteger = sCurrFileLoadCount;
            synchronized (atomicInteger) {
                atomicInteger.notifyAll();
            }
        }
        clearRawResult();
        IOUtil.closeQuietly(this.request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UriRequest createNewRequest() throws IllegalAccessException, InstantiationException {
        this.params.init();
        UriRequest uriRequest = UriRequestFactory.getUriRequest(this.params, this.loadType);
        uriRequest.setProgressHandler(this);
        this.loadingUpdateMaxTimeSpan = this.params.getLoadingUpdateMaxTimeSpan();
        update(1, uriRequest);
        return uriRequest;
    }

    private void resolveLoadType() {
        Class<?> cls = this.callback.getClass();
        Callback.CommonCallback<ResultType> commonCallback = this.callback;
        if (commonCallback instanceof Callback.TypedCallback) {
            this.loadType = ((Callback.TypedCallback) commonCallback).getLoadType();
        } else if (commonCallback instanceof Callback.PrepareCallback) {
            this.loadType = ParameterizedTypeUtil.getParameterizedType(cls, Callback.PrepareCallback.class, 0);
        } else {
            this.loadType = ParameterizedTypeUtil.getParameterizedType(cls, Callback.CommonCallback.class, 0);
        }
    }

    @Override // org.xutils.common.task.AbsTask
    public Executor getExecutor() {
        return this.executor;
    }

    @Override // org.xutils.common.task.AbsTask
    public Priority getPriority() {
        return this.params.getPriority();
    }

    @Override // org.xutils.common.task.AbsTask
    protected boolean isCancelFast() {
        return this.params.isCancelFast();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onCancelled(Callback.CancelledException cancelledException) {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onCancelled(this.request);
        }
        this.callback.onCancelled(cancelledException);
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onError(Throwable th, boolean z) {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onError(this.request, th, z);
        }
        this.callback.onError(th, z);
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onFinished() {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onFinished(this.request);
        }
        x.task().run(new a());
        this.callback.onFinished();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onStarted() {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onStart(this.params);
        }
        Callback.ProgressCallback progressCallback = this.progressCallback;
        if (progressCallback != null) {
            progressCallback.onStarted();
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onSuccess(ResultType resulttype) {
        if (this.hasException) {
            return;
        }
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onSuccess(this.request, resulttype);
        }
        this.callback.onSuccess(resulttype);
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onWaiting() {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onWaiting(this.params);
        }
        Callback.ProgressCallback progressCallback = this.progressCallback;
        if (progressCallback != null) {
            progressCallback.onWaiting();
        }
    }

    public String toString() {
        return this.params.toString();
    }

    public HttpTask(RequestParams requestParams, Callback.Cancelable cancelable, Callback.CommonCallback<ResultType> commonCallback) {
        super(cancelable);
        this.hasException = false;
        this.rawResult = null;
        this.trustCache = null;
        this.cacheLock = new Object();
        this.loadingUpdateMaxTimeSpan = 300L;
        this.params = requestParams;
        this.callback = commonCallback;
        if (commonCallback instanceof Callback.CacheCallback) {
            this.cacheCallback = (Callback.CacheCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.PrepareCallback) {
            this.prepareCallback = (Callback.PrepareCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.ProgressCallback) {
            this.progressCallback = (Callback.ProgressCallback) commonCallback;
        }
        if (commonCallback instanceof RequestInterceptListener) {
            this.requestInterceptListener = (RequestInterceptListener) commonCallback;
        }
        RequestTracker requestTracker = requestParams.getRequestTracker();
        if (requestTracker == null) {
            if (commonCallback instanceof RequestTracker) {
                requestTracker = (RequestTracker) commonCallback;
            } else {
                requestTracker = UriRequestFactory.getDefaultTracker();
            }
        }
        if (requestTracker != null) {
            this.tracker = new org.xutils.http.b(requestTracker);
        }
        if (requestParams.getExecutor() != null) {
            this.executor = requestParams.getExecutor();
        } else if (this.cacheCallback != null) {
            this.executor = CACHE_EXECUTOR;
        } else {
            this.executor = HTTP_EXECUTOR;
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void cancelWorks() {
        x.task().run(new b());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00de */
    @Override // org.xutils.common.task.AbsTask
    protected ResultType doBackground() {
        Object objPrepare;
        if (!isCancelled()) {
            resolveLoadType();
            this.request = createNewRequest();
            checkDownloadTask();
            HttpRetryHandler httpRetryHandler = this.params.getHttpRetryHandler();
            if (httpRetryHandler == null) {
                httpRetryHandler = new HttpRetryHandler();
            }
            httpRetryHandler.setMaxRetryCount(this.params.getMaxRetryCount());
            if (!isCancelled()) {
                a aVar = null;
                if (this.cacheCallback != null && HttpMethod.permitsCache(this.params.getMethod())) {
                    try {
                        clearRawResult();
                        LogUtil.d("load cache: " + this.request.getRequestUri());
                        this.rawResult = this.request.loadResultFromCache();
                    } catch (Throwable th) {
                        LogUtil.w("load disk cache error", th);
                    }
                    if (!isCancelled()) {
                        objPrepare = this.rawResult;
                        if (objPrepare != null) {
                            Callback.PrepareCallback prepareCallback = this.prepareCallback;
                            if (prepareCallback != null) {
                                try {
                                    objPrepare = prepareCallback.prepare(objPrepare);
                                    clearRawResult();
                                } catch (Throwable th2) {
                                    try {
                                        LogUtil.w("prepare disk cache error", th2);
                                        clearRawResult();
                                        objPrepare = null;
                                    } catch (Throwable th3) {
                                        clearRawResult();
                                        throw th3;
                                    }
                                }
                            }
                            if (!isCancelled()) {
                                if (objPrepare != null) {
                                    update(2, objPrepare);
                                    synchronized (this.cacheLock) {
                                        while (this.trustCache == null) {
                                            try {
                                                this.cacheLock.wait();
                                            } catch (InterruptedException unused) {
                                                throw new Callback.CancelledException("cancelled before request");
                                            }
                                        }
                                    }
                                    if (this.trustCache.booleanValue()) {
                                        return null;
                                    }
                                }
                            } else {
                                throw new Callback.CancelledException("cancelled before request");
                            }
                        } else {
                            objPrepare = null;
                        }
                    } else {
                        clearRawResult();
                        throw new Callback.CancelledException("cancelled before request");
                    }
                } else {
                    objPrepare = null;
                }
                if (this.trustCache == null) {
                    this.trustCache = Boolean.FALSE;
                }
                if (objPrepare == null) {
                    this.request.clearCacheHeader();
                }
                Callback.CommonCallback<ResultType> commonCallback = this.callback;
                if ((commonCallback instanceof Callback.ProxyCacheCallback) && ((Callback.ProxyCacheCallback) commonCallback).onlyCache()) {
                    return null;
                }
                Callback.CancelledException cancelledException = null;
                Object obj = (ResultType) null;
                boolean zCanRetry = true;
                int i = 0;
                while (zCanRetry) {
                    try {
                        if (!isCancelled()) {
                            this.request.close();
                            try {
                                clearRawResult();
                                LogUtil.d("load: " + this.request.getRequestUri());
                                c cVar = new c(this, aVar);
                                cVar.a();
                                Throwable th4 = cVar.b;
                                if (th4 == null) {
                                    Object obj2 = cVar.a;
                                    this.rawResult = obj2;
                                    if (this.prepareCallback != null) {
                                        if (!isCancelled()) {
                                            try {
                                                obj = (ResultType) this.prepareCallback.prepare(this.rawResult);
                                                clearRawResult();
                                            } catch (Throwable th5) {
                                                clearRawResult();
                                                throw th5;
                                            }
                                        } else {
                                            throw new Callback.CancelledException("cancelled before request");
                                        }
                                    } else {
                                        obj = obj2;
                                    }
                                    if (this.cacheCallback != null && HttpMethod.permitsCache(this.params.getMethod())) {
                                        try {
                                            this.request.save2Cache();
                                        } catch (Throwable th6) {
                                            LogUtil.e("Error while storing the http cache.", th6);
                                        }
                                    }
                                    if (!isCancelled()) {
                                        zCanRetry = false;
                                    } else {
                                        throw new Callback.CancelledException("cancelled after request");
                                    }
                                } else {
                                    throw th4;
                                }
                            } catch (Throwable th7) {
                                clearRawResult();
                                if (isCancelled()) {
                                    throw new Callback.CancelledException("cancelled during request");
                                }
                                throw th7;
                            }
                        } else {
                            throw new Callback.CancelledException("cancelled before request");
                        }
                    } catch (HttpRedirectException unused2) {
                        LogUtil.w("Http Redirect:" + this.params.getUri());
                        zCanRetry = true;
                    } catch (Throwable th8) {
                        Callback.CancelledException th9 = th8;
                        int responseCode = this.request.getResponseCode();
                        if (responseCode == 204 || responseCode == 205 || responseCode == 304) {
                            return null;
                        }
                        if (isCancelled() && !(th9 instanceof Callback.CancelledException)) {
                            th9 = new Callback.CancelledException("canceled by user");
                        }
                        cancelledException = th9;
                        i++;
                        zCanRetry = httpRetryHandler.canRetry(this.request, cancelledException, i);
                    }
                }
                if (cancelledException == null || obj != null || this.trustCache.booleanValue()) {
                    return (ResultType) obj;
                }
                this.hasException = true;
                throw cancelledException;
            }
            throw new Callback.CancelledException("cancelled before request");
        }
        throw new Callback.CancelledException("cancelled before request");
    }

    @Override // org.xutils.http.ProgressHandler
    public boolean updateProgress(long j, long j2, boolean z) {
        if (isCancelled() || isFinished()) {
            return false;
        }
        if (this.progressCallback != null && this.request != null && j2 > 0) {
            if (j < 0) {
                j = -1;
            } else if (j < j2) {
                j = j2;
            }
            if (z) {
                this.lastUpdateTime = System.currentTimeMillis();
                update(3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(this.request.isLoading()));
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastUpdateTime >= this.loadingUpdateMaxTimeSpan) {
                    this.lastUpdateTime = jCurrentTimeMillis;
                    update(3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(this.request.isLoading()));
                }
            }
        }
        if (isCancelled() || isFinished()) {
            return false;
        }
        return true;
    }
}
