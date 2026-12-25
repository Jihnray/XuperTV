package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j extends Activity implements androidx.lifecycle.i, androidx.core.view.s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l.i<Class<Object>, Object> f1176a = new l.i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.lifecycle.j f1177b = new androidx.lifecycle.j(this);

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        this.f1177b.j(androidx.lifecycle.d.b.c);
        super.onSaveInstanceState(bundle);
    }

    public androidx.lifecycle.d q0() {
        return this.f1177b;
    }

    @Override // androidx.core.view.s.a
    public boolean L2(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView != null && androidx.core.view.s.d(decorView, keyEvent)) {
            return true;
        }
        return androidx.core.view.s.e(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView != null && androidx.core.view.s.d(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.lifecycle.q.e(this);
    }
}
