package io.reactivex.processors;

import cf.c;
import cf.d;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class MulticastProcessor$MulticastSubscription<T> extends AtomicLong implements d {
    private static final long serialVersionUID = -363282618957264509L;
    final c<? super T> downstream;
    long emitted;
    final MulticastProcessor<T> parent;

    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
        }
    }

    MulticastProcessor$MulticastSubscription(c<? super T> cVar, MulticastProcessor<T> multicastProcessor) {
        this.downstream = cVar;
        this.parent = multicastProcessor;
    }

    void onComplete() {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
        }
    }

    void onError(Throwable th) {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onError(th);
        }
    }

    void onNext(T t) {
        if (get() != Long.MIN_VALUE) {
            this.emitted++;
            this.downstream.onNext(t);
        }
    }

    public void request(long j) {
        long j2;
        long j3;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if (j2 != Long.MIN_VALUE) {
                    j3 = Long.MAX_VALUE;
                    if (j2 != Long.MAX_VALUE) {
                        long j4 = j2 + j;
                        if (j4 >= 0) {
                            j3 = j4;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(j2, j3));
            this.parent.drain();
        }
    }
}
