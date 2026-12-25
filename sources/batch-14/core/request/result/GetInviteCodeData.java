package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetInviteCodeData {
    private String inviteCode;

    public static /* synthetic */ GetInviteCodeData copy$default(GetInviteCodeData getInviteCodeData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getInviteCodeData.inviteCode;
        }
        return getInviteCodeData.copy(str);
    }

    public final String component1() {
        return this.inviteCode;
    }

    public final GetInviteCodeData copy(String str) {
        return new GetInviteCodeData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetInviteCodeData) && k.a(this.inviteCode, ((GetInviteCodeData) obj).inviteCode);
    }

    public int hashCode() {
        String str = this.inviteCode;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "GetInviteCodeData(inviteCode=" + this.inviteCode + ')';
    }

    public final String getInviteCode() {
        return this.inviteCode;
    }

    public final void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public GetInviteCodeData(String str) {
        this.inviteCode = str;
    }
}
