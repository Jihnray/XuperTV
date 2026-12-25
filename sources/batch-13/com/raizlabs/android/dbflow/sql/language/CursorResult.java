package com.raizlabs.android.dbflow.sql.language;

import android.database.Cursor;
import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.list.FlowCursorIterator;
import com.raizlabs.android.dbflow.list.IFlowCursorIterator;
import com.raizlabs.android.dbflow.structure.InstanceAdapter;
import com.raizlabs.android.dbflow.structure.database.FlowCursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class CursorResult<TModel> implements IFlowCursorIterator<TModel> {
    private FlowCursor cursor;
    private final InstanceAdapter<TModel> retrievalAdapter;

    @Override // com.raizlabs.android.dbflow.list.IFlowCursorIterator
    public FlowCursorIterator<TModel> iterator() {
        return new FlowCursorIterator<>(this);
    }

    @Override // com.raizlabs.android.dbflow.list.IFlowCursorIterator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        FlowCursor flowCursor = this.cursor;
        if (flowCursor != null) {
            flowCursor.close();
        }
    }

    @Override // com.raizlabs.android.dbflow.list.IFlowCursorIterator
    public Cursor cursor() {
        return this.cursor;
    }

    @Override // com.raizlabs.android.dbflow.list.IFlowCursorIterator
    public long getCount() {
        FlowCursor flowCursor = this.cursor;
        if (flowCursor == null) {
            return 0L;
        }
        return flowCursor.getCount();
    }

    @Override // com.raizlabs.android.dbflow.list.IFlowCursorIterator
    public TModel getItem(long j) {
        FlowCursor flowCursor = this.cursor;
        if (flowCursor == null || !flowCursor.moveToPosition((int) j)) {
            return null;
        }
        return (TModel) this.retrievalAdapter.getSingleModelLoader().convertToData(this.cursor, null, false);
    }

    @Override // com.raizlabs.android.dbflow.list.IFlowCursorIterator
    public FlowCursorIterator<TModel> iterator(int i, long j) {
        return new FlowCursorIterator<>(this, i, j);
    }

    public void swapCursor(FlowCursor flowCursor) {
        FlowCursor flowCursor2 = this.cursor;
        if (flowCursor2 != null && !flowCursor2.isClosed()) {
            this.cursor.close();
        }
        this.cursor = flowCursor;
    }

    public <TCustom> List<TCustom> toCustomList(Class<TCustom> cls) {
        return this.cursor != null ? FlowManager.getQueryModelAdapter(cls).getListModelLoader().convertToData(this.cursor, null) : new ArrayList();
    }

    public <TCustom> List<TCustom> toCustomListClose(Class<TCustom> cls) {
        List listLoad = this.cursor != null ? FlowManager.getQueryModelAdapter(cls).getListModelLoader().load(this.cursor) : new ArrayList();
        close();
        return listLoad;
    }

    public <TCustom> TCustom toCustomModel(Class<TCustom> cls) {
        if (this.cursor != null) {
            return (TCustom) FlowManager.getQueryModelAdapter(cls).getSingleModelLoader().convertToData(this.cursor, null);
        }
        return null;
    }

    public <TCustom> TCustom toCustomModelClose(Class<TCustom> cls) {
        TCustom tcustom = this.cursor != null ? (TCustom) FlowManager.getQueryModelAdapter(cls).getSingleModelLoader().load(this.cursor) : null;
        close();
        return tcustom;
    }

    public List<TModel> toList() {
        return this.cursor != null ? this.retrievalAdapter.getListModelLoader().convertToData(this.cursor, null) : new ArrayList();
    }

    public List<TModel> toListClose() {
        List listLoad = this.cursor != null ? this.retrievalAdapter.getListModelLoader().load(this.cursor) : new ArrayList();
        close();
        return listLoad;
    }

    public TModel toModel() {
        if (this.cursor != null) {
            return (TModel) this.retrievalAdapter.getSingleModelLoader().convertToData(this.cursor, null);
        }
        return null;
    }

    public TModel toModelClose() {
        TModel tmodel = this.cursor != null ? (TModel) this.retrievalAdapter.getSingleModelLoader().load(this.cursor) : null;
        close();
        return tmodel;
    }

    CursorResult(Class<TModel> cls, Cursor cursor) {
        if (cursor != null) {
            this.cursor = FlowCursor.from(cursor);
        }
        this.retrievalAdapter = FlowManager.getInstanceAdapter(cls);
    }
}
