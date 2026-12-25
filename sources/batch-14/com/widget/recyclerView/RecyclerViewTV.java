package com.widget.recyclerView;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.q0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class RecyclerViewTV extends RecyclerView {
    private Runnable delayRunnable;
    private boolean isInterceptLeftEvent;
    public RecyclerView.p layoutManager;
    private View mCurrentFocusView;
    private int mCurrentKeyDirect;
    private Handler mHandler;
    private int mLoadMoreItemOffset;
    private OnLoadMoreListener mOnLoadMoreListener;
    private OnScroll mOnScroll;
    private boolean mSelectedItemCentered;
    private int mSelectedItemOffsetEnd;
    private int mSelectedItemOffsetStart;
    private int offset;
    private int scrollDistance;
    private long scrollY;

    public interface OnLoadMoreListener {
        void onLoadMore();
    }

    public static abstract class OnScroll {
        public abstract void onIdle();

        public abstract void onSetting();
    }

    public RecyclerViewTV(Context context) {
        this(context, null);
    }

    private boolean cannotScrollForwardOrBackward(int i) {
        return false;
    }

    public void setRedrawItem() {
        setHasFixedSize(false);
    }

    public void setSelectedItemOffset(int i, int i2) {
        setSelectedItemAtCentered(false);
        this.mSelectedItemOffsetStart = i;
        this.mSelectedItemOffsetEnd = i2;
    }

    public RecyclerViewTV(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    static /* synthetic */ long access$314(RecyclerViewTV recyclerViewTV, long j) {
        long j2 = recyclerViewTV.scrollY + j;
        recyclerViewTV.scrollY = j2;
        return j2;
    }

    private void init(Context context) {
        setDescendantFocusability(262144);
        setHasFixedSize(true);
        setWillNotDraw(true);
        setOverScrollMode(2);
        setChildrenDrawingOrderEnabled(true);
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
        setFocusableInTouchMode(false);
        setItemAnimator(null);
        addOnScrollListener(new RecyclerView.u() { // from class: com.widget.recyclerView.RecyclerViewTV.1
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i != 0) {
                    if (i == 2 && RecyclerViewTV.this.mOnScroll != null) {
                        RecyclerViewTV.this.mOnScroll.onSetting();
                        return;
                    }
                    return;
                }
                if (RecyclerViewTV.this.mOnScroll != null) {
                    RecyclerViewTV.this.mOnScroll.onIdle();
                }
                if (RecyclerViewTV.this.mOnLoadMoreListener == null || RecyclerViewTV.this.getLastVisiblePosition() < RecyclerViewTV.this.getAdapter().getItemCount() - RecyclerViewTV.this.mLoadMoreItemOffset) {
                    return;
                }
                RecyclerViewTV.this.mOnLoadMoreListener.onLoadMore();
            }

            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                RecyclerViewTV.access$314(RecyclerViewTV.this, i2);
            }
        });
    }

    private boolean isHorizontalLayoutManger() {
        RecyclerView.p pVar = this.layoutManager;
        if (pVar instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) pVar).getOrientation() == 0;
        }
        return (pVar instanceof GridLayoutManager) && ((GridLayoutManager) pVar).getOrientation() == 0;
    }

    private boolean isVertical() {
        RecyclerView.p pVar = this.layoutManager;
        if (pVar instanceof LinearLayoutManager) {
            return 1 == ((LinearLayoutManager) pVar).getOrientation();
        }
        return (pVar instanceof GridLayoutManager) && 1 == ((GridLayoutManager) pVar).getOrientation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int width;
        int height;
        View viewFindNextFocus;
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        if (keyEvent.getKeyCode() == 21 || keyEvent.getKeyCode() == 22 || keyEvent.getKeyCode() == 19 || keyEvent.getKeyCode() == 20) {
            View focusedChild = getFocusedChild();
            this.mCurrentFocusView = focusedChild;
            if (focusedChild == null) {
                return zDispatchKeyEvent;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                height = childAt.getHeight();
                width = childAt.getWidth();
            } else {
                width = 0;
                height = 0;
            }
            if (keyEvent.getAction() == 1) {
                return false;
            }
            if (isHorizontalLayoutManger()) {
                if (keyEvent.getKeyCode() == 22) {
                    View viewFindNextFocus2 = FocusFinder.getInstance().findNextFocus(this, this.mCurrentFocusView, 66);
                    if (viewFindNextFocus2 != null) {
                        viewFindNextFocus2.requestFocus();
                        return true;
                    }
                    if (canScrollHorizontally(1)) {
                        smoothScrollBy(width, 0);
                        this.mCurrentKeyDirect = 66;
                        this.mHandler.removeCallbacks(this.delayRunnable);
                        this.mHandler.postDelayed(this.delayRunnable, 100L);
                        return true;
                    }
                } else if (keyEvent.getKeyCode() == 21) {
                    View viewFindNextFocus3 = FocusFinder.getInstance().findNextFocus(this, this.mCurrentFocusView, 17);
                    if (viewFindNextFocus3 != null) {
                        viewFindNextFocus3.requestFocus();
                        return true;
                    }
                    if (canScrollHorizontally(-1)) {
                        smoothScrollBy(-width, 0);
                        this.mCurrentKeyDirect = 17;
                        this.mHandler.removeCallbacks(this.delayRunnable);
                        this.mHandler.postDelayed(this.delayRunnable, 100L);
                        return true;
                    }
                }
            } else if (keyEvent.getKeyCode() == 20) {
                View viewFindNextFocus4 = FocusFinder.getInstance().findNextFocus(this, this.mCurrentFocusView, 130);
                if (viewFindNextFocus4 != null) {
                    viewFindNextFocus4.requestFocus();
                    return true;
                }
                if (canScrollVertically(1)) {
                    smoothScrollBy(0, height);
                    this.mCurrentKeyDirect = 130;
                    this.mHandler.removeCallbacks(this.delayRunnable);
                    this.mHandler.postDelayed(this.delayRunnable, 100L);
                    return true;
                }
            } else if (keyEvent.getKeyCode() == 19) {
                View viewFindNextFocus5 = FocusFinder.getInstance().findNextFocus(this, this.mCurrentFocusView, 33);
                if (viewFindNextFocus5 != null) {
                    viewFindNextFocus5.requestFocus();
                    return true;
                }
                if (canScrollVertically(-1)) {
                    smoothScrollBy(0, -height);
                    this.mCurrentKeyDirect = 33;
                    this.mHandler.removeCallbacks(this.delayRunnable);
                    this.mHandler.postDelayed(this.delayRunnable, 100L);
                    return true;
                }
            } else if (this.isInterceptLeftEvent && keyEvent.getKeyCode() == 21) {
                View viewFindNextFocus6 = FocusFinder.getInstance().findNextFocus(this, this.mCurrentFocusView, 17);
                if (viewFindNextFocus6 != null) {
                    viewFindNextFocus6.requestFocus();
                    return true;
                }
            } else if (keyEvent.getKeyCode() == 22 && (viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, this.mCurrentFocusView, 66)) != null && getChildLayoutPosition(this.mCurrentFocusView) >= getChildLayoutPosition(viewFindNextFocus)) {
                View view = this.mCurrentFocusView;
                view.setNextFocusRightId(view.getId());
                return false;
            }
        }
        return zDispatchKeyEvent;
    }

    public int findFirstVisibleItemPosition() {
        RecyclerView.p pVar = this.layoutManager;
        if (pVar instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) pVar).findFirstVisibleItemPosition();
        }
        if (pVar instanceof GridLayoutManager) {
            return ((GridLayoutManager) pVar).findFirstVisibleItemPosition();
        }
        return -1;
    }

    public int findLastVisibleItemPosition() {
        RecyclerView.p pVar = this.layoutManager;
        if (pVar instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) pVar).findLastVisibleItemPosition();
        }
        if (pVar instanceof GridLayoutManager) {
            return ((GridLayoutManager) pVar).findLastVisibleItemPosition();
        }
        return -1;
    }

    public int getSelectedItemOffsetEnd() {
        return this.mSelectedItemOffsetEnd;
    }

    public int getSelectedItemOffsetStart() {
        return this.mSelectedItemOffsetStart;
    }

    public int getSelectedItemScrollOffset() {
        return this.offset;
    }

    public long getTotalScrollY() {
        return this.scrollY;
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        if (Build.VERSION.SDK_INT == 19) {
            return !hasFocus() || super.isInTouchMode();
        }
        return super.isInTouchMode();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        int freeHeight;
        int height;
        if (view != null && this.mSelectedItemCentered) {
            if (isVertical()) {
                freeHeight = getFreeHeight();
                height = view.getHeight();
            } else {
                freeHeight = getFreeWidth();
                height = view.getWidth();
            }
            int i = freeHeight - height;
            this.mSelectedItemOffsetStart = i;
            int i2 = i / 2;
            this.mSelectedItemOffsetStart = i2;
            this.mSelectedItemOffsetEnd = i2;
        }
        super.requestChildFocus(view, view2);
    }

    public void setInterceptLeftEvent(boolean z) {
        this.isInterceptLeftEvent = z;
    }

    public void setLoadMoreItemOffset(int i) {
        this.mLoadMoreItemOffset = i;
    }

    public void setOnLoadMoreListener(OnLoadMoreListener onLoadMoreListener) {
        this.mOnLoadMoreListener = onLoadMoreListener;
    }

    public void setOnScrollChangeListener(OnScroll onScroll) {
        this.mOnScroll = onScroll;
    }

    public void setScrollDistance(int i) {
        this.scrollDistance = i;
    }

    public void setSelectedItemAtCentered(boolean z) {
        this.mSelectedItemCentered = z;
    }

    public void smoothScrollBy(int i, int i2) {
        if (this.scrollDistance == 0) {
            super.smoothScrollBy(i, i2);
        } else if (i2 < 0) {
            super.smoothScrollBy(i, i2);
        } else {
            if (isScrolling()) {
                return;
            }
            super.smoothScrollBy(i, this.scrollDistance);
        }
    }

    public RecyclerViewTV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSelectedItemCentered = false;
        this.offset = -1;
        this.mLoadMoreItemOffset = 1;
        this.mHandler = new Handler();
        this.delayRunnable = new Runnable() { // from class: com.widget.recyclerView.RecyclerViewTV.2
            @Override // java.lang.Runnable
            public void run() {
                FocusFinder focusFinder = FocusFinder.getInstance();
                RecyclerViewTV recyclerViewTV = RecyclerViewTV.this;
                View viewFindNextFocus = focusFinder.findNextFocus(recyclerViewTV, recyclerViewTV.mCurrentFocusView, RecyclerViewTV.this.mCurrentKeyDirect);
                if (viewFindNextFocus != null) {
                    viewFindNextFocus.requestFocus();
                }
            }
        };
        init(context);
    }

    private int getFreeHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getFreeWidth() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public boolean cannotScrollBackward(int i) {
        if (getFirstVisiblePosition() == 0 && i <= 0) {
            return true;
        }
        return false;
    }

    public boolean cannotScrollForward(int i) {
        if (getFirstVisiblePosition() + getLayoutManager().getChildCount() == getLayoutManager().getItemCount() && i >= 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int childAdapterPosition = getChildAdapterPosition(getFocusedChild());
        if (childAdapterPosition < 0) {
            return i2;
        }
        int i3 = i - 1;
        if (i2 == i3) {
            if (childAdapterPosition <= i2) {
                return childAdapterPosition;
            }
            return i2;
        }
        if (i2 == childAdapterPosition) {
            return i3;
        }
        return i2;
    }

    public int getFirstVisiblePosition() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getChildLayoutPosition(getChildAt(0));
    }

    public int getLastVisiblePosition() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getChildLayoutPosition(getChildAt(childCount - 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return super.hasFocus();
    }

    public boolean isScrolling() {
        if (getScrollState() == 2) {
            return true;
        }
        return false;
    }

    public void onChildAttachedToWindow(View view) {
        super.onChildAttachedToWindow(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHandler.removeCallbacks(this.delayRunnable);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
    }

    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        int i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int left = view.getLeft() + rect.left;
        int top = view.getTop() + rect.top;
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i2 = left - paddingLeft;
        int iMin = Math.min(0, i2 - this.mSelectedItemOffsetStart);
        int i3 = top - paddingTop;
        int iMin2 = Math.min(0, i3 - this.mSelectedItemOffsetStart);
        int i4 = iWidth - width;
        int iMax = Math.max(0, this.mSelectedItemOffsetEnd + i4);
        int iMax2 = Math.max(0, (iHeight - height) + this.mSelectedItemOffsetEnd);
        boolean zCanScrollHorizontally = getLayoutManager().canScrollHorizontally();
        boolean zCanScrollVertically = getLayoutManager().canScrollVertically();
        if (zCanScrollHorizontally) {
            if (q0.v(this) == 1) {
                if (iMax == 0) {
                    iMax = Math.max(iMin, i4);
                }
            } else {
                if (iMin == 0) {
                    iMin = Math.min(i2, iMax);
                }
                iMax = iMin;
            }
        } else {
            iMax = 0;
        }
        if (zCanScrollVertically) {
            if (iMin2 == 0) {
                iMin2 = Math.min(i3, iMax2);
            }
        } else {
            iMin2 = 0;
        }
        if (isVertical()) {
            i = iMin2;
        } else {
            i = iMax;
        }
        this.offset = i;
        if (iMax == 0 && iMin2 == 0) {
            return false;
        }
        if (z) {
            scrollBy(iMax, iMin2);
        } else {
            smoothScrollBy(iMax, iMin2);
        }
        return true;
    }

    public void setLayoutManager(RecyclerView.p pVar) {
        super.setLayoutManager(pVar);
        this.layoutManager = pVar;
    }
}
