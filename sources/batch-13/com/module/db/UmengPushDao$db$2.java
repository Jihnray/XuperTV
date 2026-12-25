package com.module.db;

import kotlin.jvm.internal.l;
import org.xutils.DbManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class UmengPushDao$db$2 extends l implements ee.a<DbManager> {
    final /* synthetic */ UmengPushDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UmengPushDao$db$2(UmengPushDao umengPushDao) {
        super(0);
        this.this$0 = umengPushDao;
    }

    public final DbManager invoke() {
        UmengPushDao umengPushDao = this.this$0;
        return umengPushDao.getDbManager(umengPushDao.MESSAGE_DB_NAME);
    }
}
