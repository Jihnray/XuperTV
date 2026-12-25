package wc;

import com.advertlib.bean.AdInfo;
import com.advertlib.bean.AdInfoWrapper;
import com.titan.ranger.bean.Program;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1$p implements r0.f {
    final /* synthetic */ n1 a;
    final /* synthetic */ Program b;

    n1$p(n1 n1Var, Program program) {
        this.a = n1Var;
        this.b = program;
    }

    public void a(List<AdInfoWrapper> list) {
        String strIs_dealer;
        String strIs_dealer2;
        String strIs_dealer3;
        String strIs_dealer4;
        if (wa.b.g(list)) {
            ArrayList arrayList = new ArrayList();
            String str = (String) l2.a.a.a(d9.b.d.a(), m2.h.a.l(), "");
            if (kotlin.jvm.internal.k.a(str, "2")) {
                kotlin.jvm.internal.k.c(list);
                for (AdInfoWrapper adInfoWrapper : list) {
                    AdInfo adInfo = adInfoWrapper.getAdInfo();
                    if (adInfo != null) {
                        strIs_dealer3 = adInfo.is_dealer();
                    } else {
                        strIs_dealer3 = null;
                    }
                    if (!kotlin.jvm.internal.k.a("no", strIs_dealer3)) {
                        AdInfo adInfo2 = adInfoWrapper.getAdInfo();
                        if (adInfo2 != null) {
                            strIs_dealer4 = adInfo2.is_dealer();
                        } else {
                            strIs_dealer4 = null;
                        }
                        if (kotlin.jvm.internal.k.a("default", strIs_dealer4)) {
                        }
                    }
                    arrayList.add(adInfoWrapper);
                }
            } else if (kotlin.jvm.internal.k.a(str, "0")) {
                kotlin.jvm.internal.k.c(list);
                for (AdInfoWrapper adInfoWrapper2 : list) {
                    AdInfo adInfo3 = adInfoWrapper2.getAdInfo();
                    if (adInfo3 != null) {
                        strIs_dealer = adInfo3.is_dealer();
                    } else {
                        strIs_dealer = null;
                    }
                    if (!kotlin.jvm.internal.k.a("yes", strIs_dealer)) {
                        AdInfo adInfo4 = adInfoWrapper2.getAdInfo();
                        if (adInfo4 != null) {
                            strIs_dealer2 = adInfo4.is_dealer();
                        } else {
                            strIs_dealer2 = null;
                        }
                        if (kotlin.jvm.internal.k.a("default", strIs_dealer2)) {
                        }
                    }
                    arrayList.add(adInfoWrapper2);
                }
            }
            if (!arrayList.isEmpty()) {
                AdInfoWrapper adInfoWrapper3 = (AdInfoWrapper) arrayList.get(new Random().nextInt(arrayList.size()));
                n1.Ab(this.a, this.b, adInfoWrapper3);
                o0.o oVar = o0.o.a;
                AdInfo adInfo5 = adInfoWrapper3.getAdInfo();
                kotlin.jvm.internal.k.c(adInfo5);
                oVar.Z(adInfo5);
                return;
            }
            n1.Cd(this.a, this.b, false, false, 6, null);
            return;
        }
        n1.Cd(this.a, this.b, false, false, 6, null);
    }
}
