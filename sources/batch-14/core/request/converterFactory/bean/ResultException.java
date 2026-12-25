package core.request.converterFactory.bean;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ResultException extends IOException {
    private String errorMessage;
    private String returnCode;

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getReturnCode() {
        return this.returnCode;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setReturnCode(String str) {
        this.returnCode = str;
    }

    public ResultException(String str, String str2) {
        this.returnCode = str;
        this.errorMessage = str2;
    }
}
