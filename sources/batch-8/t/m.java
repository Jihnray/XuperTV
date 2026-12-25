package t;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import androidx.appcompat.widget.h0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m {
    public static boolean a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ((UserManager) h0.a(context, UserManager.class)).isUserUnlocked();
        }
        return true;
    }
}
