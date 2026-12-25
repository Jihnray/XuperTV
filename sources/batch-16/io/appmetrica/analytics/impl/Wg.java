package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Wg extends Sg {
    public final SafePackageManager b;

    public Wg(Y4 y4) {
        this(y4, new SafePackageManager());
    }

    public Wg(Y4 y4, SafePackageManager safePackageManager) {
        super(y4);
        this.b = safePackageManager;
    }

    public final boolean a(Q5 q5) {
        HashSet hashSet;
        Y4 y4 = ((Sg) this).a;
        if (y4.t.c() && y4.y()) {
            Xe xe = y4.c;
            String strE = ((Sg) this).a.c.e();
            if (TextUtils.isEmpty(strE)) {
                hashSet = null;
            } else {
                try {
                    hashSet = new HashSet();
                    JSONArray jSONArray = new JSONArray(strE);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        hashSet.add(new S9(jSONArray.getJSONObject(i)));
                    }
                } catch (Throwable unused) {
                    hashSet = null;
                }
            }
            try {
                ArrayList<S9> arrayListB = b();
                if (CollectionUtils.areCollectionsEqual(hashSet, arrayListB)) {
                    l9 l9Var = y4.n;
                    int i2 = l9Var.j;
                    l9Var.l = i2;
                    l9Var.a.a(i2).b();
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    for (S9 s9 : arrayListB) {
                        s9.getClass();
                        JSONObject jSONObjectPut = new JSONObject().put("name", s9.a).put("required", s9.c);
                        int i3 = s9.b;
                        if (i3 != -1) {
                            jSONObjectPut.put("version", i3);
                        }
                        jSONArray2.put(jSONObjectPut);
                    }
                    Q5 q5A = Q5.a(q5, new JSONObject().put("features", jSONArray2).toString());
                    l9 l9Var2 = y4.n;
                    l9Var2.a(q5A, Sk.a(l9Var2.c.b(q5A), q5A.i));
                    int i4 = l9Var2.j;
                    l9Var2.l = i4;
                    l9Var2.a.a(i4).b();
                    xe.i(jSONArray2.toString());
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    public final ArrayList b() {
        FeatureInfo[] featureInfoArr;
        try {
            Y4 y4 = ((Sg) this).a;
            SafePackageManager safePackageManager = this.b;
            Context context = y4.a;
            PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), 16384);
            ArrayList arrayList = new ArrayList();
            R9 p9 = AndroidUtils.isApiAchieved(24) ? new P9() : new Q9();
            if (packageInfo != null && (featureInfoArr = packageInfo.reqFeatures) != null) {
                for (FeatureInfo featureInfo : featureInfoArr) {
                    arrayList.add(p9.a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }
}
