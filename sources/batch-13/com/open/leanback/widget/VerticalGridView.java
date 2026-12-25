package com.open.leanback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.open.leanback.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class VerticalGridView extends a {
    private int m;

    public VerticalGridView(Context context) {
        this(context, null);
    }

    void setColumnWidth(TypedArray typedArray) {
        int i = R$styleable.lbVerticalGridView_columnWidth;
        if (typedArray.peekValue(i) != null) {
            setColumnWidth(typedArray.getLayoutDimension(i, 0));
        }
    }

    public VerticalGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setNumColumns(int i) {
        ((a) this).a.d1(i);
        this.m = i;
        requestLayout();
    }

    public VerticalGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ((a) this).a.setOrientation(1);
        f(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int childAdapterPosition;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 20 && this.m > 1) {
            RecyclerView.p layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                int itemCount = layoutManager.getItemCount();
                int i = itemCount % this.m;
                View focusedChild = getFocusedChild();
                if (focusedChild != null && i != 0 && (childAdapterPosition = getChildAdapterPosition(focusedChild)) < itemCount - i && childAdapterPosition >= itemCount - this.m) {
                    setSelectedPositionSmooth(itemCount - 1);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    protected void f(Context context, AttributeSet attributeSet) {
        d(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.c0);
        setColumnWidth(typedArrayObtainStyledAttributes);
        setNumColumns(typedArrayObtainStyledAttributes.getInt(R$styleable.lbVerticalGridView_numberOfColumns, 1));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setColumnWidth(int i) {
        ((a) this).a.i1(i);
        requestLayout();
    }
}
