package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class QrTokenData {
    private String qrtoken;

    public static /* synthetic */ QrTokenData copy$default(QrTokenData qrTokenData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qrTokenData.qrtoken;
        }
        return qrTokenData.copy(str);
    }

    public final String component1() {
        return this.qrtoken;
    }

    public final QrTokenData copy(String str) {
        k.f(str, "qrtoken");
        return new QrTokenData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QrTokenData) && k.a(this.qrtoken, ((QrTokenData) obj).qrtoken);
    }

    public int hashCode() {
        return this.qrtoken.hashCode();
    }

    public String toString() {
        return "QrTokenData(qrtoken=" + this.qrtoken + ')';
    }

    public QrTokenData(String str) {
        k.f(str, "qrtoken");
        this.qrtoken = str;
    }

    public final String getQrtoken() {
        return this.qrtoken;
    }

    public final void setQrtoken(String str) {
        k.f(str, "<set-?>");
        this.qrtoken = str;
    }
}
