package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m extends EditText implements androidx.core.view.n0, androidx.core.view.l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.core.widget.c0 f906d;

    public m(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.editTextStyle);
    }

    public m(Context context, AttributeSet attributeSet, int i) {
        super(p2.b(context), attributeSet, i);
        n2.a(this, getContext());
        g gVar = new g(this);
        this.f903a = gVar;
        gVar.e(attributeSet, i);
        u0 u0Var = new u0(this);
        this.f904b = u0Var;
        u0Var.m(attributeSet, i);
        u0Var.b();
        this.f905c = new l0(this);
        this.f906d = new androidx.core.widget.c0();
    }

    @Override // androidx.core.view.l0
    public androidx.core.view.c a(androidx.core.view.c cVar) {
        return this.f906d.a(this, cVar);
    }

    @Override // androidx.core.view.n0
    public ColorStateList getSupportBackgroundTintList() {
        g gVar = this.f903a;
        if (gVar != null) {
            return gVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.n0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g gVar = this.f903a;
        if (gVar != null) {
            return gVar.d();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        l0 l0Var;
        return (Build.VERSION.SDK_INT >= 28 || (l0Var = this.f905c) == null) ? super.getTextClassifier() : l0Var.a();
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g gVar = this.f903a;
        if (gVar != null) {
            gVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g gVar = this.f903a;
        if (gVar != null) {
            gVar.j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        l0 l0Var;
        if (Build.VERSION.SDK_INT >= 28 || (l0Var = this.f905c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            l0Var.b(textClassifier);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        g gVar = this.f903a;
        if (gVar != null) {
            gVar.b();
        }
        u0 u0Var = this.f904b;
        if (u0Var != null) {
            u0Var.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f904b.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionA = n.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        String[] strArrY = androidx.core.view.q0.y(this);
        if (inputConnectionA != null && strArrY != null) {
            y.c.d(editorInfo, strArrY);
            return y.d.a(inputConnectionA, editorInfo, y.a(this));
        }
        return inputConnectionA;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (y.b(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (y.c(this, i)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g gVar = this.f903a;
        if (gVar != null) {
            gVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        g gVar = this.f903a;
        if (gVar != null) {
            gVar.g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.b0.m(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        u0 u0Var = this.f904b;
        if (u0Var != null) {
            u0Var.q(context, i);
        }
    }
}
