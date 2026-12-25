package y;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    private final c a;

    private static final class a implements c {
        final InputContentInfo a;

        a(Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // y.e.c
        public Uri a() {
            return this.a.getContentUri();
        }

        @Override // y.e.c
        public void b() {
            this.a.requestPermission();
        }

        @Override // y.e.c
        public Uri c() {
            return this.a.getLinkUri();
        }

        @Override // y.e.c
        public Object d() {
            return this.a;
        }

        @Override // y.e.c
        public ClipDescription getDescription() {
            return this.a.getDescription();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private static final class b implements c {
        private final Uri a;
        private final ClipDescription b;
        private final Uri c;

        @Override // y.e.c
        public void b() {
        }

        @Override // y.e.c
        public Object d() {
            return null;
        }

        @Override // y.e.c
        public Uri a() {
            return this.a;
        }

        @Override // y.e.c
        public Uri c() {
            return this.c;
        }

        @Override // y.e.c
        public ClipDescription getDescription() {
            return this.b;
        }

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }
    }

    private interface c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    public e(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    public static e f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new e(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.a.a();
    }

    public ClipDescription b() {
        return this.a.getDescription();
    }

    public Uri c() {
        return this.a.c();
    }

    public void d() {
        this.a.b();
    }

    public Object e() {
        return this.a.d();
    }

    private e(c cVar) {
        this.a = cVar;
    }
}
