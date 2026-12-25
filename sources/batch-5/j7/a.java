package j7;

import core.request.result.Channel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface a extends h9.a {

    /* JADX INFO: renamed from: j7.a$a, reason: collision with other inner class name */
    public static final class C0032a {
        public static /* synthetic */ void a(a aVar, int i8, boolean z, int i9, int i10, boolean z2, boolean z3, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadChannelData");
            }
            aVar.m0(i8, z, i9, i10, z2, (i11 & 32) != 0 ? false : z3);
        }
    }

    void I2(int i8);

    void J0(int i8);

    boolean V1(int i8);

    void c3();

    void h3(int i8, String str);

    void m0(int i8, boolean z, int i9, int i10, boolean z2, boolean z3);

    void r2();

    void w2(int i8);

    void x3(int i8, boolean z);

    Channel z1(int i8);
}
