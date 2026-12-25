package com.bigbee.db;

import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.text.TextUtils;
import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.sql.language.BaseModelQueriable;
import com.raizlabs.android.dbflow.sql.language.Delete;
import com.raizlabs.android.dbflow.sql.language.From;
import com.raizlabs.android.dbflow.sql.language.NameAlias;
import com.raizlabs.android.dbflow.sql.language.SQLOperator;
import com.raizlabs.android.dbflow.sql.language.SQLite;
import com.raizlabs.android.dbflow.sql.language.property.IProperty;
import com.raizlabs.android.dbflow.sql.language.property.Property;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;
import com.raizlabs.android.dbflow.structure.database.OpenHelper;
import com.raizlabs.android.dbflow.structure.database.transaction.ITransaction;
import com.raizlabs.android.dbflow.structure.database.transaction.ProcessModelTransaction;
import com.raizlabs.android.dbflow.structure.database.transaction.Transaction;
import g1.b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class DbOperations {
    private final int MAX_COUNT = 10000;
    private final int LIMIT_COUNT = 1000;
    private final String TAG = DbOperations.class.getSimpleName();
    private boolean mFixDatabaseCode14 = false;

    public void clearAll() {
        synchronized (this) {
            fixDatabaseCode14();
            SQLite.delete(EventDbModel.class).execute();
        }
    }

    public void deleteEvent(long j, String str) {
        synchronized (this) {
            fixDatabaseCode14();
            SQLite.delete(EventDbModel.class).where(new SQLOperator[]{EventDbModel_Table.eventId.eq(str), EventDbModel_Table.startTime.eq(Long.valueOf(j))}).execute();
        }
    }

    public void deleteLimitNum() {
        synchronized (this) {
            fixDatabaseCode14();
            b.a(this.TAG, "deleteLimitNum,start");
            FlowManager.getDatabase(BBDatabase.class).beginTransactionAsync(new ITransaction() { // from class: com.bigbee.db.DbOperations.3
                public void execute(DatabaseWrapper databaseWrapper) {
                    From from = SQLite.delete().from(EventDbModel.class);
                    Property<Integer> property = EventDbModel_Table.id;
                    from.where(new SQLOperator[]{property.in(SQLite.select(new IProperty[]{property}).from(EventDbModel.class).orderBy(EventDbModel_Table.startTime.asc()).limit(1000), new BaseModelQueriable[0])}).execute(databaseWrapper);
                }
            }).success(new Transaction.Success() { // from class: com.bigbee.db.DbOperations.2
                public void onSuccess(Transaction transaction) {
                }
            }).error(new Transaction.Error() { // from class: com.bigbee.db.DbOperations.1
                public void onError(Transaction transaction, Throwable th) {
                }
            }).build().execute();
            b.a(this.TAG, "deleteLimitNum,end");
        }
    }

    public void deleteNum() {
        long jCount;
        synchronized (this) {
            fixDatabaseCode14();
            try {
                jCount = SQLite.selectCountOf(new IProperty[0]).from(EventDbModel.class).count();
            } catch (Exception e) {
                e.printStackTrace();
                jCount = 0;
            }
        }
        if (jCount >= 10000) {
            deleteLimitNum();
        }
    }

    public void deleteTable() {
        synchronized (this) {
            fixDatabaseCode14();
            Delete.table(EventDbModel.class, new SQLOperator[0]);
        }
    }

    public void insertAppEvent(String str, long j, long j2) {
        synchronized (this) {
            fixDatabaseCode14();
            SQLite.insert(EventDbModel.class).columns(new IProperty[]{EventDbModel_Table.eventId, EventDbModel_Table.startTime, EventDbModel_Table.endTime}).values(new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).execute();
        }
    }

    public List<EventDbModel> queryAllList(boolean z) {
        List<EventDbModel> listQueryList;
        synchronized (this) {
            try {
                try {
                    fixDatabaseCode14();
                    From from = SQLite.select(new IProperty[0]).from(EventDbModel.class);
                    From fromWhere = from;
                    if (!z) {
                        fromWhere = from.where(new SQLOperator[]{EventDbModel_Table.reporting.eq(Boolean.FALSE)});
                    }
                    listQueryList = fromWhere.orderBy(NameAlias.of("startTime"), true).limit(1000).queryList();
                } catch (Exception e) {
                    e.printStackTrace();
                    return new ArrayList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listQueryList;
    }

    public long queryAllSize() {
        long jCount;
        synchronized (this) {
            try {
                try {
                    fixDatabaseCode14();
                    jCount = SQLite.select(new IProperty[0]).from(EventDbModel.class).count();
                } catch (Exception e) {
                    e.printStackTrace();
                    return 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jCount;
    }

    public long queryAllSizeIntactEvent() {
        long jCount;
        synchronized (this) {
            try {
                try {
                    fixDatabaseCode14();
                    From from = SQLite.select(new IProperty[0]).from(EventDbModel.class);
                    Property<Boolean> property = EventDbModel_Table.notIntactEvent;
                    Boolean bool = Boolean.FALSE;
                    jCount = from.where(new SQLOperator[]{property.eq(bool), EventDbModel_Table.reporting.eq(bool)}).count();
                } catch (Exception e) {
                    e.printStackTrace();
                    return 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jCount;
    }

    public List<EventDbModel> queryByEventId(String str) {
        List<EventDbModel> listQueryList;
        synchronized (this) {
            try {
                try {
                    fixDatabaseCode14();
                    listQueryList = SQLite.select(new IProperty[0]).from(EventDbModel.class).where(new SQLOperator[]{EventDbModel_Table.eventId.eq(str)}).orderBy(NameAlias.of("startTime"), true).queryList();
                } catch (Exception e) {
                    e.printStackTrace();
                    return new ArrayList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listQueryList;
    }

    public EventDbModel queryByEventIdAndTime(String str, long j) {
        EventDbModel eventDbModel;
        synchronized (this) {
            try {
                try {
                    fixDatabaseCode14();
                    eventDbModel = (EventDbModel) SQLite.select(new IProperty[0]).from(EventDbModel.class).where(new SQLOperator[]{EventDbModel_Table.eventId.eq(str), EventDbModel_Table.startTime.eq(Long.valueOf(j))}).querySingle();
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eventDbModel;
    }

    public List<EventDbModel> queryLimitNum(boolean z) {
        List<EventDbModel> listQueryList;
        synchronized (this) {
            try {
                try {
                    fixDatabaseCode14();
                    From from = SQLite.select(new IProperty[0]).from(EventDbModel.class);
                    listQueryList = (z ? from.where(new SQLOperator[]{EventDbModel_Table.notIntactEvent.notEq(Boolean.TRUE)}) : from.where(new SQLOperator[]{EventDbModel_Table.notIntactEvent.notEq(Boolean.TRUE), EventDbModel_Table.reporting.eq(Boolean.FALSE)})).limit(1000).orderBy(NameAlias.of("startTime"), true).queryList();
                } catch (Exception e) {
                    e.printStackTrace();
                    return new ArrayList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listQueryList;
    }

    public long queryListSize() {
        synchronized (this) {
            fixDatabaseCode14();
            try {
                From from = SQLite.select(new IProperty[0]).from(EventDbModel.class);
                Property<Boolean> property = EventDbModel_Table.notIntactEvent;
                Boolean bool = Boolean.FALSE;
                from.where(new SQLOperator[]{property.eq(bool), EventDbModel_Table.reporting.eq(bool)}).queryList();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    public boolean saveEvent(EventDbModel eventDbModel) {
        boolean zSave;
        synchronized (this) {
            fixDatabaseCode14();
            try {
                zSave = eventDbModel.save();
            } catch (Exception e) {
                e.printStackTrace();
                zSave = false;
            }
        }
        return zSave;
    }

    public void updateAllReportingStatus(boolean z) {
        synchronized (this) {
            fixDatabaseCode14();
            try {
                SQLite.update(EventDbModel.class).set(new SQLOperator[]{EventDbModel_Table.reporting.is(Boolean.valueOf(z))}).execute();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void updateEvent(EventDbModel eventDbModel) {
        if (eventDbModel == null || eventDbModel.startTime <= 0) {
            return;
        }
        synchronized (this) {
            fixDatabaseCode14();
        }
        try {
            EventDbModel eventDbModelQueryByEventIdAndTime = queryByEventIdAndTime(eventDbModel.eventId, eventDbModel.startTime);
            long j = eventDbModel.endTime;
            if (j != 0) {
                long j2 = eventDbModel.startTime;
                if (j2 > j) {
                    eventDbModel.endTime = j2 + 1;
                }
            }
            if (eventDbModelQueryByEventIdAndTime == null) {
                saveEvent(eventDbModel);
                return;
            }
            eventDbModelQueryByEventIdAndTime.endTime = eventDbModel.endTime;
            eventDbModelQueryByEventIdAndTime.cipherStr = eventDbModel.cipherStr;
            eventDbModelQueryByEventIdAndTime.commonStr = eventDbModel.commonStr;
            eventDbModelQueryByEventIdAndTime.notIntactEvent = eventDbModel.notIntactEvent;
            eventDbModelQueryByEventIdAndTime.reserveA = eventDbModel.reserveA;
            eventDbModelQueryByEventIdAndTime.reserveB = eventDbModel.reserveB;
            synchronized (this) {
                try {
                    eventDbModelQueryByEventIdAndTime.update();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void fixDatabaseCode14() {
        if (this.mFixDatabaseCode14) {
            return;
        }
        try {
            OpenHelper helper = FlowManager.getDatabase(BBDatabase.class).getHelper();
            String str = Build.MODEL;
            if (TextUtils.equals(str, "HTV BOX HTV3")) {
                if (helper instanceof SQLiteOpenHelper) {
                    ((SQLiteOpenHelper) helper).setWriteAheadLoggingEnabled(false);
                }
                this.mFixDatabaseCode14 = true;
                return;
            }
            if (!TextUtils.equals(str, "Htv-6H")) {
                this.mFixDatabaseCode14 = true;
                return;
            }
            if (helper instanceof SQLiteOpenHelper) {
                ((SQLiteOpenHelper) helper).setWriteAheadLoggingEnabled(false);
            }
            File databasePath = FlowManager.getContext().getDatabasePath("BBDatabase.db");
            if (!databasePath.exists()) {
                databasePath.getParentFile().mkdirs();
            }
            String str2 = databasePath.getParentFile().getAbsolutePath() + File.separator + "tmp";
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            helper.getDatabase().execSQL("PRAGMA temp_store_directory = '" + str2 + "'");
            this.mFixDatabaseCode14 = true;
        } catch (Exception e) {
            this.mFixDatabaseCode14 = true;
            e.printStackTrace();
        }
    }

    public void deleteListEvent(List<EventDbModel> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        b.a(this.TAG, "deleteListEvent,start");
        synchronized (this) {
            try {
                fixDatabaseCode14();
                FlowManager.getDatabase(BBDatabase.class).executeTransaction(new ProcessModelTransaction.Builder(new ProcessModelTransaction.ProcessModel<EventDbModel>() { // from class: com.bigbee.db.DbOperations.5
                    public void processModel(EventDbModel eventDbModel, DatabaseWrapper databaseWrapper) {
                        if (eventDbModel != null) {
                            eventDbModel.delete();
                        }
                    }
                }).addAll(list).build());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void insertAll(List<EventDbModel> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        synchronized (this) {
            try {
                fixDatabaseCode14();
                FlowManager.getDatabase(BBDatabase.class).executeTransaction(new ProcessModelTransaction.Builder(new ProcessModelTransaction.ProcessModel<EventDbModel>() { // from class: com.bigbee.db.DbOperations.4
                    public void processModel(EventDbModel eventDbModel, DatabaseWrapper databaseWrapper) {
                        if (eventDbModel == null || eventDbModel.startTime <= 0) {
                            return;
                        }
                        try {
                            eventDbModel.save();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }).addAll(list).build());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void updateAllEvent(List<EventDbModel> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (this) {
            try {
                fixDatabaseCode14();
                FlowManager.getDatabase(BBDatabase.class).executeTransaction(new ProcessModelTransaction.Builder(new ProcessModelTransaction.ProcessModel<EventDbModel>() { // from class: com.bigbee.db.DbOperations.7
                    public void processModel(EventDbModel eventDbModel, DatabaseWrapper databaseWrapper) {
                        EventDbModel eventDbModelQueryByEventIdAndTime;
                        if (eventDbModel != null) {
                            long j = eventDbModel.startTime;
                            if (j > 0) {
                                long j2 = eventDbModel.endTime;
                                if (j2 != 0 && j > j2) {
                                    eventDbModel.endTime = 1 + j;
                                }
                                try {
                                    eventDbModelQueryByEventIdAndTime = DbOperations.this.queryByEventIdAndTime(eventDbModel.eventId, j);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    eventDbModelQueryByEventIdAndTime = null;
                                }
                                if (eventDbModelQueryByEventIdAndTime == null) {
                                    try {
                                        eventDbModel.save();
                                        return;
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                        return;
                                    }
                                }
                                eventDbModelQueryByEventIdAndTime.endTime = eventDbModel.endTime;
                                eventDbModelQueryByEventIdAndTime.cipherStr = eventDbModel.cipherStr;
                                eventDbModelQueryByEventIdAndTime.commonStr = eventDbModel.commonStr;
                                eventDbModelQueryByEventIdAndTime.notIntactEvent = eventDbModel.notIntactEvent;
                                eventDbModelQueryByEventIdAndTime.reserveA = eventDbModel.reserveA;
                                eventDbModelQueryByEventIdAndTime.reserveB = eventDbModel.reserveB;
                                try {
                                    eventDbModelQueryByEventIdAndTime.update();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    }
                }).addAll(list).build());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void updateReportingStatus(List<EventDbModel> list, final boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (this) {
            try {
                fixDatabaseCode14();
                FlowManager.getDatabase(BBDatabase.class).executeTransaction(new ProcessModelTransaction.Builder(new ProcessModelTransaction.ProcessModel<EventDbModel>() { // from class: com.bigbee.db.DbOperations.6
                    public void processModel(EventDbModel eventDbModel, DatabaseWrapper databaseWrapper) {
                        if (eventDbModel != null) {
                            eventDbModel.reporting = z;
                            try {
                                eventDbModel.update();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }).addAll(list).build());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void deleteEvent(EventDbModel eventDbModel) {
        if (eventDbModel != null) {
            synchronized (this) {
                fixDatabaseCode14();
                eventDbModel.delete();
            }
        }
    }

    public void updateEvent(String str, long j, long j2) {
        synchronized (this) {
            fixDatabaseCode14();
            SQLite.update(EventDbModel.class).set(new SQLOperator[]{EventDbModel_Table.endTime.is(Long.valueOf(j))}).where(new SQLOperator[]{EventDbModel_Table.eventId.is(str), EventDbModel_Table.startTime.is(Long.valueOf(j2))}).execute();
        }
    }
}
