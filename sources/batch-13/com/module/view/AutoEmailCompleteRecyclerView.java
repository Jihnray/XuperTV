package com.module.view;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import com.zhy.autolayout.AutoRelativeLayout;
import java.util.ArrayList;
import java.util.List;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AutoEmailCompleteRecyclerView extends RecyclerView {
    private List<String> a;
    private d b;
    private AutoCompleteEditView c;
    private int d;
    private InputMethodManager e;
    private Window f;

    class a implements AutoCompleteEditView.a {
        private boolean a = false;

        @Override // com.module.view.AutoCompleteEditView.a
        public boolean a(int i, KeyEvent keyEvent) {
            if (i == 4 && keyEvent.getAction() == 0) {
                if (AutoEmailCompleteRecyclerView.this.e()) {
                    AutoEmailCompleteRecyclerView.this.e.hideSoftInputFromWindow(AutoEmailCompleteRecyclerView.this.getWindowToken(), 0);
                    this.a = true;
                    return true;
                }
                if (AutoEmailCompleteRecyclerView.this.getVisibility() == 0) {
                    AutoEmailCompleteRecyclerView.this.setVisibility(8);
                    this.a = true;
                    return true;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
            }
            if (!this.a) {
                return false;
            }
            this.a = false;
            return true;
        }

        a() {
        }
    }

    class b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoEmailCompleteRecyclerView autoEmailCompleteRecyclerView = AutoEmailCompleteRecyclerView.this;
            autoEmailCompleteRecyclerView.g(autoEmailCompleteRecyclerView.c.getText().toString());
        }
    }

    class c implements View.OnKeyListener {
        c() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 20 || AutoEmailCompleteRecyclerView.this.getVisibility() != 0 || AutoEmailCompleteRecyclerView.this.e()) {
                return false;
            }
            AutoEmailCompleteRecyclerView.this.requestFocus();
            return true;
        }
    }

    class d extends RecyclerView.h<C0002d> {
        private LayoutInflater a;
        private String b = "";
        private List<String> c = new ArrayList();

        class a implements View.OnClickListener {
            final /* synthetic */ C0002d a;

            a(C0002d c0002d) {
                this.a = c0002d;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AutoEmailCompleteRecyclerView.this.d(this.a.a.getText().toString());
            }
        }

        class b implements View.OnKeyListener {
            final /* synthetic */ int a;

            b(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                d dVar = d.this;
                return AutoEmailCompleteRecyclerView.this.f(view, i, keyEvent, this.a, dVar.getItemCount());
            }
        }

        class c implements View.OnFocusChangeListener {
            final /* synthetic */ C0002d a;

            c(C0002d c0002d) {
                this.a = c0002d;
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    this.a.a.setBackgroundColor(AutoEmailCompleteRecyclerView.this.getResources().getColor(R.color.color_main));
                } else {
                    this.a.a.setBackgroundColor(AutoEmailCompleteRecyclerView.this.getResources().getColor(R.color.color_ffffffff));
                }
            }
        }

        /* JADX INFO: renamed from: com.module.view.AutoEmailCompleteRecyclerView$d$d, reason: collision with other inner class name */
        class C0002d extends RecyclerView.f0 {
            private TextView a;

            public C0002d(View view) {
                super(view);
                TextView textView = (TextView) view.findViewById(R.id.mEmailInfo);
                this.a = textView;
                textView.setBackgroundColor(AutoEmailCompleteRecyclerView.this.getResources().getColor(R.color.color_ffffffff));
            }
        }

        public d(Context context) {
            this.a = null;
            this.a = LayoutInflater.from(context);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public C0002d onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C0002d(this.a.inflate(R.layout.item_email, viewGroup, false));
        }

        public void c(List<String> list) {
            this.c.clear();
            this.c.addAll(list);
            notifyDataSetChanged();
        }

        public void d(String str) {
            this.b = str;
        }

        public int getItemCount() {
            return this.c.size();
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onBindViewHolder(C0002d c0002d, int i) {
            c0002d.a.setText(this.b + this.c.get(i));
            c0002d.a.setOnClickListener(new a(c0002d));
            c0002d.a.setOnKeyListener(new b(i));
            c0002d.a.setOnFocusChangeListener(new c(c0002d));
        }
    }

    public boolean f(View view, int i, KeyEvent keyEvent, int i2, int i3) {
        if (i == 4) {
            AutoCompleteEditView autoCompleteEditView = this.c;
            if (autoCompleteEditView != null) {
                autoCompleteEditView.requestFocus();
            }
            setVisibility(8);
            return true;
        }
        switch (i) {
            case 19:
                if (i2 != 0) {
                    return false;
                }
                if (this.c != null && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 0) {
                    this.c.requestFocus();
                }
                return true;
            case 20:
                return i2 == i3 - 1;
            case 21:
            case 22:
                return true;
            default:
                return false;
        }
    }

    public void c(Window window, AutoCompleteEditView autoCompleteEditView) {
        this.f = window;
        if (window != null) {
            Rect rect = new Rect();
            this.f.getDecorView().getWindowVisibleDisplayFrame(rect);
            this.d = rect.bottom;
        }
        this.e = (InputMethodManager) getContext().getSystemService("input_method");
        this.c = autoCompleteEditView;
        autoCompleteEditView.setOnKeyPreImeListener(new a());
        this.c.addTextChangedListener(new b());
        this.c.setOnKeyListener(new c());
    }

    public void d(String str) {
        AutoCompleteEditView autoCompleteEditView = this.c;
        if (autoCompleteEditView != null) {
            autoCompleteEditView.setText(str);
            this.c.setSelection(str.length());
            this.c.requestFocus();
            setVisibility(8);
        }
    }

    public boolean e() {
        if (this.f == null) {
            return false;
        }
        Rect rect = new Rect();
        this.f.getDecorView().getWindowVisibleDisplayFrame(rect);
        return this.d - rect.bottom != 0;
    }

    protected void g(String str) {
        if (this.b == null || this.a.isEmpty() || TextUtils.isEmpty(str) || !str.contains("@") || str.indexOf("@") != str.lastIndexOf("@")) {
            setVisibility(8);
            return;
        }
        if (str.endsWith("@")) {
            this.b.d(str.substring(0, str.length() - 1));
            this.b.c(this.a);
            h();
            return;
        }
        String[] strArrSplit = str.toLowerCase().split("@");
        String str2 = "@" + strArrSplit[1];
        int size = this.a.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            String str3 = this.a.get(i);
            if (str3.toLowerCase().startsWith(str2)) {
                arrayList.add(str3);
            }
        }
        if (arrayList.isEmpty()) {
            setVisibility(8);
            return;
        }
        this.b.d(strArrSplit[0]);
        this.b.c(arrayList);
        h();
    }

    public void setCompleteList(List<String> list) {
        this.a.clear();
        this.a.addAll(list);
        d dVar = new d(getContext());
        this.b = dVar;
        setAdapter(dVar);
    }

    public AutoEmailCompleteRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
    }

    private void h() {
        AutoCompleteEditView autoCompleteEditView;
        if (getVisibility() != 0 && (autoCompleteEditView = this.c) != null) {
            int[] iArr = new int[2];
            autoCompleteEditView.getLocationInWindow(iArr);
            if (getParent() instanceof AutoRelativeLayout) {
                AutoRelativeLayout.a aVar = (AutoRelativeLayout.a) getLayoutParams();
                ((RelativeLayout.LayoutParams) aVar).leftMargin = iArr[0];
                ((RelativeLayout.LayoutParams) aVar).topMargin = iArr[1] + this.c.getMeasuredHeight() + AutoSizeUtils.dp2px(getContext(), 1.0f);
                setLayoutParams(aVar);
            }
            setVisibility(0);
        }
    }
}
