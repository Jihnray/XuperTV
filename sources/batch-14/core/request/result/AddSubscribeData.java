package core.request.result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AddSubscribeData {
    private int subscribeId;

    public static /* synthetic */ AddSubscribeData copy$default(AddSubscribeData addSubscribeData, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = addSubscribeData.subscribeId;
        }
        return addSubscribeData.copy(i);
    }

    public final int component1() {
        return this.subscribeId;
    }

    public final AddSubscribeData copy(int i) {
        return new AddSubscribeData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AddSubscribeData) && this.subscribeId == ((AddSubscribeData) obj).subscribeId;
    }

    public int hashCode() {
        return this.subscribeId;
    }

    public String toString() {
        return "AddSubscribeData(subscribeId=" + this.subscribeId + ')';
    }

    public final int getSubscribeId() {
        return this.subscribeId;
    }

    public final void setSubscribeId(int i) {
        this.subscribeId = i;
    }

    public AddSubscribeData(int i) {
        this.subscribeId = i;
    }
}
