package k4;

import android.content.Context;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r implements u3.a {
    private final u3.a a;
    private final u3.a b;

    @Override // u3.a
    public final Task<u3.b> a() {
        return this.a.a().i(new v4.a() { // from class: k4.q
            public final Object a(Task task) {
                return r.b(this.a, task);
            }
        });
    }

    public r(Context context) {
        this.a = new p(context, x3.j.f());
        this.b = l.d(context);
    }

    public static /* synthetic */ Task b(r rVar, Task task) {
        if (!task.o() && !task.m()) {
            Exception excJ = task.j();
            if (excJ instanceof y3.b) {
                int iB = ((y3.b) excJ).b();
                if (iB != 43001 && iB != 43002 && iB != 43003 && iB != 17) {
                    if (iB == 43000) {
                        return v4.k.d(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                    }
                    if (iB == 15) {
                        return v4.k.d(new Exception("The operation to get app set ID timed out. Please try again later."));
                    }
                    return task;
                }
                return rVar.b.a();
            }
            return task;
        }
        return task;
    }
}
