package com.live.db;

import java.io.File;
import kotlin.jvm.internal.k;
import org.xutils.DbManager;
import org.xutils.ex.DbException;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class XutilDb {
    public static final String DB_NAME_LIVE;
    public static final String DB_NAME_LIVE_FAV_Data;
    private static final String DB_NAME_LIVE_Locked;
    public static final String DB_NAME_LIVE_RESERVATION_Data;
    public static final XutilDb INSTANCE;
    private static final String TAG;
    private static boolean not_first;

    private XutilDb() {
    }

    static {
        XutilDb xutilDb = new XutilDb();
        INSTANCE = xutilDb;
        TAG = xutilDb.getClass().getSimpleName();
        DB_NAME_LIVE_FAV_Data = "liveFavData.db";
        DB_NAME_LIVE_RESERVATION_Data = "liveReservationData.db";
        DB_NAME_LIVE_Locked = "liveLocked.db";
        DB_NAME_LIVE = "xxl-live.db";
    }

    public static final DbManager getDbManager(final String str) {
        k.f(str, "dbName");
        try {
            DbManager.DaoConfig dbDir = new DbManager.DaoConfig().setDbName(str).setDbDir(new File(INSTANCE.getDbPath()));
            k.c(dbDir);
            dbDir.setDbVersion(3);
            dbDir.setDbUpgradeListener(new DbManager.DbUpgradeListener() { // from class: com.live.db.a
                @Override // org.xutils.DbManager.DbUpgradeListener
                public final void onUpgrade(DbManager dbManager, int i, int i2) {
                    XutilDb.getDbManager$lambda$0(str, dbManager, i, i2);
                }
            });
            return x.getDb(dbDir);
        } catch (Exception e8) {
            e8.printStackTrace();
            if (not_first) {
                return null;
            }
            ca.k kVar = ca.k.a;
            if (kVar.e()) {
                not_first = true;
                try {
                    DbManager.DaoConfig dbDir2 = new DbManager.DaoConfig().setDbName(str).setDbDir(new File(kVar.c(kVar.d())));
                    k.c(dbDir2);
                    dbDir2.setDbVersion(1);
                    return x.getDb(dbDir2);
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return null;
                }
            }
            try {
                DbManager.DaoConfig dbDir3 = new DbManager.DaoConfig().setDbName(str).setDbDir(new File(kVar.b(kVar.d())));
                k.c(dbDir3);
                dbDir3.setDbVersion(1);
                return x.getDb(dbDir3);
            } catch (Exception e10) {
                e10.printStackTrace();
                not_first = true;
                try {
                    DbManager.DaoConfig dbName = new DbManager.DaoConfig().setDbName(str);
                    ca.k kVar2 = ca.k.a;
                    DbManager.DaoConfig dbDir4 = dbName.setDbDir(new File(kVar2.c(kVar2.d())));
                    k.c(dbDir4);
                    dbDir4.setDbVersion(1);
                    return x.getDb(dbDir4);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDbManager$lambda$0(String str, DbManager dbManager, int i, int i2) {
        k.f(str, "$dbName");
        if (k.a(DB_NAME_LIVE_FAV_Data, str) && i == 1) {
            try {
                dbManager.addColumn(ChannelList.class, "posterUrl");
            } catch (DbException e8) {
                e8.printStackTrace();
            }
        }
        if (k.a(DB_NAME_LIVE_RESERVATION_Data, str) && i == 2) {
            try {
                dbManager.addColumn(ReservationList.class, "isNotified");
            } catch (DbException e9) {
                e9.printStackTrace();
            }
        }
    }

    private final String getDbPath() {
        ca.k kVar = ca.k.a;
        return kVar.a(kVar.d());
    }

    public final String getDB_NAME_LIVE_Locked() {
        return DB_NAME_LIVE_Locked;
    }

    public final String getTAG() {
        return TAG;
    }
}
