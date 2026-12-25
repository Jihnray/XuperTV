package com.live.db;

import android.text.TextUtils;
import com.request.bean.ChannelEpg;
import java.util.ArrayList;
import java.util.List;
import org.xutils.ex.DbException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LiveEpgDao {
    private static final String TAG = "LiveEpgDao";

    public boolean insertChannelEpg(List<ChannelEpg> list) {
        if (list != null && !list.isEmpty()) {
            try {
                LiveDao.getInstance().getDb().save(list);
                return true;
            } catch (DbException e8) {
                e8.printStackTrace();
            }
        }
        return false;
    }

    public ChannelEpg queryByCodeAndDate(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return (ChannelEpg) LiveDao.getInstance().getDb().selector(ChannelEpg.class).where("channel_code", "=", str).and("epg_date", "=", str2).findFirst();
            } catch (DbException e8) {
                e8.printStackTrace();
            }
        }
        return null;
    }

    public void deleteTable() {
        try {
            LiveDao.getInstance().getDb().dropTable(ChannelEpg.class);
        } catch (DbException e8) {
            e8.printStackTrace();
        }
    }

    public ArrayList<ChannelEpg> queryByDate(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList<>();
        }
        try {
            List listFindAll = LiveDao.getInstance().getDb().selector(ChannelEpg.class).where("epg_date", "=", str).findAll();
            if (listFindAll != null && !listFindAll.isEmpty()) {
                return (ArrayList) listFindAll;
            }
        } catch (DbException e8) {
            e8.printStackTrace();
        }
        return new ArrayList<>();
    }
}
