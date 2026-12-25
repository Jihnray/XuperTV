package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.l1;
import androidx.appcompat.widget.r1;
import androidx.appcompat.widget.s2;
import androidx.appcompat.widget.y2;
import androidx.appcompat.widget.z2;
import androidx.core.view.j0;
import androidx.core.view.j1;
import androidx.core.view.o1;
import androidx.core.view.q0;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class f extends androidx.appcompat.app.e implements androidx.appcompat.view.menu.e.a, LayoutInflater.Factory2 {
    private static final l.i<String, Integer> n0 = new l.i<>();
    private static final boolean o0;
    private static final int[] p0;
    private static final boolean q0;
    private static final boolean r0;
    private static boolean s0;
    boolean A;
    boolean B;
    boolean C;
    boolean D;
    boolean E;
    private boolean F;
    private t[] G;
    private t H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    boolean V;
    private int W;
    private int X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f464d;
    private p d0;
    final Context e;
    private p e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Window f465f;
    boolean f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n f466g;
    int g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final androidx.appcompat.app.d f467h;
    private final Runnable h0;
    androidx.appcompat.app.a i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f468i0;
    MenuInflater j;
    private Rect j0;
    private CharSequence k;
    private Rect k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l1 f469l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private androidx.appcompat.app.n f470l0;
    private h m;
    private androidx.appcompat.app.o m0;
    private u n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    g.b f471o;
    ActionBarContextView p;
    PopupWindow q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Runnable f472r;
    j1 s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f473t;
    private boolean u;
    ViewGroup v;
    private TextView w;
    private View x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f474y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f475z;

    class a implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f476a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f476a = uncaughtExceptionHandler;
        }

        private boolean a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (a(th)) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                notFoundException.initCause(th.getCause());
                notFoundException.setStackTrace(th.getStackTrace());
                this.f476a.uncaughtException(thread, notFoundException);
                return;
            }
            this.f476a.uncaughtException(thread, th);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            if ((fVar.g0 & 1) != 0) {
                fVar.U(0);
            }
            f fVar2 = f.this;
            if ((fVar2.g0 & 4096) != 0) {
                fVar2.U(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle);
            }
            f fVar3 = f.this;
            fVar3.f0 = false;
            fVar3.g0 = 0;
        }
    }

    class c implements j0 {
        c() {
        }

        @Override // androidx.core.view.j0
        public o1 onApplyWindowInsets(View view, o1 o1Var) {
            int iK = o1Var.k();
            int iL0 = f.this.L0(o1Var, null);
            if (iK != iL0) {
                o1Var = o1Var.o(o1Var.i(), iL0, o1Var.j(), o1Var.h());
            }
            return q0.N(view, o1Var);
        }
    }

    class d implements r1.a {
        d() {
        }

        @Override // androidx.appcompat.widget.r1.a
        public void a(Rect rect) {
            rect.top = f.this.L0(null, rect);
        }
    }

    class e implements ContentFrameLayout.a {
        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        e() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            f.this.S();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.f$f, reason: collision with other inner class name */
    class RunnableC0009f implements Runnable {

        /* JADX INFO: renamed from: androidx.appcompat.app.f$f$a */
        class a extends androidx.core.view.l1 {
            a() {
            }

            @Override // androidx.core.view.k1
            public void b(View view) {
                f.this.p.setAlpha(1.0f);
                f.this.s.f(null);
                f.this.s = null;
            }

            @Override // androidx.core.view.l1, androidx.core.view.k1
            public void c(View view) {
                f.this.p.setVisibility(0);
            }
        }

        RunnableC0009f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.q.showAtLocation(fVar.p, 55, 0, 0);
            f.this.V();
            if (!f.this.D0()) {
                f.this.p.setAlpha(1.0f);
                f.this.p.setVisibility(0);
            } else {
                f.this.p.setAlpha(0.0f);
                f fVar2 = f.this;
                fVar2.s = q0.d(fVar2.p).a(1.0f);
                f.this.s.f(new a());
            }
        }
    }

    class g extends androidx.core.view.l1 {
        g() {
        }

        @Override // androidx.core.view.k1
        public void b(View view) {
            f.this.p.setAlpha(1.0f);
            f.this.s.f(null);
            f.this.s = null;
        }

        @Override // androidx.core.view.l1, androidx.core.view.k1
        public void c(View view) {
            f.this.p.setVisibility(0);
            f.this.p.sendAccessibilityEvent(32);
            if (f.this.p.getParent() instanceof View) {
                q0.W((View) f.this.p.getParent());
            }
        }
    }

    private final class h implements androidx.appcompat.view.menu.j.a {
        h() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
            f.this.L(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackF0 = f.this.f0();
            if (callbackF0 == null) {
                return true;
            }
            callbackF0.onMenuOpened(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
            return true;
        }
    }

    class i implements g.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g.b.a f485a;

        class a extends androidx.core.view.l1 {
            a() {
            }

            @Override // androidx.core.view.k1
            public void b(View view) {
                f.this.p.setVisibility(8);
                f fVar = f.this;
                PopupWindow popupWindow = fVar.q;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (fVar.p.getParent() instanceof View) {
                    q0.W((View) f.this.p.getParent());
                }
                f.this.p.k();
                f.this.s.f(null);
                f fVar2 = f.this;
                fVar2.s = null;
                q0.W(fVar2.v);
            }
        }

        public i(g.b.a aVar) {
            this.f485a = aVar;
        }

        @Override // g.b.a
        public boolean a(g.b bVar, MenuItem menuItem) {
            return this.f485a.a(bVar, menuItem);
        }

        @Override // g.b.a
        public void b(g.b bVar) {
            this.f485a.b(bVar);
            f fVar = f.this;
            if (fVar.q != null) {
                fVar.f465f.getDecorView().removeCallbacks(f.this.f472r);
            }
            f fVar2 = f.this;
            if (fVar2.p != null) {
                fVar2.V();
                f fVar3 = f.this;
                fVar3.s = q0.d(fVar3.p).a(0.0f);
                f.this.s.f(new a());
            }
            f fVar4 = f.this;
            androidx.appcompat.app.d dVar = fVar4.f467h;
            if (dVar != null) {
                dVar.J0(fVar4.f471o);
            }
            f fVar5 = f.this;
            fVar5.f471o = null;
            q0.W(fVar5.v);
        }

        @Override // g.b.a
        public boolean c(g.b bVar, Menu menu) {
            q0.W(f.this.v);
            return this.f485a.c(bVar, menu);
        }

        @Override // g.b.a
        public boolean d(g.b bVar, Menu menu) {
            return this.f485a.d(bVar, menu);
        }
    }

    static class j {
        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }

        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }
    }

    class n extends g.m {
        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // g.m, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return f.this.m0() ? b(callback) : super.onWindowStartingActionMode(callback);
        }

        n(Window.Callback callback) {
            super(callback);
        }

        final ActionMode b(ActionMode.Callback callback) {
            g.f.a aVar = new g.f.a(f.this.e, callback);
            g.b bVarF0 = f.this.F0(aVar);
            if (bVarF0 != null) {
                return aVar.e(bVarF0);
            }
            return null;
        }

        @Override // g.m, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return f.this.T(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // g.m, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // g.m, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.a0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (eVar != null) {
                eVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // g.m, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            androidx.appcompat.view.menu.e eVar;
            t tVarD0 = f.this.d0(0, true);
            if (tVarD0 == null || (eVar = tVarD0.j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i);
            }
        }

        @Override // g.m, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (!super.dispatchKeyShortcutEvent(keyEvent) && !f.this.r0(keyEvent.getKeyCode(), keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // g.m, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            f.this.u0(i);
            return true;
        }

        @Override // g.m, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            f.this.v0(i);
        }

        @Override // g.m, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (f.this.m0() && i == 0) {
                return b(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }
    }

    private class o extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f489c;

        o(Context context) {
            super();
            this.f489c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.f.p
        IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.f.p
        public int c() {
            return (Build.VERSION.SDK_INT < 21 || !k.a(this.f489c)) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.f.p
        public void d() {
            f.this.F();
        }
    }

    abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f491a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                p.this.d();
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        p() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f491a;
            if (broadcastReceiver != null) {
                try {
                    f.this.e.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f491a = null;
            }
        }

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB != null && intentFilterB.countActions() != 0) {
                if (this.f491a == null) {
                    this.f491a = new a();
                }
                f.this.e.registerReceiver(this.f491a, intentFilterB);
            }
        }
    }

    private class q extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.appcompat.app.r f494c;

        q(androidx.appcompat.app.r rVar) {
            super();
            this.f494c = rVar;
        }

        @Override // androidx.appcompat.app.f.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.f.p
        public int c() {
            return this.f494c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.f.p
        public void d() {
            f.this.F();
        }
    }

    private class s extends ContentFrameLayout {
        private boolean c(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        public s(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return f.this.T(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && c((int) motionEvent.getX(), (int) motionEvent.getY())) {
                f.this.N(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(e.b.d(getContext(), i));
        }
    }

    protected static final class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f499d;
        int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f501g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f502h;
        View i;
        androidx.appcompat.view.menu.e j;
        androidx.appcompat.view.menu.c k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f503l;
        boolean m;
        boolean n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f504o;
        public boolean p;
        boolean q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f505r;
        Bundle s;

        androidx.appcompat.view.menu.k a(androidx.appcompat.view.menu.j.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f503l, R$layout.abc_list_menu_item_layout);
                this.k = cVar;
                cVar.f(aVar);
                this.j.b(this.k);
            }
            return this.k.j(this.f501g);
        }

        public boolean b() {
            if (this.f502h == null) {
                return false;
            }
            return this.i != null || this.k.h().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.O(this.k);
            }
            this.j = eVar;
            if (eVar == null || (cVar = this.k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            g.d dVar = new g.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f503l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(R$styleable.f396o);
            this.f497b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f500f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        t(int i) {
            this.f496a = i;
        }
    }

    private final class u implements androidx.appcompat.view.menu.j.a {
        u() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
            boolean z3;
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            if (eVarD != eVar) {
                z3 = true;
            } else {
                z3 = false;
            }
            f fVar = f.this;
            if (z3) {
                eVar = eVarD;
            }
            t tVarY = fVar.Y(eVar);
            if (tVarY != null) {
                if (z3) {
                    f.this.K(tVarY.f496a, tVarY, eVarD);
                    f.this.O(tVarY, true);
                } else {
                    f.this.O(tVarY, z2);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackF0;
            if (eVar == eVar.D()) {
                f fVar = f.this;
                if (fVar.A && (callbackF0 = fVar.f0()) != null && !f.this.V) {
                    callbackF0.onMenuOpened(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    f(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean E0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f465f.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || q0.I((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private Configuration P(Context context, int i2, Configuration configuration) {
        int i3;
        if (i2 != 1) {
            i3 = i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i3 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    public boolean F() {
        return G(true);
    }

    final int L0(o1 o1Var, Rect rect) {
        int iK;
        boolean z2;
        boolean z3;
        if (o1Var != null) {
            iK = o1Var.k();
        } else {
            iK = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.p;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p.getLayoutParams();
            boolean z5 = true;
            if (this.p.isShown()) {
                if (this.j0 == null) {
                    this.j0 = new Rect();
                    this.k0 = new Rect();
                }
                Rect rect2 = this.j0;
                Rect rect3 = this.k0;
                if (o1Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(o1Var.i(), o1Var.k(), o1Var.j(), o1Var.h());
                }
                z2.a(this.v, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                o1 o1VarB = q0.B(this.v);
                int i5 = o1VarB == null ? 0 : o1VarB.i();
                int iJ = o1VarB == null ? 0 : o1VarB.j();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z3 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z3 = true;
                }
                if (i2 <= 0 || this.x != null) {
                    View view = this.x;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i6 = marginLayoutParams2.height;
                        int i7 = marginLayoutParams.topMargin;
                        if (i6 != i7 || marginLayoutParams2.leftMargin != i5 || marginLayoutParams2.rightMargin != iJ) {
                            marginLayoutParams2.height = i7;
                            marginLayoutParams2.leftMargin = i5;
                            marginLayoutParams2.rightMargin = iJ;
                            this.x.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.e);
                    this.x = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i5;
                    layoutParams.rightMargin = iJ;
                    this.v.addView(this.x, -1, layoutParams);
                }
                View view3 = this.x;
                z5 = view3 != null;
                if (z5 && view3.getVisibility() != 0) {
                    M0(this.x);
                }
                if (!this.C && z5) {
                    iK = 0;
                }
                z2 = z5;
                z5 = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = false;
            } else {
                z2 = false;
                z5 = false;
            }
            if (z5) {
                this.p.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.x;
        if (view4 != null) {
            view4.setVisibility(z2 ? 0 : 8);
        }
        return iK;
    }

    void N(int i2) {
        O(d0(i2, true), true);
    }

    void U(int i2) {
        t tVarD0;
        t tVarD1 = d0(i2, true);
        if (tVarD1.j != null) {
            Bundle bundle = new Bundle();
            tVarD1.j.Q(bundle);
            if (bundle.size() > 0) {
                tVarD1.s = bundle;
            }
            tVarD1.j.d0();
            tVarD1.j.clear();
        }
        tVarD1.f505r = true;
        tVarD1.q = true;
        if ((i2 != 108 && i2 != 0) || this.f469l == null || (tVarD0 = d0(0, false)) == null) {
            return;
        }
        tVarD0.m = false;
        A0(tVarD0, null);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        B0(true);
    }

    @Override // androidx.appcompat.app.e
    public Context f(Context context) {
        this.J = true;
        int iN0 = n0(context, J());
        if (r0 && (context instanceof ContextThemeWrapper)) {
            try {
                r.a((ContextThemeWrapper) context, P(context, iN0, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof g.d) {
            try {
                ((g.d) context).a(P(context, iN0, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!q0) {
            return super.f(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = j.a(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationP = P(context, iN0, configuration2.equals(configuration3) ? null : Z(configuration2, configuration3));
        g.d dVar = new g.d(context, R$style.Theme_AppCompat_Empty);
        dVar.a(configurationP);
        boolean z2 = false;
        try {
            z2 = context.getTheme() != null;
        } catch (NullPointerException unused3) {
        }
        if (z2) {
            o.i.e.a(dVar.getTheme());
        }
        return super.f(dVar);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return R(view, str, context, attributeSet);
    }

    boolean p0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.I = (keyEvent.getFlags() & 128) != 0;
        } else if (i2 == 82) {
            q0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.e
    public void q(Bundle bundle) {
        String strC;
        this.J = true;
        G(false);
        X();
        Object obj = this.f464d;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.k.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarY0 = y0();
                if (aVarY0 == null) {
                    this.f468i0 = true;
                } else {
                    aVarY0.r(true);
                }
            }
            androidx.appcompat.app.e.c(this);
        }
        this.K = true;
    }

    boolean s0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            boolean z2 = this.I;
            this.I = false;
            t tVarD0 = d0(0, false);
            if (tVarD0 != null && tVarD0.f504o) {
                if (!z2) {
                    O(tVarD0, true);
                }
                return true;
            }
            if (o0()) {
                return true;
            }
        } else if (i2 == 82) {
            t0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.e
    public void u(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.e
    public void v() {
        this.L = true;
        F();
    }

    @Override // androidx.appcompat.app.e
    public void w() {
        this.L = false;
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            aVarM.s(false);
        }
    }

    void w0(ViewGroup viewGroup) {
    }

    static class k {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }
    }

    static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    private static class r {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    static {
        boolean z2 = Build.VERSION.SDK_INT < 21;
        o0 = z2;
        p0 = new int[]{R.attr.windowBackground};
        q0 = !"robolectric".equals(Build.FINGERPRINT);
        r0 = true;
        if (!z2 || s0) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
        s0 = true;
    }

    f(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    private boolean A0(t tVar, KeyEvent keyEvent) {
        l1 l1Var;
        l1 l1Var2;
        l1 l1Var3;
        if (this.V) {
            return false;
        }
        if (tVar.m) {
            return true;
        }
        t tVar2 = this.H;
        if (tVar2 != null && tVar2 != tVar) {
            O(tVar2, false);
        }
        Window.Callback callbackF0 = f0();
        if (callbackF0 != null) {
            tVar.i = callbackF0.onCreatePanelView(tVar.f496a);
        }
        int i2 = tVar.f496a;
        boolean z2 = i2 == 0 || i2 == 108;
        if (z2 && (l1Var3 = this.f469l) != null) {
            l1Var3.c();
        }
        if (tVar.i == null) {
            if (z2) {
                y0();
            }
            androidx.appcompat.view.menu.e eVar = tVar.j;
            if (eVar == null || tVar.f505r) {
                if (eVar == null && (!j0(tVar) || tVar.j == null)) {
                    return false;
                }
                if (z2 && this.f469l != null) {
                    if (this.m == null) {
                        this.m = new h();
                    }
                    this.f469l.a(tVar.j, this.m);
                }
                tVar.j.d0();
                if (!callbackF0.onCreatePanelMenu(tVar.f496a, tVar.j)) {
                    tVar.c(null);
                    if (z2 && (l1Var = this.f469l) != null) {
                        l1Var.a(null, this.m);
                    }
                    return false;
                }
                tVar.f505r = false;
            }
            tVar.j.d0();
            Bundle bundle = tVar.s;
            if (bundle != null) {
                tVar.j.P(bundle);
                tVar.s = null;
            }
            if (!callbackF0.onPreparePanel(0, tVar.i, tVar.j)) {
                if (z2 && (l1Var2 = this.f469l) != null) {
                    l1Var2.a(null, this.m);
                }
                tVar.j.c0();
                return false;
            }
            boolean z3 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            tVar.p = z3;
            tVar.j.setQwertyMode(z3);
            tVar.j.c0();
        }
        tVar.m = true;
        tVar.n = false;
        this.H = tVar;
        return true;
    }

    private void B0(boolean z2) {
        l1 l1Var = this.f469l;
        if (l1Var == null || !l1Var.d() || (ViewConfiguration.get(this.e).hasPermanentMenuKey() && !this.f469l.e())) {
            t tVarD0 = d0(0, true);
            tVarD0.q = true;
            O(tVarD0, false);
            x0(tVarD0, null);
            return;
        }
        Window.Callback callbackF0 = f0();
        if (this.f469l.b() && z2) {
            this.f469l.f();
            if (this.V) {
                return;
            }
            callbackF0.onPanelClosed(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle, d0(0, true).j);
            return;
        }
        if (callbackF0 == null || this.V) {
            return;
        }
        if (this.f0 && (this.g0 & 1) != 0) {
            this.f465f.getDecorView().removeCallbacks(this.h0);
            this.h0.run();
        }
        t tVarD1 = d0(0, true);
        androidx.appcompat.view.menu.e eVar = tVarD1.j;
        if (eVar == null || tVarD1.f505r || !callbackF0.onPreparePanel(0, tVarD1.i, eVar)) {
            return;
        }
        callbackF0.onMenuOpened(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle, tVarD1.j);
        this.f469l.g();
    }

    private int C0(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return R$styleable.AppCompatTheme_textAppearanceSearchResultTitle;
        }
        if (i2 != 9) {
            return i2;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
    }

    private boolean G(boolean z2) {
        if (this.V) {
            return false;
        }
        int iJ = J();
        boolean zJ0 = J0(n0(this.e, iJ), z2);
        if (iJ == 0) {
            c0(this.e).e();
        } else {
            p pVar = this.d0;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iJ == 3) {
            b0(this.e).e();
        } else {
            p pVar2 = this.e0;
            if (pVar2 != null) {
                pVar2.a();
            }
        }
        return zJ0;
    }

    private void H() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.v.findViewById(R.id.content);
        View decorView = this.f465f.getDecorView();
        contentFrameLayout.b(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.e.obtainStyledAttributes(R$styleable.f396o);
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i2 = R$styleable.AppCompatTheme_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            typedArrayObtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMajor());
        }
        int i3 = R$styleable.AppCompatTheme_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            typedArrayObtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedWidthMinor());
        }
        int i4 = R$styleable.AppCompatTheme_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            typedArrayObtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMajor());
        }
        int i5 = R$styleable.AppCompatTheme_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            typedArrayObtainStyledAttributes.getValue(i5, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void H0() {
        if (this.u) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void I(Window window) {
        if (this.f465f != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f466g = nVar;
        window.setCallback(nVar);
        s2 s2VarT = s2.t(this.e, null, p0);
        Drawable drawableG = s2VarT.g(0);
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        s2VarT.v();
        this.f465f = window;
    }

    private androidx.appcompat.app.c I0() {
        for (Context baseContext = this.e; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private int J() {
        int i2 = this.W;
        return i2 != -100 ? i2 : androidx.appcompat.app.e.j();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047 */
    private boolean J0(int i2, boolean z2) {
        boolean z3;
        Configuration configurationP = P(this.e, i2, null);
        boolean zL0 = l0();
        int i3 = this.e.getResources().getConfiguration().uiMode & 48;
        int i4 = configurationP.uiMode & 48;
        boolean z5 = true;
        if (i3 != i4 && z2 && !zL0 && this.J && (q0 || this.K)) {
            Object obj = this.f464d;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z3 = false;
            } else {
                androidx.core.app.c.m((Activity) this.f464d);
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i3 == i4) {
            z5 = z3;
        } else {
            K0(i4, zL0, null);
        }
        if (z5) {
            Object obj2 = this.f464d;
            if (obj2 instanceof androidx.appcompat.app.c) {
                ((androidx.appcompat.app.c) obj2).u4(i2);
            }
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(int i2, boolean z2, Configuration configuration) {
        Resources resources = this.e.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            androidx.appcompat.app.p.a(resources);
        }
        int i4 = this.X;
        if (i4 != 0) {
            this.e.setTheme(i4);
            if (i3 >= 23) {
                this.e.getTheme().applyStyle(this.X, true);
            }
        }
        if (z2) {
            Object obj = this.f464d;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof androidx.lifecycle.i) {
                    if (((androidx.lifecycle.i) activity).q0().b().e(androidx.lifecycle.d.b.d)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else if (this.L) {
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    private void M() {
        p pVar = this.d0;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.e0;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    private ViewGroup Q() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.e.obtainStyledAttributes(R$styleable.f396o);
        int i2 = R$styleable.AppCompatTheme_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
            z(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i2, false)) {
            z(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            z(R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            z(10);
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        X();
        this.f465f.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.e);
        if (this.E) {
            viewGroup = this.C ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.D) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.B = false;
            this.A = false;
        } else if (this.A) {
            TypedValue typedValue = new TypedValue();
            this.e.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new g.d(this.e, typedValue.resourceId) : this.e).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            l1 l1Var = (l1) viewGroup.findViewById(R$id.decor_content_parent);
            this.f469l = l1Var;
            l1Var.setWindowCallback(f0());
            if (this.B) {
                this.f469l.h(R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
            }
            if (this.f474y) {
                this.f469l.h(2);
            }
            if (this.f475z) {
                this.f469l.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.A + ", windowActionBarOverlay: " + this.B + ", android:windowIsFloating: " + this.D + ", windowActionModeOverlay: " + this.C + ", windowNoTitle: " + this.E + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            q0.g0(viewGroup, new c());
        } else if (viewGroup instanceof r1) {
            ((r1) viewGroup).setOnFitSystemWindowsListener(new d());
        }
        if (this.f469l == null) {
            this.w = (TextView) viewGroup.findViewById(R$id.title);
        }
        z2.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f465f.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f465f.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new e());
        return viewGroup;
    }

    private void W() {
        if (this.u) {
            return;
        }
        this.v = Q();
        CharSequence charSequenceE0 = e0();
        if (!TextUtils.isEmpty(charSequenceE0)) {
            l1 l1Var = this.f469l;
            if (l1Var != null) {
                l1Var.setWindowTitle(charSequenceE0);
            } else if (y0() != null) {
                y0().t(charSequenceE0);
            } else {
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(charSequenceE0);
                }
            }
        }
        H();
        w0(this.v);
        this.u = true;
        t tVarD0 = d0(0, false);
        if (this.V) {
            return;
        }
        if (tVarD0 == null || tVarD0.j == null) {
            k0(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle);
        }
    }

    private void X() {
        if (this.f465f == null) {
            Object obj = this.f464d;
            if (obj instanceof Activity) {
                I(((Activity) obj).getWindow());
            }
        }
        if (this.f465f == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration Z(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 24) {
                l.a(configuration, configuration2, configuration3);
            } else if (!w.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i7 = configuration.touchscreen;
            int i8 = configuration2.touchscreen;
            if (i7 != i8) {
                configuration3.touchscreen = i8;
            }
            int i9 = configuration.keyboard;
            int i10 = configuration2.keyboard;
            if (i9 != i10) {
                configuration3.keyboard = i10;
            }
            int i11 = configuration.keyboardHidden;
            int i12 = configuration2.keyboardHidden;
            if (i11 != i12) {
                configuration3.keyboardHidden = i12;
            }
            int i13 = configuration.navigation;
            int i14 = configuration2.navigation;
            if (i13 != i14) {
                configuration3.navigation = i14;
            }
            int i15 = configuration.navigationHidden;
            int i16 = configuration2.navigationHidden;
            if (i15 != i16) {
                configuration3.navigationHidden = i16;
            }
            int i17 = configuration.orientation;
            int i18 = configuration2.orientation;
            if (i17 != i18) {
                configuration3.orientation = i18;
            }
            int i19 = configuration.screenLayout & 15;
            int i20 = configuration2.screenLayout;
            if (i19 != (i20 & 15)) {
                configuration3.screenLayout |= i20 & 15;
            }
            int i21 = configuration.screenLayout & 192;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & 192)) {
                configuration3.screenLayout |= i22 & 192;
            }
            int i23 = configuration.screenLayout & 48;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 48)) {
                configuration3.screenLayout |= i24 & 48;
            }
            int i25 = configuration.screenLayout & 768;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 768)) {
                configuration3.screenLayout |= i26 & 768;
            }
            if (i6 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i27 = configuration.uiMode & 15;
            int i28 = configuration2.uiMode;
            if (i27 != (i28 & 15)) {
                configuration3.uiMode |= i28 & 15;
            }
            int i29 = configuration.uiMode & 48;
            int i30 = configuration2.uiMode;
            if (i29 != (i30 & 48)) {
                configuration3.uiMode |= i30 & 48;
            }
            int i31 = configuration.screenWidthDp;
            int i32 = configuration2.screenWidthDp;
            if (i31 != i32) {
                configuration3.screenWidthDp = i32;
            }
            int i33 = configuration.screenHeightDp;
            int i34 = configuration2.screenHeightDp;
            if (i33 != i34) {
                configuration3.screenHeightDp = i34;
            }
            int i35 = configuration.smallestScreenWidthDp;
            int i36 = configuration2.smallestScreenWidthDp;
            if (i35 != i36) {
                configuration3.smallestScreenWidthDp = i36;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private p b0(Context context) {
        if (this.e0 == null) {
            this.e0 = new o(context);
        }
        return this.e0;
    }

    private p c0(Context context) {
        if (this.d0 == null) {
            this.d0 = new q(androidx.appcompat.app.r.a(context));
        }
        return this.d0;
    }

    private boolean h0(t tVar) {
        View view = tVar.i;
        if (view != null) {
            tVar.f502h = view;
            return true;
        }
        if (tVar.j == null) {
            return false;
        }
        if (this.n == null) {
            this.n = new u();
        }
        View view2 = (View) tVar.a(this.n);
        tVar.f502h = view2;
        return view2 != null;
    }

    private boolean j0(t tVar) {
        Resources.Theme themeNewTheme;
        Context context = this.e;
        int i2 = tVar.f496a;
        if ((i2 == 0 || i2 == 108) && this.f469l != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                g.d dVar = new g.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.R(this);
        tVar.c(eVar);
        return true;
    }

    private void k0(int i2) {
        this.g0 = (1 << i2) | this.g0;
        if (this.f0) {
            return;
        }
        q0.R(this.f465f.getDecorView(), this.h0);
        this.f0 = true;
    }

    private boolean l0() {
        int i2;
        if (!this.Z && (this.f464d instanceof Activity)) {
            PackageManager packageManager = this.e.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    i2 = 269221888;
                } else {
                    i2 = i3 >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.e, this.f464d.getClass()), i2);
                this.Y = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.Y = false;
            }
        }
        this.Z = true;
        return this.Y;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062 */
    private boolean t0(int i2, KeyEvent keyEvent) {
        boolean zA0;
        l1 l1Var;
        if (this.f471o != null) {
            return false;
        }
        boolean zF = true;
        t tVarD0 = d0(i2, true);
        if (i2 != 0 || (l1Var = this.f469l) == null || !l1Var.d() || ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
            boolean z2 = tVarD0.f504o;
            if (z2 || tVarD0.n) {
                O(tVarD0, true);
                zF = z2;
            } else if (tVarD0.m) {
                if (tVarD0.f505r) {
                    tVarD0.m = false;
                    zA0 = A0(tVarD0, keyEvent);
                } else {
                    zA0 = true;
                }
                if (zA0) {
                    x0(tVarD0, keyEvent);
                } else {
                    zF = false;
                }
            } else {
                zF = false;
            }
        } else if (this.f469l.b()) {
            zF = this.f469l.f();
        } else if (this.V || !A0(tVarD0, keyEvent)) {
            zF = false;
        } else {
            zF = this.f469l.g();
        }
        if (zF) {
            AudioManager audioManager = (AudioManager) this.e.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return zF;
    }

    private void x0(t tVar, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (tVar.f504o || this.V) {
            return;
        }
        if (tVar.f496a == 0) {
            if ((this.e.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackF0 = f0();
        if (callbackF0 != null && !callbackF0.onMenuOpened(tVar.f496a, tVar.j)) {
            O(tVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && A0(tVar, keyEvent)) {
            ViewGroup viewGroup = tVar.f501g;
            if (viewGroup != null && !tVar.q) {
                View view = tVar.i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i2 = -1;
                }
                tVar.n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, tVar.f499d, tVar.e, 1002, 8519680, -3);
                layoutParams2.gravity = tVar.f498c;
                layoutParams2.windowAnimations = tVar.f500f;
                windowManager.addView(tVar.f501g, layoutParams2);
                tVar.f504o = true;
            }
            if (viewGroup == null) {
                if (!i0(tVar) || tVar.f501g == null) {
                    return;
                }
            } else if (tVar.q && viewGroup.getChildCount() > 0) {
                tVar.f501g.removeAllViews();
            }
            if (!h0(tVar) || !tVar.b()) {
                tVar.q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = tVar.f502h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            tVar.f501g.setBackgroundResource(tVar.f497b);
            ViewParent parent = tVar.f502h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(tVar.f502h);
            }
            tVar.f501g.addView(tVar.f502h, layoutParams3);
            if (!tVar.f502h.hasFocus()) {
                tVar.f502h.requestFocus();
            }
            i2 = -2;
            tVar.n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, tVar.f499d, tVar.e, 1002, 8519680, -3);
            layoutParams4.gravity = tVar.f498c;
            layoutParams4.windowAnimations = tVar.f500f;
            windowManager.addView(tVar.f501g, layoutParams4);
            tVar.f504o = true;
        }
    }

    @Override // androidx.appcompat.app.e
    public void D(int i2) {
        this.X = i2;
    }

    final boolean D0() {
        ViewGroup viewGroup;
        return this.u && (viewGroup = this.v) != null && q0.J(viewGroup);
    }

    @Override // androidx.appcompat.app.e
    public final void E(CharSequence charSequence) {
        this.k = charSequence;
        l1 l1Var = this.f469l;
        if (l1Var != null) {
            l1Var.setWindowTitle(charSequence);
            return;
        }
        if (y0() != null) {
            y0().t(charSequence);
            return;
        }
        TextView textView = this.w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public g.b F0(g.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        g.b bVar = this.f471o;
        if (bVar != null) {
            bVar.c();
        }
        i iVar = new i(aVar);
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            g.b bVarU = aVarM.u(iVar);
            this.f471o = bVarU;
            if (bVarU != null && (dVar = this.f467h) != null) {
                dVar.Z1(bVarU);
            }
        }
        if (this.f471o == null) {
            this.f471o = G0(iVar);
        }
        return this.f471o;
    }

    void K(int i2, t tVar, Menu menu) {
        if (menu == null) {
            if (tVar == null && i2 >= 0) {
                t[] tVarArr = this.G;
                if (i2 < tVarArr.length) {
                    tVar = tVarArr[i2];
                }
            }
            if (tVar != null) {
                menu = tVar.j;
            }
        }
        if ((tVar == null || tVar.f504o) && !this.V) {
            this.f466g.a().onPanelClosed(i2, menu);
        }
    }

    void L(androidx.appcompat.view.menu.e eVar) {
        if (this.F) {
            return;
        }
        this.F = true;
        this.f469l.i();
        Window.Callback callbackF0 = f0();
        if (callbackF0 != null && !this.V) {
            callbackF0.onPanelClosed(R$styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
        }
        this.F = false;
    }

    void O(t tVar, boolean z2) {
        ViewGroup viewGroup;
        l1 l1Var;
        if (z2 && tVar.f496a == 0 && (l1Var = this.f469l) != null && l1Var.b()) {
            L(tVar.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && tVar.f504o && (viewGroup = tVar.f501g) != null) {
            windowManager.removeView(viewGroup);
            if (z2) {
                K(tVar.f496a, tVar, null);
            }
        }
        tVar.m = false;
        tVar.n = false;
        tVar.f504o = false;
        tVar.f502h = null;
        tVar.q = true;
        if (this.H == tVar) {
            this.H = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View R(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z2;
        boolean zE0 = false;
        if (this.f470l0 == null) {
            String string = this.e.obtainStyledAttributes(R$styleable.f396o).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.f470l0 = new androidx.appcompat.app.n();
            } else {
                try {
                    this.f470l0 = (androidx.appcompat.app.n) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f470l0 = new androidx.appcompat.app.n();
                }
            }
        }
        boolean z3 = o0;
        if (z3) {
            if (this.m0 == null) {
                this.m0 = new androidx.appcompat.app.o();
            }
            if (this.m0.a(attributeSet)) {
                z2 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zE0 = E0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zE0 = true;
                }
                z2 = zE0;
            }
        } else {
            z2 = false;
        }
        return this.f470l0.createView(view, str, context, attributeSet, z2, z3, true, y2.b());
    }

    void S() {
        androidx.appcompat.view.menu.e eVar;
        l1 l1Var = this.f469l;
        if (l1Var != null) {
            l1Var.i();
        }
        if (this.q != null) {
            this.f465f.getDecorView().removeCallbacks(this.f472r);
            if (this.q.isShowing()) {
                try {
                    this.q.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.q = null;
        }
        V();
        t tVarD0 = d0(0, false);
        if (tVarD0 == null || (eVar = tVarD0.j) == null) {
            return;
        }
        eVar.close();
    }

    boolean T(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f464d;
        if (((obj instanceof androidx.core.view.s.a) || (obj instanceof androidx.appcompat.app.m)) && (decorView = this.f465f.getDecorView()) != null && androidx.core.view.s.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f466g.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? p0(keyCode, keyEvent) : s0(keyCode, keyEvent);
    }

    void V() {
        j1 j1Var = this.s;
        if (j1Var != null) {
            j1Var.b();
        }
    }

    t Y(Menu menu) {
        t[] tVarArr = this.G;
        int length = tVarArr != null ? tVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            t tVar = tVarArr[i2];
            if (tVar != null && tVar.j == menu) {
                return tVar;
            }
        }
        return null;
    }

    protected t d0(int i2, boolean z2) {
        t[] tVarArr = this.G;
        if (tVarArr == null || tVarArr.length <= i2) {
            t[] tVarArr2 = new t[i2 + 1];
            if (tVarArr != null) {
                System.arraycopy(tVarArr, 0, tVarArr2, 0, tVarArr.length);
            }
            this.G = tVarArr2;
            tVarArr = tVarArr2;
        }
        t tVar = tVarArr[i2];
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(i2);
        tVarArr[i2] = tVar2;
        return tVar2;
    }

    final CharSequence e0() {
        Object obj = this.f464d;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.k;
    }

    final Window.Callback f0() {
        return this.f465f.getCallback();
    }

    @Override // androidx.appcompat.app.e
    public int k() {
        return this.W;
    }

    @Override // androidx.appcompat.app.e
    public MenuInflater l() {
        if (this.j == null) {
            g0();
            androidx.appcompat.app.a aVar = this.i;
            this.j = new g.g(aVar != null ? aVar.k() : this.e);
        }
        return this.j;
    }

    public boolean m0() {
        return this.f473t;
    }

    @Override // androidx.appcompat.app.e
    public void n() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.e);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.t.b(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof f) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    int n0(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return c0(context).c();
                }
                return -1;
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return b0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i2;
    }

    boolean o0() {
        g.b bVar = this.f471o;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarM = m();
        return aVarM != null && aVarM.h();
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.e
    public void p(Configuration configuration) {
        androidx.appcompat.app.a aVarM;
        if (this.A && this.u && (aVarM = m()) != null) {
            aVarM.m(configuration);
        }
        androidx.appcompat.widget.l.b().g(this.e);
        G(false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048 */
    @Override // androidx.appcompat.app.e
    public void r() {
        if (this.f464d instanceof Activity) {
            androidx.appcompat.app.e.x(this);
        }
        if (this.f0) {
            this.f465f.getDecorView().removeCallbacks(this.h0);
        }
        this.L = false;
        this.V = true;
        if (this.W != -100) {
            Object obj = this.f464d;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                n0.put(this.f464d.getClass().getName(), Integer.valueOf(this.W));
            } else {
                n0.remove(this.f464d.getClass().getName());
            }
        } else {
            n0.remove(this.f464d.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.i;
        if (aVar != null) {
            aVar.n();
        }
        M();
    }

    void u0(int i2) {
        androidx.appcompat.app.a aVarM;
        if (i2 != 108 || (aVarM = m()) == null) {
            return;
        }
        aVarM.i(true);
    }

    void v0(int i2) {
        if (i2 == 108) {
            androidx.appcompat.app.a aVarM = m();
            if (aVarM != null) {
                aVarM.i(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            t tVarD0 = d0(i2, true);
            if (tVarD0.f504o) {
                O(tVarD0, false);
            }
        }
    }

    final androidx.appcompat.app.a y0() {
        return this.i;
    }

    private f(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        androidx.appcompat.app.c cVarI0;
        this.s = null;
        this.f473t = true;
        this.W = -100;
        this.h0 = new b();
        this.e = context;
        this.f467h = dVar;
        this.f464d = obj;
        if (this.W == -100 && (obj instanceof Dialog) && (cVarI0 = I0()) != null) {
            this.W = cVarI0.n4().k();
        }
        if (this.W == -100) {
            l.i<String, Integer> iVar = n0;
            Integer num = (Integer) iVar.get(obj.getClass().getName());
            if (num != null) {
                this.W = num.intValue();
                iVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            I(window);
        }
        androidx.appcompat.widget.l.h();
    }

    private void M0(View view) {
        boolean z2;
        int iD;
        if ((q0.E(view) & 8192) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            iD = androidx.core.content.a.d(this.e, R$color.abc_decor_view_status_guard_light);
        } else {
            iD = androidx.core.content.a.d(this.e, R$color.abc_decor_view_status_guard);
        }
        view.setBackgroundColor(iD);
    }

    private void g0() {
        W();
        if (this.A && this.i == null) {
            Object obj = this.f464d;
            if (obj instanceof Activity) {
                this.i = new androidx.appcompat.app.s((Activity) this.f464d, this.B);
            } else if (obj instanceof Dialog) {
                this.i = new androidx.appcompat.app.s((Dialog) this.f464d);
            }
            androidx.appcompat.app.a aVar = this.i;
            if (aVar != null) {
                aVar.r(this.f468i0);
            }
        }
    }

    private boolean i0(t tVar) {
        tVar.d(a0());
        tVar.f501g = new s(tVar.f503l);
        tVar.f498c = 81;
        return true;
    }

    private boolean q0(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            t tVarD0 = d0(i2, true);
            if (!tVarD0.f504o) {
                return A0(tVarD0, keyEvent);
            }
            return false;
        }
        return false;
    }

    private boolean z0(t tVar, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((tVar.m || A0(tVar, keyEvent)) && (eVar = tVar.j) != null) {
            zPerformShortcut = eVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.f469l == null) {
            O(tVar, true);
        }
        return zPerformShortcut;
    }

    @Override // androidx.appcompat.app.e
    public void A(int i2) {
        W();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.e).inflate(i2, viewGroup);
        this.f466g.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.e
    public void B(View view) {
        W();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f466g.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.e
    public void C(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f466g.a().onContentChanged();
    }

    g.b G0(g.b.a aVar) {
        g.b bVarY1;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        V();
        g.b bVar = this.f471o;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.f467h;
        if (dVar3 != null && !this.V) {
            try {
                bVarY1 = dVar3.Y1(aVar);
            } catch (AbstractMethodError unused) {
                bVarY1 = null;
            }
        } else {
            bVarY1 = null;
        }
        if (bVarY1 != null) {
            this.f471o = bVarY1;
        } else {
            boolean z2 = true;
            if (this.p == null) {
                if (this.D) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.e.getTheme();
                    theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.e.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new g.d(this.e, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.e;
                    }
                    this.p = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                    this.q = popupWindow;
                    androidx.core.widget.q.b(popupWindow, 2);
                    this.q.setContentView(this.p);
                    this.q.setWidth(-1);
                    dVar.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                    this.p.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.q.setHeight(-2);
                    this.f472r = new RunnableC0009f();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.v.findViewById(R$id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(a0()));
                        this.p = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.p != null) {
                V();
                this.p.k();
                Context context = this.p.getContext();
                ActionBarContextView actionBarContextView = this.p;
                if (this.q != null) {
                    z2 = false;
                }
                g.e eVar = new g.e(context, actionBarContextView, aVar, z2);
                if (aVar.d(eVar, eVar.e())) {
                    eVar.k();
                    this.p.h(eVar);
                    this.f471o = eVar;
                    if (D0()) {
                        this.p.setAlpha(0.0f);
                        j1 j1VarA = q0.d(this.p).a(1.0f);
                        this.s = j1VarA;
                        j1VarA.f(new g());
                    } else {
                        this.p.setAlpha(1.0f);
                        this.p.setVisibility(0);
                        this.p.sendAccessibilityEvent(32);
                        if (this.p.getParent() instanceof View) {
                            q0.W((View) this.p.getParent());
                        }
                    }
                    if (this.q != null) {
                        this.f465f.getDecorView().post(this.f472r);
                    }
                } else {
                    this.f471o = null;
                }
            }
        }
        g.b bVar2 = this.f471o;
        if (bVar2 != null && (dVar2 = this.f467h) != null) {
            dVar2.Z1(bVar2);
        }
        return this.f471o;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        t tVarY;
        Window.Callback callbackF0 = f0();
        if (callbackF0 != null && !this.V && (tVarY = Y(eVar.D())) != null) {
            return callbackF0.onMenuItemSelected(tVarY.f496a, menuItem);
        }
        return false;
    }

    final Context a0() {
        Context contextK;
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            contextK = aVarM.k();
        } else {
            contextK = null;
        }
        if (contextK == null) {
            return this.e;
        }
        return contextK;
    }

    @Override // androidx.appcompat.app.e
    public void d(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        ((ViewGroup) this.v.findViewById(R.id.content)).addView(view, layoutParams);
        this.f466g.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.e
    public <T extends View> T i(int i2) {
        W();
        return (T) this.f465f.findViewById(i2);
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.app.a m() {
        g0();
        return this.i;
    }

    @Override // androidx.appcompat.app.e
    public void o() {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null && aVarM.l()) {
            return;
        }
        k0(0);
    }

    boolean r0(int i2, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null && aVarM.o(i2, keyEvent)) {
            return true;
        }
        t tVar = this.H;
        if (tVar != null && z0(tVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            t tVar2 = this.H;
            if (tVar2 != null) {
                tVar2.n = true;
            }
            return true;
        }
        if (this.H == null) {
            t tVarD0 = d0(0, true);
            A0(tVarD0, keyEvent);
            boolean zZ0 = z0(tVarD0, keyEvent.getKeyCode(), keyEvent, 1);
            tVarD0.m = false;
            if (zZ0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.e
    public void s(Bundle bundle) {
        W();
    }

    @Override // androidx.appcompat.app.e
    public void t() {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            aVarM.s(true);
        }
    }

    @Override // androidx.appcompat.app.e
    public boolean z(int i2) {
        int iC0 = C0(i2);
        if (this.E && iC0 == 108) {
            return false;
        }
        if (this.A && iC0 == 1) {
            this.A = false;
        }
        if (iC0 != 1) {
            if (iC0 != 2) {
                if (iC0 != 5) {
                    if (iC0 != 10) {
                        if (iC0 != 108) {
                            if (iC0 != 109) {
                                return this.f465f.requestFeature(iC0);
                            }
                            H0();
                            this.B = true;
                            return true;
                        }
                        H0();
                        this.A = true;
                        return true;
                    }
                    H0();
                    this.C = true;
                    return true;
                }
                H0();
                this.f475z = true;
                return true;
            }
            H0();
            this.f474y = true;
            return true;
        }
        H0();
        this.E = true;
        return true;
    }
}
