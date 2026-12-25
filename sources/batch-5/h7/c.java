package h7;

import core.request.result.EpgProgram;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements w.d<EpgProgram> {
    private static c c = new c(1008);
    private EpgProgram[] a;
    private int b;

    private boolean d(EpgProgram epgProgram) {
        for (int i8 = 0; i8 < this.b; i8++) {
            if (this.a[i8] == epgProgram) {
                return true;
            }
        }
        return false;
    }

    private static void i(EpgProgram epgProgram) {
        epgProgram.setContentId(null);
        epgProgram.setProgramName(null);
        epgProgram.setStartTime(null);
        epgProgram.setEndTime(null);
        epgProgram.setRemark(null);
        epgProgram.setType(null);
        epgProgram.setDesc(null);
        epgProgram.setFlag(0);
        epgProgram.setDate("");
        epgProgram.setStart("");
        epgProgram.setStop("");
        c.a(epgProgram);
    }

    public static EpgProgram e() {
        EpgProgram epgProgramB = c.b();
        return epgProgramB == null ? new EpgProgram() : epgProgramB;
    }

    public static void h() {
        c.g();
        c = null;
    }

    public static void j(List<EpgProgram> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            i(list.get(i8));
        }
    }

    @Override // w.d
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public EpgProgram b() {
        int i8 = this.b;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        EpgProgram[] epgProgramArr = this.a;
        EpgProgram epgProgram = epgProgramArr[i9];
        epgProgramArr[i9] = null;
        this.b = i8 - 1;
        return epgProgram;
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

    public c(int i8) {
        if (i8 > 0) {
            this.a = new EpgProgram[i8];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // w.d
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public boolean a(EpgProgram epgProgram) {
        if (!d(epgProgram)) {
            int i8 = this.b;
            EpgProgram[] epgProgramArr = this.a;
            if (i8 < epgProgramArr.length) {
                epgProgramArr[i8] = epgProgram;
                this.b = i8 + 1;
                return true;
            }
            return false;
        }
        throw new IllegalStateException("Already in the pool!");
    }
}
