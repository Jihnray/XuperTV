package v2;

import android.view.View;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static final void a(RelativeLayout.LayoutParams layoutParams, View view) {
        k.f(layoutParams, "<this>");
        k.f(view, "view");
        int id = view.getId();
        if (id != -1) {
            layoutParams.addRule(3, id);
            return;
        }
        throw new p2.b("Id is not set for " + view);
    }
}
