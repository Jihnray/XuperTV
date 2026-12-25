package tc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.vod.view.NotificationBar;
import com.vod.view.PosterView;
import com.vod.view.VodDetailBottomScrollView;
import com.vod.view.VodDetailLeftPanel;
import com.vod.view.VodDetailMenuPanel;
import com.vod.view.VodPlayerWindow;
import kotlin.jvm.internal.k;
import n2.f;
import n2.h;
import n2.i;
import n2.j;
import v6.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: tc.a$a, reason: collision with other inner class name */
    public static final class C0027a implements f {
        C0027a() {
        }

        public View a(Context context, AttributeSet attributeSet) {
            k.f(context, "context");
            k.f(attributeSet, "attrs");
            return new VodDetailBottomScrollView(context, attributeSet, 0, 4, null);
        }

        public View b(Context context, AttributeSet attributeSet) {
            k.f(context, "context");
            k.f(attributeSet, "attrs");
            return new PosterView(context, attributeSet);
        }

        public View c(Context context, AttributeSet attributeSet) {
            k.f(context, "context");
            k.f(attributeSet, "attrs");
            return new VodDetailLeftPanel(context, attributeSet, 0, 4, null);
        }

        public View d(Context context, AttributeSet attributeSet) {
            k.f(context, "context");
            k.f(attributeSet, "attrs");
            return new NotificationBar(context, attributeSet);
        }

        public View e(Context context, AttributeSet attributeSet) {
            k.f(context, "context");
            k.f(attributeSet, "attrs");
            return new VodPlayerWindow(context, attributeSet);
        }

        public View f(Context context, AttributeSet attributeSet) {
            k.f(context, "context");
            k.f(attributeSet, "attrs");
            return new VodDetailMenuPanel(context, attributeSet, 0, 4, null);
        }
    }

    public static final class b implements h {
        b() {
        }
    }

    public static final class c implements i {
        c() {
        }

        public te.d a() {
            return new e();
        }
    }

    public static final class d implements j {
        d() {
        }
    }

    public static final f a() {
        return new C0027a();
    }

    public static final h b() {
        return new b();
    }

    public static final i c() {
        return new c();
    }

    public static final j d() {
        return new d();
    }
}
