package com.live.db;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.xutils.DbManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LiveFavDataDao {
    private static LiveFavDataDao INSTANCE = new LiveFavDataDao();
    private String TAG = "LiveFavDataDao";
    private DbManager db = XutilDb.getDbManager(XutilDb.DB_NAME_LIVE_FAV_Data);

    public static LiveFavDataDao getInstance() {
        return INSTANCE;
    }

    public boolean deleteAll() {
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return false;
        }
        try {
            dbManager.delete(ChannelList.class);
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean deleteItemById(String str) {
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

    public boolean insert(ChannelList channelList) {
        if (this.db == null || channelList == null || channelList.getChannelCode() == null) {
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

    public ArrayList<ChannelList> queryAll() {
        if (this.db == null) {
            return null;
        }
        ArrayList<ChannelList> arrayList = new ArrayList<>();
        try {
            List listFindAll = this.db.selector(ChannelList.class).findAll();
            if (listFindAll != null && listFindAll.size() > 0) {
                arrayList.addAll(listFindAll);
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        return arrayList;
    }

    public boolean queryById(String str) {
        List listFindAll;
        if (this.db == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            listFindAll = null;
        } else {
            try {
                listFindAll = this.db.selector(ChannelList.class).where("channelCode", "in", new String[]{str}).findAll();
            } catch (Exception e8) {
                e8.printStackTrace();
                listFindAll = null;
            }
        }
        return listFindAll != null && listFindAll.size() > 0;
    }

    private LiveFavDataDao() {
    }
}
