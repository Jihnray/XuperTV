package wc;

import android.view.View;
import android.widget.TextView;
import h9.a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class d<P extends h9.a> extends g9.d<P> {
    public Map<Integer, View> y0 = new LinkedHashMap();

    public abstract void E9(TextView textView, TextView textView2);

    public abstract boolean F9();

    public abstract void G9(String str);

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public void k9() {
        this.y0.clear();
    }
}
