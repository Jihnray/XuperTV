package com.live.ui.activity;

import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.live.R$id;
import com.live.R$layout;
import com.live.R$string;
import com.live.bean.MatchDate;
import com.module.view.LoadingView;
import com.widget.custom.MemoryListView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.Match;
import f7.b0;
import f7.q;
import i7.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import k7.x0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.f;
import td.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchScheduleActivity extends com.module.basemvp.a<x0> implements n, View.OnKeyListener {
    public static final a X = new a(null);
    private static HashMap<String, ArrayList<Match>> Y = new HashMap<>();
    private boolean G;
    private q H;
    private b0 I;
    private MatchDate K;
    private boolean L;
    public Map<Integer, View> W = new LinkedHashMap();
    private final String F = "MatchScheduleActivity";
    private String J = "all";
    private final f V = g.a(new d());

    public static final class b implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            MatchScheduleActivity.this.a();
            MatchScheduleActivity.this.g6();
            q qVar = MatchScheduleActivity.this.H;
            k.c(qVar);
            Object obj = qVar.b().get(i);
            k.e(obj, "mDateAdapter!!.getMatchDate()[position]");
            MatchDate matchDate = (MatchDate) obj;
            MatchScheduleActivity.this.K = matchDate;
            MatchScheduleActivity.this.h5().F4(matchDate, MatchScheduleActivity.this.J);
            if (m2.d.l(matchDate.getYearInfo(), "yyyy-MM-dd")) {
                TextView textView = (TextView) MatchScheduleActivity.this.P5(R$id.mTvMatchDate);
                StringBuilder sb = new StringBuilder();
                sb.append(MatchScheduleActivity.this.c5().getResources().getString(R$string.today));
                sb.append(' ');
                String strSubstring = matchDate.getMonthInfo().substring(3);
                k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                sb.append('/');
                String strSubstring2 = matchDate.getMonthInfo().substring(0, 2);
                k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring2);
                textView.setText(sb.toString());
                return;
            }
            TextView textView2 = (TextView) MatchScheduleActivity.this.P5(R$id.mTvMatchDate);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m2.d.e(matchDate.getYearInfo(), MatchScheduleActivity.this.d6()));
            sb2.append(' ');
            String strSubstring3 = matchDate.getMonthInfo().substring(3);
            k.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
            sb2.append(strSubstring3);
            sb2.append('/');
            String strSubstring4 = matchDate.getMonthInfo().substring(0, 2);
            k.e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
            sb2.append(strSubstring4);
            textView2.setText(sb2.toString());
        }
    }

    public static final class c implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            MatchScheduleActivity matchScheduleActivity = MatchScheduleActivity.this;
            int i2 = R$id.mMlvMatchSchedule;
            if (((MemoryListView) matchScheduleActivity.P5(i2)).hasFocus()) {
                MatchScheduleActivity matchScheduleActivity2 = MatchScheduleActivity.this;
                int i3 = R$id.mTvSize;
                ((TextView) matchScheduleActivity2.P5(i3)).setVisibility(0);
                TextView textView = (TextView) MatchScheduleActivity.this.P5(i3);
                StringBuilder sb = new StringBuilder();
                sb.append('(');
                sb.append(i + 1);
                sb.append('/');
                sb.append(((MemoryListView) MatchScheduleActivity.this.P5(i2)).getCount());
                sb.append(')');
                textView.setText(sb.toString());
            }
        }
    }

    static final class d extends l implements ee.a<String[]> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String[] invoke() {
            return new String[]{MatchScheduleActivity.this.getResources().getString(R$string.sun), MatchScheduleActivity.this.getResources().getString(R$string.mon), MatchScheduleActivity.this.getResources().getString(R$string.tue), MatchScheduleActivity.this.getResources().getString(R$string.wed), MatchScheduleActivity.this.getResources().getString(R$string.thu), MatchScheduleActivity.this.getResources().getString(R$string.fri), MatchScheduleActivity.this.getResources().getString(R$string.sat)};
        }
    }

    private final void e6(boolean z) {
        int selectedItemPosition = z ? ((MemoryListView) P5(R$id.mMlvDate)).getSelectedItemPosition() - 1 : ((MemoryListView) P5(R$id.mMlvDate)).getSelectedItemPosition() + 1;
        if (selectedItemPosition >= 0) {
            int i = R$id.mMlvDate;
            if (selectedItemPosition > ((MemoryListView) P5(i)).getCount() - 1) {
                return;
            }
            this.L = true;
            q qVar = this.H;
            if (qVar != null) {
                qVar.d(-1);
            }
            ((MemoryListView) P5(i)).setSelectionTriggerItemSelect(selectedItemPosition);
            q qVar2 = this.H;
            if (qVar2 != null) {
                qVar2.d(selectedItemPosition);
            }
            int i2 = R$id.mVEmpty;
            P5(i2).setFocusable(true);
            P5(i2).requestFocus();
        }
    }

    public View P5(int i) {
        Map<Integer, View> map = this.W;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final HashMap<String, ArrayList<Match>> a() {
            return MatchScheduleActivity.Y;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] d6() {
        return (String[]) this.V.getValue();
    }

    private final boolean l6(String str) {
        ArrayList arrayListB;
        MatchDate matchDate;
        int i = R$id.mMlvDate;
        if (((MemoryListView) P5(i)).getSelectedItemPosition() == -1) {
            return false;
        }
        q qVar = this.H;
        String yearInfo = (qVar == null || (arrayListB = qVar.b()) == null || (matchDate = (MatchDate) arrayListB.get(((MemoryListView) P5(i)).getSelectedItemPosition())) == null) ? null : matchDate.getYearInfo();
        return yearInfo != null && k.a(me.l.f0(me.l.m(yearInfo, "-", "", false, 4, null)).toString(), str);
    }

    private final boolean m6(String str) {
        return k.a(str, this.J);
    }

    private final void n6() {
        CharSequence text = ((TextView) P5(R$id.mTvMatchDate)).getText();
        k.e(text, "mTvMatchDate.text");
        String string = c5().getResources().getString(R$string.today);
        k.e(string, "mContext.resources.getString(R.string.today)");
        if (me.l.t(text, string, false, 2, null)) {
            x0 x0VarH5 = h5();
            b0 b0Var = this.I;
            k.c(b0Var);
            x0VarH5.G4(b0Var.g(), ((MemoryListView) P5(R$id.mMlvMatchSchedule)).getSelectedItemPosition());
            return;
        }
        int i = R$id.mMlvMatchSchedule;
        ((MemoryListView) P5(i)).requestFocus();
        if (((MemoryListView) P5(i)).getSelectedItemPosition() == 0) {
            int i2 = R$id.mTvSize;
            CharSequence text2 = ((TextView) P5(i2)).getText();
            k.e(text2, "mTvSize.text");
            if (me.l.t(text2, "(0/", false, 2, null)) {
                ((TextView) P5(i2)).setVisibility(0);
                ((TextView) P5(i2)).setText("(1/" + ((MemoryListView) P5(i)).getCount() + ')');
            }
        }
    }

    @Override // i7.n
    public void A3(ArrayList<MatchDate> arrayList) {
        k.f(arrayList, "dateList");
        q qVar = this.H;
        if (qVar != null) {
            qVar.c(arrayList);
        }
        int i = R$id.mMlvDate;
        ((MemoryListView) P5(i)).requestFocus();
        ((MemoryListView) P5(i)).setSelectionFromTop(14, bd.b.g(390));
    }

    @Override // i7.n
    public void I0(String str, String str2) {
        k.f(str, "date");
        k.f(str2, "matchId");
        if (l6(str) && m6(str2)) {
            this.G = false;
            ((MemoryListView) P5(R$id.mMlvMatchSchedule)).setVisibility(8);
            ((AutoLinearLayout) P5(R$id.mLlNoSchedule)).setVisibility(8);
            ((AutoLinearLayout) P5(R$id.mLlNoInternet)).setVisibility(0);
            ((TextView) P5(R$id.mTvSize)).setVisibility(8);
            b();
            if (this.L) {
                this.L = false;
                P5(R$id.mVEmpty).setFocusable(false);
                q qVar = this.H;
                if (qVar != null) {
                    qVar.d(-1);
                }
                ((MemoryListView) P5(R$id.mMlvDate)).requestFocus();
            }
        }
    }

    @Override // i7.n
    public void J2(ArrayList<Match> arrayList, String str, String str2) {
        k.f(arrayList, "matchList");
        k.f(str, "date");
        k.f(str2, "matchId");
        if (l6(str) && m6(str2)) {
            b0 b0Var = this.I;
            if (b0Var != null) {
                b0Var.o(arrayList);
            }
            if (this.G) {
                ((MemoryListView) P5(R$id.mMlvMatchSchedule)).setSelectionTriggerItemSelect(arrayList.size() - 1);
            } else {
                ((MemoryListView) P5(R$id.mMlvMatchSchedule)).setSelectionTriggerItemSelect(0);
            }
            int i = R$id.mTvSize;
            ((TextView) P5(i)).setVisibility(0);
            ((TextView) P5(i)).setText("(0/" + arrayList.size() + ')');
            ((AutoLinearLayout) P5(R$id.mLlNoSchedule)).setVisibility(8);
            int i2 = R$id.mMlvMatchSchedule;
            ((MemoryListView) P5(i2)).setVisibility(0);
            ((AutoLinearLayout) P5(R$id.mLlNoInternet)).setVisibility(8);
            b();
            if (this.L) {
                this.L = false;
                P5(R$id.mVEmpty).setFocusable(false);
                ((MemoryListView) P5(i2)).requestFocus();
                ((TextView) P5(i)).setText("(1/" + arrayList.size() + ')');
            }
        }
    }

    @Override // i7.n
    public void Q1(String str, String str2) {
        k.f(str, "date");
        k.f(str2, "matchId");
        if (l6(str) && m6(str2)) {
            this.G = false;
            ((MemoryListView) P5(R$id.mMlvMatchSchedule)).setVisibility(8);
            ((AutoLinearLayout) P5(R$id.mLlNoSchedule)).setVisibility(0);
            ((AutoLinearLayout) P5(R$id.mLlNoInternet)).setVisibility(8);
            ((TextView) P5(R$id.mTvSize)).setVisibility(8);
            b();
            if (this.L) {
                this.L = false;
                P5(R$id.mVEmpty).setFocusable(false);
                q qVar = this.H;
                if (qVar != null) {
                    qVar.d(-1);
                }
                ((MemoryListView) P5(R$id.mMlvDate)).requestFocus();
            }
        }
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        ((TextView) P5(R$id.mTvMatchScheduleHint)).setText(Html.fromHtml(getResources().getString(R$string.match_schedule_hint)));
        int i = R$id.mMlvDate;
        MemoryListView memoryListView = (MemoryListView) P5(i);
        k.e(memoryListView, "mMlvDate");
        this.H = new q(this, memoryListView);
        ((MemoryListView) P5(i)).setAdapter((ListAdapter) this.H);
        b0 b0Var = new b0(this);
        this.I = b0Var;
        b0Var.p(this);
        int i2 = R$id.mMlvMatchSchedule;
        ((MemoryListView) P5(i2)).setAdapter((ListAdapter) this.I);
        ((MemoryListView) P5(i2)).setItemsCanFocus(true);
        h6();
    }

    public final void a() {
        int i = R$id.mLoadingView;
        if (((LoadingView) P5(i)).getVisibility() == 8) {
            ((LoadingView) P5(i)).setVisibility(0);
        }
    }

    public final void b() {
        ((LoadingView) P5(R$id.mLoadingView)).setVisibility(8);
    }

    @Override // i7.n
    public void b2(int i) {
        int i2 = R$id.mMlvMatchSchedule;
        ((MemoryListView) P5(i2)).setSelection(i);
        ((MemoryListView) P5(i2)).requestFocus();
        if (((MemoryListView) P5(i2)).getSelectedItemPosition() == 0) {
            int i3 = R$id.mTvSize;
            CharSequence text = ((TextView) P5(i3)).getText();
            k.e(text, "mTvSize.text");
            if (me.l.t(text, "(0/", false, 2, null)) {
                ((TextView) P5(i3)).setVisibility(0);
                ((TextView) P5(i3)).setText("(1/" + ((MemoryListView) P5(i2)).getCount() + ')');
            }
        }
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: c6, reason: from bridge method before code generation */
    public x0 i5() {
        return new x0(this, this);
    }

    public final void g6() {
        ((MemoryListView) P5(R$id.mMlvMatchSchedule)).setVisibility(8);
        ((AutoLinearLayout) P5(R$id.mLlNoSchedule)).setVisibility(8);
        ((AutoLinearLayout) P5(R$id.mLlNoInternet)).setVisibility(8);
    }

    public final void h6() {
        int i = R$id.mMlvDate;
        ((MemoryListView) P5(i)).setOnItemSelectedListener(new b());
        ((MemoryListView) P5(R$id.mMlvMatchSchedule)).setOnItemSelectedListener(new c());
        ((MemoryListView) P5(i)).setOnKeyListener(this);
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R$layout.activity_match_schedule;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        k.f(view, "v");
        k.f(keyEvent, "event");
        if (keyEvent.getAction() == 0) {
            int id = view.getId();
            int i2 = R$id.mMlvDate;
            if (id != i2) {
                int i3 = R$id.mMlvMatchSchedule;
                if (id == i3 || id == R$id.mLayoutMatchHome) {
                    switch (i) {
                        case 19:
                            b0 b0Var = this.I;
                            if (!(b0Var != null && b0Var.getCount() == 0) && ((MemoryListView) P5(i3)).getSelectedItemPosition() == 0) {
                                this.G = true;
                                if (keyEvent.getRepeatCount() == 0) {
                                    e6(true);
                                }
                                return true;
                            }
                            this.G = false;
                            break;
                            break;
                        case 20:
                            this.G = false;
                            b0 b0Var2 = this.I;
                            if (!(b0Var2 != null && b0Var2.getCount() == 0) && ((MemoryListView) P5(i3)).getSelectedItemPosition() == ((MemoryListView) P5(i3)).getCount() - 1) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    e6(false);
                                }
                                return true;
                            }
                            break;
                        case 21:
                            q qVar = this.H;
                            if (qVar != null) {
                                qVar.d(-1);
                            }
                            ((MemoryListView) P5(i2)).requestFocus();
                            return true;
                    }
                }
            } else if (i == 22) {
                int i4 = R$id.mMlvMatchSchedule;
                if (((MemoryListView) P5(i4)).getVisibility() == 0 && ((MemoryListView) P5(i4)).getCount() > 0) {
                    q qVar2 = this.H;
                    if (qVar2 != null) {
                        qVar2.d(((MemoryListView) P5(i2)).getSelectedItemPosition());
                    }
                    n6();
                }
                return true;
            }
        }
        return false;
    }

    @Override // i7.n
    public void s3() {
        b0 b0Var = this.I;
        if (b0Var != null) {
            b0Var.notifyDataSetChanged();
        }
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onResume() {
        ArrayList arrayListG;
        super.onResume();
        x0 x0VarH5 = h5();
        b0 b0Var = this.I;
        if (b0Var != null) {
            arrayListG = b0Var.g();
        } else {
            arrayListG = null;
        }
        x0VarH5.U4(arrayListG);
    }
}
