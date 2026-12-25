package n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class n extends o {
    float c = 0.0f;

    public void g() {
        this.b = 2;
    }

    public void h(int i) {
        int i2 = this.b;
        if (i2 == 0 || this.c != i) {
            this.c = i;
            if (i2 == 1) {
                c();
            }
            b();
        }
    }

    @Override // n.o
    public void e() {
        super.e();
        this.c = 0.0f;
    }
}
