package org.xutils.common.task;

import android.os.Looper;
import java.util.concurrent.Executor;
import org.xutils.common.Callback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class AbsTask<ResultType> implements Callback.Cancelable {
    private final Callback.Cancelable cancelHandler;
    private volatile boolean isCancelled;
    private ResultType result;
    private volatile State state;
    private b taskProxy;

    public enum State {
        IDLE(0),
        WAITING(1),
        STARTED(2),
        SUCCESS(3),
        CANCELLED(4),
        ERROR(5);

        private final int value;

        public int value() {
            return this.value;
        }

        State(int i) {
            this.value = i;
        }
    }

    public AbsTask() {
        this(null);
    }

    protected void cancelWorks() {
    }

    public Looper customLooper() {
        return null;
    }

    protected abstract ResultType doBackground();

    public Executor getExecutor() {
        return null;
    }

    public Priority getPriority() {
        return null;
    }

    protected boolean isCancelFast() {
        return false;
    }

    protected void onCancelled(Callback.CancelledException cancelledException) {
    }

    protected abstract void onError(Throwable th, boolean z);

    protected void onFinished() {
    }

    protected void onStarted() {
    }

    protected abstract void onSuccess(ResultType resulttype);

    protected void onUpdate(int i, Object... objArr) {
    }

    protected void onWaiting() {
    }

    public AbsTask(Callback.Cancelable cancelable) {
        this.taskProxy = null;
        this.isCancelled = false;
        this.state = State.IDLE;
        this.cancelHandler = cancelable;
    }

    @Override // org.xutils.common.Callback.Cancelable
    public final void cancel() {
        if (this.isCancelled) {
            return;
        }
        synchronized (this) {
            if (this.isCancelled) {
                return;
            }
            this.isCancelled = true;
            cancelWorks();
            Callback.Cancelable cancelable = this.cancelHandler;
            if (cancelable != null && !cancelable.isCancelled()) {
                this.cancelHandler.cancel();
            }
            if (this.state == State.WAITING || (this.state == State.STARTED && isCancelFast())) {
                b bVar = this.taskProxy;
                if (bVar != null) {
                    bVar.onCancelled(new Callback.CancelledException("cancelled by user"));
                    this.taskProxy.onFinished();
                } else if (this instanceof b) {
                    onCancelled(new Callback.CancelledException("cancelled by user"));
                    onFinished();
                }
            }
        }
    }

    public final ResultType getResult() {
        return this.result;
    }

    public final State getState() {
        return this.state;
    }

    @Override // org.xutils.common.Callback.Cancelable
    public final boolean isCancelled() {
        Callback.Cancelable cancelable;
        return this.isCancelled || this.state == State.CANCELLED || ((cancelable = this.cancelHandler) != null && cancelable.isCancelled());
    }

    public final boolean isFinished() {
        return this.state.value() > State.STARTED.value();
    }

    final void setResult(ResultType resulttype) {
        this.result = resulttype;
    }

    void setState(State state) {
        this.state = state;
    }

    final void setTaskProxy(b bVar) {
        this.taskProxy = bVar;
    }

    protected final void update(int i, Object... objArr) {
        b bVar = this.taskProxy;
        if (bVar != null) {
            bVar.onUpdate(i, objArr);
        }
    }
}
