package com.module.db;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import org.xutils.DbManager;
import org.xutils.common.util.KeyValue;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;
import org.xutils.x;
import td.f;
import td.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UmengPushDao {
    private final String TAG = "UmengPushDao";
    private final String MESSAGE_DB_NAME = "user_message.db";
    private final f db$delegate = g.a(new UmengPushDao$db$2(this));

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDbManager$lambda$0(DbManager dbManager, int i, int i2) {
    }

    public final int queryMessageTotal() {
        try {
            List listFindAll = getDb().findAll(UmengPush.class);
            if (listFindAll != null) {
                return listFindAll.size();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public final int queryMessageUnReadSize() {
        try {
            List listFindAll = getDb().selector(UmengPush.class).where("status", "=", "0").findAll();
            if (listFindAll != null) {
                return listFindAll.size();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private final DbManager getDb() {
        return (DbManager) this.db$delegate.getValue();
    }

    public static /* synthetic */ void updateMessageStatusByMsgId$default(UmengPushDao umengPushDao, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = UmengPush.ALREADY_READ;
            k.e(str2, "ALREADY_READ");
        }
        umengPushDao.updateMessageStatusByMsgId(str, str2);
    }

    public final void addMessage(UmengPush umengPush) {
        k.f(umengPush, "message");
        try {
            getDb().saveOrUpdate(umengPush);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final void addOrUpdateUpgradeMessage(UmengPush umengPush) {
        k.f(umengPush, "message");
        try {
            String msgId = umengPush.getMsgId();
            k.e(msgId, "message.msgId");
            if (queryMessageByMsgId(msgId) == null) {
                getDb().save(umengPush);
            } else {
                getDb().update(UmengPush.class, WhereBuilder.b("msgId", "=", umengPush.getMsgId()), new KeyValue[]{new KeyValue("messageTime", umengPush.getMessageTime()), new KeyValue("status", umengPush.getStatus()), new KeyValue("text", umengPush.getText())});
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final void deleteMessage(UmengPush umengPush) {
        k.f(umengPush, "message");
        try {
            getDb().delete(umengPush);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final void deleteMessageByMsgId(String str) {
        k.f(str, "msgId");
        try {
            getDb().delete(UmengPush.class, WhereBuilder.b("msgId", "=", str));
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final DbManager getDbManager(String str) {
        k.f(str, "dbName");
        DbManager db = x.getDb(new DbManager.DaoConfig().setDbName(str).setDbVersion(1).setDbUpgradeListener(new DbManager.DbUpgradeListener() { // from class: com.module.db.a
            public final void onUpgrade(DbManager dbManager, int i, int i2) {
                UmengPushDao.getDbManager$lambda$0(dbManager, i, i2);
            }
        }));
        k.e(db, "getDb(daoConfig)");
        return db;
    }

    public final UmengPush queryMessageByMsgId(String str) {
        k.f(str, "msgId");
        try {
            return (UmengPush) getDb().selector(UmengPush.class).where("msgId", "=", str).findFirst();
        } catch (DbException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void updateMessageStatusByMsgId(String str, String str2) {
        k.f(str, "msgId");
        k.f(str2, "status");
        try {
            getDb().update(UmengPush.class, WhereBuilder.b("msgId", "=", str), new KeyValue[]{new KeyValue("status", str2)});
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final void deleteAllMessage() {
        try {
            getDb().delete(UmengPush.class);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final List<UmengPush> queryAllMessage() {
        List<UmengPush> listFindAll;
        try {
            listFindAll = getDb().selector(UmengPush.class).orderBy("messageTime", true).findAll();
        } catch (Exception e) {
            e.printStackTrace();
            listFindAll = null;
        }
        if (listFindAll == null) {
            return new ArrayList();
        }
        return listFindAll;
    }
}
