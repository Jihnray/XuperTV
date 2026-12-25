package u2;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.WindowManager;
import android.widget.Toast;
import java.lang.reflect.Field;
import o2.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {

    /* JADX INFO: renamed from: u2.a$a, reason: collision with other inner class name */
    private static class HandlerC0005a extends Handler {
        private final Handler a;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Handler handler = this.a;
            if (handler != null) {
                try {
                    handler.handleMessage(message);
                } catch (WindowManager.BadTokenException unused) {
                }
            }
        }

        public HandlerC0005a(Handler handler) {
            super(handler.getLooper());
            this.a = handler;
        }
    }

    public static void a(Toast toast) {
        if (Build.VERSION.SDK_INT >= 26) {
            return;
        }
        try {
            Field declaredField = toast.getClass().getDeclaredField("mTN");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(toast);
            Field declaredField2 = obj.getClass().getDeclaredField("mHandler");
            declaredField2.setAccessible(true);
            Handler handler = (Handler) declaredField2.get(obj);
            if (handler instanceof HandlerC0005a) {
                return;
            }
            declaredField2.set(obj, new HandlerC0005a(handler));
        } catch (Exception e) {
            e.printStackTrace();
            b.a(e, "FIX TOAST FAIL");
        }
    }
}
