package com.open.leanback.widget;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class n {
    private int a = 0;
    private int b = 100;
    private l.g<String, SparseArray<Parcelable>> c;

    protected void a() {
        int i = this.a;
        if (i == 2) {
            if (this.b <= 0) {
                throw new IllegalArgumentException();
            }
            l.g<String, SparseArray<Parcelable>> gVar = this.c;
            if (gVar == null || gVar.e() != this.b) {
                this.c = new l.g<>(this.b);
                return;
            }
            return;
        }
        if (i != 3 && i != 1) {
            this.c = null;
            return;
        }
        l.g<String, SparseArray<Parcelable>> gVar2 = this.c;
        if (gVar2 == null || gVar2.e() != Integer.MAX_VALUE) {
            this.c = new l.g<>(Integer.MAX_VALUE);
        }
    }

    public void b() {
        l.g<String, SparseArray<Parcelable>> gVar = this.c;
        if (gVar != null) {
            gVar.c();
        }
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public final void f(Bundle bundle) {
        l.g<String, SparseArray<Parcelable>> gVar = this.c;
        if (gVar == null || bundle == null) {
            return;
        }
        gVar.c();
        for (String str : bundle.keySet()) {
            this.c.f(str, bundle.getSparseParcelableArray(str));
        }
    }

    public final void g(View view, int i) {
        if (this.c != null) {
            SparseArray<Parcelable> sparseArray = (SparseArray) this.c.g(e(i));
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
            }
        }
    }

    public void h(int i) {
        l.g<String, SparseArray<Parcelable>> gVar = this.c;
        if (gVar == null || gVar.i() == 0) {
            return;
        }
        this.c.g(e(i));
    }

    public final Bundle i() {
        l.g<String, SparseArray<Parcelable>> gVar = this.c;
        if (gVar == null || gVar.i() == 0) {
            return null;
        }
        Map mapK = this.c.k();
        Bundle bundle = new Bundle();
        for (Map.Entry entry : mapK.entrySet()) {
            bundle.putSparseParcelableArray((String) entry.getKey(), (SparseArray) entry.getValue());
        }
        return bundle;
    }

    public final void j(View view, int i) {
        int i2 = this.a;
        if (i2 == 1) {
            h(i);
        } else if (i2 == 2 || i2 == 3) {
            l(view, i);
        }
    }

    public final Bundle k(Bundle bundle, View view, int i) {
        if (this.a != 0) {
            String strE = e(i);
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            view.saveHierarchyState(sparseArray);
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray(strE, sparseArray);
        }
        return bundle;
    }

    protected final void l(View view, int i) {
        if (this.c != null) {
            String strE = e(i);
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            view.saveHierarchyState(sparseArray);
            this.c.f(strE, sparseArray);
        }
    }

    public final void m(int i) {
        this.b = i;
        a();
    }

    public final void n(int i) {
        this.a = i;
        a();
    }

    static String e(int i) {
        return Integer.toString(i);
    }
}
