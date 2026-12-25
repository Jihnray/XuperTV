package com.bigbee.db;

import android.content.ContentValues;
import com.raizlabs.android.dbflow.config.DatabaseDefinition;
import com.raizlabs.android.dbflow.sql.QueryBuilder;
import com.raizlabs.android.dbflow.sql.language.OperatorGroup;
import com.raizlabs.android.dbflow.sql.language.SQLOperator;
import com.raizlabs.android.dbflow.sql.language.SQLite;
import com.raizlabs.android.dbflow.sql.language.property.IProperty;
import com.raizlabs.android.dbflow.sql.language.property.Property;
import com.raizlabs.android.dbflow.sql.saveable.AutoIncrementModelSaver;
import com.raizlabs.android.dbflow.sql.saveable.ModelSaver;
import com.raizlabs.android.dbflow.structure.ModelAdapter;
import com.raizlabs.android.dbflow.structure.database.DatabaseStatement;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;
import com.raizlabs.android.dbflow.structure.database.FlowCursor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class EventDbModel_Table extends ModelAdapter<EventDbModel> {
    public static final IProperty[] ALL_COLUMN_PROPERTIES;
    public static final Property<String> appVer;
    public static final Property<String> cipherStr;
    public static final Property<String> commonStr;
    public static final Property<Long> endTime;
    public static final Property<String> eventId;
    public static final Property<Integer> id;
    public static final Property<Boolean> notIntactEvent;
    public static final Property<Boolean> reporting;
    public static final Property<String> reserveA;
    public static final Property<String> reserveB;
    public static final Property<Long> startTime;
    public static final Property<String> sysVer;

    public final String getAutoIncrementingColumnName() {
        return "id";
    }

    public final String getCompiledStatementQuery() {
        return "INSERT INTO `EventDbModel`(`id`,`appVer`,`sysVer`,`startTime`,`endTime`,`eventId`,`reporting`,`cipherStr`,`commonStr`,`notIntactEvent`,`reserveA`,`reserveB`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
    }

    public final String getCreationQuery() {
        return "CREATE TABLE IF NOT EXISTS `EventDbModel`(`id` INTEGER PRIMARY KEY AUTOINCREMENT, `appVer` TEXT, `sysVer` TEXT, `startTime` INTEGER, `endTime` INTEGER, `eventId` TEXT, `reporting` INTEGER, `cipherStr` TEXT, `commonStr` TEXT, `notIntactEvent` INTEGER, `reserveA` TEXT, `reserveB` TEXT)";
    }

    public final String getDeleteStatementQuery() {
        return "DELETE FROM `EventDbModel` WHERE `id`=?";
    }

    public final String getInsertStatementQuery() {
        return "INSERT INTO `EventDbModel`(`appVer`,`sysVer`,`startTime`,`endTime`,`eventId`,`reporting`,`cipherStr`,`commonStr`,`notIntactEvent`,`reserveA`,`reserveB`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    }

    public final String getTableName() {
        return "`EventDbModel`";
    }

    public final String getUpdateStatementQuery() {
        return "UPDATE `EventDbModel` SET `id`=?,`appVer`=?,`sysVer`=?,`startTime`=?,`endTime`=?,`eventId`=?,`reporting`=?,`cipherStr`=?,`commonStr`=?,`notIntactEvent`=?,`reserveA`=?,`reserveB`=? WHERE `id`=?";
    }

    static {
        Property<Integer> property = new Property<>(EventDbModel.class, "id");
        id = property;
        Property<String> property2 = new Property<>(EventDbModel.class, "appVer");
        appVer = property2;
        Property<String> property3 = new Property<>(EventDbModel.class, "sysVer");
        sysVer = property3;
        Property<Long> property4 = new Property<>(EventDbModel.class, "startTime");
        startTime = property4;
        Property<Long> property5 = new Property<>(EventDbModel.class, "endTime");
        endTime = property5;
        Property<String> property6 = new Property<>(EventDbModel.class, "eventId");
        eventId = property6;
        Property<Boolean> property7 = new Property<>(EventDbModel.class, "reporting");
        reporting = property7;
        Property<String> property8 = new Property<>(EventDbModel.class, "cipherStr");
        cipherStr = property8;
        Property<String> property9 = new Property<>(EventDbModel.class, "commonStr");
        commonStr = property9;
        Property<Boolean> property10 = new Property<>(EventDbModel.class, "notIntactEvent");
        notIntactEvent = property10;
        Property<String> property11 = new Property<>(EventDbModel.class, "reserveA");
        reserveA = property11;
        Property<String> property12 = new Property<>(EventDbModel.class, "reserveB");
        reserveB = property12;
        ALL_COLUMN_PROPERTIES = new IProperty[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12};
    }

    public final void bindToContentValues(ContentValues contentValues, EventDbModel eventDbModel) {
        contentValues.put("`id`", Integer.valueOf(eventDbModel.id));
        bindToInsertValues(contentValues, eventDbModel);
    }

    public final void bindToDeleteStatement(DatabaseStatement databaseStatement, EventDbModel eventDbModel) {
        databaseStatement.bindLong(1, eventDbModel.id);
    }

    public final void bindToInsertStatement(DatabaseStatement databaseStatement, EventDbModel eventDbModel, int i) {
        databaseStatement.bindStringOrNull(i + 1, eventDbModel.appVer);
        databaseStatement.bindStringOrNull(i + 2, eventDbModel.sysVer);
        databaseStatement.bindLong(i + 3, eventDbModel.startTime);
        databaseStatement.bindLong(i + 4, eventDbModel.endTime);
        databaseStatement.bindStringOrNull(i + 5, eventDbModel.eventId);
        databaseStatement.bindLong(i + 6, eventDbModel.reporting ? 1L : 0L);
        databaseStatement.bindStringOrNull(i + 7, eventDbModel.cipherStr);
        databaseStatement.bindStringOrNull(i + 8, eventDbModel.commonStr);
        databaseStatement.bindLong(i + 9, eventDbModel.notIntactEvent ? 1L : 0L);
        databaseStatement.bindStringOrNull(i + 10, eventDbModel.reserveA);
        databaseStatement.bindStringOrNull(i + 11, eventDbModel.reserveB);
    }

    public final void bindToInsertValues(ContentValues contentValues, EventDbModel eventDbModel) {
        contentValues.put("`appVer`", eventDbModel.appVer);
        contentValues.put("`sysVer`", eventDbModel.sysVer);
        contentValues.put("`startTime`", Long.valueOf(eventDbModel.startTime));
        contentValues.put("`endTime`", Long.valueOf(eventDbModel.endTime));
        contentValues.put("`eventId`", eventDbModel.eventId);
        contentValues.put("`reporting`", Integer.valueOf(eventDbModel.reporting ? 1 : 0));
        contentValues.put("`cipherStr`", eventDbModel.cipherStr);
        contentValues.put("`commonStr`", eventDbModel.commonStr);
        contentValues.put("`notIntactEvent`", Integer.valueOf(eventDbModel.notIntactEvent ? 1 : 0));
        contentValues.put("`reserveA`", eventDbModel.reserveA);
        contentValues.put("`reserveB`", eventDbModel.reserveB);
    }

    public final void bindToStatement(DatabaseStatement databaseStatement, EventDbModel eventDbModel) {
        databaseStatement.bindLong(1, eventDbModel.id);
        bindToInsertStatement(databaseStatement, eventDbModel, 1);
    }

    public final void bindToUpdateStatement(DatabaseStatement databaseStatement, EventDbModel eventDbModel) {
        databaseStatement.bindLong(1, eventDbModel.id);
        databaseStatement.bindStringOrNull(2, eventDbModel.appVer);
        databaseStatement.bindStringOrNull(3, eventDbModel.sysVer);
        databaseStatement.bindLong(4, eventDbModel.startTime);
        databaseStatement.bindLong(5, eventDbModel.endTime);
        databaseStatement.bindStringOrNull(6, eventDbModel.eventId);
        databaseStatement.bindLong(7, eventDbModel.reporting ? 1L : 0L);
        databaseStatement.bindStringOrNull(8, eventDbModel.cipherStr);
        databaseStatement.bindStringOrNull(9, eventDbModel.commonStr);
        databaseStatement.bindLong(10, eventDbModel.notIntactEvent ? 1L : 0L);
        databaseStatement.bindStringOrNull(11, eventDbModel.reserveA);
        databaseStatement.bindStringOrNull(12, eventDbModel.reserveB);
        databaseStatement.bindLong(13, eventDbModel.id);
    }

    public final ModelSaver<EventDbModel> createSingleModelSaver() {
        return new AutoIncrementModelSaver();
    }

    public final boolean exists(EventDbModel eventDbModel, DatabaseWrapper databaseWrapper) {
        return eventDbModel.id > 0 && SQLite.selectCountOf(new IProperty[0]).from(EventDbModel.class).where(new SQLOperator[]{getPrimaryConditionClause(eventDbModel)}).hasData(databaseWrapper);
    }

    public final IProperty[] getAllColumnProperties() {
        return ALL_COLUMN_PROPERTIES;
    }

    public final Number getAutoIncrementingId(EventDbModel eventDbModel) {
        return Integer.valueOf(eventDbModel.id);
    }

    public final Class<EventDbModel> getModelClass() {
        return EventDbModel.class;
    }

    public final OperatorGroup getPrimaryConditionClause(EventDbModel eventDbModel) {
        OperatorGroup operatorGroupClause = OperatorGroup.clause();
        operatorGroupClause.and(id.eq(Integer.valueOf(eventDbModel.id)));
        return operatorGroupClause;
    }

    public final void loadFromCursor(FlowCursor flowCursor, EventDbModel eventDbModel) {
        eventDbModel.id = flowCursor.getIntOrDefault("id");
        eventDbModel.appVer = flowCursor.getStringOrDefault("appVer");
        eventDbModel.sysVer = flowCursor.getStringOrDefault("sysVer");
        eventDbModel.startTime = flowCursor.getLongOrDefault("startTime");
        eventDbModel.endTime = flowCursor.getLongOrDefault("endTime");
        eventDbModel.eventId = flowCursor.getStringOrDefault("eventId");
        int columnIndex = flowCursor.getColumnIndex("reporting");
        if (columnIndex == -1 || flowCursor.isNull(columnIndex)) {
            eventDbModel.reporting = false;
        } else {
            eventDbModel.reporting = flowCursor.getBoolean(columnIndex);
        }
        eventDbModel.cipherStr = flowCursor.getStringOrDefault("cipherStr");
        eventDbModel.commonStr = flowCursor.getStringOrDefault("commonStr");
        int columnIndex2 = flowCursor.getColumnIndex("notIntactEvent");
        if (columnIndex2 == -1 || flowCursor.isNull(columnIndex2)) {
            eventDbModel.notIntactEvent = false;
        } else {
            eventDbModel.notIntactEvent = flowCursor.getBoolean(columnIndex2);
        }
        eventDbModel.reserveA = flowCursor.getStringOrDefault("reserveA");
        eventDbModel.reserveB = flowCursor.getStringOrDefault("reserveB");
    }

    /* JADX INFO: renamed from: newInstance, reason: from bridge method before code generation */
    public final EventDbModel m0newInstance() {
        return new EventDbModel();
    }

    public final void updateAutoIncrement(EventDbModel eventDbModel, Number number) {
        eventDbModel.id = number.intValue();
    }

    public EventDbModel_Table(DatabaseDefinition databaseDefinition) {
        super(databaseDefinition);
    }

    public final Property getProperty(String str) {
        String strQuoteIfNeeded = QueryBuilder.quoteIfNeeded(str);
        strQuoteIfNeeded.hashCode();
        switch (strQuoteIfNeeded) {
            case "`sysVer`":
                return sysVer;
            case "`eventId`":
                return eventId;
            case "`cipherStr`":
                return cipherStr;
            case "`appVer`":
                return appVer;
            case "`notIntactEvent`":
                return notIntactEvent;
            case "`endTime`":
                return endTime;
            case "`id`":
                return id;
            case "`reserveA`":
                return reserveA;
            case "`reserveB`":
                return reserveB;
            case "`commonStr`":
                return commonStr;
            case "`reporting`":
                return reporting;
            case "`startTime`":
                return startTime;
            default:
                throw new IllegalArgumentException("Invalid column name passed. Ensure you are calling the correct table's column");
        }
    }
}
