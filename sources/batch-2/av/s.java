package av;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f273c;

    static {
        HashMap map = new HashMap();
        map.put("omx.nvidia.h264.decode", 800);
        map.put("omx.nvidia.h264.decode.secure", 300);
        map.put("omx.intel.hw_vd.h264", 801);
        map.put("omx.intel.videodecoder.avc", 800);
        map.put("omx.qcom.video.decoder.avc", 800);
        map.put("omx.ittiam.video.decoder.avc", 0);
        map.put("omx.sec.avc.dec", 800);
        map.put("omx.sec.avc.decoder", 799);
        map.put("omx.sec.avcdec", 798);
        map.put("omx.sec.avc.sw.dec", 200);
        map.put("omx.exynos.avc.dec", 800);
        map.put("omx.exynos.avc.decoder", 799);
        map.put("omx.k3.video.decoder.avc", 800);
        map.put("omx.img.msvdx.decoder.avc", 800);
        map.put("omx.ti.ducati1.video.decoder", 800);
        map.put("omx.rk.video_decoder.avc", 800);
        map.put("omx.amlogic.avc.decoder.awesome", 800);
        map.put("omx.marvell.video.hw.coda7542decoder", 800);
        map.put("omx.marvell.video.h264decoder", 200);
        map.put("omx.google.h264.decoder", 200);
        map.put("omx.google.h264.lc.decoder", 200);
        map.put("omx.k3.ffmpeg.decoder", 200);
        map.put("omx.ffmpeg.video.decoder", 200);
        map.put("omx.sprd.soft.h264.decoder", 200);
        f272b = map;
        f273c = false;
    }

    public static long a() {
        return e("video/avc") ? 1L : 0L;
    }

    public static long b() {
        return e("video/hevc") ? 1L : 0L;
    }

    public static long c() {
        return (e("video/avc") || e("video/hevc")) ? 1L : 0L;
    }

    public static long d() {
        return (e("video/avc") || e("video/hevc")) ? 1L : 0L;
    }

    public static boolean e(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.trim().toLowerCase(Locale.US);
        ConcurrentHashMap concurrentHashMap = a;
        Boolean bool = (Boolean) concurrentHashMap.get(lowerCase);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                if (codecInfos != null) {
                    for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                        if (f(mediaCodecInfo, lowerCase)) {
                            z = true;
                            break;
                        }
                    }
                }
            } else {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    if (f(MediaCodecList.getCodecInfoAt(i), lowerCase)) {
                        z = true;
                        break;
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        concurrentHashMap.put(lowerCase, Boolean.valueOf(z));
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b */
    public static boolean f(MediaCodecInfo mediaCodecInfo, String str) {
        String[] supportedTypes;
        int iIntValue;
        if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder() && (supportedTypes = mediaCodecInfo.getSupportedTypes()) != null) {
            for (String str2 : supportedTypes) {
                if (str2 != null && str2.equalsIgnoreCase(str)) {
                    if (Build.VERSION.SDK_INT >= 29 && mediaCodecInfo.isSoftwareOnly()) {
                        break;
                    }
                    String name = mediaCodecInfo.getName();
                    if (TextUtils.isEmpty(name)) {
                        iIntValue = 0;
                    } else {
                        String lowerCase = name.toLowerCase(Locale.US);
                        if (!lowerCase.startsWith("omx.") && !lowerCase.startsWith("c2.")) {
                            iIntValue = 100;
                        } else if (lowerCase.startsWith("omx.pv") || lowerCase.startsWith("omx.google.") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("omx.ffmpeg.") || lowerCase.startsWith("omx.k3.ffmpeg.") || lowerCase.startsWith("omx.avcodec.")) {
                            iIntValue = 200;
                        } else if (lowerCase.startsWith("omx.ittiam.")) {
                            iIntValue = 0;
                        } else if (lowerCase.endsWith(".secure") || lowerCase.contains(".secure.")) {
                            iIntValue = 300;
                        } else if (lowerCase.startsWith("omx.mtk.")) {
                            iIntValue = 800;
                        } else {
                            Integer num = (Integer) f272b.get(lowerCase);
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                try {
                                    if (mediaCodecInfo.getCapabilitiesForType(str) != null) {
                                        iIntValue = 700;
                                    } else {
                                        iIntValue = 600;
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                    return iIntValue >= 600;
                }
            }
        }
        return false;
    }

    public static void g(Context context) {
        SharedPreferences sharedPreferences;
        Map<String, ?> all;
        if (f273c) {
            return;
        }
        f273c = true;
        try {
            if (!e("video/hevc") && (all = (sharedPreferences = context.getSharedPreferences("playerSwitch", 0)).getAll()) != null && !all.isEmpty()) {
                SharedPreferences.Editor editorEdit = null;
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key != null && key.startsWith("MediaPlayerTypeKey") && (value instanceof Integer) && ((Integer) value).intValue() == 1) {
                        if (editorEdit == null) {
                            editorEdit = sharedPreferences.edit();
                        }
                        editorEdit.putInt(key, 2);
                    }
                }
                if (editorEdit != null) {
                    editorEdit.commit();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static boolean h(int i, int i2) {
        return i <= 0 && i2 <= 0;
    }

    public static boolean i() {
        return true;
    }
}
