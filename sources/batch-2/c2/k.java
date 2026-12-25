package c2;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
public abstract class k<T extends View, Z> extends c2.a<Z> {
    private static boolean f;
    private static int g = R$id.glide_custom_view_target_tag;
    protected final T a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f365c;
    private boolean d;
    private boolean e;

    static final class a {
        static Integer e;
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<i> f366b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f367c;
        private ViewTreeObserverOnPreDrawListenerC0020a d;

        private boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: c2.k$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0020a implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<a> a;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }

            ViewTreeObserverOnPreDrawListenerC0020a(a aVar) {
                this.a = new WeakReference<>(aVar);
            }
        }

        private static int c(Context context) {
            if (e == null) {
                Display defaultDisplay = ((WindowManager) f2.k.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return e.intValue();
        }

        private int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f367c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.a.getContext());
        }

        private int f() {
            int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private void j(int i, int i2) {
            Iterator it = new ArrayList(this.f366b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).d(i, i2);
            }
        }

        void a() {
            if (this.f366b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.f366b.clear();
        }

        void k(i iVar) {
            this.f366b.remove(iVar);
        }

        a(View view) {
            this.a = view;
        }

        private boolean i(int i, int i2) {
            if (h(i) && h(i2)) {
                return true;
            }
            return false;
        }

        void d(i iVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                iVar.d(iG, iF);
                return;
            }
            if (!this.f366b.contains(iVar)) {
                this.f366b.add(iVar);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0020a viewTreeObserverOnPreDrawListenerC0020a = new ViewTreeObserverOnPreDrawListenerC0020a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0020a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0020a);
            }
        }
    }

    private void d(Object obj) {
        f = true;
        this.a.setTag(g, obj);
    }

    private Object a() {
        return this.a.getTag(g);
    }

    private void b() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f365c;
        if (onAttachStateChangeListener == null || this.e) {
            return;
        }
        this.a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = true;
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f365c;
        if (onAttachStateChangeListener == null || !this.e) {
            return;
        }
        this.a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = false;
    }

    @Override // c2.j
    public void getSize(i iVar) {
        this.f364b.d(iVar);
    }

    @Override // c2.j
    public void removeCallback(i iVar) {
        this.f364b.k(iVar);
    }

    public String toString() {
        return "Target for: " + this.a;
    }

    public k(T t) {
        this.a = (T) f2.k.d(t);
        this.f364b = new a(t);
    }

    @Override // c2.a, c2.j
    public b2.e getRequest() {
        Object objA = a();
        if (objA != null) {
            if (objA instanceof b2.e) {
                return (b2.e) objA;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // c2.a, c2.j
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        this.f364b.b();
        if (!this.d) {
            c();
        }
    }

    @Override // c2.a, c2.j
    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        b();
    }

    @Override // c2.a, c2.j
    public void setRequest(b2.e eVar) {
        d(eVar);
    }
}
