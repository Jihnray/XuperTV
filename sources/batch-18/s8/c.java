package s8;

import android.view.KeyEvent;
import android.view.View;
import h9.a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c<P extends h9.a> extends g9.d<P> {
    public Map<Integer, View> A0 = new LinkedHashMap();
    private ee.a<td.t> y0;
    private ee.a<td.t> z0;

    protected abstract boolean F9();

    public boolean G9() {
        return false;
    }

    public boolean H9() {
        return false;
    }

    public boolean I9() {
        return false;
    }

    public boolean J9() {
        return false;
    }

    public boolean K9() {
        return false;
    }

    public void L9() {
    }

    public void M9() {
    }

    public void P9(int i, boolean z) {
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public void k9() {
        this.A0.clear();
    }

    protected final ee.a<td.t> E9() {
        return this.y0;
    }

    public final void N9(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.y0 = aVar;
    }

    public final void O9(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.z0 = aVar;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        td.t tVar = null;
        if (i != 19) {
            if (i == 21 && F9()) {
                ee.a<td.t> aVar = this.y0;
                if (aVar != null) {
                    aVar.invoke();
                    tVar = td.t.a;
                }
                return tVar != null;
            }
        } else if (G9()) {
            ee.a<td.t> aVar2 = this.z0;
            if (aVar2 != null) {
                aVar2.invoke();
                tVar = td.t.a;
            }
            return tVar != null;
        }
        return false;
    }
}
