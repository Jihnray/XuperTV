package com.module.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class AutoCompleteEditView extends EditText {
    private a a;

    public interface a {
        boolean a(int i, KeyEvent keyEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        return this.a.a(i, keyEvent) || super.onKeyPreIme(i, keyEvent);
    }

    public void setOnKeyPreImeListener(a aVar) {
        this.a = aVar;
    }

    public AutoCompleteEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
