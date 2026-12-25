package com.raizlabs.android.dbflow.structure.provider;

import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.sql.language.OperatorGroup;
import com.raizlabs.android.dbflow.structure.BaseModel;
import com.raizlabs.android.dbflow.structure.database.FlowCursor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class BaseSyncableProviderModel extends BaseModel implements ModelProvider {
    @Override // com.raizlabs.android.dbflow.structure.provider.ModelProvider
    public void load(OperatorGroup operatorGroup, String str, String... strArr) {
        FlowCursor flowCursorFrom = FlowCursor.from(ContentUtils.query(FlowManager.getContext().getContentResolver(), getQueryUri(), operatorGroup, str, strArr));
        if (flowCursorFrom == null || !flowCursorFrom.moveToFirst()) {
            return;
        }
        getModelAdapter().loadFromCursor(flowCursorFrom, this);
        flowCursorFrom.close();
    }

    @Override // com.raizlabs.android.dbflow.structure.BaseModel, com.raizlabs.android.dbflow.structure.Model
    public boolean delete() {
        if (super.delete() && ContentUtils.delete(getDeleteUri(), this) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.raizlabs.android.dbflow.structure.BaseModel, com.raizlabs.android.dbflow.structure.Model
    public long insert() {
        long jInsert = super.insert();
        ContentUtils.insert(getInsertUri(), this);
        return jInsert;
    }

    @Override // com.raizlabs.android.dbflow.structure.BaseModel, com.raizlabs.android.dbflow.structure.Model
    public boolean save() {
        if (exists()) {
            if (super.save() && ContentUtils.update(getUpdateUri(), this) > 0) {
                return true;
            }
            return false;
        }
        if (super.save() && ContentUtils.insert(getInsertUri(), this) != null) {
            return true;
        }
        return false;
    }

    @Override // com.raizlabs.android.dbflow.structure.BaseModel, com.raizlabs.android.dbflow.structure.Model
    public boolean update() {
        if (super.update() && ContentUtils.update(getUpdateUri(), this) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.raizlabs.android.dbflow.structure.BaseModel, com.raizlabs.android.dbflow.structure.ReadOnlyModel
    public void load() {
        load(getModelAdapter().getPrimaryConditionClause(this), "", new String[0]);
    }
}
