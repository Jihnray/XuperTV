package core.request.proxy.bean;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ResponseHolder {
    private final CountDownLatch latch;
    private final AtomicReference<Object> response;

    public ResponseHolder() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResponseHolder copy$default(ResponseHolder responseHolder, CountDownLatch countDownLatch, AtomicReference atomicReference, int i, Object obj) {
        if ((i & 1) != 0) {
            countDownLatch = responseHolder.latch;
        }
        if ((i & 2) != 0) {
            atomicReference = responseHolder.response;
        }
        return responseHolder.copy(countDownLatch, atomicReference);
    }

    public final CountDownLatch component1() {
        return this.latch;
    }

    public final AtomicReference<Object> component2() {
        return this.response;
    }

    public final ResponseHolder copy(CountDownLatch countDownLatch, AtomicReference<Object> atomicReference) {
        k.f(countDownLatch, "latch");
        k.f(atomicReference, "response");
        return new ResponseHolder(countDownLatch, atomicReference);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseHolder)) {
            return false;
        }
        ResponseHolder responseHolder = (ResponseHolder) obj;
        return k.a(this.latch, responseHolder.latch) && k.a(this.response, responseHolder.response);
    }

    public int hashCode() {
        return (this.latch.hashCode() * 31) + this.response.hashCode();
    }

    public String toString() {
        return "ResponseHolder(latch=" + this.latch + ", response=" + this.response + ')';
    }

    public ResponseHolder(CountDownLatch countDownLatch, AtomicReference<Object> atomicReference) {
        k.f(countDownLatch, "latch");
        k.f(atomicReference, "response");
        this.latch = countDownLatch;
        this.response = atomicReference;
    }

    public final CountDownLatch getLatch() {
        return this.latch;
    }

    public final AtomicReference<Object> getResponse() {
        return this.response;
    }

    public /* synthetic */ ResponseHolder(CountDownLatch countDownLatch, AtomicReference atomicReference, int i, g gVar) {
        this((i & 1) != 0 ? new CountDownLatch(1) : countDownLatch, (i & 2) != 0 ? new AtomicReference(null) : atomicReference);
    }
}
