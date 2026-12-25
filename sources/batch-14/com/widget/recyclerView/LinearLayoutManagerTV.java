package com.widget.recyclerView;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class LinearLayoutManagerTV extends LinearLayoutManager {

    class TvLinearSmoothScroller extends g {
        public TvLinearSmoothScroller(Context context) {
            super(context);
        }

        public PointF computeScrollVectorForPosition(int i) {
            return LinearLayoutManagerTV.this.computeVectorForPosition(i);
        }

        protected void onStop() {
            super.onStop();
            View viewFindViewByPosition = findViewByPosition(getTargetPosition());
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.requestFocus();
            }
        }
    }

    public LinearLayoutManagerTV(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public LinearLayoutManagerTV(Context context, int i, boolean z) {
        super(context, i, z);
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i) {
        TvLinearSmoothScroller tvLinearSmoothScroller = new TvLinearSmoothScroller(recyclerView.getContext());
        tvLinearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(tvLinearSmoothScroller);
    }

    public LinearLayoutManagerTV(Context context) {
        super(context);
    }

    public PointF computeVectorForPosition(int i) {
        return super.computeScrollVectorForPosition(i);
    }

    public View onFocusSearchFailed(View view, int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        super.onFocusSearchFailed(view, i, wVar, b0Var);
        return null;
    }

    public void scrollToPosition(int i) {
        super.scrollToPosition(i);
    }
}
