package com.titan.thumbnail;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.widget.ImageView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.k;
import td.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PreviewUtil {
    public static final PreviewUtil INSTANCE;
    private static final String TAG;
    private static InputStream mCombineIns;
    private static String mCombineUrl;
    private static BitmapRegionDecoder mDecoder;
    private static Handler mHandle;
    private static HandlerThread mHandlerThread;
    private static l<Integer, Integer> mSnapshotPosition;
    private static ThumbnailCallback mThumbnailCallback;

    private PreviewUtil() {
    }

    static {
        PreviewUtil previewUtil = new PreviewUtil();
        INSTANCE = previewUtil;
        TAG = previewUtil.getClass().getSimpleName();
        mCombineUrl = "";
    }

    private final InputStream bitmap2InputStream(Bitmap bitmap, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadPartialImg(final File file, final String str, final l<Integer, Integer> lVar) {
        Handler handler = mHandle;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = mHandle;
        if (handler2 != null) {
            handler2.post(new Runnable() { // from class: com.titan.thumbnail.a
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewUtil.loadPartialImg$lambda$1(str, file, lVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadPartialImg$lambda$1(String str, File file, l lVar) {
        ThumbnailCallback thumbnailCallback;
        k.f(str, "$url");
        k.f(file, "$resource");
        k.f(lVar, "$position");
        try {
            if (!k.a(mCombineUrl, str)) {
                InputStream inputStream = mCombineIns;
                if (inputStream != null) {
                    inputStream.close();
                }
                BitmapRegionDecoder bitmapRegionDecoder = mDecoder;
                if (bitmapRegionDecoder != null) {
                    bitmapRegionDecoder.recycle();
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                mCombineIns = fileInputStream;
                mDecoder = BitmapRegionDecoder.newInstance((InputStream) fileInputStream, false);
                mCombineUrl = str;
            }
            BitmapRegionDecoder bitmapRegionDecoder2 = mDecoder;
            int width = bitmapRegionDecoder2 != null ? bitmapRegionDecoder2.getWidth() : 0;
            BitmapRegionDecoder bitmapRegionDecoder3 = mDecoder;
            int height = bitmapRegionDecoder3 != null ? bitmapRegionDecoder3.getHeight() : 0;
            Rect rect = new Rect();
            int iIntValue = ((Number) lVar.a()).intValue();
            int iIntValue2 = ((Number) lVar.b()).intValue();
            ThumbnailUtil thumbnailUtil = ThumbnailUtil.INSTANCE;
            int mHorizontalCount = width / thumbnailUtil.getMHorizontalCount();
            int mVerticalCount = height / thumbnailUtil.getMVerticalCount();
            rect.set(iIntValue * mHorizontalCount, iIntValue2 * mVerticalCount, (iIntValue + 1) * mHorizontalCount, (iIntValue2 + 1) * mVerticalCount);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            BitmapRegionDecoder bitmapRegionDecoder4 = mDecoder;
            Bitmap bitmapDecodeRegion = bitmapRegionDecoder4 != null ? bitmapRegionDecoder4.decodeRegion(rect, options) : null;
            if (bitmapDecodeRegion == null || (thumbnailCallback = mThumbnailCallback) == null) {
                return;
            }
            thumbnailCallback.onBitmapPrepared(true, bitmapDecodeRegion);
        } catch (Exception e) {
            ThumbnailCallback thumbnailCallback2 = mThumbnailCallback;
            if (thumbnailCallback2 != null) {
                thumbnailCallback2.onBitmapPrepared(false, null);
            }
            e.printStackTrace();
        }
    }

    public final void loadPreview(ImageView imageView, long j) {
        k.f(imageView, "imageView");
        if (mHandle == null) {
            HandlerThread handlerThread = new HandlerThread("PreviewUtil", 10);
            mHandlerThread = handlerThread;
            handlerThread.start();
            HandlerThread handlerThread2 = mHandlerThread;
            mHandle = new Handler(handlerThread2 != null ? handlerThread2.getLooper() : null);
        }
        ThumbnailUtil thumbnailUtil = ThumbnailUtil.INSTANCE;
        String combineUrl = thumbnailUtil.getCombineUrl(j);
        mSnapshotPosition = thumbnailUtil.getSnapshotPosition(j);
        imageView.setTag(combineUrl);
        com.bumptech.glide.c.v(imageView).h().I0(combineUrl).B0(new ThumbTarget(imageView, combineUrl) { // from class: com.titan.thumbnail.PreviewUtil.loadPreview.1
            final /* synthetic */ String $combineUrl;
            final /* synthetic */ ImageView $imageView;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(imageView, combineUrl);
                this.$imageView = imageView;
                this.$combineUrl = combineUrl;
            }

            @Override // com.titan.thumbnail.ThumbTarget
            public void onResourceReadyUrl(File file, String str) {
                k.f(file, "resource");
                k.f(str, "url");
                if (!k.a(this.$imageView.getTag(), str) || PreviewUtil.mSnapshotPosition == null) {
                    return;
                }
                PreviewUtil previewUtil = PreviewUtil.INSTANCE;
                String str2 = this.$combineUrl;
                l lVar = PreviewUtil.mSnapshotPosition;
                k.c(lVar);
                previewUtil.loadPartialImg(file, str2, lVar);
            }

            public void onLoadFailed(Drawable drawable) {
                ThumbnailCallback thumbnailCallback = PreviewUtil.mThumbnailCallback;
                if (thumbnailCallback != null) {
                    thumbnailCallback.onBitmapPrepared(false, null);
                }
            }
        });
    }

    public final void recycle() throws IOException {
        mCombineUrl = "";
        InputStream inputStream = mCombineIns;
        if (inputStream != null) {
            inputStream.close();
        }
        BitmapRegionDecoder bitmapRegionDecoder = mDecoder;
        if (bitmapRegionDecoder != null) {
            bitmapRegionDecoder.recycle();
        }
        Handler handler = mHandle;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        mHandle = null;
        mHandlerThread = null;
    }

    public final void setPreviewCallback(ThumbnailCallback thumbnailCallback) {
        mThumbnailCallback = thumbnailCallback;
    }
}
