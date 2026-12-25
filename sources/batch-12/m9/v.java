package m9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$string;
import com.module.R$style;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import core.request.result.DeviceData;
import core.request.result.LoginResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v extends e9.e implements View.OnClickListener, va.s {
    public static final a P0 = new a(null);
    private final Context F0;
    private final List<DeviceData> G0;
    private final String H0;
    private final boolean I0;
    private final td.f J0;
    private final td.f K0;
    private final String L0;
    private View M0;
    private b N0;
    public Map<Integer, View> O0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ v b(a aVar, Context context, List list, String str, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return aVar.a(context, list, str, z);
        }

        public final v a(Context context, List<DeviceData> list, String str, boolean z) {
            androidx.fragment.app.o oVarA4;
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(list, "deviceList");
            kotlin.jvm.internal.k.f(str, "temToken");
            v vVar = new v(context, list, str, z);
            androidx.appcompat.app.c cVar = context instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) context : null;
            if (cVar != null && (oVarA4 = cVar.a4()) != null) {
                vVar.B9(oVarA4, "device_limit_dialog");
            }
            return vVar;
        }
    }

    public interface b {
        void Z();

        void a0();

        void b0();
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<c9.f> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final c9.f invoke() {
            return new c9.f();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<cb.v> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.v invoke() {
            return new cb.v(v.this);
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((LoginResult) obj);
            return td.t.a;
        }

        public final void b(LoginResult loginResult) {
            re.c.d().m(new LoginSuccessRequestDataEvent(false, false, null, 6, null));
        }
    }

    public static final class f implements t0.a {
        @Override // m9.t0.a
        public void b(t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }

        f() {
        }

        @Override // m9.t0.a
        public void a(t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
            v.this.J9().g().size();
            List<DeviceData> listG = v.this.J9().g();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (((DeviceData) obj).isSelected()) {
                    arrayList.add(obj);
                }
            }
            arrayList.size();
            List<DeviceData> listG2 = v.this.J9().g();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listG2) {
                if (((DeviceData) obj2).isSelected()) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(ud.j.m(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((DeviceData) it.next()).getSn());
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            ((LoadingView) v.this.G9(R$id.loadingView)).setVisibility(0);
            v.this.K9().b(v.this.L9(), arrayList3);
        }
    }

    public static final class g implements t0.a {

        static final class a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
            public static final a e = new a();

            a() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((LoginResult) obj);
                return td.t.a;
            }

            public final void b(LoginResult loginResult) {
                re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
            }
        }

        @Override // m9.t0.a
        public void b(t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }

        g() {
        }

        @Override // m9.t0.a
        public void a(t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarO6 = v.this.O6();
                kotlin.jvm.internal.k.c(oVarO6);
                aa.a.a.a(aVar, oVarO6, v.this.M9(), null, a.e, 4, null);
            }
            v.this.n9();
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        h() {
            super(1);
        }

        public final void b(boolean z) {
            ((Button) v.this.G9(R$id.btnDelete)).setEnabled(z);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return td.t.a;
        }
    }

    public void C9() {
        this.O0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.O0;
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

    public v(Context context, List<DeviceData> list, String str, boolean z) {
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(list, "deviceList");
        kotlin.jvm.internal.k.f(str, "temToken");
        this.O0 = new LinkedHashMap();
        this.F0 = context;
        this.G0 = list;
        this.H0 = str;
        this.I0 = z;
        this.J0 = td.g.a(c.e);
        this.K0 = td.g.a(new d());
        this.L0 = v.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c9.f J9() {
        return (c9.f) this.J0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final cb.v K9() {
        return (cb.v) this.K0.getValue();
    }

    private final void O9() {
        if (this.G0.isEmpty()) {
            ((TextView) G9(R$id.tvTips)).setVisibility(8);
            ((TextView) G9(R$id.tvContent)).setVisibility(8);
            ((TextView) G9(R$id.mTvNoDevices)).setVisibility(0);
            Button button = (Button) G9(R$id.btnDelete);
            Context contextG6 = G6();
            button.setText(contextG6 != null ? contextG6.getString(R$string.commmon_confirm_text) : null);
            return;
        }
        int i = R$id.tvTips;
        ((TextView) G9(i)).setVisibility(0);
        ((TextView) G9(R$id.tvContent)).setVisibility(0);
        ((TextView) G9(R$id.mTvNoDevices)).setVisibility(8);
        Button button2 = (Button) G9(R$id.btnDelete);
        Context contextG7 = G6();
        button2.setText(contextG7 != null ? contextG7.getString(R$string.device_limit_reached_remove) : null);
        int i2 = R$id.mGridDevice;
        ((VerticalGridView) G9(i2)).setAdapter(J9());
        c9.f fVarJ9 = J9();
        List listU = ud.j.U(this.G0);
        if ((!listU.isEmpty()) && listU.size() > 0) {
            ((DeviceData) listU.get(0)).setSelected(true);
        }
        fVarJ9.n(listU);
        TextView textView = (TextView) G9(i);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R$string.device_limit_reached);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.device_limit_reached)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{Integer.valueOf(this.G0.size())}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(Html.fromHtml(str));
        ((VerticalGridView) G9(i2)).post(new t(this));
        VerticalGridView verticalGridView = (VerticalGridView) G9(i2);
        kotlin.jvm.internal.k.e(verticalGridView, "mGridDevice");
        ca.c0.p(verticalGridView, true, false, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P9(v vVar) {
        kotlin.jvm.internal.k.f(vVar, "this$0");
        int i = R$id.mGridDevice;
        ViewGroup.LayoutParams layoutParams = ((VerticalGridView) vVar.G9(i)).getLayoutParams();
        layoutParams.height = vVar.G0.size() <= 2 ? bd.b.g(251) : -1;
        ((VerticalGridView) vVar.G9(i)).setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R9(v vVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        String string;
        String string2;
        String string3;
        kotlin.jvm.internal.k.f(vVar, "this$0");
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4) {
            return false;
        }
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarL8 = vVar.L8();
        kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
        Context contextG6 = vVar.G6();
        String str = (contextG6 == null || (string3 = contextG6.getString(R$string.relogin_tips)) == null) ? "" : string3;
        Context contextG7 = vVar.G6();
        String str2 = (contextG7 == null || (string2 = contextG7.getString(R$string.commmon_cancel_text)) == null) ? "" : string2;
        Context contextG8 = vVar.G6();
        d1Var.i(oVarL8, str, str2, (contextG8 == null || (string = contextG8.getString(R$string.commmon_confirm_text)) == null) ? "" : string, false, vVar.new g(), (384 & 64) != 0, (384 & 128) != 0 ? "" : null, (384 & 256) != 0);
        return true;
    }

    public final String L9() {
        return this.H0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0074 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r3.equals("500") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r3.equals("1") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r3.equals("aaa100095") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r3.equals("portal100000") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        r3 = r2.N0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        if (r3 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        r3.b0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
    
        if (r3.equals("1000") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r3.equals("800") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M3(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "errCode"
            kotlin.jvm.internal.k.f(r3, r0)
            int r0 = com.module.R$id.loadingView
            android.view.View r0 = r2.G9(r0)
            com.module.view.LoadingView r0 = (com.module.view.LoadingView) r0
            r1 = 8
            r0.setVisibility(r1)
            int r0 = r3.hashCode()
            switch(r0) {
                case -396103157: goto L5e;
                case -338366660: goto L54;
                case -338366659: goto L43;
                case 49: goto L39;
                case 52469: goto L2f;
                case 55352: goto L25;
                case 1507423: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L70
        L1b:
            java.lang.String r0 = "1000"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L68
            goto L70
        L25:
            java.lang.String r0 = "800"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L68
            goto L70
        L2f:
            java.lang.String r0 = "500"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L68
            goto L70
        L39:
            java.lang.String r0 = "1"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L68
            goto L70
        L43:
            java.lang.String r0 = "aaa100096"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L70
            m9.v$b r3 = r2.N0
            if (r3 == 0) goto L77
            r3.Z()
            goto L77
        L54:
            java.lang.String r0 = "aaa100095"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L68
            goto L70
        L5e:
            java.lang.String r0 = "portal100000"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L68
            goto L70
        L68:
            m9.v$b r3 = r2.N0
            if (r3 == 0) goto L77
            r3.b0()
            goto L77
        L70:
            m9.v$b r3 = r2.N0
            if (r3 == 0) goto L77
            r3.a0()
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m9.v.M3(java.lang.String):void");
    }

    public final boolean M9() {
        return this.I0;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R$layout.dialog_device_limit, viewGroup, false);
        this.M0 = viewInflate;
        return viewInflate;
    }

    public final void N9(List<DeviceData> list) {
        kotlin.jvm.internal.k.f(list, "deviceList");
        if (list.isEmpty()) {
            ((TextView) G9(R$id.tvTips)).setVisibility(8);
            ((TextView) G9(R$id.tvContent)).setVisibility(8);
            ((TextView) G9(R$id.mTvNoDevices)).setVisibility(0);
            Button button = (Button) G9(R$id.btnDelete);
            Context contextG6 = G6();
            button.setText(contextG6 != null ? contextG6.getString(R$string.commmon_confirm_text) : null);
            return;
        }
        ((TextView) G9(R$id.tvTips)).setVisibility(0);
        ((TextView) G9(R$id.tvContent)).setVisibility(0);
        ((TextView) G9(R$id.mTvNoDevices)).setVisibility(8);
        Button button2 = (Button) G9(R$id.btnDelete);
        Context contextG7 = G6();
        button2.setText(contextG7 != null ? contextG7.getString(R$string.device_limit_reached_remove) : null);
        J9().n(ud.j.U(list));
    }

    public final void Q9() {
        Button button = (Button) G9(R$id.btnDelete);
        kotlin.jvm.internal.k.e(button, "btnDelete");
        ca.c0.m(button, this);
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setOnKeyListener(new u(this));
        }
        J9().t(new h());
    }

    public final void S9(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "listener");
        this.N0 = bVar;
    }

    public void Z() {
        ((LoadingView) G9(R$id.loadingView)).setVisibility(8);
        b bVar = this.N0;
        if (bVar != null) {
            bVar.Z();
        }
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        O9();
        Q9();
        w9(false);
        super.i8(view, bundle);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String string;
        String string2;
        String string3;
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        int i = R$id.btnDelete;
        if (id == i) {
            CharSequence text = ((Button) G9(i)).getText();
            Context contextG6 = G6();
            if (kotlin.jvm.internal.k.a(text, contextG6 != null ? contextG6.getString(R$string.commmon_confirm_text) : null)) {
                n9();
                aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
                if (aVar != null) {
                    androidx.fragment.app.o oVarU6 = U6();
                    kotlin.jvm.internal.k.e(oVarU6, "parentFragmentManager");
                    aa.a.a.a(aVar, oVarU6, false, null, e.e, 4, null);
                    return;
                }
                return;
            }
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            Context contextG7 = G6();
            String str = (contextG7 == null || (string3 = contextG7.getString(R$string.remove_device_tips)) == null) ? "" : string3;
            Context contextG8 = G6();
            String str2 = (contextG8 == null || (string2 = contextG8.getString(R$string.commmon_cancel_text)) == null) ? "" : string2;
            Context contextG9 = G6();
            d1Var.i(oVarL8, str, str2, (contextG9 == null || (string = contextG9.getString(R$string.commmon_confirm_text)) == null) ? "" : string, false, new f(), (384 & 64) != 0, (384 & 128) != 0 ? "" : null, (384 & 256) != 0);
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R$style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(1640), bd.b.g(948));
        }
    }
}
