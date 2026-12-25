package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class dc extends IllegalArgumentException {
    dc(int i, int i2) {
        super("Unpaired surrogate at index " + i + " of " + i2);
    }
}
