package com.live.db;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.common.util.KeyValue;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LiveReserveDao {
    public static LiveReserveDao INSTANCE = new LiveReserveDao();
    private String TAG = "LiveReserveDao";
    private DbManager db = XutilDb.getDbManager(XutilDb.DB_NAME_LIVE_RESERVATION_Data);

    public boolean deleteByDate(String str) {
        if (this.db == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            this.db.delete(ReservationList.class, WhereBuilder.b("date", "=", str));
            return true;
        } catch (DbException e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean deleteExpireData(long j) {
        DbManager dbManager = this.db;
        if (dbManager == null || j == 0) {
            return false;
        }
        try {
            dbManager.delete(ReservationList.class, WhereBuilder.b("expireTime", "<", Long.valueOf(j)));
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean deleteItemByDCT(String str, String str2, String str3, String str4) {
        if (this.db == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        try {
            this.db.delete(ReservationList.class, WhereBuilder.b("channelCode", "in", new String[]{str}).and("date", "in", new String[]{str2}).and("content", "in", new String[]{str3}).and("time", "in", new String[]{str4}));
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean deleteItemById(String str, String str2, String str3) {
        if (this.db == null || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            this.db.delete(ReservationList.class, WhereBuilder.b("channelCode", "in", new String[]{str}).and("content", "in", new String[]{str2}).and("time", "in", new String[]{str3}));
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean deleteReserveMatch(String str) {
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return false;
        }
        try {
            dbManager.delete(ReserveMatch.class, WhereBuilder.b("gid", "=", str));
            this.db.delete(ReserveTeam.class, WhereBuilder.b("gid", "=", str));
            this.db.delete(ReserveChannel.class, WhereBuilder.b("gid", "=", str));
            return true;
        } catch (DbException e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean deleteReserveMatchByPastTime(String str) {
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return false;
        }
        try {
            List listFindAll = dbManager.selector(ReserveMatch.class).where("game_time", "<", str).findAll();
            if (listFindAll != null && listFindAll.size() > 0) {
                Iterator it = listFindAll.iterator();
                while (it.hasNext()) {
                    deleteReserveMatch(((ReserveMatch) it.next()).getGameId());
                }
            }
            return true;
        } catch (DbException e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean findReserveMatch(String str) {
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return false;
        }
        try {
            return ((ReserveMatch) dbManager.selector(ReserveMatch.class).where("gid", "=", str).findFirst()) != null;
        } catch (DbException e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean insert(ReservationList reservationList) {
        if (this.db == null || reservationList == null || reservationList.getContent() == null) {
            return false;
        }
        try {
            this.db.saveOrUpdate(reservationList);
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean insertReserveMatch(ReserveMatch reserveMatch) {
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return false;
        }
        try {
            dbManager.save(reserveMatch.getHomeTeam());
            this.db.save(reserveMatch.getVisitTeam());
            ArrayList<ReserveChannel> channels = reserveMatch.getChannels();
            if (channels != null && channels.size() > 0) {
                Iterator<ReserveChannel> it = channels.iterator();
                while (it.hasNext()) {
                    this.db.save(it.next());
                }
            }
            this.db.save(reserveMatch);
            return true;
        } catch (DbException e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public ArrayList<ReservationList> queryAll() {
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return null;
        }
        try {
            return (ArrayList) dbManager.selector(ReservationList.class).findAll();
        } catch (DbException e8) {
            e8.printStackTrace();
            return null;
        }
    }

    public ArrayList<ReservationList> queryByDate(String str) {
        ArrayList<ReservationList> arrayList = new ArrayList<>();
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return arrayList;
        }
        try {
            List listFindAll = dbManager.selector(ReservationList.class).where("date", "in", new String[]{str}).orderBy("startTime", false).findAll();
            if (listFindAll != null && listFindAll.size() > 0) {
                arrayList.addAll(listFindAll);
            }
        } catch (DbException e8) {
            e8.printStackTrace();
        }
        return arrayList;
    }

    public boolean queryById(String str, String str2, String str3, String str4) {
        List listFindAll;
        if (this.db == null) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            listFindAll = null;
        } else {
            try {
                listFindAll = this.db.selector(ReservationList.class).where(WhereBuilder.b("channelCode", "in", new String[]{str}).and("date", "in", new String[]{str4}).and("time", "in", new String[]{str3}).and("content", "in", new String[]{str2})).findAll();
            } catch (Exception e8) {
                e8.printStackTrace();
                listFindAll = null;
            }
        }
        return listFindAll != null && listFindAll.size() > 0;
    }

    public List<ReserveMatch> queryReserveMatchRecently(String str) {
        DbManager dbManager = this.db;
        if (dbManager == null) {
            return null;
        }
        try {
            List<ReserveMatch> listFindAll = dbManager.selector(ReserveMatch.class).where("game_time", ">=", str).orderBy("game_time", false).findAll();
            if (listFindAll != null && listFindAll.size() > 0) {
                for (ReserveMatch reserveMatch : listFindAll) {
                    List listFindAll2 = this.db.selector(ReserveTeam.class).where("gid", "=", reserveMatch.getGameId()).findAll();
                    if (listFindAll2 != null && listFindAll2.size() >= 2) {
                        reserveMatch.setHomeTeam((ReserveTeam) listFindAll2.get(0));
                        reserveMatch.setVisitTeam((ReserveTeam) listFindAll2.get(1));
                        List listFindAll3 = this.db.selector(ReserveChannel.class).where("gid", "=", reserveMatch.getGameId()).findAll();
                        if (listFindAll3 != null && listFindAll3.size() > 0) {
                            reserveMatch.setChannels((ArrayList) listFindAll3);
                        }
                    }
                    return null;
                }
                return listFindAll;
            }
            return null;
        } catch (DbException e8) {
            e8.printStackTrace();
            return null;
        }
    }

    public ArrayList<ReservationList> queryReserveNotifyList(String str, String str2) {
        if (this.db == null) {
            return null;
        }
        ArrayList<ReservationList> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                List listFindAll = this.db.selector(ReservationList.class).where("startTime", ">=", str2).and(WhereBuilder.b("isNotified", "=", null).or("isNotified", "=", "0")).and("date", "=", str).or("date", ">", str).orderBy("date", false).orderBy("startTime", false).findAll();
                if (listFindAll != null && listFindAll.size() > 0) {
                    arrayList.addAll(listFindAll);
                }
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
        return arrayList;
    }

    public ArrayList<ReservationList> queryStartTime(String str, String str2) {
        if (this.db == null) {
            return null;
        }
        ArrayList<ReservationList> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            try {
                List listFindAll = this.db.selector(ReservationList.class).where("startTime", "in", new String[]{str}).and("date", "in", new String[]{str2}).findAll();
                if (listFindAll != null && listFindAll.size() > 0) {
                    arrayList.addAll(listFindAll);
                }
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
        return arrayList;
    }

    public boolean updateItemByDCT(String str, String str2, String str3, String str4, int i) {
        if (this.db == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        try {
            this.db.update(ReservationList.class, WhereBuilder.b("channelCode", "in", new String[]{str}).and("date", "in", new String[]{str2}).and("content", "in", new String[]{str3}).and("time", "in", new String[]{str4}), new KeyValue("isRestore", String.valueOf(i)));
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public boolean updateNotifyByDCT(String str, String str2, String str3, String str4, int i) {
        if (this.db == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        try {
            this.db.update(ReservationList.class, WhereBuilder.b("channelCode", "in", new String[]{str}).and("date", "in", new String[]{str2}).and("content", "in", new String[]{str3}).and("time", "in", new String[]{str4}), new KeyValue("isNotified", Integer.valueOf(i)));
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    private LiveReserveDao() {
    }
}
