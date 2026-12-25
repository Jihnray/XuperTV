package core.request.result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VerifyEmailCodeData {
    private int rewardDays;

    public static /* synthetic */ VerifyEmailCodeData copy$default(VerifyEmailCodeData verifyEmailCodeData, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = verifyEmailCodeData.rewardDays;
        }
        return verifyEmailCodeData.copy(i);
    }

    public final int component1() {
        return this.rewardDays;
    }

    public final VerifyEmailCodeData copy(int i) {
        return new VerifyEmailCodeData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VerifyEmailCodeData) && this.rewardDays == ((VerifyEmailCodeData) obj).rewardDays;
    }

    public int hashCode() {
        return this.rewardDays;
    }

    public String toString() {
        return "VerifyEmailCodeData(rewardDays=" + this.rewardDays + ')';
    }

    public final int getRewardDays() {
        return this.rewardDays;
    }

    public final void setRewardDays(int i) {
        this.rewardDays = i;
    }

    public VerifyEmailCodeData(int i) {
        this.rewardDays = i;
    }
}
