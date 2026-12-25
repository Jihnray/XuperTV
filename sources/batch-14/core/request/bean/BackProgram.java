package core.request.bean;

import core.request.result.EpgProgram;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BackProgram {
    private ArrayList<EpgProgram> backProgramList;
    private String channelCode;
    private long requestTime;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BackProgram copy$default(BackProgram backProgram, String str, ArrayList arrayList, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backProgram.channelCode;
        }
        if ((i & 2) != 0) {
            arrayList = backProgram.backProgramList;
        }
        if ((i & 4) != 0) {
            j = backProgram.requestTime;
        }
        return backProgram.copy(str, arrayList, j);
    }

    public final String component1() {
        return this.channelCode;
    }

    public final ArrayList<EpgProgram> component2() {
        return this.backProgramList;
    }

    public final long component3() {
        return this.requestTime;
    }

    public final BackProgram copy(String str, ArrayList<EpgProgram> arrayList, long j) {
        k.f(str, "channelCode");
        k.f(arrayList, "backProgramList");
        return new BackProgram(str, arrayList, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackProgram)) {
            return false;
        }
        BackProgram backProgram = (BackProgram) obj;
        return k.a(this.channelCode, backProgram.channelCode) && k.a(this.backProgramList, backProgram.backProgramList) && this.requestTime == backProgram.requestTime;
    }

    public int hashCode() {
        return (((this.channelCode.hashCode() * 31) + this.backProgramList.hashCode()) * 31) + a.a(this.requestTime);
    }

    public String toString() {
        return "BackProgram(channelCode=" + this.channelCode + ", backProgramList=" + this.backProgramList + ", requestTime=" + this.requestTime + ')';
    }

    public BackProgram(String str, ArrayList<EpgProgram> arrayList, long j) {
        k.f(str, "channelCode");
        k.f(arrayList, "backProgramList");
        this.channelCode = str;
        this.backProgramList = arrayList;
        this.requestTime = j;
    }

    public final ArrayList<EpgProgram> getBackProgramList() {
        return this.backProgramList;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final void setBackProgramList(ArrayList<EpgProgram> arrayList) {
        k.f(arrayList, "<set-?>");
        this.backProgramList = arrayList;
    }

    public final void setChannelCode(String str) {
        k.f(str, "<set-?>");
        this.channelCode = str;
    }

    public final void setRequestTime(long j) {
        this.requestTime = j;
    }
}
