package e9;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import ob.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a extends kc.a {
    public Map<Integer, View> u = new LinkedHashMap();
    private final td.f t = td.g.a(new C0002a());

    /* JADX INFO: renamed from: e9.a$a, reason: collision with other inner class name */
    static final class C0002a extends l implements ee.a<a> {
        C0002a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final a invoke() {
            return a.this;
        }
    }

    public final Context H4() {
        return (Context) this.t.getValue();
    }

    @Override // kc.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i.n(this);
    }
}
