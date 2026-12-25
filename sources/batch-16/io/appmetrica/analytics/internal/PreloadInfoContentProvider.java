package io.appmetrica.analytics.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.impl.B5;
import io.appmetrica.analytics.impl.C0065q3;
import io.appmetrica.analytics.impl.C0086r3;
import io.appmetrica.analytics.impl.C5;
import io.appmetrica.analytics.impl.Cif;
import io.appmetrica.analytics.impl.fa;
import io.appmetrica.analytics.impl.gj;
import io.appmetrica.analytics.impl.hf;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PreloadInfoContentProvider extends ContentProvider {
    private boolean a = false;
    private final UriMatcher b = new UriMatcher(-1);

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        gj.a("Deleting is not supported", new Object[0]);
        return -1;
    }

    public synchronized void disable() {
        this.a = true;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        synchronized (this) {
            if (this.a) {
                return null;
            }
            if (contentValues != null) {
                int iMatch = this.b.match(uri);
                if (iMatch == 1) {
                    a(new C5(new hf(), new Cif(), fa.d, "preload info"), contentValues);
                } else if (iMatch != 2) {
                    gj.a("Bad content provider uri.", new Object[0]);
                } else {
                    a(new C5(new C0065q3(), new C0086r3(), fa.d, "clids"), contentValues);
                }
            }
            CountDownLatch countDownLatch = B5.a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        gj.a("Query is not supported", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        gj.a("Updating is not supported", new Object[0]);
        return -1;
    }

    private void a(C5 c5, ContentValues contentValues) {
        Context applicationContext;
        Context context = getContext();
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        if (applicationContext != null) {
            try {
                Object objInvoke = c5.a.invoke(contentValues);
                if (objInvoke != null) {
                    c5.c.b(applicationContext);
                    if (((Boolean) c5.b.invoke(objInvoke)).booleanValue()) {
                        gj.a("Successfully saved " + c5.d, new Object[0]);
                    } else {
                        gj.a("Did not save " + c5.d + " because data is already present", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                ImportantLogger.INSTANCE.info("AppMetrica-Attribution", String.format("Unexpected error occurred", new Object[0]) + "\n" + StringUtils.throwableToString(th), new Object[0]);
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context applicationContext;
        String packageName;
        Context context = getContext();
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        if (applicationContext != null) {
            packageName = applicationContext.getPackageName();
        } else {
            packageName = "";
        }
        String str = packageName + ".appmetrica.preloadinfo.retail";
        this.b.addURI(str, "preloadinfo", 1);
        this.b.addURI(str, "clids", 2);
        B5.a = new CountDownLatch(1);
        B5.b = this;
        return true;
    }
}
