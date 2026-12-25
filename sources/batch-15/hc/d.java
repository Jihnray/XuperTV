package hc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import tv.danmaku.ijk.media.player.ISurfaceTextureHost;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends TextureView implements hc.a {
    private gc.a a;
    private b b;

    private static final class a implements hc.a.b {
        private d a;
        private SurfaceTexture b;
        private ISurfaceTextureHost c;

        @Override // hc.a.b
        public hc.a getRenderView() {
            return this.a;
        }

        @Override // hc.a.b
        public Surface openSurface() {
            if (this.b == null) {
                return null;
            }
            return new Surface(this.b);
        }

        public a(d dVar, SurfaceTexture surfaceTexture, ISurfaceTextureHost iSurfaceTextureHost) {
            this.a = dVar;
            this.b = surfaceTexture;
            this.c = iSurfaceTextureHost;
        }
    }

    private static final class b implements TextureView.SurfaceTextureListener, ISurfaceTextureHost {
        private SurfaceTexture a;
        private boolean b;
        private int c;
        private int d;
        private WeakReference<d> h;
        private boolean e = true;
        private boolean f = false;
        private boolean g = false;
        private Map<hc.a.InterfaceC0007a, Object> i = new ConcurrentHashMap();

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        public void b(hc.a.InterfaceC0007a interfaceC0007a) {
            a aVar;
            this.i.put(interfaceC0007a, interfaceC0007a);
            if (this.a != null) {
                aVar = new a(this.h.get(), this.a, this);
                interfaceC0007a.d(aVar, this.c, this.d);
            } else {
                aVar = null;
            }
            if (this.b) {
                if (aVar == null) {
                    aVar = new a(this.h.get(), this.a, this);
                }
                interfaceC0007a.a(aVar, 0, this.c, this.d);
            }
        }

        public void c() {
            Log.d("TextureRenderView", "didDetachFromWindow()");
            this.g = true;
        }

        public void d(hc.a.InterfaceC0007a interfaceC0007a) {
            int width;
            int height;
            if (this.h.get() != null) {
                width = this.h.get().getView().getWidth();
                height = this.h.get().getView().getHeight();
            } else {
                width = 0;
                height = 0;
            }
            interfaceC0007a.b(width, height);
        }

        public void e(hc.a.InterfaceC0007a interfaceC0007a) {
            this.i.remove(interfaceC0007a);
        }

        public void f(boolean z) {
            this.e = z;
        }

        public void g() {
            Log.d("TextureRenderView", "willDetachFromWindow()");
            this.f = true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            this.a = surfaceTexture;
            this.b = false;
            this.c = 0;
            this.d = 0;
            a aVar = new a(this.h.get(), surfaceTexture, this);
            Iterator<hc.a.InterfaceC0007a> it = this.i.keySet().iterator();
            while (it.hasNext()) {
                it.next().d(aVar, 0, 0);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.a = surfaceTexture;
            this.b = false;
            this.c = 0;
            this.d = 0;
            a aVar = new a(this.h.get(), surfaceTexture, this);
            Iterator<hc.a.InterfaceC0007a> it = this.i.keySet().iterator();
            while (it.hasNext()) {
                it.next().c(aVar);
            }
            Log.d("TextureRenderView", "onSurfaceTextureDestroyed: destroy: " + this.e);
            return this.e;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            this.a = surfaceTexture;
            this.b = true;
            this.c = i;
            this.d = i2;
            a aVar = new a(this.h.get(), surfaceTexture, this);
            for (hc.a.InterfaceC0007a interfaceC0007a : this.i.keySet()) {
                interfaceC0007a.a(aVar, 0, i, i2);
                d(interfaceC0007a);
            }
        }

        public void releaseSurfaceTexture(SurfaceTexture surfaceTexture) {
            if (surfaceTexture == null) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: null");
                return;
            }
            if (this.g) {
                if (surfaceTexture != this.a) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                    return;
                } else if (this.e) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): already released by TextureView");
                    return;
                } else {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): release detached SurfaceTexture");
                    surfaceTexture.release();
                    return;
                }
            }
            if (this.f) {
                if (surfaceTexture != this.a) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                    return;
                } else if (this.e) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): will released by TextureView");
                    return;
                } else {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): re-attach SurfaceTexture to TextureView");
                    f(true);
                    return;
                }
            }
            if (surfaceTexture != this.a) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: release different SurfaceTexture");
                surfaceTexture.release();
            } else if (this.e) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: will released by TextureView");
            } else {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: re-attach SurfaceTexture to TextureView");
                f(true);
            }
        }

        public b(d dVar) {
            this.h = new WeakReference<>(dVar);
        }
    }

    @Override // hc.a
    public View getView() {
        return this;
    }

    private void c(Context context) {
        this.a = new gc.a(this);
        b bVar = new b(this);
        this.b = bVar;
        setSurfaceTextureListener(bVar);
    }

    @Override // hc.a
    public void a(hc.a.InterfaceC0007a interfaceC0007a) {
        this.b.e(interfaceC0007a);
    }

    @Override // hc.a
    public void b(hc.a.InterfaceC0007a interfaceC0007a) {
        this.b.b(interfaceC0007a);
    }

    public hc.a.b getSurfaceHolder() {
        return new a(this, this.b.a, this.b);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.b.g();
        super.onDetachedFromWindow();
        this.b.c();
    }

    @Override // android.view.View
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
        this.a.e(i);
        setRotation(i);
    }

    @Override // hc.a
    public void setVideoSize(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.a.f(i, i2);
        requestLayout();
    }

    public d(Context context) {
        super(context);
        c(context);
    }

    public Bitmap getScreenshot() {
        return getBitmap();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(d.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(d.class.getName());
    }
}
