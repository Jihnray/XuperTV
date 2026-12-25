package av;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.widget.ImageView;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f207b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.f207b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:114:? */
    /* JADX WARN: Code duplicated, block: B:116:? */
    /* JADX WARN: Code duplicated, block: B:38:0x0099 */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:53:0x0100 */
    /* JADX WARN: Code duplicated, block: B:55:0x0104 */
    /* JADX WARN: Code duplicated, block: B:56:0x0105 */
    /* JADX WARN: Code duplicated, block: B:62:0x0114 */
    /* JADX WARN: Code duplicated, block: B:64:0x011b */
    /* JADX WARN: Code duplicated, block: B:65:0x0120 */
    /* JADX WARN: Code duplicated, block: B:68:0x0127 */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0114, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        String strTrim;
        String strTrim2;
        String strTrim3;
        String string;
        Bitmap bitmapC;
        boolean zEquals = false;
        switch (this.a) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f207b;
                if (pendingResult != null) {
                    try {
                        pendingResult.finish();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            case 1:
                try {
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused2) {
                }
                ((Runnable) this.f207b).run();
                return;
            case 2:
                ((r6.r) this.f207b).n3(false);
                return;
            case 3:
                b0 b0Var = (b0) this.f207b;
                if (b0Var.d.getCurrentFocus() == null) {
                    b0Var.a.requestFocus();
                    return;
                }
                return;
            case 4:
                try {
                    JSONObject jSONObject = n.V;
                    if (jSONObject == null) {
                        ExecutorService executorService = d1.a;
                        long jMax = Math.max(0L, 3500L) + System.currentTimeMillis();
                        synchronized (d1.g) {
                            while (d1.p) {
                                long jCurrentTimeMillis = jMax - System.currentTimeMillis();
                                if (jCurrentTimeMillis > 0) {
                                    try {
                                        d1.g.wait(jCurrentTimeMillis);
                                    } catch (InterruptedException unused3) {
                                        Thread.currentThread().interrupt();
                                        jSONObject = n.V;
                                        if (jSONObject == null) {
                                            d1.b(6000L);
                                            jSONObject = n.V;
                                        }
                                        if (jSONObject == null) {
                                            return;
                                        }
                                        strTrim = jSONObject.optString("id", "").trim();
                                        strTrim2 = jSONObject.optString("telegram_url", "").trim();
                                        strTrim3 = jSONObject.optString("donate_url", "").trim();
                                        if (TextUtils.isEmpty(strTrim)) {
                                            return;
                                        }
                                        if (TextUtils.isEmpty(strTrim2)) {
                                        }
                                        string = ((Activity) this.f207b).getApplicationContext().getSharedPreferences("x5_remote_config", 0).getString("seen_notice_id", "");
                                        if (b.l()) {
                                            if (string != null) {
                                                string = "";
                                            }
                                            try {
                                                zEquals = "1".equals(b.i(string));
                                                break;
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        if (zEquals) {
                                            if (TextUtils.isEmpty(strTrim2)) {
                                                bitmapC = null;
                                            } else {
                                                bitmapC = h0.c(strTrim2);
                                            }
                                            new Handler(Looper.getMainLooper()).postDelayed(new u(this, jSONObject, bitmapC, TextUtils.isEmpty(strTrim3) ? null : h0.c(strTrim3)), 350L);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            break;
                        }
                        jSONObject = n.V;
                    }
                    if (jSONObject == null) {
                        d1.b(6000L);
                        jSONObject = n.V;
                    }
                    if (jSONObject == null && jSONObject.optBoolean("enabled", false)) {
                        strTrim = jSONObject.optString("id", "").trim();
                        strTrim2 = jSONObject.optString("telegram_url", "").trim();
                        strTrim3 = jSONObject.optString("donate_url", "").trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            if (TextUtils.isEmpty(strTrim2) || !TextUtils.isEmpty(strTrim3)) {
                                string = ((Activity) this.f207b).getApplicationContext().getSharedPreferences("x5_remote_config", 0).getString("seen_notice_id", "");
                                if (b.l()) {
                                    if (string != null) {
                                        string = "";
                                    }
                                    try {
                                        zEquals = "1".equals(b.i(string));
                                        break;
                                    } catch (Throwable unused5) {
                                    }
                                }
                                if (zEquals) {
                                    return;
                                }
                                if (TextUtils.isEmpty(strTrim2)) {
                                    bitmapC = h0.c(strTrim2);
                                } else {
                                    bitmapC = null;
                                }
                                new Handler(Looper.getMainLooper()).postDelayed(new u(this, jSONObject, bitmapC, TextUtils.isEmpty(strTrim3) ? null : h0.c(strTrim3)), 350L);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            case 5:
                d0 d0Var = (d0) ((w) this.f207b).e;
                try {
                    if (d0Var.isShowing()) {
                        d0Var.dismiss();
                        return;
                    }
                    return;
                } catch (Throwable unused6) {
                    return;
                }
            case 6:
                g0 g0Var = (g0) this.f207b;
                ImageView imageView = g0Var.g;
                imageView.setImageBitmap(g0Var.f);
                imageView.animate().alpha(1.0f).setDuration(110L).start();
                return;
            case 7:
                g0 g0Var2 = (g0) this.f207b;
                ImageView imageView2 = g0Var2.g;
                imageView2.setImageBitmap(g0Var2.f);
                imageView2.animate().alpha(1.0f).setDuration(110L).start();
                return;
            default:
                try {
                    ((c8.r) this.f207b).L2(false);
                    return;
                } catch (Throwable unused7) {
                    return;
                }
        }
    }
}
