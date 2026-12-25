package m5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements d {
    private final int a;
    private final d[] b;
    private final b c;

    @Override // m5.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.b) {
            if (stackTraceElementArrA.length <= this.a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.a ? this.c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }

    public a(int i, d... dVarArr) {
        this.a = i;
        this.b = dVarArr;
        this.c = new b(i);
    }
}
