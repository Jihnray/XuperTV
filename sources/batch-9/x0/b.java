package x0;

import com.bigbee.bean.request.BBEventRequestBean;
import com.bigbee.db.EventDbModel;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface b {
    void a();

    <T> void b(T t);

    BBEventRequestBean c(List<EventDbModel> list);

    <T> void d(T t);

    List<EventDbModel> e();

    void f(List<? extends EventDbModel> list);
}
