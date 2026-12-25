package vc;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import ca.v1;
import com.module.childlock.view.MarqueTextView;
import com.vod.R;
import core.request.result.AssetData;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends androidx.fragment.app.d {
    private AssetData C0;
    public Map<Integer, View> D0 = new LinkedHashMap();

    public void C9() {
        this.D0.clear();
    }

    public View D9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.D0;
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

    private final String E9(String str) {
        if (str != null) {
            return str;
        }
        String strG7 = g7(R.string.unknown);
        k.e(strG7, "getString(R.string.unknown)");
        return strG7;
    }

    private final void G9(AssetData assetData) {
        this.C0 = assetData;
        if (wa.b.f(assetData.getName())) {
            v1 v1Var = new v1();
            String name = assetData.getName();
            k.c(name);
            ((TextView) D9(R.id.mTvName)).setText(E9(v1Var.a(name).getName()));
        } else {
            ((TextView) D9(R.id.mTvName)).setText(E9(assetData.getName()));
        }
        ((MarqueTextView) D9(R.id.mTextTimeType)).setText(E9(assetData.getReleaseTime() + ' ' + assetData.getTags()));
        ((MarqueTextView) D9(R.id.mTextDirector)).setText(E9(assetData.getDirector()));
        ((TextView) D9(R.id.mTextActor)).setText(E9(assetData.getActorDisplay()));
        H9(assetData);
        I9(assetData);
        ((TextView) D9(R.id.mTextContent)).setText("\u3000\u3000\u3000\u3000\u3000" + assetData.getDescription());
    }

    private final void I9(AssetData assetData) {
        ((ImageView) D9(R.id.mIvSupportSubtitle)).setVisibility(assetData.getMoreSubtitle() == 1 ? 0 : 8);
        ((ImageView) D9(R.id.mIvSupportAudio)).setVisibility(assetData.getMoreAudio() != 1 ? 8 : 0);
    }

    public final void F9(AssetData assetData) {
        this.C0 = assetData;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_program_introduction, viewGroup, false);
        viewInflate.setBackgroundDrawable(v2.c.a(G6(), R.color.color_0b0b0b));
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        AssetData assetData = this.C0;
        if (assetData != null) {
            G9(assetData);
        }
    }

    private final void H9(AssetData assetData) {
        boolean z = true;
        if (assetData.getScore() > 0.0f && assetData.getScore() < 10.0f) {
            int i = R.id.mTextScore;
            ((TextView) D9(i)).setVisibility(0);
            z zVar = z.a;
            String strG7 = g7(R.string.program_score);
            k.e(strG7, "getString(R.string.program_score)");
            String str = String.format(strG7, Arrays.copyOf(new Object[]{Integer.valueOf(((int) assetData.getScore()) % 10), Integer.valueOf(((int) (assetData.getScore() * 10)) % 10)}, 2));
            k.e(str, "format(format, *args)");
            ((TextView) D9(i)).setText(Html.fromHtml(str));
            return;
        }
        if (assetData.getScore() != 10.0f) {
            z = false;
        }
        if (z) {
            ((TextView) D9(R.id.mTextScore)).setText(String.valueOf((int) assetData.getScore()));
        } else {
            ((TextView) D9(R.id.mTextScore)).setVisibility(8);
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }
}
