package i8;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.mine.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import s8.k1;
import s8.z0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l0 extends FragmentStateAdapter {
    private final androidx.fragment.app.e a;
    private List<w> b;
    private HashSet<Long> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(androidx.fragment.app.e eVar) {
        super(eVar);
        kotlin.jvm.internal.k.f(eVar, "activity");
        this.a = eVar;
        this.b = new ArrayList();
        this.c = new HashSet<>();
    }

    public final boolean a(int i) {
        Fragment fragmentH0;
        androidx.fragment.app.o oVarA4;
        if (i >= this.b.size()) {
            return false;
        }
        androidx.fragment.app.e eVar = this.a;
        if (eVar == null || (oVarA4 = eVar.a4()) == null) {
            fragmentH0 = null;
        } else {
            fragmentH0 = oVarA4.h0("f" + getItemId(i));
        }
        return fragmentH0 != null && ((s8.c) fragmentH0).J9();
    }

    public final s8.c<?> b(int i) {
        if (i >= this.b.size()) {
            return null;
        }
        Fragment fragmentH0 = this.a.a4().h0("f" + getItemId(i));
        if (fragmentH0 != null) {
            return (s8.c) fragmentH0;
        }
        return null;
    }

    public final boolean c(int i) {
        if (i >= this.b.size()) {
            return false;
        }
        Fragment fragmentH0 = this.a.a4().h0("f" + getItemId(i));
        if (fragmentH0 == null) {
            return false;
        }
        s8.c cVar = (s8.c) fragmentH0;
        if (cVar.H9()) {
            return false;
        }
        cVar.M9();
        return true;
    }

    public boolean containsItem(long j) {
        return this.c.contains(Long.valueOf(j));
    }

    public Fragment createFragment(int i) {
        Fragment e0Var;
        String strE = this.b.get(i).e();
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_my_account))) {
            e0Var = new s8.b();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_my_subscribe))) {
            e0Var = new s8.b0();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_share_app))) {
            e0Var = new z0();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_lock))) {
            e0Var = new s8.g();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_playback_settings))) {
            e0Var = new s8.f0();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_feedback))) {
            e0Var = new s8.q();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.about_me))) {
            e0Var = new s8.a();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_set_up))) {
            e0Var = new k1();
        } else if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_member_center))) {
            e0Var = new s8.y();
        } else {
            if (!kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_order_history))) {
                throw new IllegalArgumentException("未知标题: " + this.b.get(i).e());
            }
            e0Var = new s8.e0();
        }
        Log.i("test", "createFragment: " + i + ", fragment: " + e0Var);
        this.c.add(Long.valueOf(getItemId(i)));
        return e0Var;
    }

    public final void d(List<w> list) {
        if (list != null) {
            this.b = list;
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.b.size();
    }

    public long getItemId(int i) {
        String strE = this.b.get(i).e();
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_my_account))) {
            return 201L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_my_subscribe))) {
            return 202L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_share_app))) {
            return 203L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_lock))) {
            return 204L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_playback_settings))) {
            return 205L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_feedback))) {
            return 206L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.about_me))) {
            return 207L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_set_up))) {
            return 208L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_member_center))) {
            return 209L;
        }
        if (kotlin.jvm.internal.k.a(strE, this.a.getResources().getString(R.string.personal_order_history))) {
            return 210L;
        }
        throw new IllegalArgumentException("未知标题: " + this.b.get(i).e());
    }
}
