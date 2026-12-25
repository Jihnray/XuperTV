package com.youth.banner.transformer;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BackgroundToForegroundTransformer extends ABaseTransformer {
    @Override // com.youth.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        float f2;
        float height = view.getHeight();
        float width = view.getWidth();
        float fAbs = 1.0f;
        if (f >= 0.0f) {
            fAbs = Math.abs(1.0f - f);
        }
        float fMin = ABaseTransformer.min(fAbs, 0.5f);
        view.setScaleX(fMin);
        view.setScaleY(fMin);
        view.setPivotX(width * 0.5f);
        view.setPivotY(height * 0.5f);
        if (f < 0.0f) {
            f2 = width * f;
        } else {
            f2 = (-width) * f * 0.25f;
        }
        view.setTranslationX(f2);
    }
}
