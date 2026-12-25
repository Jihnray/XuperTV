package com.raizlabs.android.dbflow.annotation;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
/* synthetic */ class ConflictAction$1 {
    static final /* synthetic */ int[] $SwitchMap$com$raizlabs$android$dbflow$annotation$ConflictAction;

    static {
        int[] iArr = new int[ConflictAction.values().length];
        $SwitchMap$com$raizlabs$android$dbflow$annotation$ConflictAction = iArr;
        try {
            iArr[ConflictAction.ROLLBACK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$com$raizlabs$android$dbflow$annotation$ConflictAction[ConflictAction.ABORT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$com$raizlabs$android$dbflow$annotation$ConflictAction[ConflictAction.FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$com$raizlabs$android$dbflow$annotation$ConflictAction[ConflictAction.IGNORE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$com$raizlabs$android$dbflow$annotation$ConflictAction[ConflictAction.REPLACE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
