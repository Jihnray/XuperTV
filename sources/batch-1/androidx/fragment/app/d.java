package androidx.fragment.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private boolean A0;
    private boolean mDismissed;
    private boolean mShownByMe;
    private Handler o0;
    private boolean x0;
    private Dialog z0;
    private Runnable p0 = new a();
    private DialogInterface.OnCancelListener q0 = new b();
    private DialogInterface.OnDismissListener r0 = new c();
    private int s0 = 0;
    private int t0 = 0;
    private boolean u0 = true;
    private boolean v0 = true;
    private int w0 = -1;
    private androidx.lifecycle.o<androidx.lifecycle.i> y0 = new C0025d();
    private boolean B0 = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            d.this.r0.onDismiss(d.this.z0);
        }
    }

    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            if (d.this.z0 != null) {
                d dVar = d.this;
                dVar.onCancel(dVar.z0);
            }
        }
    }

    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            if (d.this.z0 != null) {
                d dVar = d.this;
                dVar.onDismiss(dVar.z0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$d, reason: collision with other inner class name */
    class C0025d implements androidx.lifecycle.o<androidx.lifecycle.i> {
        C0025d() {
        }

        @Override // androidx.lifecycle.o
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(androidx.lifecycle.i iVar) {
            if (iVar == null || !d.this.v0) {
                return;
            }
            View viewM8 = d.this.M8();
            if (viewM8.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (d.this.z0 != null) {
                if (o.F0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + d.this.z0);
                }
                d.this.z0.setContentView(viewM8);
            }
        }
    }

    class e extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f1512a;

        e(g gVar) {
            this.f1512a = gVar;
        }

        @Override // androidx.fragment.app.g
        public View c(int i) {
            return this.f1512a.d() ? this.f1512a.c(i) : d.this.t9(i);
        }

        @Override // androidx.fragment.app.g
        public boolean d() {
            return this.f1512a.d() || d.this.u9();
        }
    }

    public int A9(x xVar, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        xVar.d(this, str);
        this.A0 = false;
        int iG = xVar.g();
        this.w0 = iG;
        return iG;
    }

    public void B9(o oVar, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        x xVarM = oVar.m();
        xVarM.d(this, str);
        xVarM.g();
    }

    public void m9() {
        o9(false, false);
    }

    public void n9() {
        o9(true, false);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    public Dialog s9(Bundle bundle) {
        if (o.F0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(K8(), q9());
    }

    public void y9(int i, int i2) {
        if (o.F0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i + ", " + i2);
        }
        this.s0 = i;
        if (i == 2 || i == 3) {
            this.t0 = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.t0 = i2;
        }
    }

    public void z9(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    private void o9(boolean z2, boolean z3) {
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!z3) {
                if (Looper.myLooper() == this.o0.getLooper()) {
                    onDismiss(this.z0);
                } else {
                    this.o0.post(this.p0);
                }
            }
        }
        this.A0 = true;
        if (this.w0 >= 0) {
            U6().V0(this.w0, 1);
            this.w0 = -1;
            return;
        }
        x xVarM = U6().m();
        xVarM.p(this);
        if (z2) {
            xVarM.h();
        } else {
            xVarM.g();
        }
    }

    private void v9(Bundle bundle) {
        if (this.v0 && !this.B0) {
            try {
                this.x0 = true;
                Dialog dialogS9 = s9(bundle);
                this.z0 = dialogS9;
                if (this.v0) {
                    z9(dialogS9, this.s0);
                    Context contextG6 = G6();
                    if (contextG6 instanceof Activity) {
                        this.z0.setOwnerActivity((Activity) contextG6);
                    }
                    this.z0.setCancelable(this.u0);
                    this.z0.setOnCancelListener(this.q0);
                    this.z0.setOnDismissListener(this.r0);
                    this.B0 = true;
                } else {
                    this.z0 = null;
                }
            } finally {
                this.x0 = false;
            }
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.A0) {
            return;
        }
        if (o.F0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        o9(true, true);
    }

    public Dialog p9() {
        return this.z0;
    }

    public int q9() {
        return this.t0;
    }

    public boolean r9() {
        return this.u0;
    }

    View t9(int i) {
        Dialog dialog = this.z0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    boolean u9() {
        return this.B0;
    }

    public void w9(boolean z2) {
        this.u0 = z2;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(z2);
        }
    }

    public void x9(boolean z2) {
        this.v0 = z2;
    }

    @Override // androidx.fragment.app.Fragment
    public void G7(Context context) {
        super.G7(context);
        m7().e(this.y0);
        if (!this.mShownByMe) {
            this.mDismissed = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void J7(Bundle bundle) {
        boolean z2;
        super.J7(bundle);
        this.o0 = new Handler();
        if (this.x == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v0 = z2;
        if (bundle != null) {
            this.s0 = bundle.getInt("android:style", 0);
            this.t0 = bundle.getInt("android:theme", 0);
            this.u0 = bundle.getBoolean("android:cancelable", true);
            this.v0 = bundle.getBoolean("android:showsDialog", this.v0);
            this.w0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Q7() {
        super.Q7();
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = true;
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!this.mDismissed) {
                onDismiss(this.z0);
            }
            this.z0 = null;
            this.B0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void R7() {
        super.R7();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
        m7().h(this.y0);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater S7(Bundle bundle) {
        LayoutInflater layoutInflaterS7 = super.S7(bundle);
        if (this.v0 && !this.x0) {
            v9(bundle);
            if (o.F0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.z0;
            if (dialog != null) {
                return layoutInflaterS7.cloneInContext(dialog.getContext());
            }
            return layoutInflaterS7;
        }
        if (o.F0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.v0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
            } else {
                Log.d("FragmentManager", "mCreatingDialog = true: " + str);
            }
        }
        return layoutInflaterS7;
    }

    @Override // androidx.fragment.app.Fragment
    public void f8(Bundle bundle) {
        super.f8(bundle);
        Dialog dialog = this.z0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.s0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.t0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z2 = this.u0;
        if (!z2) {
            bundle.putBoolean("android:cancelable", z2);
        }
        boolean z3 = this.v0;
        if (!z3) {
            bundle.putBoolean("android:showsDialog", z3);
        }
        int i3 = this.w0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void g8() {
        super.g8();
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = false;
            dialog.show();
            View decorView = this.z0.getWindow().getDecorView();
            androidx.lifecycle.x.a(decorView, this);
            androidx.lifecycle.y.a(decorView, this);
            i0.d.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void h8() {
        super.h8();
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void j8(Bundle bundle) {
        Bundle bundle2;
        super.j8(bundle);
        if (this.z0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.z0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    void q8(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.q8(layoutInflater, viewGroup, bundle);
        if (this.H == null && this.z0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.z0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    g v6() {
        return new e(super.v6());
    }
}
