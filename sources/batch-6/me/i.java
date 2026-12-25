package me;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i implements h {
    private final Matcher a;
    private final CharSequence b;
    private final g c;
    private List<String> d;

    public static final class a extends ud.b<String> {
        a() {
        }

        @Override // java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return f((String) obj);
            }
            return false;
        }

        public int e() {
            return i.this.d().groupCount() + 1;
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
        public String get(int i) {
            String strGroup = i.this.d().group(i);
            return strGroup == null ? BuildConfig.FLAVOR : strGroup;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return i((String) obj);
            }
            return -1;
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return k((String) obj);
            }
            return -1;
        }

        public /* bridge */ boolean f(String str) {
            return super.contains(str);
        }

        public /* bridge */ int i(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int k(String str) {
            return super.lastIndexOf(str);
        }
    }

    public static final class b extends ud.a<f> implements g {

        static final class a extends kotlin.jvm.internal.l implements ee.l<Integer, f> {
            a() {
                super(1);
            }

            public final f b(int i) {
                return b.this.h(i);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return b(((Number) obj).intValue());
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        b() {
        }

        @Override // java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof f) {
                return f((f) obj);
            }
            return false;
        }

        public int e() {
            return i.this.d().groupCount() + 1;
        }

        public f h(int i) {
            je.c cVarF = k.f(i.this.d(), i);
            if (cVarF.o().intValue() < 0) {
                return null;
            }
            String strGroup = i.this.d().group(i);
            kotlin.jvm.internal.k.e(strGroup, "matchResult.group(index)");
            return new f(strGroup, cVarF);
        }

        public /* bridge */ boolean f(f fVar) {
            return super.contains(fVar);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<f> iterator() {
            return le.j.f(ud.j.s(ud.j.f(this)), new a()).iterator();
        }
    }

    public i(Matcher matcher, CharSequence charSequence) {
        kotlin.jvm.internal.k.f(matcher, "matcher");
        kotlin.jvm.internal.k.f(charSequence, "input");
        this.a = matcher;
        this.b = charSequence;
        this.c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult d() {
        return this.a;
    }

    @Override // me.h
    public List<String> a() {
        if (this.d == null) {
            this.d = new a();
        }
        List<String> list = this.d;
        kotlin.jvm.internal.k.c(list);
        return list;
    }

    @Override // me.h
    public je.c b() {
        return k.e(d());
    }

    @Override // me.h
    public h next() {
        int i;
        int iEnd = d().end();
        if (d().end() == d().start()) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = iEnd + i;
        if (i2 <= this.b.length()) {
            Matcher matcher = this.a.pattern().matcher(this.b);
            kotlin.jvm.internal.k.e(matcher, "matcher.pattern().matcher(input)");
            return k.d(matcher, i2, this.b);
        }
        return null;
    }
}
