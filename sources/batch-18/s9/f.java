package s9;

import c9.z;
import cb.c2;
import cb.d2;
import core.request.result.AssetList;
import core.request.result.Channel;
import core.request.result.GetLiveDataResultData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import q9.g;
import va.e1;
import va.f1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements h9.a, f1, e1 {
    private static final int j = 0;
    private g a;
    private final String b;
    private int c;
    private int d;
    private int e;
    private String f;
    private d2 g;
    private c2 h;
    public static final a i = new a(null);
    private static final int k = 1;
    private static final int l = 2;
    private static final int m = 20;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public f(g gVar) {
        k.f(gVar, "view");
        this.a = gVar;
        this.b = f.class.getSimpleName();
        this.c = j;
        this.d = 1;
        this.e = 1;
        this.f = "";
        this.g = new d2(this);
        this.h = new c2(this);
    }

    private final void B3() {
        this.a.d1();
        this.h.d(-1, this.f, "1", m, this.d, "");
    }

    private final void z3() {
        this.a.d1();
        this.g.e(this.f, this.d);
    }

    public void A3() {
        int i2 = this.d + 1;
        this.d = i2;
        if (i2 > this.e) {
            return;
        }
        if (this.c == k) {
            z3();
        } else {
            B3();
        }
    }

    public void I0(String str) {
        k.f(str, "voiceMsg");
        if (wa.b.c(str)) {
            return;
        }
        this.f = str;
        this.c = 0;
        this.d = 1;
        this.a.l1();
        z3();
    }

    @Override // va.f1
    public void M0(GetLiveDataResultData getLiveDataResultData) {
        Integer channelListTotalSize;
        List channelList;
        if (this.c == j) {
            if (wa.b.d(getLiveDataResultData != null ? getLiveDataResultData.getChannelList() : null)) {
                B3();
                return;
            }
        }
        if (wa.b.d(getLiveDataResultData != null ? getLiveDataResultData.getChannelList() : null)) {
            this.a.n1();
            this.a.V3();
            return;
        }
        this.c = k;
        ArrayList<z> arrayList = new ArrayList<>();
        if (getLiveDataResultData != null && (channelList = getLiveDataResultData.getChannelList()) != null) {
            Iterator it = channelList.iterator();
            while (it.hasNext()) {
                arrayList.add(new z((Channel) it.next(), null));
            }
        }
        int iIntValue = (getLiveDataResultData == null || (channelListTotalSize = getLiveDataResultData.getChannelListTotalSize()) == null) ? 0 : channelListTotalSize.intValue();
        int i2 = m;
        int i3 = iIntValue / i2;
        if (iIntValue % i2 != 0) {
            i3++;
        }
        this.e = i3;
        this.a.i6(this.c, this.d, iIntValue, arrayList);
        this.a.V3();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.e1
    public void Y2(List<AssetList> list, int i2, String str) {
        k.f(list, "assetLists");
        k.f(str, "searchStr");
        this.c = l;
        if (i2 == 0) {
            this.a.n1();
            this.a.V3();
            return;
        }
        ArrayList<z> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new z(null, (AssetList) it.next()));
        }
        int i3 = m;
        int i4 = i2 / i3;
        if (i2 % i3 != 0) {
            i4++;
        }
        this.e = i4;
        this.a.i6(this.c, this.d, i2, arrayList);
        this.a.V3();
    }

    @Override // va.f1
    public void e2(String str) {
        k.f(str, "errCode");
        if (this.c == j) {
            B3();
        } else {
            this.a.n1();
            this.a.V3();
        }
    }

    @Override // va.e1
    public void q3(String str, String str2) {
        k.f(str, "errCode");
        k.f(str2, "searchStr");
        this.c = l;
        this.a.n1();
        this.a.V3();
    }
}
