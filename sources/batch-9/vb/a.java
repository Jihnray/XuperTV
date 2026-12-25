package vb;

import android.app.Activity;
import android.app.Fragment;
import android.view.View;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements wb.a {
    @Override // wb.a
    public <T> T a(String str, Object obj, sb.b bVar) {
        View viewL7;
        if (bVar == null || bVar.a() == 0) {
            return null;
        }
        if (obj instanceof View) {
            return (T) ((View) obj).findViewById(bVar.a());
        }
        if (obj instanceof Activity) {
            return (T) ((Activity) obj).findViewById(bVar.a());
        }
        if (obj instanceof Fragment) {
            View view = ((Fragment) obj).getView();
            k.c(view);
            return (T) view.findViewById(bVar.a());
        }
        if (!(obj instanceof androidx.fragment.app.Fragment) || (viewL7 = ((androidx.fragment.app.Fragment) obj).l7()) == null) {
            return null;
        }
        return (T) viewL7.findViewById(bVar.a());
    }
}
