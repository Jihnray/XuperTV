package com.module.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.R;
import com.module.previewseekbar.PreviewSeekBar;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ThumbnailSeekBar extends AutoRelativeLayout implements com.module.previewseekbar.e, x9.b {
    private boolean a;
    public Map<Integer, View> b;

    public View d(int i) {
        Map<Integer, View> map = this.b;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbnailSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        this.b = new LinkedHashMap();
        g();
    }

    @Override // x9.b
    public void a(long j) {
        TextView textView = (TextView) d(R.id.mTvPreviewTime);
        y9.a aVar = y9.a.a;
        textView.setText(aVar.a(j));
        ((TextView) d(R.id.mTvCurrentTime)).setText(aVar.a(j));
    }

    @Override // com.module.previewseekbar.e
    public void b(com.module.previewseekbar.e.a aVar) {
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).b(aVar);
    }

    @Override // x9.b
    public void c(long j) {
        if (((PreviewSeekBar) d(R.id.mPreviewSeekBar)).f()) {
            y9.a aVar = y9.a.a;
            ImageView imageView = (ImageView) d(R.id.mIvSeekPreview);
            k.e(imageView, "mIvSeekPreview");
            aVar.b(imageView, j);
        }
        TextView textView = (TextView) d(R.id.mTvPreviewTime);
        y9.a aVar2 = y9.a.a;
        textView.setText(aVar2.a(j));
        ((TextView) d(R.id.mTvCurrentTime)).setText(aVar2.a(j));
    }

    public void e() {
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).d();
    }

    public int getDefaultColor() {
        return ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).getDefaultColor();
    }

    @Override // com.module.previewseekbar.e
    public int getMax() {
        return ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).getMax();
    }

    @Override // com.module.previewseekbar.e
    public int getProgress() {
        return ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).getProgress();
    }

    @Override // com.module.previewseekbar.e
    public int getThumbOffset() {
        return ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).getThumbOffset();
    }

    public final void h() {
        if (this.a) {
            int i = R.id.mPreviewSeekBar;
            if (((PreviewSeekBar) d(i)).f()) {
                ((PreviewSeekBar) d(i)).d();
                return;
            }
            ((PreviewSeekBar) d(i)).g();
            y9.a aVar = y9.a.a;
            ImageView imageView = (ImageView) d(R.id.mIvSeekPreview);
            k.e(imageView, "mIvSeekPreview");
            aVar.b(imageView, ((PreviewSeekBar) d(i)).getProgress());
        }
    }

    public void setHasPreview(boolean z) {
        this.a = z;
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).setHasPreview(z);
        if (z) {
            ((AutoFrameLayout) d(R.id.mPreviewThumbnail)).setBackground(getResources().getDrawable(R.drawable.video_frame));
        } else {
            ((AutoFrameLayout) d(R.id.mPreviewThumbnail)).setBackgroundColor(0);
        }
    }

    public final void setMax(long j) {
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).setMax((int) j);
        TextView textView = (TextView) d(R.id.mTvCurrentTime);
        y9.a aVar = y9.a.a;
        textView.setText(aVar.a(0L));
        ((TextView) d(R.id.mTvMaxTime)).setText(aVar.a(j));
    }

    @SuppressLint({"ResourceAsColor"})
    public void setPreviewColorResourceTint(int i) {
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).setPreviewColorTint(i);
    }

    public void setPreviewColorTint(int i) {
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).setPreviewColorTint(i);
    }

    public void setPreviewLoader(x9.b bVar) {
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).setPreviewLoader(bVar);
    }

    public final void setProgress(long j) {
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).setProgress((int) j);
        ((TextView) d(R.id.mTvCurrentTime)).setText(y9.a.a.a(j));
    }

    public final void setSecondProgress(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" - ");
        int i2 = R.id.mPreviewSeekBar;
        sb.append(((PreviewSeekBar) d(i2)).getProgress());
        sb.append(" - ");
        sb.append(((PreviewSeekBar) d(i2)).getMax());
        i2.b.b("ThumbnailSeekBar", sb.toString(), new Object[0]);
        ((PreviewSeekBar) d(i2)).setSecondaryProgress(i);
    }

    private final void f() {
        setPreviewLoader(this);
    }

    private final void g() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_thumbnail_seekbar, (ViewGroup) this, true);
        f();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ((PreviewSeekBar) d(R.id.mPreviewSeekBar)).setEnabled(z);
    }
}
