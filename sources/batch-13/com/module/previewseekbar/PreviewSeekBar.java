package com.module.previewseekbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.appcompat.R;
import androidx.appcompat.widget.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PreviewSeekBar extends z implements e, SeekBar.OnSeekBarChangeListener {
    private List<e.a> b;
    private d c;
    private int d;
    private boolean e;
    private int f;
    private boolean g;
    private final Runnable h;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PreviewSeekBar.this.e = false;
            for (e.a aVar : PreviewSeekBar.this.b) {
                PreviewSeekBar previewSeekBar = PreviewSeekBar.this;
                aVar.a(previewSeekBar, previewSeekBar.getProgress());
            }
        }
    }

    public PreviewSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public synchronized void setMax(int i) {
        super.setMax(i);
        setKeyProgressIncrement(5000);
        if (i >= 3600000) {
            this.f = 60000;
        } else if (i >= 1800000) {
            this.f = 30000;
        } else {
            this.f = 15000;
        }
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
    }

    public PreviewSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = -1;
        this.e = false;
        this.f = 30000;
        this.g = false;
        this.h = new a();
        e(context, attributeSet);
    }

    private void e(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            this.d = context.getTheme().obtainStyledAttributes(attributeSet, com.module.R.styleable.h0, 0, 0).getResourceId(com.module.R.styleable.PreviewSeekBar_previewFrameLayout, -1);
        }
        setThumb(context.getResources().getDrawable(com.module.R.drawable.thumb_progress_thumbnail));
        setProgressDrawable(context.getResources().getDrawable(com.module.R.drawable.bg_progress_thumbnail));
        this.b = new ArrayList();
        d dVar = new d(this, getDefaultColor());
        this.c = dVar;
        dVar.l(isEnabled());
        super.setOnSeekBarChangeListener(this);
    }

    private void setIncrement(boolean z) {
        setKeyProgressIncrement(z ? this.f : 5000);
    }

    @Override // com.module.previewseekbar.e
    public void b(e.a aVar) {
        if (this.b.contains(aVar)) {
            return;
        }
        this.b.add(aVar);
    }

    public boolean f() {
        return this.c.j();
    }

    public int getDefaultColor() {
        ColorStateList colorStateListA = Build.VERSION.SDK_INT >= 21 ? x9.c.a(this) : null;
        if (colorStateListA != null) {
            return colorStateListA.getDefaultColor();
        }
        return 0;
    }

    @Override // android.widget.AbsSeekBar, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 21 || i == 89) {
            if (isEnabled()) {
                this.g = true;
                this.e = true;
                if (keyEvent.getRepeatCount() >= 12) {
                    setIncrement(true);
                }
                int progress = getProgress() - getKeyProgressIncrement();
                if (progress < 0) {
                    progress = 0;
                }
                setProgress(progress);
                for (e.a aVar : this.b) {
                    removeCallbacks(this.h);
                    aVar.b(this, progress, i);
                }
                return true;
            }
        } else if ((i == 22 || i == 90) && isEnabled()) {
            this.g = true;
            this.e = true;
            if (keyEvent.getRepeatCount() >= 12) {
                setIncrement(true);
            }
            int progress2 = getProgress() + getKeyProgressIncrement();
            if (progress2 > getMax()) {
                progress2 = getMax();
            }
            setProgress(progress2);
            for (e.a aVar2 : this.b) {
                removeCallbacks(this.h);
                aVar2.b(this, progress2, i);
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.g) {
            return super.onKeyUp(i, keyEvent);
        }
        this.g = false;
        if (i == 21 || i == 89) {
            setIncrement(false);
            Iterator<e.a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().c(this, getProgress());
            }
            removeCallbacks(this.h);
            postDelayed(this.h, 10000L);
        } else if (i == 22 || i == 90) {
            setIncrement(false);
            Iterator<e.a> it2 = this.b.iterator();
            while (it2.hasNext()) {
                it2.next().c(this, getProgress());
            }
            removeCallbacks(this.h);
            postDelayed(this.h, 10000L);
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Iterator<e.a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().d(this, i, z || this.e);
        }
    }

    public void setHasPreview(boolean z) {
        this.c.m(z);
    }

    public void setPreviewColorTint(int i) {
        this.c.n(i);
        Drawable drawableP = k.p(getThumb());
        k.m(drawableP, i);
        setThumb(drawableP);
        Drawable drawableP2 = k.p(getProgressDrawable());
        k.m(drawableP2, i);
        setProgressDrawable(drawableP2);
    }

    public void setPreviewLoader(x9.b bVar) {
        this.c.o(bVar);
    }

    public void d() {
        if (isEnabled()) {
            this.c.g();
            this.e = false;
        }
    }

    public void g() {
        if (isEnabled()) {
            this.c.p();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.c.i() && getWidth() != 0 && getHeight() != 0 && !isInEditMode()) {
            this.c.k((ViewGroup) getParent(), this.d);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        if (isEnabled()) {
            Iterator<e.a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().b(this, seekBar.getProgress(), 21);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (isEnabled()) {
            Iterator<e.a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a(this, seekBar.getProgress());
            }
        }
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (isEnabled()) {
                this.g = true;
                this.e = true;
            }
        } else if (motionEvent.getAction() == 1 && this.g) {
            this.g = false;
            this.e = false;
            Iterator<e.a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().c(this, getProgress());
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.c.l(z);
    }

    public void setPreviewColorResourceTint(int i) {
        setPreviewColorTint(androidx.core.content.a.d(getContext(), i));
    }
}
