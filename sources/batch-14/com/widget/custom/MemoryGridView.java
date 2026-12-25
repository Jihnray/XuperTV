package com.widget.custom;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MemoryGridView extends GridView {
    private boolean isMemoryFocus;
    private int lastSelectPosition;
    private View lastSelectView;

    public MemoryGridView(Context context) {
        super(context);
        this.isMemoryFocus = true;
        this.lastSelectPosition = -1;
        this.lastSelectView = null;
    }

    public int getLastSelectItemPosition() {
        return this.lastSelectPosition;
    }

    public View getLastSelectView() {
        return this.lastSelectView;
    }

    public void setIsMemoryFocus(boolean z) {
        this.isMemoryFocus = z;
    }

    public void setLastSelectItemPosition(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.lastSelectPosition = i;
    }

    public void setLastSelectView(View view) {
        this.lastSelectView = view;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        this.lastSelectPosition = getSelectedItemPosition();
        this.lastSelectView = getSelectedView();
        super.onFocusChanged(z, i, rect);
        if (this.lastSelectView == null || this.lastSelectPosition == -1) {
            this.lastSelectPosition = getSelectedItemPosition();
            this.lastSelectView = getSelectedView();
        }
        if (this.isMemoryFocus && z) {
            setSelection(this.lastSelectPosition);
            if (getOnItemSelectedListener() != null) {
                getOnItemSelectedListener().onItemSelected(this, this.lastSelectView, this.lastSelectPosition, getSelectedItemId());
            }
        }
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
    }

    public MemoryGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isMemoryFocus = true;
        this.lastSelectPosition = -1;
        this.lastSelectView = null;
    }

    public MemoryGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isMemoryFocus = true;
        this.lastSelectPosition = -1;
        this.lastSelectView = null;
    }
}
