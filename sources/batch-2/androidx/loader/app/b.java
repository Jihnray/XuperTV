package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.i;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.s;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import l.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f31c;
    private final i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0004b f32b;

    public static class a<D> extends n<D> {
        private final int l;
        private final Bundle m;
        private i n;

        void l() {
        }

        @Override // androidx.lifecycle.LiveData
        protected void f() {
            if (b.f31c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        protected void g() {
            if (b.f31c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        f0.a<D> j(boolean z) {
            if (b.f31c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.l);
            sb.append(" : ");
            w.b.a(null, sb);
            sb.append("}}");
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void h(o<? super D> oVar) {
            super.h(oVar);
            this.n = null;
        }

        @Override // androidx.lifecycle.n, androidx.lifecycle.LiveData
        public void i(D d) {
            super.i(d);
        }

        public void k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.l);
            printWriter.print(" mArgs=");
            printWriter.println(this.m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0004b extends s {
        private static final u.a f = new a();
        private j<a> d = new j<>();
        private boolean e = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$b$a */
        static class a implements u.a {
            a() {
            }

            public /* synthetic */ s b(Class cls, e0.a aVar) {
                return t.a(this, cls, aVar);
            }

            public <T extends s> T a(Class<T> cls) {
                return new C0004b();
            }
        }

        static C0004b f(v vVar) {
            return (C0004b) new u(vVar, f).a(C0004b.class);
        }

        public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.d.i() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.d.i(); i++) {
                    a aVar = (a) this.d.j(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.d.g(i));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.k(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void g() {
            int i = this.d.i();
            for (int i2 = 0; i2 < i; i2++) {
                ((a) this.d.j(i2)).l();
            }
        }

        C0004b() {
        }

        protected void d() {
            super.d();
            int i = this.d.i();
            for (int i2 = 0; i2 < i; i2++) {
                ((a) this.d.j(i2)).j(true);
            }
            this.d.b();
        }
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f32b.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f32b.g();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        w.b.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }

    b(i iVar, v vVar) {
        this.a = iVar;
        this.f32b = C0004b.f(vVar);
    }
}
