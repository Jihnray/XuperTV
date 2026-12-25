package f7;

import core.request.result.MatchPromotion;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d0 {
    private final MatchPromotion a;
    private final ArrayList<MatchPromotion> b;
    private final int c;
    private final int d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.k.a(this.a, d0Var.a) && kotlin.jvm.internal.k.a(this.b, d0Var.b) && this.c == d0Var.c && this.d == d0Var.d;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        return "PlayOffInfo(matchPromotion=" + this.a + ", matchPromotionTeamList=" + this.b + ", playOffLayer=" + this.c + ", playOffNum=" + this.d + ')';
    }

    public d0(MatchPromotion matchPromotion, ArrayList<MatchPromotion> matchPromotionTeamList, int i8, int i9) {
        kotlin.jvm.internal.k.f(matchPromotion, "matchPromotion");
        kotlin.jvm.internal.k.f(matchPromotionTeamList, "matchPromotionTeamList");
        this.a = matchPromotion;
        this.b = matchPromotionTeamList;
        this.c = i8;
        this.d = i9;
    }

    public final MatchPromotion a() {
        return this.a;
    }

    public final ArrayList<MatchPromotion> b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }
}
