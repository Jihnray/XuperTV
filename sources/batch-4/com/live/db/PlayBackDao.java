package com.live.db;

import org.xutils.DbManager;
import org.xutils.ex.DbException;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class PlayBackDao {
    private DbManager db = x.getDb(new DbManager.DaoConfig().setDbName("playback").setDbVersion(1).setDbUpgradeListener(new DbManager.DbUpgradeListener() { // from class: com.live.db.PlayBackDao.1
        @Override // org.xutils.DbManager.DbUpgradeListener
        public void onUpgrade(DbManager dbManager, int i, int i2) {
        }
    }));

    public void delete(PlaybackPositionModel playbackPositionModel) {
        try {
            this.db.delete(playbackPositionModel);
        } catch (DbException e8) {
            e8.printStackTrace();
        }
    }

    public void insert(PlaybackPositionModel playbackPositionModel) {
        try {
            this.db.saveOrUpdate(playbackPositionModel);
        } catch (DbException e8) {
            e8.printStackTrace();
        }
    }

    public PlaybackPositionModel query(String str) {
        try {
            return (PlaybackPositionModel) this.db.selector(PlaybackPositionModel.class).where("code", "in", new String[]{str}).findFirst();
        } catch (DbException e8) {
            e8.printStackTrace();
            return null;
        }
    }
}
