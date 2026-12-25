package core.request.result;

import android.text.TextUtils;
import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class EpgProgram implements Serializable, Cloneable {
    private String contentId;
    private String desc;
    private String endTime;
    private transient int flag;
    private String programName;
    private String remark;
    private String startTime;
    private String type;
    private transient String date = "";
    private transient String start = "";
    private transient String stop = "";

    /* JADX INFO: renamed from: clone, reason: from bridge method before code generation */
    public EpgProgram m1clone() {
        EpgProgram epgProgram = new EpgProgram();
        epgProgram.contentId = this.contentId;
        epgProgram.programName = this.programName;
        epgProgram.startTime = this.startTime;
        epgProgram.endTime = this.endTime;
        epgProgram.remark = this.remark;
        epgProgram.type = this.type;
        epgProgram.desc = this.desc;
        epgProgram.flag = this.flag;
        return epgProgram;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getDate() {
        if (TextUtils.isEmpty(this.date) && !TextUtils.isEmpty(this.startTime)) {
            String str = this.startTime;
            k.c(str);
            if (str.length() == 14) {
                StringBuilder sb = new StringBuilder();
                String str2 = this.startTime;
                k.c(str2);
                String strSubstring = str2.substring(0, 4);
                k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append('-');
                String str3 = this.startTime;
                k.c(str3);
                String strSubstring2 = str3.substring(4, 6);
                k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring2);
                sb.append('-');
                String str4 = this.startTime;
                k.c(str4);
                String strSubstring3 = str4.substring(6, 8);
                k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring3);
                this.date = sb.toString();
            }
        }
        return this.date;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final int getFlag() {
        return this.flag;
    }

    public final String getProgramName() {
        return this.programName;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getStart() {
        if (TextUtils.isEmpty(this.start) && !TextUtils.isEmpty(this.startTime)) {
            String str = this.startTime;
            k.c(str);
            if (str.length() == 14) {
                StringBuilder sb = new StringBuilder();
                String str2 = this.startTime;
                k.c(str2);
                String strSubstring = str2.substring(8, 10);
                k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append(':');
                String str3 = this.startTime;
                k.c(str3);
                String strSubstring2 = str3.substring(10, 12);
                k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring2);
                this.start = sb.toString();
            }
        }
        return this.start;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getStop() {
        if (TextUtils.isEmpty(this.stop) && !TextUtils.isEmpty(this.endTime)) {
            String str = this.endTime;
            k.c(str);
            if (str.length() == 14) {
                StringBuilder sb = new StringBuilder();
                String str2 = this.endTime;
                k.c(str2);
                String strSubstring = str2.substring(8, 10);
                k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append(':');
                String str3 = this.endTime;
                k.c(str3);
                String strSubstring2 = str3.substring(10, 12);
                k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring2);
                this.stop = sb.toString();
            }
        }
        return this.stop;
    }

    public final String getType() {
        return this.type;
    }

    public final String getYearAndDate() {
        if (TextUtils.isEmpty(this.startTime)) {
            return "";
        }
        String str = this.startTime;
        k.c(str);
        if (str.length() != 14) {
            return "";
        }
        String str2 = this.startTime;
        k.c(str2);
        String strSubstring = str2.substring(0, 8);
        k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void setContentId(String str) {
        this.contentId = str;
    }

    public final void setDate(String str) {
        k.f(str, "date");
        this.date = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setFlag(int i) {
        this.flag = i;
    }

    public final void setProgramName(String str) {
        this.programName = str;
    }

    public final void setRemark(String str) {
        this.remark = str;
    }

    public final void setStart(String str) {
        k.f(str, "start");
        this.start = str;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setStop(String str) {
        k.f(str, "stop");
        this.stop = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "EpgProgramList{contentId='" + this.contentId + "', programName='" + this.programName + "', startTime='" + this.startTime + "', endTime='" + this.endTime + "', remark='" + this.remark + "', type='" + this.type + "', desc='" + this.desc + "', date='" + this.date + "', start='" + this.start + "', stop='" + this.stop + "', flag=" + this.flag + '}';
    }
}
