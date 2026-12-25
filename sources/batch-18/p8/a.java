package p8;

import com.module.bean.Album;
import com.module.bean.Link;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import n2.e;
import n2.g;
import td.f;
import td.h;
import te.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private static final f a = h.a(c.e);

    /* JADX INFO: renamed from: p8.a$a, reason: collision with other inner class name */
    public static final class C0015a implements e {
        C0015a() {
        }

        public d a() {
            return new v6.d();
        }
    }

    public static final class b implements g {
        b() {
        }

        public String a() {
            return "user_vod.db";
        }

        public void b(int i, String str) {
            k.f(str, "contentId");
            a.a().h(i, str);
        }

        public Link c(String str) {
            k.f(str, "streamId");
            return a.a().n(str);
        }

        public void d(String str, String str2) {
            k.f(str, "oldPath");
            k.f(str2, "newPath");
            a.a().c(str, str2);
        }

        public void e(Album album) {
            k.f(album, "album");
            a.a().a(album);
        }

        public void f(Link link) {
            k.f(link, "link");
            a.a().b(link);
        }

        public Album g(String str, int i) {
            k.f(str, "contentId");
            return a.a().m(str, i);
        }
    }

    static final class c extends l implements ee.a<k8.a> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final k8.a invoke() {
            return new k8.a();
        }
    }

    public static final k8.a a() {
        return (k8.a) a.getValue();
    }

    public static final e b() {
        return new C0015a();
    }

    public static final g c() {
        return new b();
    }
}
