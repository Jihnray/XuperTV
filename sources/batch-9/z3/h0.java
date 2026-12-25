package z3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h0 extends Fragment implements e {
    private static final WeakHashMap r0 = new WeakHashMap();
    private final Map o0 = Collections.synchronizedMap(new l.a());
    private int p0 = 0;
    private Bundle q0;

    public static h0 l9(androidx.fragment.app.e eVar) {
        h0 h0Var;
        WeakHashMap weakHashMap = r0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(eVar);
        if (weakReference != null && (h0Var = (h0) weakReference.get()) != null) {
            return h0Var;
        }
        try {
            h0 h0Var2 = (h0) eVar.a4().h0("SupportLifecycleFragmentImpl");
            if (h0Var2 == null || h0Var2.x7()) {
                h0Var2 = new h0();
                eVar.a4().m().d(h0Var2, "SupportLifecycleFragmentImpl").h();
            }
            weakHashMap.put(eVar, new WeakReference(h0Var2));
            return h0Var2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // z3.e
    public final void a1(String str, LifecycleCallback lifecycleCallback) {
        if (this.o0.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.o0.put(str, lifecycleCallback);
        if (this.p0 > 0) {
            new n4.e(Looper.getMainLooper()).post(new g0(this, lifecycleCallback, str));
        }
    }

    @Override // z3.e
    public final <T extends LifecycleCallback> T e3(String str, Class<T> cls) {
        return cls.cast(this.o0.get(str));
    }

    public final void E7(int i, int i2, Intent intent) {
        super.E7(i, i2, intent);
        Iterator it = this.o0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i, i2, intent);
        }
    }

    public final void J7(Bundle bundle) {
        Bundle bundle2;
        super.J7(bundle);
        this.p0 = 1;
        this.q0 = bundle;
        for (Map.Entry entry : this.o0.entrySet()) {
            LifecycleCallback lifecycleCallback = (LifecycleCallback) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            lifecycleCallback.f(bundle2);
        }
    }

    public final void O7() {
        super.O7();
        this.p0 = 5;
        Iterator it = this.o0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    public final void e8() {
        super.e8();
        this.p0 = 3;
        Iterator it = this.o0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    public final void f8(Bundle bundle) {
        super.f8(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.o0.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public final void g8() {
        super.g8();
        this.p0 = 2;
        Iterator it = this.o0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    public final void h8() {
        super.h8();
        this.p0 = 4;
        Iterator it = this.o0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }

    @Override // z3.e
    public final /* synthetic */ Activity m3() {
        return z6();
    }

    public final void w6(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.w6(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.o0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }
}
