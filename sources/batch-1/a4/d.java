package a4;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Account f97a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f98b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f99c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f100d;
    private final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final View f101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f103h;
    private final s4.a i;
    private Integer j;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Account f104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l.b f105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f107d;
        private s4.a e = s4.a.k;

        public a b(String str) {
            this.f106c = str;
            return this;
        }

        public final a d(@Nullable Account account) {
            this.f104a = account;
            return this;
        }

        public final a e(String str) {
            this.f107d = str;
            return this;
        }

        public d a() {
            return new d(this.f104a, this.f105b, null, 0, null, this.f106c, this.f107d, this.e, false);
        }

        public final a c(Collection collection) {
            if (this.f105b == null) {
                this.f105b = new l.b();
            }
            this.f105b.addAll(collection);
            return this;
        }
    }

    public Account a() {
        return this.f97a;
    }

    public Set<Scope> c() {
        return this.f99c;
    }

    public String d() {
        return this.f102g;
    }

    public Set<Scope> e() {
        return this.f98b;
    }

    public final s4.a f() {
        return this.i;
    }

    public final Integer g() {
        return this.j;
    }

    public final String h() {
        return this.f103h;
    }

    public final void i(Integer num) {
        this.j = num;
    }

    public Account b() {
        Account account = this.f97a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public d(@Nullable Account account, Set set, Map map, int i, @Nullable View view, String str, String str2, @Nullable s4.a aVar, boolean z2) {
        Set setUnmodifiableSet;
        this.f97a = account;
        if (set == null) {
            setUnmodifiableSet = Collections.emptySet();
        } else {
            setUnmodifiableSet = Collections.unmodifiableSet(set);
        }
        this.f98b = setUnmodifiableSet;
        map = map == null ? Collections.emptyMap() : map;
        this.f100d = map;
        this.f101f = view;
        this.e = i;
        this.f102g = str;
        this.f103h = str2;
        this.i = aVar == null ? s4.a.k : aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((y) it.next()).f198a);
        }
        this.f99c = Collections.unmodifiableSet(hashSet);
    }
}
