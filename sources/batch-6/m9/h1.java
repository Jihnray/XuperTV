package m9;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.R;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.LoginSuccessEvent;
import com.open.leanback.widget.HorizontalGridView;
import com.widget.utils.SimpleItemDecoration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h1 extends e9.e implements q9.g {
    private int H0;
    private AwakenVoiceAssistEvent I0;
    private c9.n K0;
    private a L0;
    private boolean M0;
    private ObjectAnimator O0;
    public Map<Integer, View> P0 = new LinkedHashMap();
    private final String F0 = h1.class.getSimpleName();
    private int G0 = 1;
    private final td.f J0 = td.g.a(new e(this));
    private Handler N0 = new Handler(Looper.getMainLooper());

    public void C9() {
        this.P0.clear();
    }

    public View F9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.P0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    private final void N9() {
        ((HorizontalGridView) F9(R.id.mRvtResult)).smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s9.f O9() {
        return (s9.f) this.J0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q9() {
        int i = R.id.mTvPage;
        ((TextView) F9(i)).setVisibility(0);
        TextView textView = (TextView) F9(i);
        StringBuilder sb = new StringBuilder();
        sb.append(this.G0);
        sb.append('/');
        sb.append(this.H0);
        textView.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T9(h1 h1Var) {
        kotlin.jvm.internal.k.f(h1Var, "this$0");
        ((HorizontalGridView) h1Var.F9(R.id.mRvtResult)).requestFocus();
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_voice_assist, viewGroup, false);
    }

    public final void R9(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "callback");
        this.L0 = aVar;
    }

    public final void S9(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        kotlin.jvm.internal.k.f(awakenVoiceAssistEvent, "voiceMsg");
        this.I0 = awakenVoiceAssistEvent;
    }

    public final void U9() {
        AwakenVoiceAssistEvent awakenVoiceAssistEvent = this.I0;
        if (TextUtils.isEmpty(awakenVoiceAssistEvent != null ? awakenVoiceAssistEvent.getVoiceMsg() : null)) {
            return;
        }
        if (!db.f.f.c()) {
            d1();
            return;
        }
        this.G0 = 1;
        N9();
        c9.n nVar = this.K0;
        if (nVar != null) {
            nVar.d();
        }
        s9.f fVarO9 = O9();
        AwakenVoiceAssistEvent awakenVoiceAssistEvent2 = this.I0;
        String voiceMsg = awakenVoiceAssistEvent2 != null ? awakenVoiceAssistEvent2.getVoiceMsg() : null;
        kotlin.jvm.internal.k.c(voiceMsg);
        fVarO9.I0(voiceMsg);
    }

    public void V3() {
        ObjectAnimator objectAnimator = this.O0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.O0 = null;
        ((ImageView) F9(R.id.mIvLoading)).setVisibility(8);
    }

    public void d1() {
        int i = R.id.mIvLoading;
        ((ImageView) F9(i)).setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) F9(i), "rotation", 0.0f, 360.0f);
        this.O0 = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(1500L);
        }
        ObjectAnimator objectAnimator = this.O0;
        if (objectAnimator != null) {
            objectAnimator.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator2 = this.O0;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatMode(1);
        }
        ObjectAnimator objectAnimator3 = this.O0;
        if (objectAnimator3 != null) {
            objectAnimator3.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator4 = this.O0;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
    }

    public void i6(int i, int i2, int i3, ArrayList<c9.z> arrayList) {
        c9.n nVar;
        kotlin.jvm.internal.k.f(arrayList, "datas");
        int i4 = R.id.mTvDesc;
        ((TextView) F9(i4)).setVisibility(0);
        TextView textView = (TextView) F9(i4);
        Context contextG6 = G6();
        String string = null;
        if (contextG6 != null) {
            int i5 = R.string.voice_relate_search_result;
            Object[] objArr = new Object[1];
            AwakenVoiceAssistEvent awakenVoiceAssistEvent = this.I0;
            objArr[0] = awakenVoiceAssistEvent != null ? awakenVoiceAssistEvent.getVoiceMsg() : null;
            string = contextG6.getString(i5, objArr);
        }
        textView.setText(string);
        int i6 = R.id.mRvtResult;
        ((HorizontalGridView) F9(i6)).setVisibility(0);
        if (i2 == 1) {
            AwakenVoiceAssistEvent awakenVoiceAssistEvent2 = this.I0;
            if ((awakenVoiceAssistEvent2 != null && awakenVoiceAssistEvent2.getCommad() == 4) && arrayList.size() == 1) {
                c9.z zVar = arrayList.get(0);
                kotlin.jvm.internal.k.e(zVar, "datas.get(0)");
                c9.z zVar2 = zVar;
                if (zVar2.c()) {
                    c9.n nVar2 = this.K0;
                    if (nVar2 != null) {
                        nVar2.s(zVar2);
                        return;
                    }
                    return;
                }
                if (G6() == null || (nVar = this.K0) == null) {
                    return;
                }
                Context contextG7 = G6();
                kotlin.jvm.internal.k.c(contextG7);
                nVar.t(contextG7, zVar2);
                return;
            }
            c9.n nVar3 = this.K0;
            if (nVar3 != null) {
                nVar3.n(arrayList);
            }
            ((HorizontalGridView) F9(i6)).post(new g1(this));
        } else {
            c9.n nVar4 = this.K0;
            if (nVar4 != null) {
                nVar4.b(arrayList);
            }
        }
        this.H0 = i3;
        Q9();
        this.M0 = false;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        P9();
        if (!re.c.d().k(this)) {
            re.c.d().r(this);
        }
        U9();
    }

    public void l1() {
        int i = R.id.mTvDesc;
        ((TextView) F9(i)).setVisibility(0);
        TextView textView = (TextView) F9(i);
        Context contextG6 = G6();
        textView.setText(contextG6 != null ? contextG6.getString(R.string.voice_load_search_for_you) : null);
        ((TextView) F9(R.id.mTvPage)).setVisibility(8);
        ((HorizontalGridView) F9(R.id.mRvtResult)).setVisibility(8);
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void loginSuccessMessage(LoginSuccessEvent loginSuccessEvent) {
        kotlin.jvm.internal.k.f(loginSuccessEvent, "event");
        U9();
    }

    public void n1() {
        int i = R.id.mTvDesc;
        ((TextView) F9(i)).setVisibility(0);
        TextView textView = (TextView) F9(i);
        Context contextG6 = G6();
        String string = null;
        if (contextG6 != null) {
            int i2 = R.string.voice_no_search_result;
            Object[] objArr = new Object[1];
            AwakenVoiceAssistEvent awakenVoiceAssistEvent = this.I0;
            objArr[0] = awakenVoiceAssistEvent != null ? awakenVoiceAssistEvent.getVoiceMsg() : null;
            string = contextG6.getString(i2, objArr);
        }
        textView.setText(string);
        ((TextView) F9(R.id.mTvPage)).setVisibility(8);
        ((HorizontalGridView) F9(R.id.mRvtResult)).setVisibility(8);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        ObjectAnimator objectAnimator = this.O0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.O0 = null;
        if (re.c.d().k(this)) {
            re.c.d().v(this);
        }
        a aVar = this.L0;
        if (aVar != null) {
            aVar.a();
        }
    }

    private final void P9() {
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setCancelable(true);
        }
        int i = R.id.mRvtResult;
        ((HorizontalGridView) F9(i)).addItemDecoration(new SimpleItemDecoration(bd.b.j(35), true, true));
        ((HorizontalGridView) F9(i)).addOnScrollListener(new b(this));
        c9.n nVar = new c9.n();
        this.K0 = nVar;
        nVar.v(new c(this));
        c9.n nVar2 = this.K0;
        if (nVar2 != null) {
            nVar2.u(new d(this));
        }
        ((HorizontalGridView) F9(i)).setAdapter(this.K0);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.VoiceAssistDialog);
    }

    public void e8() {
        Window window;
        Window window2;
        Window window3;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window3 = dialogP9.getWindow()) != null) {
            window3.setGravity(80);
        }
        Dialog dialogP10 = p9();
        if (dialogP10 != null && (window2 = dialogP10.getWindow()) != null) {
            window2.setLayout(bd.b.j(1920), bd.b.g(520));
        }
        Dialog dialogP11 = p9();
        if (dialogP11 != null && (window = dialogP11.getWindow()) != null) {
            window.setWindowAnimations(R.style.DialogBottomAnim);
        }
    }
}
