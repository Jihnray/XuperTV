package com.mobile.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.v0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ScrollTextView extends v0 {
    private Handler a;
    private Runnable b;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int height = (ScrollTextView.this.getHeight() - ScrollTextView.this.getPaddingBottom()) - ScrollTextView.this.getPaddingTop();
            int scrollY = ScrollTextView.this.getScrollY();
            int lineHeight = ScrollTextView.this.getLineHeight();
            int lineCount = ScrollTextView.this.getLineCount();
            if (lineCount <= Math.floor(height / lineHeight)) {
                return;
            }
            if (scrollY >= lineCount * lineHeight) {
                ScrollTextView.this.scrollTo(0, 0);
                ScrollTextView.this.a.postDelayed(this, 1000L);
            } else {
                ScrollTextView.this.scrollBy(0, 1);
                ScrollTextView.this.a.postDelayed(this, 100L);
            }
        }
    }

    private void g() {
        if (this.a == null) {
            this.a = new Handler(Looper.getMainLooper());
        }
        if (this.b == null) {
            this.b = new a();
        }
    }

    public ScrollTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void h() {
        g();
        scrollTo(0, 0);
        this.a.removeCallbacks(this.b);
        this.a.postDelayed(this.b, 5000L);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        h();
    }
}
