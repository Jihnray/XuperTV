package com.live.db;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import org.xutils.DbManager;
import org.xutils.db.Selector;
import wa.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LiveLockedUpDao {
    public static final Companion Companion = new Companion(null);
    private static final LiveLockedUpDao instance = new LiveLockedUpDao();
    private final String TAG = LiveLockedUpDao.class.getSimpleName();
    private final DbManager db = XutilDb.getDbManager(XutilDb.INSTANCE.getDB_NAME_LIVE_Locked());

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final LiveLockedUpDao getInstance() {
            return LiveLockedUpDao.instance;
        }
    }

    public final boolean deleteItemById(String str) {
        k.f(str, "channelCode");
        if (this.db == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            this.db.deleteById(ChannelList.class, str);
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public final boolean insert(ChannelList channelList) {
        if (this.db == null) {
            return false;
        }
        if (!b.f(channelList != null ? channelList.getChannelCode() : null)) {
            return false;
        }
        try {
            this.db.saveOrUpdate(channelList);
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public final ArrayList<ChannelList> queryAll() {
        ArrayList<ChannelList> arrayList = new ArrayList<>();
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return arrayList;
        }
        try {
            List listFindAll = dbManager.selector(ChannelList.class).findAll();
            if (listFindAll != null && listFindAll.size() > 0) {
                arrayList.addAll(listFindAll);
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        return arrayList;
    }

    public final ChannelList queryByCode(String str) {
        Selector selector;
        Selector selectorWhere;
        k.f(str, "channelCode");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            DbManager dbManager = this.db;
            if (dbManager == null || (selector = dbManager.selector(ChannelList.class)) == null || (selectorWhere = selector.where("channelCode", "in", new String[]{str})) == null) {
                return null;
            }
            return (ChannelList) selectorWhere.findFirst();
        } catch (Exception e8) {
            e8.printStackTrace();
            return null;
        }
    }
}
