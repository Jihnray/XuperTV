package m7;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.view.MonitorKeyView;
import core.request.result.ChildColumn;
import g7.f;
import g7.v;
import kotlin.jvm.internal.k;
import te.d;
import v6.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {

    /* JADX INFO: renamed from: m7.a$a, reason: collision with other inner class name */
    public static final class C0005a implements n2.a {
        C0005a() {
        }

        @Override // n2.a
        public d a() {
            return new c();
        }
    }

    public static final class b implements n2.b {
        b() {
        }

        @Override // n2.b
        public void a() {
            v.a.D();
        }

        @Override // n2.b
        public void b(Context context) {
            k.f(context, "context");
            ab.a aVar = ab.a.a;
            aVar.h(m2.c.p(context, aVar.e()));
            v.a.R(context, aVar.a());
        }

        @Override // n2.b
        public View c(Context context, AttributeSet attributeSet) {
            k.f(context, "context");
            k.f(attributeSet, "attrs");
            return new MonitorKeyView(context, attributeSet);
        }

        @Override // n2.b
        public void d(ChildColumn childColumn, int i) {
            k.f(childColumn, "column");
            f fVar = f.a;
            fVar.O(childColumn);
            fVar.P(i);
        }

        @Override // n2.b
        public void e(ChildColumn childColumn, int i) {
            k.f(childColumn, "column");
            f fVar = f.a;
            fVar.R(childColumn);
            fVar.S(i);
        }

        @Override // n2.b
        public void f() {
            f.a.H();
        }
    }

    public static final n2.a a() {
        return new C0005a();
    }

    public static final n2.b b() {
        return new b();
    }
}
