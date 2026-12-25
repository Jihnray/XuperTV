package ca;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.module.R$array;
import com.module.event.AwakenVoiceAssistEvent;
import m9.h1$a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@SuppressLint({"StaticFieldLeak"})
public final class w1 {
    public static final w1 a;
    private static final String b;
    private static Uri c;
    private static Context d;
    private static ContentObserver e;
    private static m9.h1 f;
    private static String[] g;
    private static AwakenVoiceAssistEvent h;

    public static final class a extends ContentObserver {
        private String[] a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Handler handler, String[] strArr) {
            super(handler);
            kotlin.jvm.internal.k.f(handler, "handler");
            kotlin.jvm.internal.k.f(strArr, "meaningWords");
            this.a = strArr;
        }

        private final String a(String str, int i) {
            if (i < 0) {
                return str;
            }
            String[] strArr = this.a;
            if (strArr.length <= i) {
                return str;
            }
            String strSubstring = str.substring(strArr[i].length());
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }

        private final int b(String str) {
            String[] strArr = this.a;
            int length = strArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                if (me.l.n(str, strArr[i], true)) {
                    return i2;
                }
                i++;
                i2 = i3;
            }
            return -1;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            boolean z2;
            String string;
            int i;
            super.onChange(z);
            Context context = w1.d;
            kotlin.jvm.internal.k.c(context);
            Cursor cursorQuery = context.getContentResolver().query(w1.c, null, null, null, null);
            boolean z3 = true;
            if (cursorQuery != null && cursorQuery.moveToNext()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("name"));
                int columnIndex = cursorQuery.getColumnIndex("command");
                int columnIndex2 = cursorQuery.getColumnIndex("type");
                String str = "";
                if (columnIndex == -1 || columnIndex2 == -1) {
                    string = "";
                    i = -1;
                } else {
                    i = cursorQuery.getInt(columnIndex);
                    string = cursorQuery.getString(columnIndex2);
                }
                if (string2 != null && string2.length() != 0) {
                    z3 = false;
                }
                if (!z3 && db.f.f.c()) {
                    kotlin.jvm.internal.k.e(string2, "voiceMsg");
                    int iB = b(string2);
                    if (iB != -1) {
                        kotlin.jvm.internal.k.e(string2, "voiceMsg");
                        string2 = a(string2, iB);
                    }
                    re.c cVarD = re.c.d();
                    kotlin.jvm.internal.k.e(string2, "voiceMsg");
                    if (string != null) {
                        str = string;
                    }
                    cVarD.m(new AwakenVoiceAssistEvent(i, string2, str));
                } else {
                    return;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public static final class b implements h1$a {
        b() {
        }

        @Override // m9.h1$a
        public void a() {
            w1.f = null;
        }
    }

    private w1() {
    }

    static {
        w1 w1Var = new w1();
        a = w1Var;
        b = w1Var.getClass().getSimpleName();
        c = Uri.parse(Build.VERSION.SDK_INT > 30 ? "content://com.assistant.novavoice.provider/message" : "content://com.assistant.voice.provider/message");
        g = new String[0];
    }

    private final String[] g(Context context) {
        if (g.length == 0) {
            String[] stringArray = context.getResources().getStringArray(R$array.meaning_words);
            kotlin.jvm.internal.k.e(stringArray, "context.resources.getStr…ay(R.array.meaning_words)");
            g = stringArray;
        }
        return g;
    }

    public final void d(e9.a aVar, AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(awakenVoiceAssistEvent, "voiceMsg");
        m9.h1 h1Var = f;
        boolean z = false;
        if (h1Var != null && h1Var.B7()) {
            z = true;
        }
        if (z) {
            m9.h1 h1Var2 = f;
            if (h1Var2 != null) {
                h1Var2.S9(awakenVoiceAssistEvent);
            }
            m9.h1 h1Var3 = f;
            if (h1Var3 != null) {
                h1Var3.U9();
                return;
            }
            return;
        }
        m9.h1 h1Var4 = new m9.h1();
        f = h1Var4;
        h1Var4.S9(awakenVoiceAssistEvent);
        m9.h1 h1Var5 = f;
        if (h1Var5 != null) {
            h1Var5.R9(new b());
        }
        m9.h1 h1Var6 = f;
        if (h1Var6 != null) {
            androidx.fragment.app.o oVarA4 = aVar.a4();
            kotlin.jvm.internal.k.e(oVarA4, "activity.supportFragmentManager");
            h1Var6.B9(oVarA4, "voice_assist");
        }
    }

    public final void e() {
        Dialog dialogP9;
        m9.h1 h1Var = f;
        if (h1Var == null || (dialogP9 = h1Var.p9()) == null) {
            return;
        }
        dialogP9.cancel();
    }

    public final AwakenVoiceAssistEvent f() {
        return h;
    }

    public final void h(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        try {
            d = context.getApplicationContext();
            a aVar = new a(new Handler(Looper.getMainLooper()), g(context));
            e = aVar;
            if (!(aVar instanceof a)) {
                aVar = null;
            }
            if (aVar != null) {
                Context context2 = d;
                kotlin.jvm.internal.k.c(context2);
                context2.getContentResolver().registerContentObserver(c, true, aVar);
            }
        } catch (Exception unused) {
        }
    }

    public final void i(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        h = awakenVoiceAssistEvent;
    }

    public final void j(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        if (e != null) {
            ContentResolver contentResolver = context.getContentResolver();
            ContentObserver contentObserver = e;
            kotlin.jvm.internal.k.c(contentObserver);
            contentResolver.unregisterContentObserver(contentObserver);
        }
    }
}
