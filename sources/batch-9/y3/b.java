package y3;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends Exception {

    @Deprecated
    protected final Status a;

    public Status a() {
        return this.a;
    }

    public int b() {
        return this.a.h();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Status status) {
        String strI;
        int iH = status.h();
        if (status.i() != null) {
            strI = status.i();
        } else {
            strI = "";
        }
        super(iH + ": " + strI);
        this.a = status;
    }
}
