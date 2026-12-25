package x8;

import android.content.Context;
import com.mobile.autoupdate.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class c implements w8.c {
    private final Context a;

    @Override // w8.c
    public void h1(long j, long j2) {
    }

    @Override // w8.c
    public void S() {
        Context context = this.a;
        a9.a.a(context, context.getString(R.string.normal_upgrade_downloading), 0);
    }

    protected c(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // w8.c
    public void P2() {
        t8.a.f().m(this);
    }

    @Override // w8.c
    public void r0(Exception exc) {
        t8.a.f().m(this);
    }
}
