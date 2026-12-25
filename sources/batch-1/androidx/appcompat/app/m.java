package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m extends Dialog implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.core.view.s.a f508b;

    class a implements androidx.core.view.s.a {
        a() {
        }

        @Override // androidx.core.view.s.a
        public boolean L2(KeyEvent keyEvent) {
            return m.this.c(keyEvent);
        }
    }

    @Override // androidx.appcompat.app.d
    public void J0(g.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public g.b Y1(g.b.a aVar) {
        return null;
    }

    @Override // androidx.appcompat.app.d
    public void Z1(g.b bVar) {
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        a().A(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().E(charSequence);
    }

    private static int b(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public e a() {
        if (this.f507a == null) {
            this.f507a = e.h(this, this);
        }
        return this.f507a;
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().B(view);
    }

    public m(Context context, int i) {
        super(context, b(context, i));
        this.f508b = new a();
        e eVarA = a();
        eVarA.D(b(context, i));
        eVarA.q(null);
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().d(view, layoutParams);
    }

    boolean c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean d(int i) {
        return a().z(i);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        a().r();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.s.e(this.f508b, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) a().i(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        a().o();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        a().n();
        super.onCreate(bundle);
        a().q(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        a().w();
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().C(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        a().E(getContext().getString(i));
    }
}
