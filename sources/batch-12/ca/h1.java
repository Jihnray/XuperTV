package ca;

import android.content.Context;
import java.net.InetAddress;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h1 implements Dns {
    private final Context a;
    private pa.d b;

    public h1(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        this.b = pa.d.e.a();
    }

    public List<InetAddress> lookup(String str) {
        kotlin.jvm.internal.k.f(str, "hostname");
        return this.b.k(str);
    }
}
