package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ActionTransInfo {
    public boolean assignToRoot = false;
    public String refRuleRoot = null;
    public String followSetName = null;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("assignToRoot:");
        stringBuffer.append(this.assignToRoot);
        stringBuffer.append(", refRuleRoot:");
        stringBuffer.append(this.refRuleRoot);
        stringBuffer.append(", FOLLOW Set:");
        stringBuffer.append(this.followSetName);
        return stringBuffer.toString();
    }
}
