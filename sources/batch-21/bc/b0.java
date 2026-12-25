package bc;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ByteBuffer f;
    public final /* synthetic */ int g;
    public final /* synthetic */ String h;

    public /* synthetic */ b0(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer, int i, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = byteBuffer;
        this.g = i;
        this.h = str6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.n(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
