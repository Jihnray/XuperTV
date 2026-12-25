package av;

import android.content.Context;
import com.module.view.LeftkeybordView;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o implements Runnable {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f259c;

    public /* synthetic */ o(Object obj, Object obj2, int i) {
        this.a = i;
        this.f258b = obj;
        this.f259c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ee.l textChangeListener;
        switch (this.a) {
            case 0:
                synchronized (q.f266b) {
                    try {
                        p pVar = (p) this.f258b;
                        if (pVar.f262b) {
                            return;
                        }
                        pVar.f262b = true;
                        pVar.f263c = null;
                        q.a((r6.r) this.f259c);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                String str = (String) this.f259c;
                LeftkeybordView leftkeybordView = (LeftkeybordView) this.f258b;
                try {
                    r0.d.remove(leftkeybordView);
                    if (leftkeybordView.isAttachedToWindow() && (textChangeListener = leftkeybordView.getTextChangeListener()) != null) {
                        r0.e.put(leftkeybordView, str);
                        textChangeListener.invoke(str);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                a aVar = (a) this.f259c;
                try {
                    x0.t((Context) this.f258b, true);
                    break;
                } catch (Throwable unused2) {
                }
                try {
                    aVar.run();
                    return;
                } catch (Throwable unused3) {
                    return;
                }
        }
    }
}
