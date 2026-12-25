package hc;

import android.view.Surface;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a {

    /* JADX INFO: renamed from: hc.a$a, reason: collision with other inner class name */
    public interface InterfaceC0007a {
        void a(b bVar, int i, int i2, int i3);

        void b(int i, int i2);

        void c(b bVar);

        void d(b bVar, int i, int i2);
    }

    public interface b {
        a getRenderView();

        Surface openSurface();
    }

    void a(InterfaceC0007a interfaceC0007a);

    void b(InterfaceC0007a interfaceC0007a);

    View getView();

    void setAspectRatio(int i);

    void setVideoRotation(int i);

    void setVideoSize(int i, int i2);
}
