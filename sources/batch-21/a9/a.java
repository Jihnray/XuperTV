package a9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.mobile.autoupdate.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    public static void a(Context context, String str, int i) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_upgrade_toast, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.tv_upgrade_toast)).setText(str);
        Toast toast = new Toast(context);
        u2.a.a(toast);
        toast.setView(viewInflate);
        toast.setDuration(i);
        toast.setGravity(17, 0, 0);
        toast.show();
    }
}
