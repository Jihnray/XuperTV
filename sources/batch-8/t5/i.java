package t5;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class i implements q5.g {
    private boolean a = false;
    private boolean b = false;
    private q5.c c;
    private final f d;

    void b(q5.c cVar, boolean z) {
        this.a = false;
        this.c = cVar;
        this.b = z;
    }

    private void a() {
        if (this.a) {
            throw new q5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    i(f fVar) {
        this.d = fVar;
    }

    public q5.g e(String str) throws IOException {
        a();
        this.d.h(this.c, str, this.b);
        return this;
    }

    public q5.g f(boolean z) {
        a();
        this.d.n(this.c, z, this.b);
        return this;
    }
}
