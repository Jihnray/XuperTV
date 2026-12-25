package com.live.view;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u {
    private final int a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.a == ((u) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        return "MatchNavData(navDescResId=" + this.a + ')';
    }

    public final int a() {
        return this.a;
    }

    public u(int i) {
        this.a = i;
    }
}
