package com.widget.recyclerView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MemoryRecyclerViewTV extends RecyclerViewTV {
    private AdapterDataObservable adapterDataObservable;
    public boolean isSelectedDefaultIndex;
    public int mDefaultIndex;
    public int mKeyDirection;
    public View mLastItemView;

    class AdapterDataObservable extends RecyclerView.j {
        AdapterDataObservable() {
        }

        public void onChanged() {
            super.onChanged();
            MemoryRecyclerViewTV.this.mLastItemView = null;
        }

        public void onItemRangeChanged(int i, int i2) {
            super.onItemRangeChanged(i, i2);
            MemoryRecyclerViewTV.this.mLastItemView = null;
        }
    }

    public MemoryRecyclerViewTV(Context context) {
        this(context, null);
    }

    public void clearFocusCache() {
        this.mLastItemView = null;
    }

    public void setDefaultIndex(int i) {
        this.isSelectedDefaultIndex = true;
        this.mDefaultIndex = i;
    }

    public MemoryRecyclerViewTV(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public boolean dispatchKeyDown(View view, int i, KeyEvent keyEvent) {
        if (i != this.mKeyDirection || !view.hasFocus() || hasFocus()) {
            return false;
        }
        View view2 = this.mLastItemView;
        if (view2 != null) {
            view2.requestFocus();
            return true;
        }
        if (!this.isSelectedDefaultIndex || getChildAt(this.mDefaultIndex) == null) {
            return false;
        }
        getChildAt(this.mDefaultIndex).requestFocus();
        return true;
    }

    @Override // com.widget.recyclerView.RecyclerViewTV, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        this.mLastItemView = view;
        super.requestChildFocus(view, view2);
    }

    public void setKeyDirection(int i) {
        this.mKeyDirection = i;
    }

    public MemoryRecyclerViewTV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mKeyDirection = 22;
        this.adapterDataObservable = new AdapterDataObservable();
    }

    @Override // com.widget.recyclerView.RecyclerViewTV, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getAdapter().unregisterAdapterDataObserver(this.adapterDataObservable);
        super.onDetachedFromWindow();
    }

    public void setAdapter(RecyclerView.h hVar) {
        super.setAdapter(hVar);
        hVar.registerAdapterDataObserver(this.adapterDataObservable);
    }
}
