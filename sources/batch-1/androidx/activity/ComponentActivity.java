package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.result.f;
import androidx.core.app.j;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import androidx.lifecycle.q;
import androidx.lifecycle.v;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ComponentActivity extends j implements w, i0.c, androidx.activity.c, androidx.activity.result.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private v f324f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f326h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final c.a f322c = new c.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.lifecycle.j f323d = new androidx.lifecycle.j(this);
    final i0.b e = i0.b.a(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final OnBackPressedDispatcher f325g = new OnBackPressedDispatcher(new a());
    private final AtomicInteger i = new AtomicInteger();
    private final androidx.activity.result.d j = new b();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            }
        }
    }

    class b extends androidx.activity.result.d {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f331a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d.a.C0031a f332b;

            a(int i, d.a.C0031a c0031a) {
                this.f331a = i;
                this.f332b = c0031a;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.c(this.f331a, this.f332b.a());
            }
        }

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$b$b, reason: collision with other inner class name */
        class RunnableC0006b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f334a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ IntentSender.SendIntentException f335b;

            RunnableC0006b(int i, IntentSender.SendIntentException sendIntentException) {
                this.f334a = i;
                this.f335b = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.b(this.f334a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f335b));
            }
        }

        b() {
        }

        @Override // androidx.activity.result.d
        public <I, O> void f(int i, d.a<I, O> aVar, I i2, androidx.core.app.d dVar) {
            Bundle bundle;
            ComponentActivity componentActivity = ComponentActivity.this;
            d.a.C0031a<O> c0031aB = aVar.b(componentActivity, i2);
            if (c0031aB != null) {
                new Handler(Looper.getMainLooper()).post(new a(i, c0031aB));
                return;
            }
            Intent intentA = aVar.a(componentActivity, i2);
            if (intentA.getExtras() != null && intentA.getExtras().getClassLoader() == null) {
                intentA.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                Bundle bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                bundle = bundleExtra;
            } else {
                bundle = null;
            }
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                androidx.core.app.c.n(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
                androidx.core.app.c.p(componentActivity, intentA, i, bundle);
                return;
            }
            f fVar = (f) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                androidx.core.app.c.q(componentActivity, fVar.d(), i, fVar.a(), fVar.b(), fVar.c(), 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0006b(i, e));
            }
        }
    }

    class c implements androidx.savedstate.a.c {
        c() {
        }

        @Override // androidx.savedstate.a.c
        @SuppressLint({"SyntheticAccessor"})
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            ComponentActivity.this.j.h(bundle);
            return bundle;
        }
    }

    class d implements c.b {
        d() {
        }

        @Override // c.b
        @SuppressLint({"SyntheticAccessor"})
        public void a(Context context) {
            Bundle bundleB = ComponentActivity.this.G3().b("android:support:activity-result");
            if (bundleB != null) {
                ComponentActivity.this.j.g(bundleB);
            }
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        v f340b;

        e() {
        }
    }

    @Deprecated
    public Object Y3() {
        return null;
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        W3();
        super.setContentView(i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // androidx.activity.result.e
    public final androidx.activity.result.d F1() {
        return this.j;
    }

    @Override // i0.c
    public final androidx.savedstate.a G3() {
        return this.e.b();
    }

    public final void S3(c.b bVar) {
        this.f322c.a(bVar);
    }

    void U3() {
        if (this.f324f == null) {
            e eVar = (e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.f324f = eVar.f340b;
            }
            if (this.f324f == null) {
                this.f324f = new v();
            }
        }
    }

    @Override // android.app.Activity
    @Deprecated
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (this.j.b(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f325g.c();
    }

    @Override // androidx.core.app.j, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.e.d(bundle);
        this.f322c.c(this);
        super.onCreate(bundle);
        q.e(this);
        int i = this.f326h;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.j.b(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // androidx.core.app.j, androidx.lifecycle.i
    public androidx.lifecycle.d q0() {
        return this.f323d;
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // androidx.activity.c
    public final OnBackPressedDispatcher z0() {
        return this.f325g;
    }

    public ComponentActivity() {
        if (q0() != null) {
            int i = Build.VERSION.SDK_INT;
            q0().a(new g() { // from class: androidx.activity.ComponentActivity.3
                @Override // androidx.lifecycle.g
                public void onStateChanged(i iVar, androidx.lifecycle.d.a aVar) {
                    if (aVar == androidx.lifecycle.d.a.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                        if (viewPeekDecorView != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                        }
                    }
                }
            });
            q0().a(new g() { // from class: androidx.activity.ComponentActivity.4
                @Override // androidx.lifecycle.g
                public void onStateChanged(i iVar, androidx.lifecycle.d.a aVar) {
                    if (aVar == androidx.lifecycle.d.a.ON_DESTROY) {
                        ComponentActivity.this.f322c.b();
                        if (ComponentActivity.this.isChangingConfigurations()) {
                            return;
                        }
                        ComponentActivity.this.c3().a();
                    }
                }
            });
            q0().a(new g() { // from class: androidx.activity.ComponentActivity.5
                @Override // androidx.lifecycle.g
                public void onStateChanged(i iVar, androidx.lifecycle.d.a aVar) {
                    ComponentActivity.this.U3();
                    ComponentActivity.this.q0().c(this);
                }
            });
            if (i <= 23) {
                q0().a(new ImmLeaksCleaner(this));
            }
            G3().g("android:support:activity-result", new c());
            S3(new d());
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    private void W3() {
        x.a(getWindow().getDecorView(), this);
        y.a(getWindow().getDecorView(), this);
        i0.d.a(getWindow().getDecorView(), this);
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        W3();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.w
    public v c3() {
        if (getApplication() != null) {
            U3();
            return this.f324f;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        Object objY3 = Y3();
        v vVar = this.f324f;
        if (vVar == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            vVar = eVar.f340b;
        }
        if (vVar == null && objY3 == null) {
            return null;
        }
        e eVar2 = new e();
        eVar2.f339a = objY3;
        eVar2.f340b = vVar;
        return eVar2;
    }

    @Override // androidx.core.app.j, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.d dVarQ0 = q0();
        if (dVarQ0 instanceof androidx.lifecycle.j) {
            ((androidx.lifecycle.j) dVarQ0).n(androidx.lifecycle.d.b.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.e(bundle);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (k0.b.d()) {
                k0.b.a("reportFullyDrawn() for " + getComponentName());
            }
            int i = Build.VERSION.SDK_INT;
            if (i > 19) {
                super.reportFullyDrawn();
            } else if (i == 19 && androidx.core.content.a.a(this, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                super.reportFullyDrawn();
            }
        } finally {
            k0.b.b();
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        W3();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        W3();
        super.setContentView(view, layoutParams);
    }
}
