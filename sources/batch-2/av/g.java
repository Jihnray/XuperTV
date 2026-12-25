package av;

import android.text.TextUtils;
import com.dcs.bean.DomainInfo;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f228c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ OkHttpClient e;
    public final /* synthetic */ DomainInfo f;
    public final /* synthetic */ String g;

    public g(String str, String str2, String str3, boolean z, OkHttpClient okHttpClient, DomainInfo domainInfo, String str4) {
        this.a = str;
        this.f227b = str2;
        this.f228c = str3;
        this.d = z;
        this.e = okHttpClient;
        this.f = domainInfo;
        this.g = str4;
    }

    public final String a(String str, String str2) {
        String str3 = this.a;
        String str4 = this.f227b;
        String strL = m.l(str3, str4, str);
        String strL2 = m.l(this.f228c, str4, str);
        String strB0 = n.b0(str2);
        boolean z = this.d;
        String strE = k.e(strB0, z);
        if (z && TextUtils.isEmpty(strE)) {
            return null;
        }
        i iVarF = k.f(this.e, strL, strL2, this.f, this.g, strE);
        if (iVarF.f235c || iVarF.a != 200) {
            return null;
        }
        String str5 = iVarF.f234b;
        if (z) {
            return k.d(str5, true).a;
        }
        return str5 != null ? str5 : "";
    }
}
