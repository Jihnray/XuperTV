package e9;

import android.view.View;
import androidx.fragment.app.o;
import androidx.fragment.app.x;
import ca.j1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends androidx.fragment.app.d {
    public Map<Integer, View> C0 = new LinkedHashMap();

    public void C9() {
        this.C0.clear();
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    public void B9(o oVar, String str) {
        k.f(oVar, "manager");
        j1 j1Var = j1.a;
        k.e(androidx.fragment.app.d.class, "clazz");
        j1Var.a(androidx.fragment.app.d.class, this, "mDismissed", Boolean.FALSE);
        j1Var.a(androidx.fragment.app.d.class, this, "mShownByMe", Boolean.TRUE);
        x xVarM = oVar.m();
        if (xVarM != null) {
            xVarM.d(this, str);
        }
        if (xVarM != null) {
            xVarM.h();
        }
    }
}
