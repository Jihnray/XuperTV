package com.titan.thumbnail;

import android.net.Uri;
import android.text.TextUtils;
import com.raizlabs.android.dbflow.sql.language.Operator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ThumbnailUtil {
    public static final ThumbnailUtil INSTANCE;
    private static final String SnapShotUrl = "%1$s/snapshot/v1/%2$s?offset_in_zip=%3$d&source_url=%4$s";
    private static final String TAG;
    private static ArrayList<CombineData> mCombineList;
    private static CombineData mCurrentCombine;
    private static int mHorizontalCount;
    private static String mSnapInfoUrl;
    private static String mSnapShotHost;
    private static String mSourceUrl;
    private static ThumbnailResult mThumbnailResult;
    private static int mVerticalCount;

    private ThumbnailUtil() {
    }

    public final String getCombineUrl(long j) {
        CombineData combine = getCombine(j);
        if (combine != null) {
            String str = String.format(SnapShotUrl, Arrays.copyOf(new Object[]{mSnapShotHost, combine.getName(), Long.valueOf(combine.getOffset()), Uri.encode(mSourceUrl)}, 4));
            k.e(str, "format(this, *args)");
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final void reset() {
        mThumbnailResult = null;
        mCombineList.clear();
        mCurrentCombine = null;
        mSnapShotHost = "";
        mSourceUrl = "";
    }

    static {
        ThumbnailUtil thumbnailUtil = new ThumbnailUtil();
        INSTANCE = thumbnailUtil;
        TAG = thumbnailUtil.getClass().getSimpleName();
        mSnapInfoUrl = "";
        mCombineList = new ArrayList<>();
        mSnapShotHost = "";
        mSourceUrl = "";
    }

    private final CombineData getCombine(long j) {
        List<CombineData> combines;
        CombineData combineData = mCurrentCombine;
        if (combineData != null) {
            k.c(combineData);
            long startMoment = combineData.getStartMoment();
            CombineData combineData2 = mCurrentCombine;
            k.c(combineData2);
            if (startMoment <= j && j <= combineData2.getEndMoment()) {
                return mCurrentCombine;
            }
        }
        ThumbnailResult thumbnailResult = mThumbnailResult;
        CombineData combineData3 = null;
        if (thumbnailResult != null && (combines = thumbnailResult.getCombines()) != null) {
            for (CombineData combineData4 : combines) {
                if (combineData4.getStartMoment() <= j && j <= combineData4.getEndMoment()) {
                    combineData3 = combineData4;
                }
            }
        }
        mCurrentCombine = combineData3;
        return combineData3;
    }

    private final String getHost(String str) {
        try {
            if (!TextUtils.isEmpty(str) && l.t(str, "//", false, 2, null) && l.t(str, Operator.Operation.DIVISION, false, 2, null)) {
                String strSubstring = str.substring(0, l.B(str, '/', l.C(str, "//", 0, false, 6, null) + 2, false, 4, null));
                k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring;
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public final ArrayList<CombineData> getCombineList() {
        return mCombineList;
    }

    public final CombineData getCurrentCombine() {
        return mCurrentCombine;
    }

    public final int getMHorizontalCount() {
        return mHorizontalCount;
    }

    public final int getMVerticalCount() {
        return mVerticalCount;
    }

    public final boolean hasThumbnail() {
        return mThumbnailResult != null;
    }

    public final void setData(ThumbnailResult thumbnailResult) {
        k.f(thumbnailResult, "thumbnailResult");
        mThumbnailResult = thumbnailResult;
        mCombineList.clear();
        ThumbnailResult thumbnailResult2 = mThumbnailResult;
        k.c(thumbnailResult2);
        mHorizontalCount = thumbnailResult2.getCombine_wn();
        ThumbnailResult thumbnailResult3 = mThumbnailResult;
        k.c(thumbnailResult3);
        mVerticalCount = thumbnailResult3.getCombine_hn();
        ThumbnailResult thumbnailResult4 = mThumbnailResult;
        k.c(thumbnailResult4);
        String source_url = thumbnailResult4.getSource_url();
        if (source_url == null) {
            source_url = "";
        }
        mSourceUrl = source_url;
        ThumbnailResult thumbnailResult5 = mThumbnailResult;
        k.c(thumbnailResult5);
        String source_url2 = thumbnailResult5.getSource_url();
        mSnapShotHost = getHost(source_url2 != null ? source_url2 : "");
        ThumbnailResult thumbnailResult6 = mThumbnailResult;
        k.c(thumbnailResult6);
        List<CombineData> combines = thumbnailResult6.getCombines();
        if (combines != null) {
            for (CombineData combineData : combines) {
                if (combineData.getSnapshots() != null) {
                    List<Snapshot> snapshots = combineData.getSnapshots();
                    k.c(snapshots);
                    if (!snapshots.isEmpty()) {
                        List<Snapshot> snapshots2 = combineData.getSnapshots();
                        k.c(snapshots2);
                        combineData.setStartMoment(snapshots2.get(0).getMoment());
                        List<Snapshot> snapshots3 = combineData.getSnapshots();
                        k.c(snapshots3);
                        List<Snapshot> snapshots4 = combineData.getSnapshots();
                        k.c(snapshots4);
                        combineData.setEndMoment(snapshots3.get(snapshots4.size() - 1).getMoment() + ((long) 5000));
                    }
                }
            }
            mCombineList.addAll(combines);
        }
    }

    public final void setMHorizontalCount(int i) {
        mHorizontalCount = i;
    }

    public final void setMVerticalCount(int i) {
        mVerticalCount = i;
    }

    public final void setSnapInfoUrl(String str) {
        k.f(str, "url");
        mSnapInfoUrl = str;
        if (str.length() == 0) {
            reset();
        }
    }

    private final int searchSnapshot(long j, List<Snapshot> list) {
        long moment;
        int size = list.size() - 1;
        if (size <= 0) {
            return -1;
        }
        int i = (size + 0) / 2;
        int i2 = 0;
        while (i2 <= size) {
            i = (i2 + size) / 2;
            int i3 = i + 1;
            if (i3 < list.size()) {
                moment = list.get(i3).getMoment();
            } else {
                moment = list.get(i).getMoment() + ((long) 5000);
            }
            if (j < list.get(i).getMoment()) {
                size = i - 1;
            } else if (j > moment) {
                i2 = i3;
            } else {
                return i;
            }
        }
        if (i >= list.size() - 1) {
            return list.size() - 1;
        }
        return i;
    }

    public final String getCombineUrl(CombineData combineData) {
        k.f(combineData, "combine");
        String str = String.format(SnapShotUrl, Arrays.copyOf(new Object[]{mSnapShotHost, combineData.getName(), Long.valueOf(combineData.getOffset()), Uri.encode(mSourceUrl)}, 4));
        k.e(str, "format(this, *args)");
        return str;
    }

    public final td.l<Integer, Integer> getSnapshotPosition(long j) {
        List<Snapshot> snapshots;
        int iSearchSnapshot;
        CombineData combine = getCombine(j);
        if (combine != null && (snapshots = combine.getSnapshots()) != null && (iSearchSnapshot = INSTANCE.searchSnapshot(j, snapshots)) != -1) {
            int i = mHorizontalCount;
            int i2 = iSearchSnapshot % i;
            double d = iSearchSnapshot / i;
            Double.isNaN(d);
            return new td.l<>(Integer.valueOf(i2), Integer.valueOf((int) (d + 0.5d)));
        }
        return new td.l<>(-1, -1);
    }
}
