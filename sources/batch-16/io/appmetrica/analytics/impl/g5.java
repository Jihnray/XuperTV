package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g5 implements IExecutionPolicy {
    public final IExecutionPolicy[] a;
    public final String b;

    /* JADX WARN: Code duplicated, block: B:14:0x001c */
    /* JADX WARN: Code duplicated, block: B:15:0x001d */
    public final boolean canBeExecuted() {
        IExecutionPolicy[] iExecutionPolicyArr = this.a;
        if (iExecutionPolicyArr.length == 0) {
            return false;
        }
        for (IExecutionPolicy iExecutionPolicy : iExecutionPolicyArr) {
            if (!iExecutionPolicy.canBeExecuted()) {
                if (iExecutionPolicy != null) {
                    return false;
                }
                return true;
            }
        }
        iExecutionPolicy = null;
        if (iExecutionPolicy != null) {
            return false;
        }
        return true;
    }

    public final String description() {
        return this.b;
    }

    public g5(IExecutionPolicy... iExecutionPolicyArr) {
        this.a = iExecutionPolicyArr;
        this.b = "Composite of {" + ud.d.m(iExecutionPolicyArr, ", ", null, null, 0, null, f5.a, 30, null) + '}';
    }
}
