package antlr.build;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Tool {
    static /* synthetic */ Class class$antlr$build$Tool;
    public String os;

    public static void main(String[] strArr) {
        if (strArr.length != 1) {
            System.err.println("usage: java antlr.build.Tool action");
        } else {
            new Tool().perform("antlr.build.ANTLR", strArr[0]);
        }
    }

    public void antlr(String str) {
        String parent = null;
        try {
            parent = new File(str).getParent();
            if (parent != null) {
                parent = new File(parent).getCanonicalPath();
            }
        } catch (IOException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid grammar file: ");
            stringBuffer.append(str);
            error(stringBuffer.toString());
        }
        if (parent != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("java antlr.Tool -o ");
            stringBuffer2.append(parent);
            stringBuffer2.append(" ");
            stringBuffer2.append(str);
            log(stringBuffer2.toString());
            new antlr.Tool().doEverything(new String[]{"-o", parent, str});
        }
    }

    public void error(String str) {
        PrintStream printStream = System.err;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("antlr.build.Tool: ");
        stringBuffer.append(str);
        printStream.println(stringBuffer.toString());
    }

    public void error(String str, Exception exc) {
        PrintStream printStream = System.err;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("antlr.build.Tool: ");
        stringBuffer.append(str);
        printStream.println(stringBuffer.toString());
        exc.printStackTrace(System.err);
    }

    public void log(String str) {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("executing: ");
        stringBuffer.append(str);
        printStream.println(stringBuffer.toString());
    }

    public void perform(String str, String str2) {
        Exception e;
        Class<?> cls;
        if (str == null || str2 == null) {
            error("missing app or action");
            return;
        }
        Object objNewInstance = null;
        try {
            cls = Class.forName(str);
            try {
                objNewInstance = cls.newInstance();
            } catch (Exception e2) {
                e = e2;
                try {
                    if (!str.startsWith("antlr.build.")) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("antlr.build.");
                        stringBuffer.append(str);
                        cls = Class.forName(stringBuffer.toString());
                    }
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("no such application ");
                    stringBuffer2.append(str);
                    error(stringBuffer2.toString(), e);
                } catch (Exception e3) {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("no such application ");
                    stringBuffer3.append(str);
                    error(stringBuffer3.toString(), e3);
                }
            }
        } catch (Exception e4) {
            e = e4;
            cls = null;
        }
        if (cls == null || objNewInstance == null) {
            return;
        }
        try {
            Class<?>[] clsArr = new Class[1];
            Class<?> clsClass$ = class$antlr$build$Tool;
            if (clsClass$ == null) {
                clsClass$ = class$("antlr.build.Tool");
                class$antlr$build$Tool = clsClass$;
            }
            clsArr[0] = clsClass$;
            cls.getMethod(str2, clsArr).invoke(objNewInstance, this);
        } catch (Exception e5) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("no such action for application ");
            stringBuffer4.append(str);
            error(stringBuffer4.toString(), e5);
        }
    }

    public void stderr(String str) {
        System.err.println(str);
    }

    public void stdout(String str) {
        System.out.println(str);
    }

    public Tool() {
        this.os = null;
        this.os = System.getProperty("os.name");
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public void system(String str) {
        Process processExec;
        Runtime runtime = Runtime.getRuntime();
        try {
            log(str);
            if (!this.os.startsWith("Windows")) {
                processExec = runtime.exec(new String[]{"sh", "-c", str});
            } else {
                processExec = runtime.exec(str);
            }
            StreamScarfer streamScarfer = new StreamScarfer(processExec.getErrorStream(), "stderr", this);
            StreamScarfer streamScarfer2 = new StreamScarfer(processExec.getInputStream(), "stdout", this);
            streamScarfer.start();
            streamScarfer2.start();
            processExec.waitFor();
        } catch (Exception e) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("cannot exec ");
            stringBuffer.append(str);
            error(stringBuffer.toString(), e);
        }
    }
}
