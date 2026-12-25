package bc;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class c0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ ByteBuffer e;
    public final /* synthetic */ String f;

    public /* synthetic */ c0(String str, String str2, String str3, String str4, ByteBuffer byteBuffer, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = byteBuffer;
        this.f = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.m(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
