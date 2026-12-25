package ca;

import android.app.Activity;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.module.R$id;
import com.module.R$layout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class s1 {
    private static String a = "";
    private static long b;

    public static void a() {
        if (Build.VERSION.SDK_INT < 21 || ((Boolean) l1.b.c().f("app_media_codec", Boolean.FALSE)).booleanValue()) {
            return;
        }
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            arrayList.add(mediaCodecInfo.getName());
        }
        p1.a.h(j(arrayList, 3));
        l1.b.c().h("app_media_codec", Boolean.TRUE);
    }

    public static String c() throws Exception {
        String strB = (String) eb.e0.a.k("KEY_APP_CHANNEL", "");
        if (TextUtils.isEmpty(strB)) {
            strB = h8.g.b(d9.b.e);
        }
        if (strB == null) {
            strB = "default";
        }
        return "?cc=" + a.a(strB, "b7dd0cbae57072d2", a.b());
    }

    public static boolean e(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
    }

    public static Long b() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return Long.valueOf(Long.valueOf(statFs.getAvailableBlocksLong()).longValue() * Long.valueOf(statFs.getBlockSizeLong()).longValue());
    }

    public static String d() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public static void f(Context context, String str, int... iArr) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_toast, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.textView_txt);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.imageView_img);
        textView.setText(str);
        if (iArr != null && iArr.length > 0) {
            imageView.setBackgroundResource(iArr[0]);
        }
        Toast toastMakeText = Toast.makeText(context, str, 1);
        u2.a.a(toastMakeText);
        toastMakeText.setGravity(80, 0, bd.b.g(140));
        toastMakeText.setView(viewInflate);
        if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
            toastMakeText.show();
        }
    }

    public static void g(Context context, String str, int... iArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (context != null) {
            if (!a.equals(str) || jElapsedRealtime - b >= 2500) {
                b = jElapsedRealtime;
                a = str;
                View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_play_not_vip_toast, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R$id.textView_txt);
                ImageView imageView = (ImageView) viewInflate.findViewById(R$id.imageView_img);
                textView.setText(str);
                if (iArr != null && iArr.length > 0) {
                    imageView.setBackgroundResource(iArr[0]);
                }
                Toast toastMakeText = Toast.makeText(context, str, 1);
                u2.a.a(toastMakeText);
                toastMakeText.setGravity(80, 0, bd.b.g(240));
                toastMakeText.setView(viewInflate);
                toastMakeText.show();
            }
        }
    }

    public static void h(Context context, String str, int... iArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (context != null) {
            if (!a.equals(str) || jElapsedRealtime - b >= 2500) {
                b = jElapsedRealtime;
                a = str;
                View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_toast, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R$id.textView_txt);
                ImageView imageView = (ImageView) viewInflate.findViewById(R$id.imageView_img);
                textView.setText(str);
                if (iArr != null && iArr.length > 0) {
                    imageView.setBackgroundResource(iArr[0]);
                }
                Toast toastMakeText = Toast.makeText(context, str, 1);
                u2.a.a(toastMakeText);
                toastMakeText.setGravity(80, 0, bd.b.g(240));
                toastMakeText.setView(viewInflate);
                if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                    toastMakeText.show();
                }
            }
        }
    }

    public static void i(Context context, String str, int... iArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (context != null) {
            if (!a.equals(str) || jElapsedRealtime - b >= 2500) {
                b = jElapsedRealtime;
                a = str;
                View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_toast, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R$id.textView_txt);
                ImageView imageView = (ImageView) viewInflate.findViewById(R$id.imageView_img);
                textView.setText(str);
                if (iArr != null && iArr.length > 0) {
                    imageView.setBackgroundResource(iArr[0]);
                }
                Toast toastMakeText = Toast.makeText(context, str, 1);
                u2.a.a(toastMakeText);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.setView(viewInflate);
                if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                    toastMakeText.show();
                }
            }
        }
    }

    private static <T> List<List<T>> j(List<T> list, int i) {
        int i2;
        int size = list.size();
        if (size % i == 0) {
            i2 = size / i;
        } else {
            i2 = (size / i) + 1;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 * i;
            i3++;
            arrayList.add(list.subList(i4, Math.min(i3 * i, size)));
        }
        return arrayList;
    }
}
