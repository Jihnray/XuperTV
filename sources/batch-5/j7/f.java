package j7;

import android.graphics.drawable.Drawable;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import core.request.result.Channel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface f {

    public static final class a {
        public static /* synthetic */ void a(f fVar, boolean z, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPlay");
            }
            if ((i8 & 1) != 0) {
                z = true;
            }
            fVar.q6(z);
        }

        public static /* synthetic */ void b(f fVar, boolean z, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPlayBack");
            }
            if ((i8 & 1) != 0) {
                z = true;
            }
            fVar.J0(z);
        }
    }

    void B3(String str);

    void C3(ArrayList<Drawable> arrayList);

    void E0(Channel channel);

    void F();

    void G0(String str);

    void I5(Channel channel);

    void J(Program program, String str);

    void J0(boolean z);

    void J2(List<Media> list, String str);

    void J5();

    void M2();

    void O();

    void O0(int i8);

    void R1(String str, String str2);

    void Z0(boolean z);

    void a5(String str, String str2);

    void b3();

    void d4();

    void f1(Channel channel);

    void f4();

    void k3(String str);

    void o3();

    void o6(boolean z);

    void q1();

    void q6(boolean z);

    void v5(int i8, int i9);

    void x3(String str, String str2);
}
