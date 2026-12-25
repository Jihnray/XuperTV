package hc;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends SurfaceView implements hc.a {
    private gc.a a;
    private b b;

    private static final class a implements hc.a.b {
        private c a;
        private SurfaceHolder b;

        @Override // hc.a.b
        public hc.a getRenderView() {
            return this.a;
        }

        @Override // hc.a.b
        public Surface openSurface() {
            SurfaceHolder surfaceHolder = this.b;
            if (surfaceHolder == null) {
                return null;
            }
            return surfaceHolder.getSurface();
        }

        public a(c cVar, SurfaceHolder surfaceHolder) {
            this.a = cVar;
            this.b = surfaceHolder;
        }
    }

    private static final class b implements SurfaceHolder.Callback {
        private SurfaceHolder a;
        private boolean b;
        private int c;
        private int d;
        private int e;
        private WeakReference<c> f;
        private Map<hc.a.InterfaceC0007a, Object> g = new ConcurrentHashMap();

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            this.a = null;
            this.b = false;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            a aVar = new a(this.f.get(), this.a);
            Iterator<hc.a.InterfaceC0007a> it = this.g.keySet().iterator();
            while (it.hasNext()) {
                it.next().c(aVar);
            }
        }

        public void a(hc.a.InterfaceC0007a interfaceC0007a) {
            a aVar;
            this.g.put(interfaceC0007a, interfaceC0007a);
            if (this.a != null) {
                aVar = new a(this.f.get(), this.a);
                interfaceC0007a.d(aVar, this.d, this.e);
            } else {
                aVar = null;
            }
            if (this.b) {
                if (aVar == null) {
                    aVar = new a(this.f.get(), this.a);
                }
                interfaceC0007a.a(aVar, this.c, this.d, this.e);
            }
        }

        public void b(hc.a.InterfaceC0007a interfaceC0007a) {
            int width;
            int height;
            if (this.f.get() != null) {
                width = this.f.get().getView().getWidth();
                height = this.f.get().getView().getHeight();
            } else {
                width = 0;
                height = 0;
            }
            interfaceC0007a.b(width, height);
        }

        public void c(hc.a.InterfaceC0007a interfaceC0007a) {
            this.g.remove(interfaceC0007a);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            this.a = surfaceHolder;
            this.b = true;
            this.c = i;
            this.d = i2;
            this.e = i3;
            a aVar = new a(this.f.get(), this.a);
            for (hc.a.InterfaceC0007a interfaceC0007a : this.g.keySet()) {
                interfaceC0007a.a(aVar, i, i2, i3);
                b(interfaceC0007a);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            this.a = surfaceHolder;
            this.b = false;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            a aVar = new a(this.f.get(), this.a);
            Iterator<hc.a.InterfaceC0007a> it = this.g.keySet().iterator();
            while (it.hasNext()) {
                it.next().d(aVar, 0, 0);
            }
        }

        public b(c cVar) {
            this.f = new WeakReference<>(cVar);
        }
    }

    public Bitmap getScreenshot() {
        return null;
    }

    @Override // hc.a
    public View getView() {
        return this;
    }

    private void c(Context context) {
        this.a = new gc.a(this);
        this.b = new b(this);
        getHolder().addCallback(this.b);
        getHolder().setType(0);
    }

    @Override // hc.a
    public void a(hc.a.InterfaceC0007a interfaceC0007a) {
        this.b.c(interfaceC0007a);
    }

    @Override // hc.a
    public void b(hc.a.InterfaceC0007a interfaceC0007a) {
        this.b.a(interfaceC0007a);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.a.a(i, i2);
        setMeasuredDimension(this.a.c(), this.a.b());
    }

    @Override // hc.a
    public void setAspectRatio(int i) {
        this.a.d(i);
        requestLayout();
    }

    @Override // hc.a
    public void setVideoRotation(int i) {
        Log.e("", "SurfaceView doesn't support rotation (" + i + ")!\n");
    }

    @Override // hc.a
    public void setVideoSize(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.a.f(i, i2);
        getHolder().setFixedSize(i, i2);
        requestLayout();
    }

    public c(Context context) {
        super(context);
        c(context);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(c.class.getName());
    }

    @Override // android.view.View
    @TargetApi(14)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(c.class.getName());
    }
}
