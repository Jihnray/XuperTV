package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f1240a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0021c f1241a;

        public c a() {
            return this.f1241a.a();
        }

        public a b(Bundle bundle) {
            this.f1241a.setExtras(bundle);
            return this;
        }

        public a c(int i) {
            this.f1241a.c(i);
            return this;
        }

        public a d(Uri uri) {
            this.f1241a.b(uri);
            return this;
        }

        public a(ClipData clipData, int i) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f1241a = new b(clipData, i);
            } else {
                this.f1241a = new d(clipData, i);
            }
        }
    }

    private static final class b implements InterfaceC0021c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f1242a;

        @Override // androidx.core.view.c.InterfaceC0021c
        public c a() {
            return new c(new e(this.f1242a.build()));
        }

        @Override // androidx.core.view.c.InterfaceC0021c
        public void b(Uri uri) {
            this.f1242a.setLinkUri(uri);
        }

        @Override // androidx.core.view.c.InterfaceC0021c
        public void c(int i) {
            this.f1242a.setFlags(i);
        }

        @Override // androidx.core.view.c.InterfaceC0021c
        public void setExtras(Bundle bundle) {
            this.f1242a.setExtras(bundle);
        }

        b(ClipData clipData, int i) {
            this.f1242a = new ContentInfo.Builder(clipData, i);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c$c, reason: collision with other inner class name */
    private interface InterfaceC0021c {
        c a();

        void b(Uri uri);

        void c(int i);

        void setExtras(Bundle bundle);
    }

    private static final class d implements InterfaceC0021c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f1243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f1246d;
        Bundle e;

        @Override // androidx.core.view.c.InterfaceC0021c
        public c a() {
            return new c(new g(this));
        }

        @Override // androidx.core.view.c.InterfaceC0021c
        public void b(Uri uri) {
            this.f1246d = uri;
        }

        @Override // androidx.core.view.c.InterfaceC0021c
        public void c(int i) {
            this.f1245c = i;
        }

        @Override // androidx.core.view.c.InterfaceC0021c
        public void setExtras(Bundle bundle) {
            this.e = bundle;
        }

        d(ClipData clipData, int i) {
            this.f1243a = clipData;
            this.f1244b = i;
        }
    }

    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f1247a;

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f1247a.getClip();
        }

        @Override // androidx.core.view.c.f
        public int b() {
            return this.f1247a.getFlags();
        }

        @Override // androidx.core.view.c.f
        public ContentInfo c() {
            return this.f1247a;
        }

        @Override // androidx.core.view.c.f
        public int d() {
            return this.f1247a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f1247a + "}";
        }

        e(ContentInfo contentInfo) {
            this.f1247a = i.a(w.g.g(contentInfo));
        }
    }

    private interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int d();
    }

    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f1248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f1251d;
        private final Bundle e;

        @Override // androidx.core.view.c.f
        public ContentInfo c() {
            return null;
        }

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f1248a;
        }

        @Override // androidx.core.view.c.f
        public int b() {
            return this.f1250c;
        }

        @Override // androidx.core.view.c.f
        public int d() {
            return this.f1249b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f1248a.getDescription());
            sb.append(", source=");
            sb.append(c.e(this.f1249b));
            sb.append(", flags=");
            sb.append(c.a(this.f1250c));
            if (this.f1251d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f1251d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }

        g(d dVar) {
            this.f1248a = (ClipData) w.g.g(dVar.f1243a);
            this.f1249b = w.g.c(dVar.f1244b, 0, 5, "source");
            this.f1250c = w.g.f(dVar.f1245c, 1);
            this.f1251d = dVar.f1246d;
            this.e = dVar.e;
        }
    }

    static String a(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    static String e(int i) {
        if (i == 0) {
            return "SOURCE_APP";
        }
        if (i == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i != 4) {
            return i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static c g(ContentInfo contentInfo) {
        return new c(new e(contentInfo));
    }

    public ClipData b() {
        return this.f1240a.a();
    }

    public int c() {
        return this.f1240a.b();
    }

    public int d() {
        return this.f1240a.d();
    }

    public ContentInfo f() {
        return this.f1240a.c();
    }

    public String toString() {
        return this.f1240a.toString();
    }

    c(f fVar) {
        this.f1240a = fVar;
    }
}
