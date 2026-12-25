package o7;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.e;
import androidx.fragment.app.o;
import com.live.R;
import com.live.db.ReserveMatch;
import com.live.db.ReserveTeam;
import com.live.ui.activity.MatchDetailActivity;
import eb.d0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import me.jessyan.autosize.BuildConfig;
import me.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c extends androidx.fragment.app.d {
    public static final a F0 = new a(null);
    private final Context C0;
    private final ReserveMatch D0;
    public Map<Integer, View> E0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final c a(Context context, ReserveMatch reserveMatch) {
            o oVarA4;
            k.f(context, "context");
            k.f(reserveMatch, "match");
            c cVar = new c(context, reserveMatch);
            androidx.appcompat.app.c cVar2 = context instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) context : null;
            if (cVar2 != null && (oVarA4 = cVar2.a4()) != null) {
                cVar.B9(oVarA4, "match_notify_dialog");
            }
            return cVar;
        }
    }

    public void D9() {
        this.E0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.E0;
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
        D9();
    }

    public c(Context context, ReserveMatch reserveMatch) {
        k.f(context, "mContext");
        k.f(reserveMatch, "match");
        this.E0 = new LinkedHashMap();
        this.C0 = context;
        this.D0 = reserveMatch;
    }

    private final void F9() {
        String name;
        String logo;
        String name2;
        String logo2;
        TextView textView = (TextView) E9(R.id.mTvTeam1);
        ReserveTeam visitTeam = this.D0.getVisitTeam();
        String str = BuildConfig.FLAVOR;
        if (visitTeam == null || (name = visitTeam.getName()) == null) {
            name = BuildConfig.FLAVOR;
        }
        textView.setText(name);
        q7.b bVar = q7.b.a;
        Context context = this.C0;
        ImageView imageView = (ImageView) E9(R.id.mIvTeam1);
        k.e(imageView, "mIvTeam1");
        ReserveTeam visitTeam2 = this.D0.getVisitTeam();
        if (visitTeam2 == null || (logo = visitTeam2.getLogo()) == null) {
            logo = BuildConfig.FLAVOR;
        }
        bVar.c(context, imageView, logo);
        TextView textView2 = (TextView) E9(R.id.mTvTeam2);
        ReserveTeam homeTeam = this.D0.getHomeTeam();
        if (homeTeam == null || (name2 = homeTeam.getName()) == null) {
            name2 = BuildConfig.FLAVOR;
        }
        textView2.setText(name2);
        Context context2 = this.C0;
        ImageView imageView2 = (ImageView) E9(R.id.mIvTeam2);
        k.e(imageView2, "mIvTeam2");
        ReserveTeam homeTeam2 = this.D0.getHomeTeam();
        if (homeTeam2 != null && (logo2 = homeTeam2.getLogo()) != null) {
            str = logo2;
        }
        bVar.c(context2, imageView2, str);
        TextView textView3 = (TextView) E9(R.id.mTvTime);
        String strSubstring = this.D0.getGameTime().substring(11);
        k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        textView3.setText(strSubstring);
        ((Button) E9(R.id.mBtnOk)).setOnClickListener(new View.OnClickListener() { // from class: o7.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.G9(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G9(c cVar, View view) {
        k.f(cVar, "this$0");
        cVar.m9();
        String strD = d0.a.d(cVar.D0.getGameTime(), "yyyy-MM-dd HH:mm");
        MatchDetailActivity.a aVar = MatchDetailActivity.d0;
        e eVarJ8 = cVar.J8();
        k.e(eVarJ8, "requireActivity()");
        String gameId = cVar.D0.getGameId();
        String strSubstring = strD.substring(0, 10);
        k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        aVar.a(eVarJ8, gameId, u.m(strSubstring, "-", BuildConfig.FLAVOR, false, 4, null));
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_match_notify, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        F9();
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.ReserveDialog);
    }
}
