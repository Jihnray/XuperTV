package com.dcs.bean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class OtherJniException extends Exception {
    private int errCode;
    private String errMessage;

    public int getErrCode() {
        return this.errCode;
    }

    public String getErrMessage() {
        return this.errMessage;
    }

    public void setErrCode(int i) {
        this.errCode = i;
    }

    public void setErrMessage(String str) {
        this.errMessage = str;
    }

    public OtherJniException(int i, String str) {
        this.errCode = i;
        this.errMessage = str;
    }
}
