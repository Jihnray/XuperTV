package dc;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bc.m0;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements dc.a {
    private int b;
    private ViewGroup c;
    private hc.a.b d;
    private hc.a e;
    private int f;
    private final String a = c.class.getSimpleName();
    private int g = 3;
    private String h = "";
    private final hc.a.InterfaceC0007a i = new a();

    public static final class a implements hc.a.InterfaceC0007a {
        private boolean a;

        @Override // hc.a.InterfaceC0007a
        public void b(int i, int i2) {
        }

        a() {
        }

        @Override // hc.a.InterfaceC0007a
        public void a(hc.a.b bVar, int i, int i2, int i3) {
            k.f(bVar, "holder");
            k.a(bVar.getRenderView(), c.this.e);
        }

        @Override // hc.a.InterfaceC0007a
        public void c(hc.a.b bVar) {
            k.f(bVar, "holder");
            this.a = true;
            if (k.a(bVar.getRenderView(), c.this.e)) {
                c.this.d = null;
                m0.l.a().i0(c.this.b, null, c.this.j());
            }
        }

        @Override // hc.a.InterfaceC0007a
        public void d(hc.a.b bVar, int i, int i2) {
            k.f(bVar, "holder");
            if (k.a(bVar.getRenderView(), c.this.e)) {
                c.this.d = bVar;
                c.this.l(String.valueOf(SystemClock.elapsedRealtime()));
                m0.l.a().i0(c.this.b, bVar.openSurface(), c.this.j());
            }
        }
    }

    @Override // dc.a
    public void b() {
        this.c = null;
    }

    private final void k(hc.a aVar) {
        if (this.e != null) {
            m0.l.a().i0(this.b, null, this.h);
            hc.a aVar2 = this.e;
            k.c(aVar2);
            View view = aVar2.getView();
            k.e(view, "mRenderView!!.view");
            hc.a aVar3 = this.e;
            k.c(aVar3);
            aVar3.a(this.i);
            this.e = null;
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        if (aVar == null) {
            return;
        }
        this.e = aVar;
        aVar.setAspectRatio(this.g);
        hc.a aVar4 = this.e;
        k.c(aVar4);
        View view2 = aVar4.getView();
        k.e(view2, "mRenderView!!.getView()");
        if (this.b == 1 && (view2 instanceof SurfaceView)) {
            ((SurfaceView) view2).setZOrderMediaOverlay(true);
        }
        view2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            viewGroup2.addView(view2);
        }
        hc.a aVar5 = this.e;
        k.c(aVar5);
        aVar5.b(this.i);
        hc.a aVar6 = this.e;
        k.c(aVar6);
        aVar6.setVideoRotation(this.f);
    }

    @Override // dc.a
    public void a(Context context, int i) {
        k.f(context, "context");
        if (i == 0) {
            k(null);
            return;
        }
        if (i == 1) {
            k(new hc.c(context));
            return;
        }
        if (i == 2) {
            k(new hc.d(context));
            return;
        }
        String str = this.a;
        z zVar = z.a;
        String str2 = String.format("invalid render %d\n", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        k.e(str2, "format(format, *args)");
        Log.w(str, str2);
    }

    @Override // dc.a
    public void c(ViewGroup viewGroup) {
        k.f(viewGroup, "videoView");
        this.c = viewGroup;
    }

    @Override // dc.a
    public void d(int i, String str, Context context, Integer num) {
        k.f(str, "value");
        m0.l.a().d0(i, "player", str, context, num != null ? num.intValue() : 0);
    }

    @Override // dc.a
    public void e(int i, int i2) {
        View view;
        hc.a aVar = this.e;
        if (aVar != null) {
            aVar.setVideoSize(i, i2);
        }
        hc.a aVar2 = this.e;
        if (aVar2 == null || (view = aVar2.getView()) == null) {
            return;
        }
        view.requestLayout();
    }

    @Override // dc.a
    public void f(int i) {
        this.b = i;
    }

    @Override // dc.a
    public View getRenderView() {
        hc.a aVar = this.e;
        if (aVar != null) {
            return aVar.getView();
        }
        return null;
    }

    public final String j() {
        return this.h;
    }

    public final void l(String str) {
        k.f(str, "<set-?>");
        this.h = str;
    }

    @Override // dc.a
    public void setAspectRatio(int i) {
        this.g = i;
        hc.a aVar = this.e;
        if (aVar != null) {
            k.c(aVar);
            aVar.setAspectRatio(this.g);
        }
    }
}
