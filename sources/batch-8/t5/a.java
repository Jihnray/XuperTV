package t5;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private int a;
    private d.a b = d.a.DEFAULT;

    /* JADX INFO: renamed from: t5.a$a, reason: collision with other inner class name */
    private static final class C0003a implements d {
        private final int a;
        private final d.a b;

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.a == dVar.tag() && this.b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // t5.d
        public d.a intEncoding() {
            return this.b;
        }

        @Override // t5.d
        public int tag() {
            return this.a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
        }

        C0003a(int i, d.a aVar) {
            this.a = i;
            this.b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.a) + (this.b.hashCode() ^ 2041407134);
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0003a(this.a, this.b);
    }

    public a c(int i) {
        this.a = i;
        return this;
    }
}
