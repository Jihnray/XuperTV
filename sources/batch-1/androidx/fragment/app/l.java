package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l<E> extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f1599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f1601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1602d;
    final o e;

    l(e eVar) {
        this(eVar, eVar, new Handler(), 0);
    }

    @Override // androidx.fragment.app.g
    public View c(int i) {
        return null;
    }

    @Override // androidx.fragment.app.g
    public boolean d() {
        return true;
    }

    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract E i();

    @Deprecated
    public void k(Fragment fragment, String[] strArr, int i) {
    }

    public boolean l(Fragment fragment) {
        return true;
    }

    public boolean m(String str) {
        return false;
    }

    public void n(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.a.k(this.f1600b, intent, bundle);
    }

    public void o() {
    }

    l(Activity activity, Context context, Handler handler, int i) {
        this.e = new p();
        this.f1599a = activity;
        this.f1600b = (Context) w.g.h(context, "context == null");
        this.f1601c = (Handler) w.g.h(handler, "handler == null");
        this.f1602d = i;
    }

    Activity e() {
        return this.f1599a;
    }

    Context f() {
        return this.f1600b;
    }

    Handler g() {
        return this.f1601c;
    }

    public LayoutInflater j() {
        return LayoutInflater.from(this.f1600b);
    }
}
