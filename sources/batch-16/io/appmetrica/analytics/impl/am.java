package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class am extends BaseRequestConfig.BaseRequestArguments {
    public final String a;
    public final String b;
    public final Map<String, String> c;
    public final boolean d;
    public final List<String> e;

    public am(I3 i3) {
        this(i3.a().c(), i3.a().d(), i3.a().a(), i3.a().h(), i3.a().b());
    }

    public final boolean a(am amVar) {
        return false;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final am mergeFrom(am amVar) {
        return new am((String) WrapUtils.getOrDefaultNullable(this.a, amVar.a), (String) WrapUtils.getOrDefaultNullable(this.b, amVar.b), (Map) WrapUtils.getOrDefaultNullable(this.c, amVar.c), this.d || amVar.d, amVar.d ? amVar.e : this.e);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    public final boolean compareWithOtherArguments(Object obj) {
        return false;
    }

    public final String toString() {
        return "Arguments{distributionReferrer='" + this.a + "', installReferrerSource='" + this.b + "', clientClids=" + this.c + ", hasNewCustomHosts=" + this.d + ", newCustomHosts=" + this.e + '}';
    }

    public am(String str, String str2, Map<String, String> map, boolean z, List<String> list) {
        this.a = str;
        this.b = str2;
        this.c = map;
        this.d = z;
        this.e = list;
    }

    public am() {
        this(null, null, null, false, null);
    }
}
