package f9;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a implements View.OnClickListener {
    private long a;

    public long a() {
        return 1000L;
    }

    public abstract void c(View view);

    private final boolean b() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.a;
        if (1 <= j && j < a()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        this.a = jCurrentTimeMillis;
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (b()) {
            return;
        }
        c(view);
    }
}
