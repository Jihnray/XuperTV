package com.live.db;

import org.xutils.DbManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LiveDao {
    private static final String TAG = "LiveDao";
    private static LiveDao sInstance;
    private DbManager mDb = XutilDb.getDbManager(XutilDb.DB_NAME_LIVE);

    public static LiveDao getInstance() {
        if (sInstance == null) {
            synchronized (LiveDao.class) {
                sInstance = new LiveDao();
            }
        }
        return sInstance;
    }

    public DbManager getDb() {
        return this.mDb;
    }

    private LiveDao() {
    }
}
