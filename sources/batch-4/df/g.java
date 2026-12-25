package df;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g<R> implements CallAdapter<R, Object> {
    private final Type a;

    @Nullable
    private final Scheduler b;
    private final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f477f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    @Override // retrofit2.CallAdapter
    public Type a() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 */
    /* JADX WARN: Code duplicated, block: B:18:0x0030 */
    /* JADX WARN: Code duplicated, block: B:20:0x0037 */
    /* JADX WARN: Code duplicated, block: B:22:0x003b */
    /* JADX WARN: Code duplicated, block: B:24:0x0040 */
    /* JADX WARN: Code duplicated, block: B:26:0x0044 */
    /* JADX WARN: Code duplicated, block: B:28:0x0049 */
    /* JADX WARN: Code duplicated, block: B:30:0x004d */
    /* JADX WARN: Code duplicated, block: B:32:0x0052 */
    @Override // retrofit2.CallAdapter
    public Object b(Call<R> call) {
        Observable aVar;
        Scheduler scheduler;
        Observable bVar = this.c ? new b(call) : new c(call);
        if (!this.f475d) {
            if (this.f476e) {
                aVar = new a(bVar);
            }
            scheduler = this.b;
            if (scheduler != null) {
                bVar = bVar.subscribeOn(scheduler);
            }
            if (this.f477f) {
                return bVar.toFlowable(BackpressureStrategy.LATEST);
            }
            if (this.g) {
                return bVar.singleOrError();
            }
            if (this.h) {
                return bVar.singleElement();
            }
            return this.i ? bVar.ignoreElements() : RxJavaPlugins.onAssembly(bVar);
        }
        aVar = new f(bVar);
        bVar = aVar;
        scheduler = this.b;
        if (scheduler != null) {
            bVar = bVar.subscribeOn(scheduler);
        }
        if (this.f477f) {
            return bVar.toFlowable(BackpressureStrategy.LATEST);
        }
        if (this.g) {
            return bVar.singleOrError();
        }
        if (this.h) {
            return bVar.singleElement();
        }
        if (this.i) {
        }
    }

    g(Type type, @Nullable Scheduler scheduler, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = type;
        this.b = scheduler;
        this.c = z;
        this.f475d = z2;
        this.f476e = z3;
        this.f477f = z4;
        this.g = z5;
        this.h = z6;
        this.i = z7;
    }
}
