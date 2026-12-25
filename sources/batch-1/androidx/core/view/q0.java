package androidx.core.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R$id;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakHashMap<View, String> f1297b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Field f1299d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f1296a = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WeakHashMap<View, j1> f1298c = null;
    private static boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f1300f = {R$id.accessibility_custom_action_0, R$id.accessibility_custom_action_1, R$id.accessibility_custom_action_2, R$id.accessibility_custom_action_3, R$id.accessibility_custom_action_4, R$id.accessibility_custom_action_5, R$id.accessibility_custom_action_6, R$id.accessibility_custom_action_7, R$id.accessibility_custom_action_8, R$id.accessibility_custom_action_9, R$id.accessibility_custom_action_10, R$id.accessibility_custom_action_11, R$id.accessibility_custom_action_12, R$id.accessibility_custom_action_13, R$id.accessibility_custom_action_14, R$id.accessibility_custom_action_15, R$id.accessibility_custom_action_16, R$id.accessibility_custom_action_17, R$id.accessibility_custom_action_18, R$id.accessibility_custom_action_19, R$id.accessibility_custom_action_20, R$id.accessibility_custom_action_21, R$id.accessibility_custom_action_22, R$id.accessibility_custom_action_23, R$id.accessibility_custom_action_24, R$id.accessibility_custom_action_25, R$id.accessibility_custom_action_26, R$id.accessibility_custom_action_27, R$id.accessibility_custom_action_28, R$id.accessibility_custom_action_29, R$id.accessibility_custom_action_30, R$id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l0 f1301g = new l0() { // from class: androidx.core.view.p0
        @Override // androidx.core.view.l0
        public final c a(c cVar) {
            return q0.L(cVar);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final e f1302h = new e();

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f1303a = new WeakHashMap<>();

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry<View, Boolean> entry : this.f1303a.entrySet()) {
                    a(entry.getKey(), entry.getValue().booleanValue());
                }
            }
        }

        e() {
        }

        private void a(View view, boolean z2) {
            boolean z3;
            int i;
            if (view.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 != z3) {
                if (z3) {
                    i = 16;
                } else {
                    i = 32;
                }
                q0.M(view, i);
                this.f1303a.put(view, Boolean.valueOf(z3));
            }
        }

        private void b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            b(view);
        }
    }

    static abstract class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f1305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f1307d;

        f(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        private boolean a() {
            return true;
        }

        abstract T c(View view);

        f(int i, Class<T> cls, int i2, int i3) {
            this.f1304a = i;
            this.f1305b = cls;
            this.f1307d = i2;
            this.f1306c = i3;
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f1306c;
        }

        T d(View view) {
            if (b()) {
                return c(view);
            }
            if (a()) {
                T t2 = (T) view.getTag(this.f1304a);
                if (this.f1305b.isInstance(t2)) {
                    return t2;
                }
                return null;
            }
            return null;
        }
    }

    private static class l {

        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            o1 f1308a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f1309b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j0 f1310c;

            a(View view, j0 j0Var) {
                this.f1309b = view;
                this.f1310c = j0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                o1 o1VarV = o1.v(windowInsets, view);
                int i = Build.VERSION.SDK_INT;
                if (i < 30) {
                    l.a(windowInsets, this.f1309b);
                    if (o1VarV.equals(this.f1308a)) {
                        return this.f1310c.onApplyWindowInsets(view, o1VarV).t();
                    }
                }
                this.f1308a = o1VarV;
                o1 o1VarOnApplyWindowInsets = this.f1310c.onApplyWindowInsets(view, o1VarV);
                if (i >= 30) {
                    return o1VarOnApplyWindowInsets.t();
                }
                q0.W(view);
                return o1VarOnApplyWindowInsets.t();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static void u(View view, j0 j0Var) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R$id.tag_on_apply_window_listener, j0Var);
            }
            if (j0Var == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, j0Var));
            }
        }

        static o1 b(View view, o1 o1Var, Rect rect) {
            WindowInsets windowInsetsT = o1Var.t();
            if (windowInsetsT != null) {
                return o1.v(view.computeSystemWindowInsets(windowInsetsT, rect), view);
            }
            rect.setEmpty();
            return o1Var;
        }

        static boolean c(View view, float f2, float f3, boolean z2) {
            return view.dispatchNestedFling(f2, f3, z2);
        }

        static boolean d(View view, float f2, float f3) {
            return view.dispatchNestedPreFling(f2, f3);
        }

        static boolean e(View view, int i, int i2, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }

        static boolean f(View view, int i, int i2, int i3, int i4, int[] iArr) {
            return view.dispatchNestedScroll(i, i2, i3, i4, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        public static o1 j(View view) {
            return o1.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f2) {
            view.setElevation(f2);
        }

        static void t(View view, boolean z2) {
            view.setNestedScrollingEnabled(z2);
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f2) {
            view.setTranslationZ(f2);
        }

        static void x(View view, float f2) {
            view.setZ(f2);
        }

        static boolean y(View view, int i) {
            return view.startNestedScroll(i);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    static class o {
        static void a(View view, final t tVar) {
            int i = R$id.tag_unhandled_key_listeners;
            l.i iVar = (l.i) view.getTag(i);
            if (iVar == null) {
                iVar = new l.i();
                view.setTag(i, iVar);
            }
            Objects.requireNonNull(tVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.r0
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return tVar.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            iVar.put(tVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static void e(View view, t tVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            l.i iVar = (l.i) view.getTag(R$id.tag_unhandled_key_listeners);
            if (iVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) iVar.get(tVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        static <T> T f(View view, int i) {
            return (T) view.requireViewById(i);
        }

        static void g(View view, boolean z2) {
            view.setAccessibilityHeading(z2);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void i(View view, boolean z2) {
            view.setScreenReaderFocusable(z2);
        }
    }

    private static final class r {
        public static void c(View view, String[] strArr, k0 k0Var) {
            if (k0Var == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new s(k0Var));
            }
        }

        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static androidx.core.view.c b(View view, androidx.core.view.c cVar) {
            ContentInfo contentInfoF = cVar.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            if (contentInfoPerformReceiveContent == contentInfoF) {
                return cVar;
            }
            return androidx.core.view.c.g(contentInfoPerformReceiveContent);
        }
    }

    public interface t {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    static class u {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f1312d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap<View, Boolean> f1313a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<WeakReference<View>> f1314b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference<KeyEvent> f1315c = null;

        static u a(View view) {
            int i = R$id.tag_unhandled_key_event_manager;
            u uVar = (u) view.getTag(i);
            if (uVar != null) {
                return uVar;
            }
            u uVar2 = new u();
            view.setTag(i, uVar2);
            return uVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f1313a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f1314b == null) {
                this.f1314b = new SparseArray<>();
            }
            return this.f1314b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R$id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((t) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f1313a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f1312d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.f1313a == null) {
                    this.f1313a = new WeakHashMap<>();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList<WeakReference<View>> arrayList2 = f1312d;
                    View view = arrayList2.get(size).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.f1313a.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f1313a.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.f1315c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f1315c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && q0.I(view)) {
                e(view, keyEvent);
            }
            return true;
        }

        u() {
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference<>(viewC));
                }
            }
            if (viewC != null) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ androidx.core.view.c L(androidx.core.view.c cVar) {
        return cVar;
    }

    public static androidx.core.view.c P(View view, androidx.core.view.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return r.b(view, cVar);
        }
        k0 k0Var = (k0) view.getTag(R$id.tag_on_receive_content_listener);
        if (k0Var == null) {
            return s(view).a(cVar);
        }
        androidx.core.view.c cVarA = k0Var.a(view, cVar);
        if (cVarA == null) {
            return null;
        }
        return s(view).a(cVarA);
    }

    class a extends f<Boolean> {
        a(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Boolean c(View view) {
            return Boolean.valueOf(o.d(view));
        }
    }

    class b extends f<CharSequence> {
        b(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public CharSequence c(View view) {
            return o.b(view);
        }
    }

    class c extends f<CharSequence> {
        c(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public CharSequence c(View view) {
            return q.a(view);
        }
    }

    class d extends f<Boolean> {
        d(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Boolean c(View view) {
            return Boolean.valueOf(o.c(view));
        }
    }

    static class g {
        static boolean a(View view) {
            return view.hasOnClickListeners();
        }
    }

    static class h {
        static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        static int c(View view) {
            return view.getImportantForAccessibility();
        }

        static int d(View view) {
            return view.getMinimumHeight();
        }

        static int e(View view) {
            return view.getMinimumWidth();
        }

        static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        static boolean i(View view) {
            return view.hasTransientState();
        }

        static boolean j(View view, int i, Bundle bundle) {
            return view.performAccessibilityAction(i, bundle);
        }

        static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        static void l(View view, int i, int i2, int i3, int i4) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        }

        static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        static void n(View view, Runnable runnable, long j) {
            view.postOnAnimationDelayed(runnable, j);
        }

        static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        static void p(View view) {
            view.requestFitSystemWindows();
        }

        static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        static void r(View view, boolean z2) {
            view.setHasTransientState(z2);
        }

        static void s(View view, int i) {
            view.setImportantForAccessibility(i);
        }
    }

    static class i {
        static int a() {
            return View.generateViewId();
        }

        static Display b(View view) {
            return view.getDisplay();
        }

        static int c(View view) {
            return view.getLabelFor();
        }

        static int d(View view) {
            return view.getLayoutDirection();
        }

        static int e(View view) {
            return view.getPaddingEnd();
        }

        static int f(View view) {
            return view.getPaddingStart();
        }

        static boolean g(View view) {
            return view.isPaddingRelative();
        }

        static void h(View view, int i) {
            view.setLabelFor(i);
        }

        static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        static void j(View view, int i) {
            view.setLayoutDirection(i);
        }

        static void k(View view, int i, int i2, int i3, int i4) {
            view.setPaddingRelative(i, i2, i3, i4);
        }
    }

    static class j {
        static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        static boolean b(View view) {
            return view.isAttachedToWindow();
        }

        static boolean c(View view) {
            return view.isLaidOut();
        }

        static boolean d(View view) {
            return view.isLayoutDirectionResolved();
        }

        static void e(ViewParent viewParent, View view, View view2, int i) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i);
        }

        static void f(View view, int i) {
            view.setAccessibilityLiveRegion(i);
        }

        static void g(AccessibilityEvent accessibilityEvent, int i) {
            accessibilityEvent.setContentChangeTypes(i);
        }
    }

    static class k {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    private static class m {
        public static o1 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            o1 o1VarU = o1.u(rootWindowInsets);
            o1VarU.r(o1VarU);
            o1VarU.d(view.getRootView());
            return o1VarU;
        }

        static int b(View view) {
            return view.getScrollIndicators();
        }

        static void c(View view, int i) {
            view.setScrollIndicators(i);
        }

        static void d(View view, int i, int i2) {
            view.setScrollIndicators(i, i2);
        }
    }

    static class n {
        static void a(View view, Collection<View> collection, int i) {
            view.addKeyboardNavigationClusters(collection, i);
        }

        static int b(View view) {
            return view.getImportantForAutofill();
        }

        static int c(View view) {
            return view.getNextClusterForwardId();
        }

        static boolean d(View view) {
            return view.hasExplicitFocusable();
        }

        static boolean e(View view) {
            return view.isFocusedByDefault();
        }

        static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        static boolean g(View view) {
            return view.isKeyboardNavigationCluster();
        }

        static View h(View view, View view2, int i) {
            return view.keyboardNavigationClusterSearch(view2, i);
        }

        static boolean i(View view) {
            return view.restoreDefaultFocus();
        }

        static void j(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        static void k(View view, boolean z2) {
            view.setFocusedByDefault(z2);
        }

        static void l(View view, int i) {
            view.setImportantForAutofill(i);
        }

        static void m(View view, boolean z2) {
            view.setKeyboardNavigationCluster(z2);
        }

        static void n(View view, int i) {
            view.setNextClusterForwardId(i);
        }

        static void o(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    private static class p {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static List<Rect> b(View view) {
            return view.getSystemGestureExclusionRects();
        }

        static void c(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }

        static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    private static class q {
        static CharSequence a(View view) {
            return view.getStateDescription();
        }

        static void b(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    private static final class s implements OnReceiveContentListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k0 f1311a;

        s(k0 k0Var) {
            this.f1311a = k0Var;
        }

        @Override // android.view.OnReceiveContentListener
        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            androidx.core.view.c cVarG = androidx.core.view.c.g(contentInfo);
            androidx.core.view.c cVarA = this.f1311a.a(view, cVarG);
            if (cVarA == null) {
                return null;
            }
            if (cVarA == cVarG) {
                return contentInfo;
            }
            return cVarA.f();
        }
    }

    public static o1 B(View view) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return m.a(view);
        }
        if (i2 >= 21) {
            return l.j(view);
        }
        return null;
    }

    public static String D(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return l.k(view);
        }
        WeakHashMap<View, String> weakHashMap = f1297b;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    public static o1 N(View view, o1 o1Var) {
        WindowInsets windowInsetsT;
        if (Build.VERSION.SDK_INT >= 21 && (windowInsetsT = o1Var.t()) != null) {
            WindowInsets windowInsetsB = k.b(view, windowInsetsT);
            if (!windowInsetsB.equals(windowInsetsT)) {
                return o1.v(windowInsetsB, view);
            }
        }
        return o1Var;
    }

    private static f<CharSequence> O() {
        return new b(R$id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    public static void T(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            U(i2, view);
            M(view, 0);
        }
    }

    public static void V(View view, x.d0.a aVar, CharSequence charSequence, x.i0 i0Var) {
        if (i0Var == null && charSequence == null) {
            T(view, aVar.b());
        } else {
            c(view, aVar.a(charSequence, i0Var));
        }
    }

    public static void W(View view) {
        if (Build.VERSION.SDK_INT >= 20) {
            k.c(view);
        } else {
            h.p(view);
        }
    }

    public static void X(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            p.c(view, context, iArr, attributeSet, typedArray, i2, i3);
        }
    }

    private static f<Boolean> Y() {
        return new a(R$id.tag_screen_reader_focusable, Boolean.class, 28);
    }

    public static void Z(View view, androidx.core.view.a aVar) {
        if (aVar == null && (k(view) instanceof androidx.core.view.a.C0019a)) {
            aVar = new androidx.core.view.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.d());
    }

    private static f<Boolean> b() {
        return new d(R$id.tag_accessibility_heading, Boolean.class, 28);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b0(View view, ColorStateList colorStateList) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 21) {
            if (view instanceof n0) {
                ((n0) view).setSupportBackgroundTintList(colorStateList);
                return;
            }
            return;
        }
        l.q(view, colorStateList);
        if (i2 == 21) {
            Drawable background = view.getBackground();
            boolean z2 = (l.g(view) == null && l.h(view) == null) ? false : true;
            if (background == null || !z2) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            h.q(view, background);
        }
    }

    private static void c(View view, x.d0.a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            i(view);
            U(aVar.b(), view);
            o(view).add(aVar);
            M(view, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c0(View view, PorterDuff.Mode mode) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 21) {
            if (view instanceof n0) {
                ((n0) view).setSupportBackgroundTintMode(mode);
                return;
            }
            return;
        }
        l.r(view, mode);
        if (i2 == 21) {
            Drawable background = view.getBackground();
            boolean z2 = (l.g(view) == null && l.h(view) == null) ? false : true;
            if (background == null || !z2) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            h.q(view, background);
        }
    }

    public static j1 d(View view) {
        if (f1298c == null) {
            f1298c = new WeakHashMap<>();
        }
        j1 j1Var = f1298c.get(view);
        if (j1Var != null) {
            return j1Var;
        }
        j1 j1Var2 = new j1(view);
        f1298c.put(view, j1Var2);
        return j1Var2;
    }

    public static void d0(View view, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            l.s(view, f2);
        }
    }

    public static o1 e(View view, o1 o1Var, Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? l.b(view, o1Var, rect) : o1Var;
    }

    public static o1 f(View view, o1 o1Var) {
        WindowInsets windowInsetsT;
        if (Build.VERSION.SDK_INT >= 21 && (windowInsetsT = o1Var.t()) != null) {
            WindowInsets windowInsetsA = k.a(view, windowInsetsT);
            if (!windowInsetsA.equals(windowInsetsT)) {
                return o1.v(windowInsetsA, view);
            }
        }
        return o1Var;
    }

    public static void f0(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            n.l(view, i2);
        }
    }

    static boolean g(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return u.a(view).b(view, keyEvent);
    }

    public static void g0(View view, j0 j0Var) {
        if (Build.VERSION.SDK_INT >= 21) {
            l.u(view, j0Var);
        }
    }

    static boolean h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return u.a(view).f(keyEvent);
    }

    public static void h0(View view, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            m.d(view, i2, i3);
        }
    }

    public static void i0(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            l.v(view, str);
            return;
        }
        if (f1297b == null) {
            f1297b = new WeakHashMap<>();
        }
        f1297b.put(view, str);
    }

    private static View.AccessibilityDelegate k(View view) {
        return Build.VERSION.SDK_INT >= 29 ? p.a(view) : l(view);
    }

    private static f<CharSequence> k0() {
        return new c(R$id.tag_state_description, CharSequence.class, 64, 30);
    }

    private static View.AccessibilityDelegate l(View view) {
        if (e) {
            return null;
        }
        if (f1299d == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1299d = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                e = true;
                return null;
            }
        }
        try {
            Object obj = f1299d.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            e = true;
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l0(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            l.z(view);
        } else if (view instanceof d0) {
            ((d0) view).stopNestedScroll();
        }
    }

    private static List<x.d0.a> o(View view) {
        int i2 = R$id.tag_accessibility_actions;
        ArrayList arrayList = (ArrayList) view.getTag(i2);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i2, arrayList2);
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ColorStateList p(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return l.g(view);
        }
        if (view instanceof n0) {
            return ((n0) view).getSupportBackgroundTintList();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PorterDuff.Mode q(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return l.h(view);
        }
        if (view instanceof n0) {
            return ((n0) view).getSupportBackgroundTintMode();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static l0 s(View view) {
        return view instanceof l0 ? (l0) view : f1301g;
    }

    @SuppressLint({"InlinedApi"})
    public static int u(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return n.b(view);
        }
        return 0;
    }

    public static String[] y(View view) {
        return Build.VERSION.SDK_INT >= 31 ? r.a(view) : (String[]) view.getTag(R$id.tag_on_receive_content_mime_types);
    }

    public static int A(View view) {
        return i.f(view);
    }

    public static CharSequence C(View view) {
        return k0().d(view);
    }

    @Deprecated
    public static int E(View view) {
        return h.g(view);
    }

    public static boolean F(View view) {
        return g.a(view);
    }

    public static boolean G(View view) {
        return h.i(view);
    }

    public static boolean H(View view) {
        Boolean boolD = b().d(view);
        if (boolD != null && boolD.booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean I(View view) {
        return j.b(view);
    }

    public static boolean J(View view) {
        return j.c(view);
    }

    public static boolean K(View view) {
        Boolean boolD = Y().d(view);
        if (boolD != null && boolD.booleanValue()) {
            return true;
        }
        return false;
    }

    static void M(View view, int i2) {
        boolean z2;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (!accessibilityManager.isEnabled()) {
            return;
        }
        if (n(view) != null && view.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 32;
        if (m(view) == 0 && !z2) {
            if (i2 == 32) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain);
                accessibilityEventObtain.setEventType(32);
                j.g(accessibilityEventObtain, i2);
                accessibilityEventObtain.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain);
                accessibilityEventObtain.getText().add(n(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                return;
            }
            if (view.getParent() != null) {
                try {
                    j.e(view.getParent(), view, view, i2);
                    return;
                } catch (AbstractMethodError e2) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e2);
                    return;
                }
            }
            return;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
        if (!z2) {
            i3 = 2048;
        }
        accessibilityEventObtain2.setEventType(i3);
        j.g(accessibilityEventObtain2, i2);
        if (z2) {
            accessibilityEventObtain2.getText().add(n(view));
            j0(view);
        }
        view.sendAccessibilityEventUnchecked(accessibilityEventObtain2);
    }

    public static void Q(View view) {
        h.k(view);
    }

    public static void R(View view, Runnable runnable) {
        h.m(view, runnable);
    }

    @SuppressLint({"LambdaLast"})
    public static void S(View view, Runnable runnable, long j2) {
        h.n(view, runnable, j2);
    }

    private static void U(int i2, View view) {
        List<x.d0.a> listO = o(view);
        for (int i3 = 0; i3 < listO.size(); i3++) {
            if (listO.get(i3).b() == i2) {
                listO.remove(i3);
                return;
            }
        }
    }

    public static void a0(View view, Drawable drawable) {
        h.q(view, drawable);
    }

    public static void e0(View view, int i2) {
        h.s(view, i2);
    }

    static void i(View view) {
        androidx.core.view.a aVarJ = j(view);
        if (aVarJ == null) {
            aVarJ = new androidx.core.view.a();
        }
        Z(view, aVarJ);
    }

    public static androidx.core.view.a j(View view) {
        View.AccessibilityDelegate accessibilityDelegateK = k(view);
        if (accessibilityDelegateK == null) {
            return null;
        }
        if (accessibilityDelegateK instanceof androidx.core.view.a.C0019a) {
            return ((androidx.core.view.a.C0019a) accessibilityDelegateK).f1234a;
        }
        return new androidx.core.view.a(accessibilityDelegateK);
    }

    private static void j0(View view) {
        if (t(view) == 0) {
            e0(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (t((View) parent) == 4) {
                e0(view, 2);
                return;
            }
        }
    }

    public static int m(View view) {
        return j.a(view);
    }

    public static CharSequence n(View view) {
        return O().d(view);
    }

    public static Display r(View view) {
        return i.b(view);
    }

    public static int t(View view) {
        return h.c(view);
    }

    public static int v(View view) {
        return i.d(view);
    }

    public static int w(View view) {
        return h.d(view);
    }

    public static int x(View view) {
        return h.e(view);
    }

    public static int z(View view) {
        return i.e(view);
    }
}
