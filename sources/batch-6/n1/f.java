package n1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f implements a<byte[]> {
    @Override // n1.a
    public int a() {
        return 1;
    }

    @Override // n1.a
    public String b() {
        return "ByteArrayPool";
    }

    @Override // n1.a
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public int c(byte[] bArr) {
        return bArr.length;
    }

    @Override // n1.a
    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
