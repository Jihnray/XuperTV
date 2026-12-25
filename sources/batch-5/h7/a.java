package h7;

import com.request.bean.ChannelEpg;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements w.d<ChannelEpg> {
    private static a c = new a(8);
    private ChannelEpg[] a;
    private int b;

    private boolean d(ChannelEpg channelEpg) {
        for (int i8 = 0; i8 < this.b; i8++) {
            if (this.a[i8] == channelEpg) {
                return true;
            }
        }
        return false;
    }

    public static void i(ChannelEpg channelEpg) {
        channelEpg.setId(0);
        channelEpg.setChannelCode(null);
        channelEpg.setEpgJson(null);
        channelEpg.setEpgDate(null);
        channelEpg.setProgramList(null);
        c.a(channelEpg);
    }

    public static ChannelEpg e() {
        ChannelEpg channelEpgB = c.b();
        return channelEpgB == null ? new ChannelEpg() : channelEpgB;
    }

    public static void h() {
        c.g();
        c = null;
    }

    @Override // w.d
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public ChannelEpg b() {
        int i8 = this.b;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        ChannelEpg[] channelEpgArr = this.a;
        ChannelEpg channelEpg = channelEpgArr[i9];
        channelEpgArr[i9] = null;
        this.b = i8 - 1;
        return channelEpg;
    }

    public void g() {
        while (true) {
            int i8 = this.b;
            if (i8 <= 0) {
                this.a = null;
                return;
            } else {
                this.a[i8 - 1] = null;
                this.b = i8 - 1;
            }
        }
    }

    public a(int i8) {
        if (i8 > 0) {
            this.a = new ChannelEpg[i8];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // w.d
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public boolean a(ChannelEpg channelEpg) {
        if (!d(channelEpg)) {
            int i8 = this.b;
            ChannelEpg[] channelEpgArr = this.a;
            if (i8 < channelEpgArr.length) {
                channelEpgArr[i8] = channelEpg;
                this.b = i8 + 1;
                return true;
            }
            return false;
        }
        throw new IllegalStateException("Already in the pool!");
    }
}
