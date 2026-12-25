package com.open.leanback.widget;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class e {
    private int a = 0;
    public final a b;
    public final a c;
    private a d;
    private a e;

    static final class a extends f.a {
        private int g;

        public int j(View view) {
            return g.a(view, this, this.g);
        }

        a(int i) {
            this.g = i;
        }
    }

    public final a a() {
        return this.d;
    }

    public final void b(int i) {
        this.a = i;
        if (i == 0) {
            this.d = this.c;
            this.e = this.b;
        } else {
            this.d = this.b;
            this.e = this.c;
        }
    }

    e() {
        a aVar = new a(1);
        this.b = aVar;
        a aVar2 = new a(0);
        this.c = aVar2;
        this.d = aVar2;
        this.e = aVar;
    }
}
