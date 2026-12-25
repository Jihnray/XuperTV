package org.xutils.http.request;

import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;
import java.util.Map;
import me.jessyan.autosize.BuildConfig;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ResRequest extends UriRequest {
    private static long lastModifiedTime;
    protected long contentLength;
    protected InputStream inputStream;

    @Override // org.xutils.http.request.UriRequest
    public void clearCacheHeader() {
    }

    @Override // org.xutils.http.request.UriRequest
    public String getETag() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getExpiration() {
        return Long.MAX_VALUE;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getHeaderFieldDate(String str, long j) {
        return j;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getResponseHeader(String str) {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public Map<String, List<String>> getResponseHeaders() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getResponseMessage() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public boolean isLoading() {
        return true;
    }

    @Override // org.xutils.http.request.UriRequest
    public void sendRequest() {
    }

    private int getResId() {
        String strReplace = this.queryUrl.substring(4).replace("/", BuildConfig.FLAVOR);
        int i = TextUtils.isDigitsOnly(strReplace) ? Integer.parseInt(strReplace) : 0;
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException("resId not found in url:" + this.queryUrl);
    }

    @Override // org.xutils.http.request.UriRequest, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtil.closeQuietly(this.inputStream);
        this.inputStream = null;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getCacheKey() {
        return this.queryUrl;
    }

    @Override // org.xutils.http.request.UriRequest
    public InputStream getInputStream() {
        if (this.inputStream == null) {
            InputStream inputStreamOpenRawResource = this.params.getContext().getResources().openRawResource(getResId());
            this.inputStream = inputStreamOpenRawResource;
            this.contentLength = inputStreamOpenRawResource.available();
        }
        return this.inputStream;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a */
    @Override // org.xutils.http.request.UriRequest
    public long getLastModified() {
        if (lastModifiedTime == 0) {
            try {
                File file = new File(this.params.getContext().getApplicationInfo().sourceDir);
                if (file.exists()) {
                    lastModifiedTime = file.lastModified();
                }
                if (lastModifiedTime == 0) {
                }
            } catch (Throwable th) {
                try {
                    LogUtil.w(th.getMessage(), th);
                    lastModifiedTime = 0L;
                } finally {
                    if (lastModifiedTime == 0) {
                        lastModifiedTime = System.currentTimeMillis();
                    }
                }
            }
        }
        return lastModifiedTime;
    }

    @Override // org.xutils.http.request.UriRequest
    public Object loadResult() {
        return this.loader.load(this);
    }

    @Override // org.xutils.http.request.UriRequest
    public Object loadResultFromCache() {
        Date lastModify;
        DiskCacheEntity diskCacheEntity = LruDiskCache.getDiskCache(this.params.getCacheDirName()).setMaxSize(this.params.getCacheSize()).get(getCacheKey());
        if (diskCacheEntity == null || (lastModify = diskCacheEntity.getLastModify()) == null || lastModify.getTime() < getLastModified()) {
            return null;
        }
        return this.loader.loadFromCache(diskCacheEntity);
    }

    public ResRequest(RequestParams requestParams, Type type) {
        super(requestParams, type);
        this.contentLength = 0L;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getContentLength() {
        try {
            getInputStream();
            return this.contentLength;
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
            return -1L;
        }
    }

    @Override // org.xutils.http.request.UriRequest
    public int getResponseCode() {
        if (getInputStream() != null) {
            return 200;
        }
        return 404;
    }
}
