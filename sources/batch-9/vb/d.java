package vb;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements wb.a {
    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T b(Object obj, String str) {
        if (obj == 0 || str == null) {
            return null;
        }
        String name = obj.getClass().getName();
        k.e(name, "value.javaClass.name");
        if (e.b(name, str)) {
            return obj;
        }
        if (k.a(obj.getClass().getName(), "java.lang.String") || k.a(obj.getClass().getName(), "kotlin.String")) {
            try {
                return (T) e.c(str, obj.toString());
            } catch (NumberFormatException unused) {
            }
        }
        if ((obj instanceof Serializable) || (obj instanceof Parcelable)) {
            return obj;
        }
        String name2 = obj.getClass().getName();
        k.e(name2, "value.javaClass.name");
        boolean z = false;
        if (l.s(name2, '$', false, 2, null)) {
            Class clsA = e.a(str);
            if (!k.a(clsA != null ? clsA.getName() : null, obj.getClass().getName())) {
                Class clsA2 = e.a(str);
                if (clsA2 != null && clsA2.isAssignableFrom(obj.getClass())) {
                    z = true;
                }
                if (z) {
                }
            }
            return obj;
        }
        return null;
    }

    @Override // wb.a
    public <T> T a(String str, Object obj, sb.b bVar) {
        Bundle extras;
        boolean z = false;
        if (bVar != null && bVar.a() == 0) {
            z = true;
        }
        Object obj2 = null;
        if (!z) {
            return null;
        }
        if (obj instanceof Activity) {
            Intent intent = ((Activity) obj).getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                obj2 = extras.get(bVar.b());
            }
            return (T) b(obj2, str);
        }
        if (obj instanceof Fragment) {
            Bundle arguments = ((Fragment) obj).getArguments();
            return (T) b(arguments != null ? arguments.get(bVar.b()) : null, str);
        }
        if (!(obj instanceof androidx.fragment.app.Fragment)) {
            return null;
        }
        Bundle bundleE6 = ((androidx.fragment.app.Fragment) obj).E6();
        return (T) b(bundleE6 != null ? bundleE6.get(bVar.b()) : null, str);
    }
}
