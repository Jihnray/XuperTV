package f7;

import core.request.result.MatchScoreTeam;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c0 {
    private final int a;
    private final int b;
    private final String c;
    private final MatchScoreTeam d;
    private final d0 e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.a == c0Var.a && this.b == c0Var.b && kotlin.jvm.internal.k.a(this.c, c0Var.c) && kotlin.jvm.internal.k.a(this.d, c0Var.d) && kotlin.jvm.internal.k.a(this.e, c0Var.e);
    }

    public int hashCode() {
        int iHashCode = ((((this.a * 31) + this.b) * 31) + this.c.hashCode()) * 31;
        MatchScoreTeam matchScoreTeam = this.d;
        int iHashCode2 = (iHashCode + (matchScoreTeam == null ? 0 : matchScoreTeam.hashCode())) * 31;
        d0 d0Var = this.e;
        return iHashCode2 + (d0Var != null ? d0Var.hashCode() : 0);
    }

    public String toString() {
        return "MatchScoreRank(type=" + this.a + ", index=" + this.b + ", groupName=" + this.c + ", scoreTeam=" + this.d + ", promotion=" + this.e + ')';
    }

    public c0(int i8, int i9, String groupName, MatchScoreTeam matchScoreTeam, d0 d0Var) {
        kotlin.jvm.internal.k.f(groupName, "groupName");
        this.a = i8;
        this.b = i9;
        this.c = groupName;
        this.d = matchScoreTeam;
        this.e = d0Var;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final d0 c() {
        return this.e;
    }

    public final MatchScoreTeam d() {
        return this.d;
    }

    public final int e() {
        return this.a;
    }
}
