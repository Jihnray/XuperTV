package ib;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.swlauthnew.R;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.ExchangeResult;
import core.request.result.ExchangeResultData;
import m2.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends Dialog implements View.OnClickListener, jb.a {
    private TextView A;
    private TextView B;
    private TextView C;
    private Button D;
    private Button E;
    private kb.a F;
    private ExchangeResult G;
    private final String a;
    private Context b;
    private String c;
    private int d;
    private String e;
    private String f;
    private AnimationDrawable g;
    private int h;
    private int i;
    SharedPreferences j;
    SharedPreferences.Editor k;
    private TextView l;
    private TextView m;
    private LinearLayout n;
    private ImageView o;
    private Button p;
    private LinearLayout q;
    private LinearLayout r;
    private LinearLayout s;
    private LinearLayout t;
    private LinearLayout u;
    private TextView v;
    private TextView w;
    private TextView x;
    private TextView y;
    private TextView z;

    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            c cVar = c.this;
            cVar.b = cVar.getContext();
            if (c.this.b instanceof ContextWrapper) {
                c cVar2 = c.this;
                cVar2.b = ((ContextWrapper) cVar2.b).getBaseContext();
            }
            if (n.a.c()) {
                ab.a aVar = ab.a.a;
                if (aVar.g().getData().getBindMail().equals("0") && aVar.g().getData().getBindMobile().equals("0") && c.this.c.equals(c.this.b.getString(R.string.redemption_success_see_result))) {
                    k2.a.a.b().f(((androidx.fragment.app.e) c.this.b).a4(), c.this.b);
                }
            }
        }
    }

    class b implements f {
        b() {
        }

        @Override // ib.c.f
        public void a(long j) {
            if (j == 1) {
                c.this.F();
            } else if (j == 2) {
                c.this.E(3);
            } else {
                c.this.E(6);
            }
        }
    }

    /* JADX INFO: renamed from: ib.c$c, reason: collision with other inner class name */
    class RunnableC0011c implements Runnable {
        final /* synthetic */ int a;

        @Override // java.lang.Runnable
        public void run() {
            c.this.q.setVisibility(this.a == 0 ? 0 : 8);
            c.this.l.setText(this.a == 0 ? c.this.e : "");
            c.this.n.setVisibility(this.a == 1 ? 0 : 8);
            c.this.m.setText(this.a == 1 ? c.this.c : "");
            if (c.this.c.equals(c.this.b.getString(R.string.redemption_success_see_result)) || c.this.c.equals(c.this.b.getString(R.string.redemption_success)) || c.this.c.equals(c.this.b.getString(R.string.redemption_code_used_see_result))) {
                c.this.m.setTextColor(c.this.b.getResources().getColor(R.color.color_green));
            } else {
                c.this.m.setTextColor(c.this.b.getResources().getColor(R.color.color_red));
            }
            if (this.a == 1) {
                c.this.p.requestFocus();
            }
            c.this.r.setVisibility(this.a != 2 ? 8 : 0);
            if (this.a == 2) {
                c.this.w.setText(c.this.e);
                c.this.D.requestFocus();
                c.this.x.setText(c.this.b.getString(R.string.redeem_failed));
                if (c.this.G == null || c.this.G.getData() == null) {
                    c.this.s.setVisibility(8);
                    c.this.t.setVisibility(8);
                    c.this.u.setVisibility(8);
                    c.this.v.setText(c.this.c);
                    return;
                }
                String returnCode = c.this.G.getReturnCode();
                ExchangeResultData data = c.this.G.getData();
                if (returnCode.equals("aaa40006")) {
                    c.this.y.setText(R.string.redeem_unuse);
                    c.this.z.setText(R.string.redeem_valid_until);
                    c cVar = c.this;
                    cVar.O(cVar.A, m2.d.b("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", data.getCodeInvalidTime()));
                    c.this.B.setText(R.string.redeem_service_days);
                    Integer assAuthDays = data.getAssAuthDays();
                    if (assAuthDays != null) {
                        c cVar2 = c.this;
                        cVar2.O(cVar2.C, assAuthDays.toString());
                    }
                    c.this.v.setText(R.string.redeem_already_used_tips);
                    if (TextUtils.isEmpty(data.getCodeInvalidTime())) {
                        c.this.t.setVisibility(8);
                    }
                } else if (returnCode.equals("aaa40005")) {
                    c.this.y.setText(R.string.redeem_unuse);
                    c.this.z.setText(R.string.redeem_valid_until);
                    c cVar3 = c.this;
                    cVar3.O(cVar3.A, m2.d.b("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", data.getCodeInvalidTime()));
                    c.this.B.setText(R.string.redeem_service_days);
                    Integer assAuthDays2 = data.getAssAuthDays();
                    if (assAuthDays2 != null) {
                        c cVar4 = c.this;
                        cVar4.O(cVar4.C, assAuthDays2.toString());
                    }
                    c.this.v.setText(R.string.redeem_only_mobile_tips);
                    if (TextUtils.isEmpty(data.getCodeInvalidTime())) {
                        c.this.t.setVisibility(8);
                    }
                } else if (returnCode.equals("aaa40004")) {
                    c.this.y.setText(R.string.redeem_unuse);
                    c.this.z.setText(R.string.redeem_valid_until);
                    c cVar5 = c.this;
                    cVar5.O(cVar5.A, m2.d.b("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", data.getCodeInvalidTime()));
                    c.this.B.setText(R.string.redeem_service_days);
                    Integer assAuthDays3 = data.getAssAuthDays();
                    if (assAuthDays3 != null) {
                        c cVar6 = c.this;
                        cVar6.O(cVar6.C, assAuthDays3.toString());
                    }
                    c.this.v.setText(R.string.redeem_only_expires_tips);
                    if (TextUtils.isEmpty(data.getCodeInvalidTime())) {
                        c.this.t.setVisibility(8);
                    }
                } else if (returnCode.equals("aaa40003")) {
                    c.this.y.setText(R.string.redeem_invalid);
                    c.this.t.setVisibility(8);
                    c.this.u.setVisibility(8);
                    c.this.P(bd.b.g(55));
                    c.this.v.setText(R.string.redeem_invalid_tips);
                } else if (returnCode.equals("aaa40002")) {
                    c.this.y.setText(R.string.redeem_used);
                    c.this.z.setText(R.string.redeem_time_use);
                    c cVar7 = c.this;
                    cVar7.O(cVar7.A, m2.d.b("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy HH:mm", data.getExchangeDate()));
                    c.this.u.setVisibility(8);
                    c.this.v.setText(R.string.redeem_used_tips);
                    if (TextUtils.isEmpty(data.getExchangeDate())) {
                        c.this.t.setVisibility(8);
                    }
                } else if (returnCode.equals("aaa40001")) {
                    c.this.y.setText(R.string.redeem_expired);
                    c.this.z.setText(R.string.redeem_valid_until);
                    c cVar8 = c.this;
                    cVar8.O(cVar8.A, m2.d.b("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", data.getCodeInvalidTime()));
                    c.this.u.setVisibility(8);
                    c.this.v.setVisibility(8);
                    if (TextUtils.isEmpty(data.getCodeInvalidTime())) {
                        c.this.t.setVisibility(8);
                    }
                } else {
                    c.this.s.setVisibility(8);
                    c.this.t.setVisibility(8);
                    c.this.u.setVisibility(8);
                    c.this.v.setText(c.this.c);
                }
            }
            if (c.this.g != null) {
                if (this.a == 0) {
                    c.this.g.start();
                } else {
                    c.this.g.stop();
                }
            }
        }

        RunnableC0011c(int i) {
            this.a = i;
        }
    }

    class d implements Runnable {
        final /* synthetic */ f a;

        d(f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = c.this.j.getString("LastTime", "");
            String strH = c.this.H();
            if (TextUtils.isEmpty(strH)) {
                c.this.i = -1;
            } else if (mb.c.f(string, strH)) {
                c.this.i = 1;
            } else {
                c.this.i = 2;
            }
            this.a.a(c.this.i);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.k.putString("LastTime", c.this.H());
            c.this.k.commit();
        }
    }

    public interface f {
        void a(long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(int i) {
        if (i == -1) {
            i2.b.c("ExchangeDialog", "Activing", new Object[0]);
            Q(0);
            return;
        }
        if (i == 0) {
            this.c = this.b.getString(R.string.redemption_success_see_result);
            Q(1);
            re.c.d().m(new h2.b());
            k2.a.a.b().g();
            return;
        }
        if (i == 3) {
            this.c = this.b.getString(R.string.input_error_tip_new);
            Q(1);
            return;
        }
        if (i == 10) {
            Q(2);
            return;
        }
        if (i == 5) {
            this.c = this.b.getString(R.string.redemption_code_used);
            Q(2);
        } else if (i == 6) {
            this.c = this.b.getString(R.string.server_timeout_new);
            Q(2);
        } else if (i != 7) {
            this.c = this.b.getString(R.string.server_timeout_new);
            Q(2);
        } else {
            this.c = this.b.getString(R.string.empty_sn_new);
            Q(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        if (mb.b.b(this.b)) {
            K();
            return;
        }
        if (this.h <= 5) {
            Context context = this.b;
            mb.d.a(context, context.getString(R.string.net_state_tip_new));
        }
        this.h++;
    }

    private void G(f fVar) {
        new Thread(new d(fVar)).start();
    }

    private void K() {
        if (this.F == null) {
            this.F = new kb.a(this);
        }
        this.F.c(this.e.replaceAll("-", "").trim());
    }

    private void L() {
        new Thread(new e()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(int i) {
        AutoLinearLayout.a aVar = new AutoLinearLayout.a(-2, -2);
        ((ViewGroup.MarginLayoutParams) aVar).topMargin = i;
        ((ViewGroup.MarginLayoutParams) aVar).leftMargin = bd.b.j(74);
        ((ViewGroup.MarginLayoutParams) aVar).rightMargin = bd.b.j(74);
        this.v.setLayoutParams(aVar);
        this.v.setTextSize(0, bd.b.i() * 24.0f);
    }

    public String H() {
        String strD;
        if (this.j.getBoolean("is_baidu", true)) {
            strD = mb.c.d("http://www.baidu.com");
            if (TextUtils.isEmpty(strD)) {
                this.k.putBoolean("is_baidu", false);
                this.k.commit();
            } else {
                this.k.putBoolean("is_baidu", true);
                this.k.commit();
            }
        } else {
            strD = "";
        }
        if (!this.j.getBoolean("is_baidu", true)) {
            strD = mb.c.d("http://www.google.com");
            if (TextUtils.isEmpty(strD)) {
                this.k.putBoolean("is_baidu", true);
                this.k.commit();
            } else {
                this.k.putBoolean("is_baidu", false);
                this.k.commit();
            }
            if (this.j.getBoolean("is_baidu", true)) {
                strD = mb.c.d("http://www.baidu.com");
                if (TextUtils.isEmpty(strD)) {
                    this.k.putBoolean("is_baidu", false);
                    this.k.commit();
                } else {
                    this.k.putBoolean("is_baidu", true);
                    this.k.commit();
                }
            }
        }
        return strD;
    }

    public void I() {
        this.o.setImageResource(R.drawable.animation_activing);
        this.g = (AnimationDrawable) this.o.getDrawable();
        if (!mb.b.b(this.b)) {
            Context context = this.b;
            mb.d.a(context, context.getString(R.string.net_state_tip_new));
        }
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("AuthSharedPreferences", 0);
        this.j = sharedPreferences;
        this.k = sharedPreferences.edit();
        E(this.d);
        if (this.d == -1) {
            G(new b());
        }
    }

    public void J() {
        this.x = (TextView) findViewById(R.id.mTextTitle);
        this.q = (LinearLayout) findViewById(R.id.llActiving);
        this.l = (TextView) findViewById(R.id.mTextShowCode);
        this.m = (TextView) findViewById(R.id.mTextTips);
        this.n = (LinearLayout) findViewById(R.id.mLayoutExit);
        this.o = (ImageView) findViewById(R.id.mImageActiving);
        this.p = (Button) findViewById(R.id.mButtonExit);
        this.r = (LinearLayout) findViewById(R.id.llExchangeFail);
        this.s = (LinearLayout) findViewById(R.id.llRemeedFail2);
        this.t = (LinearLayout) findViewById(R.id.llRemeedFail3);
        this.u = (LinearLayout) findViewById(R.id.llRemeedFail4);
        this.y = (TextView) findViewById(R.id.tvRedeemCodeStatus);
        this.z = (TextView) findViewById(R.id.tvRedeemTimeDes);
        this.B = (TextView) findViewById(R.id.tvRedeemOtherDes);
        this.C = (TextView) findViewById(R.id.tvRedeemOther);
        this.A = (TextView) findViewById(R.id.tvRedeemTime);
        this.w = (TextView) findViewById(R.id.tvRedeemCode);
        this.v = (TextView) findViewById(R.id.tvRedeemTips);
        this.D = (Button) findViewById(R.id.btnConfirm);
        this.E = (Button) findViewById(R.id.btnReEnter);
    }

    public void N() {
        this.p.setOnClickListener(this);
        this.D.setOnClickListener(this);
        this.E.setOnClickListener(this);
        setOnDismissListener(new a());
    }

    public void Q(int i) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0011c(i));
    }

    @Override // jb.a
    public void Y(ExchangeResult exchangeResult) {
        this.G = exchangeResult;
        if (exchangeResult == null || TextUtils.isEmpty(exchangeResult.getReturnCode())) {
            E(6);
            return;
        }
        if (exchangeResult.getData() != null && exchangeResult.getReturnCode().equals("3")) {
            L();
        }
        if (TextUtils.isDigitsOnly(exchangeResult.getReturnCode())) {
            E(Integer.parseInt(exchangeResult.getReturnCode()));
        } else {
            R(exchangeResult.getReturnCode());
        }
    }

    public c(Context context, int i, int i2, String str, String str2) {
        super(context, i);
        this.a = "ExchangeDialog";
        this.c = "";
        this.h = 0;
        this.i = -1;
        this.b = context;
        this.d = i2;
        this.e = str;
        this.f = str2;
    }

    private void R(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!"aaa100028".equals(str) && !"aaa100027".equals(str) && !"aaa100083".equals(str)) {
                if (str.equals("diamond100004")) {
                    E(5);
                    return;
                }
                if (str.equals("diamond100000")) {
                    this.c = this.b.getString(R.string.redemption_invalid_code);
                    E(10);
                    return;
                }
                if (str.equals("diamond100003")) {
                    this.c = this.b.getString(R.string.redemption_invalid_code);
                    E(10);
                    return;
                }
                if (str.equals("diamond100005")) {
                    this.c = this.b.getString(R.string.redemption_invalid_code);
                    E(10);
                    return;
                }
                if (str.equals("diamond100009")) {
                    E(3);
                    return;
                }
                if (str.equals("diamond100020")) {
                    this.c = this.b.getString(R.string.redemption_code_limited);
                    E(10);
                    return;
                }
                if (str.equals("aaa100005")) {
                    this.c = this.b.getString(R.string.activation_eg7) + this.b.getString(R.string.activation_failed);
                    E(10);
                    return;
                }
                if (str.equals("aaa100033")) {
                    this.c = this.b.getString(R.string.activation_eg8) + this.b.getString(R.string.activation_failed);
                    E(10);
                    return;
                }
                if (str.equals("diamond100006")) {
                    this.c = this.b.getString(R.string.redemption_code_expired);
                    E(10);
                    return;
                } else {
                    if (str.equals("aaa300003")) {
                        this.c = this.b.getString(R.string.activation_eg10) + this.b.getString(R.string.activation_failed_and_code_used);
                        E(10);
                        return;
                    }
                    this.c = this.b.getString(R.string.activation_failed);
                    E(10);
                    return;
                }
            }
            new g(this.b).show();
            dismiss();
        }
    }

    @Override // jb.a
    public void M(String str) {
        R(str);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        kb.a aVar = this.F;
        if (aVar != null) {
            aVar.d();
            this.F = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.mButtonExit) {
            dismiss();
            return;
        }
        if (view.getId() == R.id.btnConfirm) {
            dismiss();
        } else if (view.getId() == R.id.btnReEnter) {
            new ib.d(this.b, R.style.dialog, this.f).show();
            dismiss();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_exchange_brasiliptv);
        J();
        N();
        I();
    }
}
