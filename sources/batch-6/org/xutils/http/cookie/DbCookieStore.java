package org.xutils.http.cookie;

import android.text.TextUtils;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.LogUtil;
import org.xutils.config.DbConfigs;
import org.xutils.db.Selector;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.db.table.DbModel;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum DbCookieStore implements CookieStore {
    INSTANCE;

    private static final int LIMIT_COUNT = 5000;
    private static final long TRIM_TIME_SPAN = 1000;
    private DbManager db;
    private final Executor trimExecutor = new PriorityExecutor(1, true);
    private long lastTrimTime = 0L;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DbCookieStore.this.tryInit();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List listFindAll;
            DbCookieStore.this.tryInit();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - DbCookieStore.this.lastTrimTime < DbCookieStore.TRIM_TIME_SPAN) {
                return;
            }
            DbCookieStore.this.lastTrimTime = jCurrentTimeMillis;
            try {
                DbCookieStore.this.db.delete(org.xutils.http.cookie.a.class, WhereBuilder.b("expiry", "<", Long.valueOf(System.currentTimeMillis())).and("expiry", "!=", -1L));
            } catch (Throwable th) {
                LogUtil.e(th.getMessage(), th);
            }
            try {
                int iCount = (int) DbCookieStore.this.db.selector(org.xutils.http.cookie.a.class).count();
                if (iCount <= 5010 || (listFindAll = DbCookieStore.this.db.selector(org.xutils.http.cookie.a.class).where("expiry", "!=", -1L).orderBy("expiry").limit(iCount - 5000).findAll()) == null) {
                    return;
                }
                DbCookieStore.this.db.delete(listFindAll);
            } catch (Throwable th2) {
                LogUtil.e(th2.getMessage(), th2);
            }
        }
    }

    private URI getEffectiveURI(URI uri) {
        try {
            return new URI("http", uri.getHost(), uri.getPath(), null, null);
        } catch (Throwable th) {
            LogUtil.w(th.getMessage(), th);
            return uri;
        }
    }

    private void trimSize() {
        this.trimExecutor.execute(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryInit() {
        if (this.db == null) {
            synchronized (this) {
                if (this.db == null) {
                    try {
                        DbManager db = x.getDb(DbConfigs.COOKIE.getConfig());
                        this.db = db;
                        db.delete(org.xutils.http.cookie.a.class, WhereBuilder.b("expiry", "=", -1L));
                    } catch (Throwable th) {
                        LogUtil.e(th.getMessage(), th);
                    }
                }
            }
        }
    }

    @Override // java.net.CookieStore
    public void add(URI uri, HttpCookie httpCookie) {
        if (httpCookie == null) {
            return;
        }
        tryInit();
        try {
            this.db.replace(new org.xutils.http.cookie.a(getEffectiveURI(uri), httpCookie));
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
        trimSize();
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> get(URI uri) {
        if (uri == null) {
            throw new NullPointerException("uri is null");
        }
        tryInit();
        URI effectiveURI = getEffectiveURI(uri);
        ArrayList arrayList = new ArrayList();
        try {
            Selector selector = this.db.selector(org.xutils.http.cookie.a.class);
            WhereBuilder whereBuilderB = WhereBuilder.b();
            String host = effectiveURI.getHost();
            if (!TextUtils.isEmpty(host)) {
                WhereBuilder whereBuilderOr = WhereBuilder.b("domain", "=", host).or("domain", "=", "." + host);
                int iIndexOf = host.indexOf(".");
                int iLastIndexOf = host.lastIndexOf(".");
                if (iIndexOf > 0 && iLastIndexOf > iIndexOf) {
                    String strSubstring = host.substring(iIndexOf, host.length());
                    if (!TextUtils.isEmpty(strSubstring)) {
                        whereBuilderOr.or("domain", "=", strSubstring);
                    }
                }
                whereBuilderB.and(whereBuilderOr);
            }
            String path = effectiveURI.getPath();
            if (!TextUtils.isEmpty(path)) {
                WhereBuilder whereBuilderOr2 = WhereBuilder.b("path", "=", path).or("path", "=", "/").or("path", "=", null);
                int iLastIndexOf2 = path.lastIndexOf("/");
                while (iLastIndexOf2 > 0) {
                    path = path.substring(0, iLastIndexOf2);
                    whereBuilderOr2.or("path", "=", path);
                    iLastIndexOf2 = path.lastIndexOf("/");
                }
                whereBuilderB.and(whereBuilderOr2);
            }
            whereBuilderB.or("uri", "=", effectiveURI.toString());
            List<org.xutils.http.cookie.a> listFindAll = selector.where(whereBuilderB).findAll();
            if (listFindAll != null) {
                for (org.xutils.http.cookie.a aVar : listFindAll) {
                    if (!aVar.isExpired()) {
                        arrayList.add(aVar.toHttpCookie());
                    }
                }
            }
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public List<URI> getURIs() {
        tryInit();
        ArrayList arrayList = new ArrayList();
        try {
            List<DbModel> listFindAll = this.db.selector(org.xutils.http.cookie.a.class).select("uri").findAll();
            if (listFindAll != null) {
                Iterator<DbModel> it = listFindAll.iterator();
                while (it.hasNext()) {
                    String string = it.next().getString("uri");
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            arrayList.add(new URI(string));
                        } catch (Throwable th) {
                            LogUtil.e(th.getMessage(), th);
                            try {
                                this.db.delete(org.xutils.http.cookie.a.class, WhereBuilder.b("uri", "=", string));
                            } catch (Throwable th2) {
                                LogUtil.e(th2.getMessage(), th2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            LogUtil.e(th3.getMessage(), th3);
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public boolean remove(URI uri, HttpCookie httpCookie) {
        if (httpCookie == null) {
            return true;
        }
        tryInit();
        try {
            WhereBuilder whereBuilderB = WhereBuilder.b("name", "=", httpCookie.getName());
            String domain = httpCookie.getDomain();
            if (!TextUtils.isEmpty(domain)) {
                whereBuilderB.and("domain", "=", domain);
            }
            String path = httpCookie.getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path.length() > 1 && path.endsWith("/")) {
                    path = path.substring(0, path.length() - 1);
                }
                whereBuilderB.and("path", "=", path);
            }
            this.db.delete(org.xutils.http.cookie.a.class, whereBuilderB);
            return true;
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
            return false;
        }
    }

    DbCookieStore() {
        x.task().run(new a());
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> getCookies() {
        tryInit();
        ArrayList arrayList = new ArrayList();
        try {
            List<org.xutils.http.cookie.a> listFindAll = this.db.findAll(org.xutils.http.cookie.a.class);
            if (listFindAll != null) {
                for (org.xutils.http.cookie.a aVar : listFindAll) {
                    if (!aVar.isExpired()) {
                        arrayList.add(aVar.toHttpCookie());
                    }
                }
            }
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public boolean removeAll() {
        tryInit();
        try {
            this.db.delete(org.xutils.http.cookie.a.class);
            return true;
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
            return true;
        }
    }
}
