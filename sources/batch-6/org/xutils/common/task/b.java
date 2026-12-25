package org.xutils.common.task;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.Executor;
import me.jessyan.autosize.BuildConfig;
import org.xutils.common.Callback;
import org.xutils.common.util.LogUtil;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b<ResultType> extends AbsTask<ResultType> {
    static final c f = new c((a) null);
    static final PriorityExecutor g = new PriorityExecutor(true);
    private final AbsTask<ResultType> a;
    private final Executor b;
    private final Handler c;
    private volatile boolean d;
    private volatile boolean e;

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (b.this.d || b.this.isCancelled()) {
                        throw new Callback.CancelledException(BuildConfig.FLAVOR);
                    }
                    b.this.onStarted();
                    if (b.this.isCancelled()) {
                        throw new Callback.CancelledException(BuildConfig.FLAVOR);
                    }
                    b.this.a.setResult(b.this.a.doBackground());
                    b bVar = b.this;
                    bVar.setResult(bVar.a.getResult());
                    if (b.this.isCancelled()) {
                        throw new Callback.CancelledException(BuildConfig.FLAVOR);
                    }
                    b bVar2 = b.this;
                    bVar2.onSuccess(bVar2.a.getResult());
                    b.this.onFinished();
                } catch (Throwable th) {
                    b.this.onFinished();
                    throw th;
                }
            } catch (Callback.CancelledException e) {
                b.this.onCancelled(e);
            } catch (Throwable th2) {
                b.this.onError(th2, false);
            }
        }
    }

    static final class c extends Handler {
        /* synthetic */ c(Looper looper, a aVar) {
            this(looper);
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object[] objArr;
            Object obj = message.obj;
            if (obj == null) {
                throw new IllegalArgumentException("msg must not be null");
            }
            b bVar = null;
            if (obj instanceof b) {
                bVar = (b) obj;
                objArr = null;
            } else if (obj instanceof C0013b) {
                C0013b c0013b = (C0013b) obj;
                bVar = c0013b.a;
                objArr = c0013b.b;
            } else {
                objArr = null;
            }
            if (bVar == null) {
                throw new RuntimeException("msg.obj not instanceof TaskProxy");
            }
            try {
                switch (message.what) {
                    case 1000000001:
                        bVar.a.onWaiting();
                        break;
                    case 1000000002:
                        bVar.a.onStarted();
                        break;
                    case 1000000003:
                        bVar.a.onSuccess(bVar.getResult());
                        break;
                    case 1000000004:
                        Throwable th = (Throwable) objArr[0];
                        LogUtil.d(th.getMessage(), th);
                        bVar.a.onError(th, false);
                        break;
                    case 1000000005:
                        bVar.a.onUpdate(message.arg1, objArr);
                        break;
                    case 1000000006:
                        if (bVar.d) {
                            return;
                        }
                        bVar.d = true;
                        bVar.a.onCancelled((Callback.CancelledException) objArr[0]);
                        break;
                    case 1000000007:
                        if (bVar.e) {
                            return;
                        }
                        bVar.e = true;
                        bVar.a.onFinished();
                        break;
                }
            } catch (Throwable th2) {
                bVar.setState(AbsTask.State.ERROR);
                if (message.what != 1000000004) {
                    bVar.a.onError(th2, true);
                } else if (x.isDebug()) {
                    throw new RuntimeException(th2);
                }
            }
        }

        private c() {
            super(Looper.getMainLooper());
        }

        private c(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: renamed from: org.xutils.common.task.b$b, reason: collision with other inner class name */
    private static class C0013b {
        final b a;
        final Object[] b;

        public C0013b(b bVar, Object... objArr) {
            this.a = bVar;
            this.b = objArr;
        }
    }

    @Override // org.xutils.common.task.AbsTask
    public final Executor getExecutor() {
        return this.b;
    }

    @Override // org.xutils.common.task.AbsTask
    public final Priority getPriority() {
        return this.a.getPriority();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onCancelled(Callback.CancelledException cancelledException) {
        setState(AbsTask.State.CANCELLED);
        this.c.obtainMessage(1000000006, new C0013b(this, cancelledException)).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onError(Throwable th, boolean z) {
        setState(AbsTask.State.ERROR);
        this.c.obtainMessage(1000000004, new C0013b(this, th)).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onFinished() {
        this.c.obtainMessage(1000000007, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onStarted() {
        setState(AbsTask.State.STARTED);
        this.c.obtainMessage(1000000002, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onSuccess(ResultType resulttype) {
        setState(AbsTask.State.SUCCESS);
        this.c.obtainMessage(1000000003, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onUpdate(int i, Object... objArr) {
        this.c.obtainMessage(1000000005, i, i, new C0013b(this, objArr)).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onWaiting() {
        setState(AbsTask.State.WAITING);
        this.c.obtainMessage(1000000001, this).sendToTarget();
    }

    b(AbsTask<ResultType> absTask) {
        super(absTask);
        this.d = false;
        this.e = false;
        this.a = absTask;
        absTask.setTaskProxy(this);
        a aVar = null;
        setTaskProxy(null);
        Looper looperCustomLooper = absTask.customLooper();
        if (looperCustomLooper != null) {
            this.c = new c(looperCustomLooper, aVar);
        } else {
            this.c = f;
        }
        Executor executor = absTask.getExecutor();
        this.b = executor == null ? g : executor;
    }

    @Override // org.xutils.common.task.AbsTask
    protected final ResultType doBackground() {
        onWaiting();
        this.b.execute(new org.xutils.common.task.a(this.a.getPriority(), new a()));
        return null;
    }

    @Override // org.xutils.common.task.AbsTask
    final void setState(AbsTask.State state) {
        super.setState(state);
        this.a.setState(state);
    }
}
