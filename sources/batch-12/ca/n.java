package ca;

import android.text.TextUtils;
import android.widget.EditText;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n {
    public static final n a;
    private static final String b;

    private n() {
    }

    static {
        n nVar = new n();
        a = nVar;
        b = nVar.getClass().getSimpleName();
    }

    /* JADX WARN: Code duplicated, block: B:26:? */
    /* JADX WARN: Code duplicated, block: B:8:0x0035 */
    public final void a(EditText editText, EditText editText2, String str) {
        int i;
        kotlin.jvm.internal.k.f(editText, "mEditText");
        kotlin.jvm.internal.k.f(editText2, "et_lock_time_one");
        if (TextUtils.isEmpty(editText.getText().toString())) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            int length = editText.getText().toString().length();
            kotlin.jvm.internal.k.c(str);
            if (length <= str.length()) {
                if (!TextUtils.isEmpty(editText2.getText().toString())) {
                    return;
                }
            }
        } else if (!TextUtils.isEmpty(editText2.getText().toString())) {
            return;
        }
        int length2 = editText.getText().toString().length();
        int iB = b(editText);
        if (length2 <= 5 || length2 < iB) {
            return;
        }
        if (iB == 0) {
            editText.getText().delete(1, 2);
        } else if (iB != length2 || (i = iB - 2) < 0) {
            int i2 = iB + 1;
            if (i2 <= length2) {
                editText.getText().delete(iB, i2);
            }
        } else {
            editText.getText().delete(i, iB - 1);
        }
        editText.invalidate();
    }

    public final int b(EditText editText) {
        kotlin.jvm.internal.k.f(editText, "mEditText");
        return editText.getSelectionStart();
    }

    public final void c(EditText editText, String str) {
        kotlin.jvm.internal.k.f(editText, "mEditText");
        kotlin.jvm.internal.k.f(str, "mText");
        editText.getText().insert(2, str);
    }
}
