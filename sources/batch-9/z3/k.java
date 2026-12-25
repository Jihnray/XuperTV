package z3;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k {
    public static <ResultT> void a(Status status, ResultT resultt, v4.i<ResultT> iVar) {
        if (status.l()) {
            iVar.c(resultt);
        } else {
            iVar.b(a4.b.a(status));
        }
    }
}
