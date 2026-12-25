package g3;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d extends o {
    private final String a;
    private final byte[] b;
    private final e3.d c;

    static final class b extends o.a {
        private String a;
        private byte[] b;
        private e3.d c;

        @Override // g3.o.a
        public o a() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g3.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // g3.o.a
        public o.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // g3.o.a
        public o.a d(e3.d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = dVar;
            return this;
        }

        b() {
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.a.equals(oVar.b())) {
            if (Arrays.equals(this.b, oVar instanceof d ? ((d) oVar).b : oVar.c()) && this.c.equals(oVar.d())) {
                return true;
            }
        }
        return false;
    }

    private d(String str, byte[] bArr, e3.d dVar) {
        this.a = str;
        this.b = bArr;
        this.c = dVar;
    }

    @Override // g3.o
    public String b() {
        return this.a;
    }

    @Override // g3.o
    public byte[] c() {
        return this.b;
    }

    @Override // g3.o
    public e3.d d() {
        return this.c;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }
}
