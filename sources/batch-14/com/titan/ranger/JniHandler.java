package com.titan.ranger;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import bc.m0;
import com.titan.ranger.bean.RangerResult;
import com.titan.ranger.bean.report.AppApi;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class JniHandler {
    private static zb.a b;
    private static boolean c;
    private static Handler e;
    private static a[] a = new a[2];
    private static HandlerThread d = new HandlerThread("httpResp", 10);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0021 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private String Callback(String str, String str2, ByteBuffer byteBuffer) {
        try {
            String strA = cc.a.a(str2, cc.a.d());
            byte b2 = 0;
            RangerResult rangerResult = new RangerResult(0, "");
            str.hashCode();
            switch (str.hashCode()) {
                case -1086793358:
                    if (!str.equals("OnPrepareEvent")) {
                        b2 = -1;
                    }
                    break;
                case -1065044678:
                    if (!str.equals("OnHttpRespSec")) {
                        b2 = -1;
                    } else {
                        b2 = 1;
                    }
                    break;
                case 335303575:
                    if (!str.equals("OnHttpResp")) {
                        b2 = -1;
                    } else {
                        b2 = 2;
                    }
                    break;
                case 1241495447:
                    if (!str.equals("SetPlayerUI")) {
                        b2 = -1;
                    } else {
                        b2 = 3;
                    }
                    break;
                case 1528533011:
                    if (!str.equals("OnReport")) {
                        b2 = -1;
                    } else {
                        b2 = 4;
                    }
                    break;
                case 2046860249:
                    if (!str.equals("OnPrefetchAd")) {
                        b2 = -1;
                    } else {
                        b2 = 5;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            ByteBuffer byteBufferAllocateDirect = null;
            switch (b2) {
                case 0:
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            JSONObject jSONObject = new JSONObject(strA);
                            rangerResult = h(jSONObject.getInt("instance"), jSONObject.getString("event"), (Status) cc.c.a().fromJson(jSONObject.getString("status"), Status.class), jSONObject.getLong("err"));
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                            rangerResult.setErr(22);
                        }
                    } else {
                        rangerResult.setErr(22);
                    }
                    break;
                case 1:
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(strA);
                            String string = jSONObject2.getString("session");
                            int i = jSONObject2.getInt("err");
                            int i2 = jSONObject2.getInt("status");
                            String string2 = jSONObject2.getString("headers");
                            String string3 = jSONObject2.getString("data");
                            if (byteBuffer != null) {
                                byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
                                byteBufferAllocateDirect.put(byteBuffer.slice());
                                byteBufferAllocateDirect.flip();
                            }
                            f(string, i, i2, string2, byteBufferAllocateDirect, string3);
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            rangerResult.setErr(22);
                        }
                    } else {
                        rangerResult.setErr(22);
                    }
                    break;
                case 2:
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(strA);
                            String string4 = jSONObject3.getString("session");
                            int i3 = jSONObject3.getInt("err");
                            int i4 = jSONObject3.getInt("status");
                            String string5 = jSONObject3.getString("headers");
                            String string6 = jSONObject3.getString("data");
                            if (byteBuffer != null) {
                                byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
                                byteBufferAllocateDirect.put(byteBuffer.slice());
                                byteBufferAllocateDirect.flip();
                            }
                            e(string4, i3, i4, string5, byteBufferAllocateDirect, string6);
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            rangerResult.setErr(22);
                        }
                    } else {
                        rangerResult.setErr(22);
                    }
                    break;
                case 3:
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            JSONObject jSONObject4 = new JSONObject(strA);
                            rangerResult = l(jSONObject4.getInt("instance"), jSONObject4.getString("object"), jSONObject4.getString("action"), jSONObject4.getInt("data"));
                        } catch (JSONException e5) {
                            e5.printStackTrace();
                            rangerResult.setErr(22);
                        }
                    } else {
                        rangerResult.setErr(22);
                    }
                    break;
                case 4:
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            JSONObject jSONObject5 = new JSONObject(strA);
                            rangerResult = i(jSONObject5.getInt("instance"), jSONObject5.getString("event"), jSONObject5.getString("data"), jSONObject5.getString("extra"));
                        } catch (Exception e6) {
                            e6.printStackTrace();
                            rangerResult.setErr(22);
                        }
                    } else {
                        rangerResult.setErr(22);
                    }
                    break;
                case 5:
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            JSONObject jSONObject6 = new JSONObject(strA);
                            rangerResult = g(jSONObject6.getString("name"), jSONObject6.getString("path"), jSONObject6.getInt("err"));
                        } catch (Exception e7) {
                            e7.printStackTrace();
                            rangerResult.setErr(22);
                        }
                    } else {
                        rangerResult.setErr(22);
                    }
                    break;
                default:
                    rangerResult.setErr(2);
                    break;
            }
            return cc.c.a().toJson(rangerResult);
        } catch (Exception e8) {
            throw new RuntimeException(e8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        b.b(str, i, i2, str2, byteBuffer, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        b.c(str, i, i2, str2, byteBuffer, str3);
    }

    private RangerResult e(final String str, final int i, final int i2, final String str2, final ByteBuffer byteBuffer, final String str3) {
        RangerResult rangerResult = new RangerResult(0, "");
        if (b != null) {
            e.post(new Runnable() { // from class: com.titan.ranger.c
                @Override // java.lang.Runnable
                public final void run() {
                    JniHandler.c(str, i, i2, str2, byteBuffer, str3);
                }
            });
        }
        return rangerResult;
    }

    private RangerResult f(final String str, final int i, final int i2, final String str2, final ByteBuffer byteBuffer, final String str3) {
        RangerResult rangerResult = new RangerResult(0, "");
        if (b != null) {
            e.post(new Runnable() { // from class: com.titan.ranger.b
                @Override // java.lang.Runnable
                public final void run() {
                    JniHandler.d(str, i, i2, str2, byteBuffer, str3);
                }
            });
        }
        return rangerResult;
    }

    private RangerResult g(String str, String str2, long j) {
        RangerResult rangerResult = new RangerResult(0, "");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            rangerResult.setErr(22);
        } else {
            a aVar = a[0];
            if (aVar != null) {
                rangerResult.setErr(aVar.k(str, str2, j));
            }
        }
        return rangerResult;
    }

    private RangerResult h(int i, String str, Object obj, long j) {
        RangerResult rangerResult = new RangerResult(0, "");
        if (obj instanceof Status) {
            a aVar = a[i];
            if (aVar != null && i == aVar.m()) {
                rangerResult.setErr(aVar.o(i, str, (Status) obj, j));
            }
        } else {
            rangerResult.setErr(22);
        }
        return rangerResult;
    }

    private RangerResult i(int i, String str, String str2, String str3) {
        RangerResult rangerResult = new RangerResult(0, "");
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            rangerResult.setErr(22);
        } else if (!str.equals("app_api") || b == null) {
            a aVar = a[i];
            if (aVar != null && i == aVar.m()) {
                rangerResult.setErr(aVar.l(i, str, str2, str3));
            }
        } else {
            AppApi appApi = (AppApi) cc.c.a().fromJson(str2, AppApi.class);
            appApi.setTitan_ver(m0.l.c() + "-[" + NativeJni.d + "]");
            b.a(str, appApi, str3);
        }
        return rangerResult;
    }

    public static void j(zb.a aVar) {
        b = aVar;
        if (c) {
            return;
        }
        d.start();
        e = new Handler(d.getLooper());
        c = true;
    }

    public static void k(int i, a aVar) {
        a[i] = aVar;
    }

    private RangerResult l(int i, String str, String str2, int i2) {
        RangerResult rangerResult = new RangerResult(0, "");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            rangerResult.setErr(22);
        } else {
            a aVar = a[i];
            if (aVar != null && i == aVar.m()) {
                rangerResult.setErr(aVar.n(str, str2, i2));
            }
        }
        return rangerResult;
    }
}
