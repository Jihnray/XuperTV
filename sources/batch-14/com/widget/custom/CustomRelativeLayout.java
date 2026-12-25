package com.widget.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.zhy.autolayout.AutoFrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class CustomRelativeLayout extends AutoFrameLayout implements View.OnFocusChangeListener, View.OnClickListener {
    private View mHasFocusView;
    private View mLoseFocusView;
    private OnItemClickListener mOnItemClickListener;
    private OnItemFocusChangeListener mOnItemFocusChangeListener;
    private int mOnKeyDirection;
    private List<Integer> viewDirection;

    public interface OnItemClickListener {
        void onItemClick(View view);
    }

    public interface OnItemFocusChangeListener {
        void onItemFocusChange(View view, boolean z);

        void onLayoutFocusChange(View view, boolean z);
    }

    public CustomRelativeLayout(Context context) {
        this(context, null);
    }

    public void clearState() {
        this.mHasFocusView = null;
        this.mLoseFocusView = null;
        setFocusable(false);
        setDescendantFocusability(262144);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z && view == this.mLoseFocusView) {
            OnItemFocusChangeListener onItemFocusChangeListener = this.mOnItemFocusChangeListener;
            if (onItemFocusChangeListener != null) {
                onItemFocusChangeListener.onLayoutFocusChange(view, true);
            }
        } else if (!z && this.mHasFocusView == view && (this.viewDirection.contains(Integer.valueOf(this.mOnKeyDirection)) || ((this.mOnKeyDirection == 17 && hasDirectDefine(view, "left")) || ((this.mOnKeyDirection == 66 && hasDirectDefine(view, "right")) || ((this.mOnKeyDirection == 33 && hasDirectDefine(view, "up")) || (this.mOnKeyDirection == 130 && hasDirectDefine(view, "down"))))))) {
            setFocusable(true);
            setDescendantFocusability(393216);
            OnItemFocusChangeListener onItemFocusChangeListener2 = this.mOnItemFocusChangeListener;
            if (onItemFocusChangeListener2 != null) {
                onItemFocusChangeListener2.onLayoutFocusChange(view, false);
            }
        } else {
            OnItemFocusChangeListener onItemFocusChangeListener3 = this.mOnItemFocusChangeListener;
            if (onItemFocusChangeListener3 != null) {
                onItemFocusChangeListener3.onItemFocusChange(view, z);
            }
        }
        if (z) {
            this.mHasFocusView = view;
        } else {
            this.mLoseFocusView = view;
        }
    }

    public void setChildView(View... viewArr) {
        for (View view : viewArr) {
            view.setOnFocusChangeListener(this);
            view.setOnClickListener(this);
        }
    }

    public CustomRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean hasDirectDefine(View view, String str) {
        if (view == null || view.getTag() == null) {
            return false;
        }
        return ((String) view.getTag()).contains(str);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        this.mOnKeyDirection = i;
        return super.focusSearch(view, i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnItemClickListener onItemClickListener = this.mOnItemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(view);
        }
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setOnItemFocusChangeListener(OnItemFocusChangeListener onItemFocusChangeListener) {
        this.mOnItemFocusChangeListener = onItemFocusChangeListener;
    }

    public void setViewDirection(int... iArr) {
        this.viewDirection.clear();
        for (int i : iArr) {
            this.viewDirection.add(Integer.valueOf(i));
        }
    }

    public CustomRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOnKeyDirection = -1;
        this.viewDirection = new ArrayList(66);
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.widget.custom.CustomRelativeLayout.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    CustomRelativeLayout.this.setDescendantFocusability(262144);
                    if (CustomRelativeLayout.this.mLoseFocusView != null) {
                        CustomRelativeLayout.this.mLoseFocusView.requestFocus();
                    }
                    CustomRelativeLayout.this.setFocusable(false);
                }
            }
        });
    }
}
