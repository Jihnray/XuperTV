package com.widget.recyclerView;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class GridLayoutManagerTV extends GridLayoutManager {

    class GridLinearSmoothScroller extends g {
        protected int calculateTimeForScrolling(int i) {
            return 50;
        }

        public GridLinearSmoothScroller(Context context) {
            super(context);
        }

        public PointF computeScrollVectorForPosition(int i) {
            return GridLayoutManagerTV.this.computeVectorForPosition(i);
        }

        protected void onStop() {
            super.onStop();
            View viewFindViewByPosition = findViewByPosition(getTargetPosition());
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.requestFocus();
            }
        }
    }

    public GridLayoutManagerTV(Context context, int i) {
        super(context, i);
    }

    public GridLayoutManagerTV(Context context, int i, int i2, boolean z) {
        super(context, i, i2, z);
    }

    private void selectViewByPosition(final int i) {
        Observable.timer(200L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.widget.recyclerView.GridLayoutManagerTV.1
            public void accept(Long l) {
                View viewFindViewByPosition = GridLayoutManagerTV.this.findViewByPosition(i);
                if (viewFindViewByPosition != null) {
                    viewFindViewByPosition.requestFocus();
                }
            }
        }, new Consumer<Throwable>() { // from class: com.widget.recyclerView.GridLayoutManagerTV.2
            public void accept(Throwable th) {
                th.printStackTrace();
            }
        });
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i) {
        GridLinearSmoothScroller gridLinearSmoothScroller = new GridLinearSmoothScroller(recyclerView.getContext());
        gridLinearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(gridLinearSmoothScroller);
    }

    public GridLayoutManagerTV(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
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
        selectViewByPosition(i);
    }
}
