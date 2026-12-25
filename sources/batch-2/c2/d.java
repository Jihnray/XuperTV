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
public abstract class d<T extends View, Z> implements j<Z> {
    private static final int f = R$id.glide_custom_view_target_tag;
    private final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final T f360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f361c;
    private boolean d;
    private boolean e;

    static final class a {
        static Integer e;
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<i> f362b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f363c;
        private ViewTreeObserverOnPreDrawListenerC0019a d;

        private boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: c2.d$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0019a implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<a> a;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }

            ViewTreeObserverOnPreDrawListenerC0019a(a aVar) {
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
            if (this.f363c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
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
            Iterator it = new ArrayList(this.f362b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).d(i, i2);
            }
        }

        void a() {
            if (this.f362b.isEmpty()) {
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
            this.f362b.clear();
        }

        void k(i iVar) {
            this.f362b.remove(iVar);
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
            if (!this.f362b.contains(iVar)) {
                this.f362b.add(iVar);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0019a viewTreeObserverOnPreDrawListenerC0019a = new ViewTreeObserverOnPreDrawListenerC0019a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0019a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0019a);
            }
        }
    }

    protected abstract void d(Drawable drawable);

    protected void e(Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    private Object a() {
        return this.f360b.getTag(f);
    }

    private void b() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f361c;
        if (onAttachStateChangeListener == null || this.e) {
            return;
        }
        this.f360b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = true;
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f361c;
        if (onAttachStateChangeListener == null || !this.e) {
            return;
        }
        this.f360b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = false;
    }

    private void f(Object obj) {
        this.f360b.setTag(f, obj);
    }

    @Override // c2.j
    public final void getSize(i iVar) {
        this.a.d(iVar);
    }

    @Override // c2.j
    public final void onLoadCleared(Drawable drawable) {
        this.a.b();
        d(drawable);
        if (this.d) {
            return;
        }
        c();
    }

    @Override // c2.j
    public final void removeCallback(i iVar) {
        this.a.k(iVar);
    }

    public String toString() {
        return "Target for: " + this.f360b;
    }

    public d(T t) {
        this.f360b = (T) f2.k.d(t);
        this.a = new a(t);
    }

    @Override // c2.j
    public final b2.e getRequest() {
        Object objA = a();
        if (objA != null) {
            if (objA instanceof b2.e) {
                return (b2.e) objA;
            }
            throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // c2.j
    public final void onLoadStarted(Drawable drawable) {
        b();
        e(drawable);
    }

    @Override // c2.j
    public final void setRequest(b2.e eVar) {
        f(eVar);
    }
}
