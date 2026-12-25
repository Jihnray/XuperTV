package com.dcs.bean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class OwnHttpException extends Exception {
    private int code;
    private String errMessage;

    public int code() {
        return this.code;
    }

    public String getErrMessage() {
        return this.errMessage;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setErrMessage(String str) {
        this.errMessage = str;
    }

    public OwnHttpException(int i, String str) {
        this.code = i;
        this.errMessage = str;
    }
}
