package s9;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cb.h;
import com.module.R;
import core.request.result.GetAreaCodeResult;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import va.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements h9.a, i {
    private q9.e a;
    private final Context b;
    private final td.f c;

    static final class a extends l implements ee.a<h> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final h invoke() {
            return new h(d.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    @Override // va.i
    public void z2(String str) {
        k.f(str, "errCode");
    }

    public d(q9.e eVar, Context context) {
        k.f(context, "context");
        this.a = eVar;
        this.b = context;
        this.c = td.h.a(new a());
    }

    private final h z3() {
        return (h) this.c.getValue();
    }

    public <T> ic.b<T> N3() {
        q9.e eVar = this.a;
        if (eVar != null) {
            return eVar.N3();
        }
        return null;
    }

    @Override // va.i
    public void T5(GetAreaCodeResult getAreaCodeResult) {
        k.f(getAreaCodeResult, "bean");
        String strA3 = A3(getAreaCodeResult.getData().getAreaCode());
        q9.e eVar = this.a;
        if (eVar != null) {
            eVar.X3(getAreaCodeResult.getData().getAreaCode(), strA3);
        }
        if (strA3.length() > 0) {
            k9.d.a.B0(new Pair<>(strA3, getAreaCodeResult.getData().getAreaCode()));
        }
    }

    private final String A3(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] stringArray = this.b.getResources().getStringArray(R.array.nation);
        k.e(stringArray, "context.resources.getStringArray(R.array.nation)");
        String[] stringArray2 = this.b.getResources().getStringArray(R.array.code);
        k.e(stringArray2, "context.resources.getStringArray(R.array.code)");
        int length = stringArray2.length;
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        while (i < length) {
            int i4 = i2 + 1;
            if (TextUtils.equals(stringArray2[i], str)) {
                i3 = i2;
            }
            i++;
            i2 = i4;
        }
        if (i3 == -1 || i3 >= stringArray.length) {
            return "";
        }
        String str2 = stringArray[i3];
        k.e(str2, "nations[findIndex]");
        return str2;
    }

    public void I0() {
        z3().b();
    }
}
