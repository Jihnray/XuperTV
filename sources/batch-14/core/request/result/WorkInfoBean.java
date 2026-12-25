package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class WorkInfoBean {
    private String contact;
    private String workingTimeDesc;

    public static /* synthetic */ WorkInfoBean copy$default(WorkInfoBean workInfoBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workInfoBean.workingTimeDesc;
        }
        if ((i & 2) != 0) {
            str2 = workInfoBean.contact;
        }
        return workInfoBean.copy(str, str2);
    }

    public final String component1() {
        return this.workingTimeDesc;
    }

    public final String component2() {
        return this.contact;
    }

    public final WorkInfoBean copy(String str, String str2) {
        k.f(str2, "contact");
        return new WorkInfoBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkInfoBean)) {
            return false;
        }
        WorkInfoBean workInfoBean = (WorkInfoBean) obj;
        return k.a(this.workingTimeDesc, workInfoBean.workingTimeDesc) && k.a(this.contact, workInfoBean.contact);
    }

    public int hashCode() {
        String str = this.workingTimeDesc;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.contact.hashCode();
    }

    public String toString() {
        return "WorkInfoBean(workingTimeDesc=" + this.workingTimeDesc + ", contact=" + this.contact + ')';
    }

    public WorkInfoBean(String str, String str2) {
        k.f(str2, "contact");
        this.workingTimeDesc = str;
        this.contact = str2;
    }

    public final String getContact() {
        return this.contact;
    }

    public final String getWorkingTimeDesc() {
        return this.workingTimeDesc;
    }

    public final void setContact(String str) {
        k.f(str, "<set-?>");
        this.contact = str;
    }

    public final void setWorkingTimeDesc(String str) {
        this.workingTimeDesc = str;
    }
}
