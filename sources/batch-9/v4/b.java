package v4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends IllegalStateException {
    private b(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(Task<?> task) {
        String strConcat;
        if (!task.n()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excJ = task.j();
        if (excJ != null) {
            strConcat = "failure";
        } else if (task.o()) {
            strConcat = "result ".concat(String.valueOf(task.k()));
        } else if (task.m()) {
            strConcat = "cancellation";
        } else {
            strConcat = "unknown issue";
        }
        return new b("Complete with: ".concat(strConcat), excJ);
    }
}
