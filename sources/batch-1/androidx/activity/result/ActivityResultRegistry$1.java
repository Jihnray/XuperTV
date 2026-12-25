package androidx.activity.result;

import androidx.lifecycle.g;
import androidx.lifecycle.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class ActivityResultRegistry$1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ d.a f361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ d f362d;

    @Override // androidx.lifecycle.g
    public void onStateChanged(i iVar, androidx.lifecycle.d.a aVar) {
        if (!androidx.lifecycle.d.a.ON_START.equals(aVar)) {
            if (androidx.lifecycle.d.a.ON_STOP.equals(aVar)) {
                this.f362d.f369f.remove(this.f359a);
                return;
            } else {
                if (androidx.lifecycle.d.a.ON_DESTROY.equals(aVar)) {
                    this.f362d.k(this.f359a);
                    return;
                }
                return;
            }
        }
        this.f362d.f369f.put(this.f359a, new d.b<>(this.f360b, this.f361c));
        if (this.f362d.f370g.containsKey(this.f359a)) {
            Object obj = this.f362d.f370g.get(this.f359a);
            this.f362d.f370g.remove(this.f359a);
            this.f360b.a(obj);
        }
        a aVar2 = (a) this.f362d.f371h.getParcelable(this.f359a);
        if (aVar2 != null) {
            this.f362d.f371h.remove(this.f359a);
            this.f360b.a(this.f361c.c(aVar2.b(), aVar2.a()));
        }
    }
}
