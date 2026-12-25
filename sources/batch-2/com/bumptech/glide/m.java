package com.bumptech.glide;

import com.bumptech.glide.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m<CHILD extends m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private d2.c<? super TranscodeType> a = d2.a.b();

    final d2.c<? super TranscodeType> b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return f2.l.e(this.a, ((m) obj).a);
        }
        return false;
    }

    public int hashCode() {
        d2.c<? super TranscodeType> cVar = this.a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
