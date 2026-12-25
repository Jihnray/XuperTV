package io.appmetrica.analytics.screenshot.impl;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Z extends ContentObserver {
    public static final String d = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString();
    public final ClientContext a;
    public final ee.a b;
    public volatile C0295k c;

    public Z(ClientContext clientContext, C0302s c0302s) {
        super(clientContext.getClientExecutorProvider().getDefaultExecutor().getHandler());
        this.a = clientContext;
        this.b = c0302s;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        C0295k c0295k;
        super.onChange(z, uri);
        if (me.l.o(String.valueOf(uri), d, false, 2, null) && (c0295k = this.c) != null) {
            try {
                String[] strArr = (String[]) ud.d.d(new String[]{"date_added"}, c0295k.b);
                Cursor cursorQuery = this.a.getContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "date_added >= ?", new String[]{String.valueOf(new SystemTimeProvider().currentTimeSeconds() - c0295k.c)}, "date_added DESC");
                try {
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        for (String str : strArr) {
                        }
                        Iterator it = c0295k.b.iterator();
                        while (it.hasNext()) {
                            if (me.l.t(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow((String) it.next())).toLowerCase(Locale.ROOT), "screenshot", false, 2, null)) {
                                this.b.invoke();
                            }
                        }
                    }
                    td.t tVar = td.t.a;
                    ce.b.a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ce.b.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
