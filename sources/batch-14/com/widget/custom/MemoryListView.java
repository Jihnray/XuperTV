package com.widget.custom;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.widget.custom.adapter.BaseAdapterImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MemoryListView extends ListView {
    private int forceToSelectPosition;
    private int ignoreDirection;
    private int selectPosition;

    public MemoryListView(Context context) {
        super(context);
        this.selectPosition = -1;
        this.forceToSelectPosition = -1;
        this.ignoreDirection = -1;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        super.setAdapter(listAdapter);
    }

    public void setForceSelectWhenGetFocus(int i, int i2) {
        this.forceToSelectPosition = i;
        this.ignoreDirection = i2;
    }

    @Override // android.widget.ListView, android.widget.AdapterView
    public void setSelection(int i) {
        this.selectPosition = i;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        int y;
        int selectedItemPosition = getSelectedItemPosition();
        super.onFocusChanged(z, i, rect);
        if (!(getAdapter() instanceof BaseAdapterImpl)) {
            return;
        }
        View selectedView = getSelectedView();
        if (selectedView != null) {
            y = (int) selectedView.getY();
        } else {
            y = 0;
        }
        BaseAdapterImpl baseAdapterImpl = (BaseAdapterImpl) getAdapter();
        if (z) {
            int i2 = this.selectPosition;
            if (i2 >= 0) {
                setSelectionFromTop(i2, 0);
                baseAdapterImpl.setSecondPosition(-1);
                this.selectPosition = -1;
            } else {
                setSelectionFromTop(selectedItemPosition, y);
                baseAdapterImpl.setSecondPosition(-1);
            }
            int i3 = this.forceToSelectPosition;
            if (i3 != -1 && this.ignoreDirection != i) {
                if (i3 == selectedItemPosition) {
                    AdapterView.OnItemSelectedListener onItemSelectedListener = getOnItemSelectedListener();
                    int i4 = this.forceToSelectPosition;
                    onItemSelectedListener.onItemSelected(null, null, i4, i4);
                } else {
                    setSelectionTriggerItemSelect(i3);
                }
            }
            this.forceToSelectPosition = -1;
            return;
        }
        baseAdapterImpl.setSecondPosition(selectedItemPosition);
    }

    public void setSelectionTriggerItemSelect(int i) {
        super.setSelection(i);
    }

    public MemoryListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectPosition = -1;
        this.forceToSelectPosition = -1;
        this.ignoreDirection = -1;
    }

    public MemoryListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.selectPosition = -1;
        this.forceToSelectPosition = -1;
        this.ignoreDirection = -1;
    }
}
